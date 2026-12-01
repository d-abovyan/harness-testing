package com.accounting.pl.api.mapper;

import com.accounting.pl.entity.EmployeeEntity;
import com.accounting.resthelper.payroll.v1.dto.Employee;
import com.accounting.resthelper.payroll.v1.enums.PaymentMethod;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

@Mapper(componentModel = "spring", config = MapperConfiguration.class)
public interface EmployeeMapper {

    @Mapping(target = "uuid", source = "id", qualifiedByName = "employeeIdToUuid")
    @Mapping(target = "payment", source = "payment", qualifiedByName = "employeePaymentToName")
    @Mapping(target = "registrationAddress", source = "registrationAddress", qualifiedByName = "employeeLongToHex")
    @Mapping(target = "currentAddress", source = "currentAddress", qualifiedByName = "employeeLongToHex")
    @Mapping(target = "contract", source = "contract", qualifiedByName = "employeeLongToHex")
    Employee toDto(EmployeeEntity entity);

    @Mapping(target = "id", source = "uuid", qualifiedByName = "employeeUuidToId")
    @Mapping(target = "payment", source = "payment", qualifiedByName = "employeeNameToPayment")
    @Mapping(target = "registrationAddress", source = "registrationAddress", qualifiedByName = "employeeHexToLong")
    @Mapping(target = "currentAddress", source = "currentAddress", qualifiedByName = "employeeHexToLong")
    @Mapping(target = "contract", source = "contract", qualifiedByName = "employeeHexToLong")
    @Mapping(target = "seqNum", source = "seqNum", defaultValue = "0")
    @Mapping(target = "recordState", ignore = true)
    @Mapping(target = "companyId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "lastActionBy", ignore = true)
    EmployeeEntity toEntity(Employee dto);

    @Mapping(target = "payment", source = "payment", qualifiedByName = "employeeNameToPayment")
    @Mapping(target = "registrationAddress", source = "registrationAddress", qualifiedByName = "employeeHexToLong")
    @Mapping(target = "currentAddress", source = "currentAddress", qualifiedByName = "employeeHexToLong")
    @Mapping(target = "contract", source = "contract", qualifiedByName = "employeeHexToLong")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "seqNum", ignore = true)
    @Mapping(target = "recordState", ignore = true)
    @Mapping(target = "companyId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "lastActionBy", ignore = true)
    void updateEntity(Employee dto, @MappingTarget EmployeeEntity entity);

    @Named("employeeIdToUuid")
    default String employeeIdToUuid(long id) {
        return Long.toHexString(id);
    }

    @Named("employeeUuidToId")
    default long employeeUuidToId(String uuid) {
        return uuid == null ? 0L : Long.parseLong(uuid, 16);
    }

    @Named("employeeLongToHex")
    default String employeeLongToHex(Long value) {
        return value == null ? null : Long.toHexString(value);
    }

    @Named("employeeHexToLong")
    default Long employeeHexToLong(String value) {
        return value == null ? null : Long.parseLong(value, 16);
    }

    @Named("employeePaymentToName")
    default String employeePaymentToName(PaymentMethod payment) {
        return payment == null ? null : payment.name();
    }

    @Named("employeeNameToPayment")
    default PaymentMethod employeeNameToPayment(String payment) {
        return payment == null ? PaymentMethod.CASH : PaymentMethod.valueOf(payment);
    }
}
