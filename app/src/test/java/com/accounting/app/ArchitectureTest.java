package com.accounting.app;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static org.assertj.core.api.Assertions.assertThat;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import jakarta.persistence.Entity;
import java.util.List;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * Module boundaries of the single application (HT-20). Business modules (PL today; GL, FA and IV
 * as they arrive) are separated in code: they may use the utilities libraries but never each
 * other or the app module. Security and RP are separate services and never on this classpath.
 * In-app JWT validation, when it comes, belongs under {@code com.accounting.app.security..}
 * or a utility root, not under {@code com.accounting.security..}.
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
                .should().resideInAPackage(ROOT + ".*.entity..")
                .check(classes);
    }

    private static String[] businessModulePackages() {
        return BUSINESS_MODULES.stream().map(module -> ROOT + "." + module + "..").toArray(String[]::new);
    }
}
