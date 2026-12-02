package com.accounting.pl.api.repository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.accounting.pl.entity.AddressEntity;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.ActiveProfiles;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ActiveProfiles("in-memory")
class AddressRepositoryTest {

    private static final int COMPANY = com.accounting.pl.constant.PlConstants.COMPANY_ID;
    private static final int OTHER_COMPANY = 20000;

    private final AddressRepository repository;

    @Autowired
    AddressRepositoryTest(AddressRepository repository) {
        this.repository = repository;
    }

    private static AddressEntity address(int companyId, String name) {
        AddressEntity entity = new AddressEntity();
        entity.setCompanyId(companyId);
        entity.setName(name);
        entity.setCountryCode("ARM");
        entity.setPostalCode("0010");
        entity.setAddressDetails("Street 1, flat 2");
        return entity;
    }

    @Test
    void saveAssignsIdAndReadsBackAllFields() {
        AddressEntity saved = repository.save(address(COMPANY, "Yerevan"));
        repository.flush();

        assertThat(saved.getId()).isNotNull();
        AddressEntity found = repository.findById(saved.getId()).orElseThrow();
        assertThat(found.getName()).isEqualTo("Yerevan");
        assertThat(found.getCountryCode()).isEqualTo("ARM");
        assertThat(found.getPostalCode()).isEqualTo("0010");
        assertThat(found.getAddressDetails()).isEqualTo("Street 1, flat 2");
        assertThat(found.getCompanyId()).isEqualTo(COMPANY);
    }

    @Test
    void idsGrowWithEachSave() {
        long first = repository.save(address(COMPANY, "One")).getId();
        long second = repository.save(address(COMPANY, "Two")).getId();

        assertThat(second).isGreaterThan(first);
    }

    @Test
    void findByIdAndCompanyIdIsScopedToCompany() {
        long id = repository.save(address(COMPANY, "Mine")).getId();

        assertThat(repository.findByIdAndCompanyId(id, COMPANY)).isPresent();
        assertThat(repository.findByIdAndCompanyId(id, OTHER_COMPANY)).isEmpty();
    }

    @Test
    void findAllByCompanyIdReturnsOnlyThatCompany() {
        repository.save(address(COMPANY, "Mine"));
        repository.save(address(OTHER_COMPANY, "Theirs"));

        assertThat(repository.findAllByCompanyId(COMPANY))
                .extracting(AddressEntity::getName)
                .containsExactly("Mine");
    }

    @Test
    void missingPostalCodeIsAccepted() {
        AddressEntity entity = address(COMPANY, "No postal code");
        entity.setPostalCode(null);

        long id = repository.save(entity).getId();
        repository.flush();

        assertThat(repository.findById(id).orElseThrow().getPostalCode()).isNull();
    }

    @Test
    void missingNameIsRejectedByDatabase() {
        AddressEntity entity = address(COMPANY, null);

        assertThatThrownBy(() -> repository.save(entity))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    void missingCountryCodeIsRejectedByDatabase() {
        AddressEntity entity = address(COMPANY, "Yerevan");
        entity.setCountryCode(null);

        assertThatThrownBy(() -> repository.save(entity))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    void missingAddressDetailsIsRejectedByDatabase() {
        AddressEntity entity = address(COMPANY, "Yerevan");
        entity.setAddressDetails(null);

        assertThatThrownBy(() -> repository.save(entity))
                .isInstanceOf(DataIntegrityViolationException.class);
    }
}
