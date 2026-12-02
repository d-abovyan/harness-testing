package com.accounting.pl.api.service;

import static com.accounting.pl.constant.PlConstants.COMPANY_ID;

import com.accounting.pl.api.mapper.AddressMapper;
import com.accounting.pl.api.repository.AddressRepository;
import com.accounting.pl.entity.AddressEntity;
import com.accounting.resthelper.payroll.v1.dto.Address;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AddressService {

    private final AddressRepository addressRepository;
    private final AddressMapper addressMapper;

    @Autowired
    public AddressService(AddressRepository addressRepository, AddressMapper addressMapper) {
        this.addressRepository = addressRepository;
        this.addressMapper = addressMapper;
    }

    @Transactional
    public Address save(Address dto) {
        AddressEntity entity = addressMapper.toEntity(dto);
        entity.setCompanyId(COMPANY_ID);
        return addressMapper.toDto(addressRepository.save(entity));
    }

    public List<Address> findAll() {
        return addressRepository.findAllByCompanyId(COMPANY_ID)
                .stream()
                .map(addressMapper::toDto)
                .toList();
    }

    public Optional<Address> findByUuid(String uuid) {
        return find(uuid).map(addressMapper::toDto);
    }

    @Transactional
    public Optional<Address> update(String uuid, Address dto) {
        Optional<AddressEntity> found = find(uuid);
        if (found.isEmpty()) {
            return Optional.empty();
        }
        AddressEntity entity = found.get();
        addressMapper.updateEntity(dto, entity);
        return Optional.of(addressMapper.toDto(addressRepository.save(entity)));
    }

    @Transactional
    public boolean delete(String uuid) {
        Optional<AddressEntity> found = find(uuid);
        if (found.isEmpty()) {
            return false;
        }
        addressRepository.delete(found.get());
        return true;
    }

    private Optional<AddressEntity> find(String uuid) {
        long id = Long.parseLong(uuid, 16);
        return addressRepository.findByIdAndCompanyId(id, COMPANY_ID);
    }
}
