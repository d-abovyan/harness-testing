package com.accounting.pl.api.service;

import static com.accounting.pl.constant.PlConstants.COMPANY_ID;

import com.accounting.pl.api.mapper.PositionMapper;
import com.accounting.pl.api.repository.PositionRepository;
import com.accounting.pl.entity.PositionEntity;
import com.accounting.pl.entity.RecordState;
import com.accounting.resthelper.payroll.v1.dto.Position;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PositionService {

    private final PositionRepository positionRepository;
    private final PositionMapper positionMapper;

    @Autowired
    public PositionService(PositionRepository positionRepository, PositionMapper positionMapper) {
        this.positionRepository = positionRepository;
        this.positionMapper = positionMapper;
    }

    @Transactional
    public Position save(Position dto) {
        PositionEntity entity = positionMapper.toEntity(dto);
        Optional<PositionEntity> last = positionRepository.findFirstByCompanyIdOrderByIdDesc(COMPANY_ID);
        entity.setId(last.map(l -> l.getId() + 1).orElse(1L));
        entity.setSeqNum(last.map(l -> l.getSeqNum() + 1).orElse(1));
        entity.setCompanyId(COMPANY_ID);
        entity.setRecordState(RecordState.CURRENT);
        return positionMapper.toDto(positionRepository.save(entity));
    }

    public List<Position> findAll() {
        return positionRepository.findAllByCompanyIdAndRecordState(COMPANY_ID, RecordState.CURRENT)
                .stream()
                .map(positionMapper::toDto)
                .toList();
    }

    public Optional<Position> findByUuid(String uuid) {
        return findCurrent(uuid).map(positionMapper::toDto);
    }

    @Transactional
    public Optional<Position> update(String uuid, Position dto) {
        Optional<PositionEntity> found = findCurrent(uuid);
        if (found.isEmpty()) {
            return Optional.empty();
        }
        PositionEntity entity = found.get();
        positionMapper.updateEntity(dto, entity);
        return Optional.of(positionMapper.toDto(positionRepository.save(entity)));
    }

    @Transactional
    public boolean delete(String uuid) {
        Optional<PositionEntity> found = findCurrent(uuid);
        if (found.isEmpty()) {
            return false;
        }
        PositionEntity entity = found.get();
        entity.setRecordState(RecordState.DELETED);
        positionRepository.save(entity);
        return true;
    }

    private Optional<PositionEntity> findCurrent(String uuid) {
        long id = Long.parseLong(uuid, 16);
        return positionRepository.findByIdAndCompanyIdAndRecordState(id, COMPANY_ID, RecordState.CURRENT);
    }
}
