package com.accounting.pl.api.mapper;

import com.accounting.pl.entity.ContractEntity;
import com.accounting.resthelper.payroll.v1.dto.Contract;
import java.util.Set;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

@Mapper(componentModel = "spring", config = MapperConfiguration.class)
public interface ContractMapper {

    @Mapping(target = "uuid", source = "id", qualifiedByName = "contractIdToUuid")
    @Mapping(target = "department", source = "department", qualifiedByName = "contractLongToHex")
    @Mapping(target = "positions", source = "position", qualifiedByName = "contractPositionToPositions")
    Contract toDto(ContractEntity entity);

    @Mapping(target = "id", source = "uuid", qualifiedByName = "contractUuidToId")
    @Mapping(target = "department", source = "department", qualifiedByName = "contractHexToLong")
    @Mapping(target = "position", source = "positions", qualifiedByName = "contractPositionsToPosition")
    @Mapping(target = "seqNum", source = "seqNum", defaultValue = "0")
    @Mapping(target = "weeklyHours", source = "weeklyHours", defaultValue = "40")
    @Mapping(target = "vacationPerYear", source = "vacationPerYear", defaultValue = "20")
    @Mapping(target = "recordState", ignore = true)
    @Mapping(target = "companyId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "lastActionBy", ignore = true)
    ContractEntity toEntity(Contract dto);

    @Mapping(target = "department", source = "department", qualifiedByName = "contractHexToLong")
    @Mapping(target = "position", source = "positions", qualifiedByName = "contractPositionsToPosition")
    @Mapping(target = "weeklyHours", source = "weeklyHours", defaultValue = "40")
    @Mapping(target = "vacationPerYear", source = "vacationPerYear", defaultValue = "20")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "seqNum", ignore = true)
    @Mapping(target = "recordState", ignore = true)
    @Mapping(target = "companyId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "lastActionBy", ignore = true)
    void updateEntity(Contract dto, @MappingTarget ContractEntity entity);

    @Named("contractIdToUuid")
    default String contractIdToUuid(long id) {
        return Long.toHexString(id);
    }

    @Named("contractUuidToId")
    default long contractUuidToId(String uuid) {
        return uuid == null ? 0L : Long.parseLong(uuid, 16);
    }

    @Named("contractLongToHex")
    default String contractLongToHex(Long value) {
        return value == null ? null : Long.toHexString(value);
    }

    @Named("contractHexToLong")
    default Long contractHexToLong(String value) {
        return value == null ? null : Long.parseLong(value, 16);
    }

    @Named("contractPositionToPositions")
    default Set<String> contractPositionToPositions(Long position) {
        return position == null ? Set.of() : Set.of(Long.toHexString(position));
    }

    @Named("contractPositionsToPosition")
    default Long contractPositionsToPosition(Set<String> positions) {
        if (positions == null || positions.isEmpty()) {
            return null;
        }
        if (positions.size() > 1) {
            throw new IllegalArgumentException("A contract has at most one position");
        }
        return Long.parseLong(positions.iterator().next(), 16);
    }
}
