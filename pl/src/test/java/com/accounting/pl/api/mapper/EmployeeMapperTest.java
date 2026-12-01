package com.accounting.pl.api.mapper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.accounting.pl.entity.EmployeeEntity;
import com.accounting.resthelper.payroll.v1.dto.Employee;
import com.accounting.resthelper.payroll.v1.enums.PaymentMethod;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class EmployeeMapperTest {

    private final EmployeeMapper mapper = new EmployeeMapperImpl();

    private static Employee dto(String payment, String registrationAddress, String currentAddress,
            String contract, LocalDate startDate, LocalDate endDate) {
        return new Employee(null, null, "Ann", "Lee", "Mid", "+37499000000", "ann@example.com", payment,
                registrationAddress, currentAddress, contract, startDate, endDate);
    }

    @Test
    void toDtoWithFullEntityGivesHexAndNames() {
        EmployeeEntity entity = new EmployeeEntity();
        entity.setId(255L);
        entity.setSeqNum(3);
        entity.setFirstName("Ann");
        entity.setLastName("Lee");
        entity.setMiddleName("Mid");
        entity.setPhoneNumber("+37499000000");
        entity.setEmail("ann@example.com");
        entity.setPayment(PaymentMethod.BANK);
        entity.setRegistrationAddress(171L);
        entity.setCurrentAddress(31L);
        entity.setContract(42L);
        entity.setStartDate(LocalDate.of(2026, 1, 15));
        entity.setEndDate(LocalDate.of(2026, 12, 31));

        Employee result = mapper.toDto(entity);

        assertThat(result.uuid()).isEqualTo("ff");
        assertThat(result.seqNum()).isEqualTo(3);
        assertThat(result.registrationAddress()).isEqualTo("ab");
        assertThat(result.currentAddress()).isEqualTo("1f");
        assertThat(result.contract()).isEqualTo("2a");
        assertThat(result.payment()).isEqualTo("BANK");
        assertThat(result.firstName()).isEqualTo("Ann");
        assertThat(result.lastName()).isEqualTo("Lee");
        assertThat(result.middleName()).isEqualTo("Mid");
        assertThat(result.phoneNumber()).isEqualTo("+37499000000");
        assertThat(result.email()).isEqualTo("ann@example.com");
        assertThat(result.startDate()).isEqualTo(LocalDate.of(2026, 1, 15));
        assertThat(result.endDate()).isEqualTo(LocalDate.of(2026, 12, 31));
    }

    @Test
    void toDtoWithNullReferencesAndPaymentGivesNulls() {
        EmployeeEntity entity = new EmployeeEntity();
        entity.setRegistrationAddress(null);
        entity.setCurrentAddress(null);
        entity.setContract(null);
        entity.setPayment(null);

        Employee result = mapper.toDto(entity);

        assertThat(result.registrationAddress()).isNull();
        assertThat(result.currentAddress()).isNull();
        assertThat(result.contract()).isNull();
        assertThat(result.payment()).isNull();
    }

    @Test
    void toEntityWithNullPaymentGivesCash() {
        assertThat(mapper.toEntity(dto(null, null, null, null, null, null)).getPayment())
                .isEqualTo(PaymentMethod.CASH);
    }

    @Test
    void toEntityParsesPaymentNames() {
        assertThat(mapper.toEntity(dto("BANK", null, null, null, null, null)).getPayment())
                .isEqualTo(PaymentMethod.BANK);
        assertThat(mapper.toEntity(dto("CASH", null, null, null, null, null)).getPayment())
                .isEqualTo(PaymentMethod.CASH);
    }

    @Test
    void toEntityWithUnknownPaymentThrows() {
        Employee unknown = dto("CHEQUE", null, null, null, null, null);

        assertThatThrownBy(() -> mapper.toEntity(unknown)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void toEntityParsesHexReferences() {
        EmployeeEntity entity = mapper.toEntity(dto("CASH", "ff", "1f", "2a", null, null));

        assertThat(entity.getRegistrationAddress()).isEqualTo(255L);
        assertThat(entity.getCurrentAddress()).isEqualTo(31L);
        assertThat(entity.getContract()).isEqualTo(42L);
    }

    @Test
    void toEntityKeepsNullReferencesNull() {
        EmployeeEntity entity = mapper.toEntity(dto("CASH", null, null, null, null, null));

        assertThat(entity.getRegistrationAddress()).isNull();
        assertThat(entity.getCurrentAddress()).isNull();
        assertThat(entity.getContract()).isNull();
    }

    @Test
    void toEntityAppliesIdAndSeqNumDefaults() {
        EmployeeEntity entity = mapper.toEntity(dto("CASH", null, null, null, null, null));

        assertThat(entity.getId()).isZero();
        assertThat(entity.getSeqNum()).isZero();
    }

    @Test
    void toEntityPassesDatesThrough() {
        LocalDate start = LocalDate.of(2026, 2, 1);

        EmployeeEntity entity = mapper.toEntity(dto("CASH", null, null, null, start, null));

        assertThat(entity.getStartDate()).isEqualTo(start);
        assertThat(entity.getEndDate()).isNull();
    }

    @Test
    void updateEntityChangesAllFieldsExceptIdentity() {
        EmployeeEntity entity = new EmployeeEntity();
        entity.setId(7L);
        entity.setSeqNum(3);
        entity.setPayment(PaymentMethod.CASH);
        Employee source = new Employee("ff", 99, "Bob", "Ray", "Mid2", "+1", "bob@example.com", "BANK",
                "ab", "1f", "2a", LocalDate.of(2026, 3, 1), LocalDate.of(2026, 9, 1));

        mapper.updateEntity(source, entity);

        assertThat(entity.getId()).isEqualTo(7L);
        assertThat(entity.getSeqNum()).isEqualTo(3);
        assertThat(entity.getFirstName()).isEqualTo("Bob");
        assertThat(entity.getLastName()).isEqualTo("Ray");
        assertThat(entity.getMiddleName()).isEqualTo("Mid2");
        assertThat(entity.getPhoneNumber()).isEqualTo("+1");
        assertThat(entity.getEmail()).isEqualTo("bob@example.com");
        assertThat(entity.getPayment()).isEqualTo(PaymentMethod.BANK);
        assertThat(entity.getRegistrationAddress()).isEqualTo(171L);
        assertThat(entity.getCurrentAddress()).isEqualTo(31L);
        assertThat(entity.getContract()).isEqualTo(42L);
        assertThat(entity.getStartDate()).isEqualTo(LocalDate.of(2026, 3, 1));
        assertThat(entity.getEndDate()).isEqualTo(LocalDate.of(2026, 9, 1));
    }

    @Test
    void updateEntityWithNullPaymentBecomesCash() {
        EmployeeEntity entity = new EmployeeEntity();
        entity.setId(7L);
        entity.setSeqNum(3);
        entity.setPayment(PaymentMethod.BANK);

        mapper.updateEntity(dto(null, null, null, null, null, null), entity);

        assertThat(entity.getPayment()).isEqualTo(PaymentMethod.CASH);
        assertThat(entity.getId()).isEqualTo(7L);
        assertThat(entity.getSeqNum()).isEqualTo(3);
    }

    @Test
    void referencesHexRoundTrip() {
        EmployeeEntity entity = mapper.toEntity(dto("BANK", "1a2b3c", "ff", "abcdef", null, null));

        Employee result = mapper.toDto(entity);

        assertThat(result.registrationAddress()).isEqualTo("1a2b3c");
        assertThat(result.currentAddress()).isEqualTo("ff");
        assertThat(result.contract()).isEqualTo("abcdef");
    }
}
