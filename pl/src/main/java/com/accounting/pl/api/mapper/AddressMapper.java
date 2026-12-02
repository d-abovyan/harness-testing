package com.accounting.pl.api.mapper;

import com.accounting.pl.entity.AddressEntity;
import com.accounting.resthelper.payroll.v1.dto.Address;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

@Mapper(componentModel = "spring", config = MapperConfiguration.class)
public interface AddressMapper {

    @Mapping(target = "uuid", source = "id", qualifiedByName = "addressIdToUuid")
    Address toDto(AddressEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "companyId", ignore = true)
    AddressEntity toEntity(Address dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "companyId", ignore = true)
    void updateEntity(Address dto, @MappingTarget AddressEntity entity);

    @Named("addressIdToUuid")
    default String addressIdToUuid(Long id) {
        return id == null ? null : Long.toHexString(id);
    }
}
