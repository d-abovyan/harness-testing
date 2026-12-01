package com.accounting.pl.api.mapper;

import com.accounting.pl.entity.PositionEntity;
import com.accounting.resthelper.payroll.v1.dto.Position;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

@Mapper(componentModel = "spring", config = MapperConfiguration.class)
public interface PositionMapper {

    @Mapping(target = "uuid", source = "id", qualifiedByName = "idToUuid")
    Position toDto(PositionEntity entity);

    @Mapping(target = "id", source = "uuid", qualifiedByName = "uuidToId")
    @Mapping(target = "seqNum", source = "seqNum", defaultValue = "0")
    @Mapping(target = "recordState", ignore = true)
    @Mapping(target = "companyId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "lastActionBy", ignore = true)
    PositionEntity toEntity(Position dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "seqNum", ignore = true)
    @Mapping(target = "recordState", ignore = true)
    @Mapping(target = "companyId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "lastActionBy", ignore = true)
    void updateEntity(Position dto, @MappingTarget PositionEntity entity);

    @Named("idToUuid")
    default String idToUuid(long id) {
        return Long.toHexString(id);
    }

    @Named("uuidToId")
    default long uuidToId(String uuid) {
        return uuid == null ? 0L : Long.parseLong(uuid, 16);
    }
}
