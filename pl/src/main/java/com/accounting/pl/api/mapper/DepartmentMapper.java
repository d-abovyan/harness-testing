package com.accounting.pl.api.mapper;

import com.accounting.pl.entity.DepartmentEntity;
import com.accounting.resthelper.payroll.v1.dto.Department;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

@Mapper(componentModel = "spring", config = MapperConfiguration.class)
public interface DepartmentMapper {

    @Mapping(target = "uuid", source = "id", qualifiedByName = "departmentIdToUuid")
    @Mapping(target = "head", source = "head", qualifiedByName = "departmentHeadToHex")
    Department toDto(DepartmentEntity entity);

    @Mapping(target = "id", source = "uuid", qualifiedByName = "departmentUuidToId")
    @Mapping(target = "head", source = "head", qualifiedByName = "departmentHexToHead")
    @Mapping(target = "seqNum", source = "seqNum", defaultValue = "0")
    @Mapping(target = "recordState", ignore = true)
    @Mapping(target = "companyId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "lastActionBy", ignore = true)
    DepartmentEntity toEntity(Department dto);

    @Mapping(target = "head", source = "head", qualifiedByName = "departmentHexToHead")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "seqNum", ignore = true)
    @Mapping(target = "recordState", ignore = true)
    @Mapping(target = "companyId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "lastActionBy", ignore = true)
    void updateEntity(Department dto, @MappingTarget DepartmentEntity entity);

    @Named("departmentIdToUuid")
    default String departmentIdToUuid(long id) {
        return Long.toHexString(id);
    }

    @Named("departmentUuidToId")
    default long departmentUuidToId(String uuid) {
        return uuid == null ? 0L : Long.parseLong(uuid, 16);
    }

    @Named("departmentHeadToHex")
    default String departmentHeadToHex(Long head) {
        return head == null ? null : Long.toHexString(head);
    }

    @Named("departmentHexToHead")
    default Long departmentHexToHead(String head) {
        return head == null ? null : Long.parseLong(head, 16);
    }
}
