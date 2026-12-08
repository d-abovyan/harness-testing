package com.accounting.app;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static org.assertj.core.api.Assertions.assertThat;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.MappedSuperclass;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * Module boundaries of the single application (HT-20). Business modules (PL today; GL, FA and IV
 * as they arrive) are separated in code: they may use the utilities libraries but never each
 * other or the app module. Security and RP are separate services and never on this classpath.
 * In-app JWT validation, when it comes, belongs under {@code com.accounting.app.security..}
 * or a utility root, not under {@code com.accounting.security..}.
 *
 * <p>The rules see compile-time references only; coupling through Spring DI (for example a
 * rest-helper interface implemented in one module and injected into another) is not covered yet.
 * Maven blocks only dependencies that would form a cycle (module-to-app, rest-helper-to-pl); the
 * other rules hold in the poms by declaration only, so these checks are what fails the build. Add an import guard per module
 * as each one is wired into the app.
 */
class ArchitectureTest {

    private static final String ROOT = "com.accounting";
    private static final List<String> BUSINESS_MODULES = List.of("pl", "gl", "fa", "iv");
    private static final String[] UTILITIES = {
            "com.accounting.resthelper..", "com.accounting.exceptions..", "com.accounting.utils.."};
    private static final String[] SEPARATE_SERVICES = {"com.accounting.rp..", "com.accounting.security.."};

    private static JavaClasses classes;

    @BeforeAll
    static void importClasses() {
        classes = new ClassFileImporter()
                .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
                .importPackages(ROOT);
    }

    @Test
    void importSeesTheRealModuleClasses() {
        assertThat(classes.contain("com.accounting.pl.entity.PositionEntity")).isTrue();
    }

    @Test
    void businessModulesDoNotDependOnEachOther() {
        for (String module : BUSINESS_MODULES) {
            String[] others = BUSINESS_MODULES.stream()
                    .filter(other -> !other.equals(module))
                    .map(other -> ROOT + "." + other + "..")
                    .toArray(String[]::new);
            noClasses().that().resideInAPackage(ROOT + "." + module + "..")
                    .should().dependOnClassesThat().resideInAnyPackage(others)
                    .allowEmptyShould(true)
                    .check(classes);
        }
    }

    @Test
    void businessModulesDoNotDependOnTheApp() {
        noClasses().that().resideInAnyPackage(businessModulePackages())
                .should().dependOnClassesThat().resideInAnyPackage(ROOT, ROOT + ".app..")
                .check(classes);
    }

    @Test
    void utilitiesDoNotDependOnBusinessModules() {
        noClasses().that().resideInAnyPackage(UTILITIES)
                .should().dependOnClassesThat().resideInAnyPackage(businessModulePackages())
                .allowEmptyShould(true)
                .check(classes);
    }

    @Test
    void separateServicesAreNotPartOfTheApp() {
        noClasses().should().resideInAnyPackage(SEPARATE_SERVICES)
                .check(classes);
    }

    @Test
    void entitiesLiveInTheirModuleEntityPackage() {
        classes().that().areAnnotatedWith(Entity.class)
                .or().areAnnotatedWith(Embeddable.class)
                .or().areAnnotatedWith(MappedSuperclass.class)
                .should().resideInAnyPackage(businessModuleEntityPackages())
                .check(classes);
    }

    @Test
    void everyClassLivesInAKnownRoot() {
        List<String> allowed = new ArrayList<>(List.of(businessModulePackages()));
        allowed.addAll(List.of(UTILITIES));
        allowed.add(ROOT + ".app..");
        classes().that().resideOutsideOfPackages(allowed.toArray(String[]::new))
                .should().haveFullyQualifiedName(ROOT + ".AccountingApplication")
                .because("only AccountingApplication sits in the root package; other code belongs to a module, "
                        + "a utility or com.accounting.app")
                .check(classes);
    }

    private static String[] businessModuleEntityPackages() {
        return BUSINESS_MODULES.stream().map(module -> ROOT + "." + module + ".entity..").toArray(String[]::new);
    }

    private static String[] businessModulePackages() {
        return BUSINESS_MODULES.stream().map(module -> ROOT + "." + module + "..").toArray(String[]::new);
    }
}
