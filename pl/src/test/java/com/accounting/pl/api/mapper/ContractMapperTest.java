package com.accounting.pl.api.mapper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.accounting.pl.entity.ContractEntity;
import com.accounting.resthelper.payroll.v1.dto.Contract;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ContractMapperTest {

    private final ContractMapper mapper = new ContractMapperImpl();

    private static Contract dto(Integer weeklyHours, Integer vacationPerYear, String department,
            Set<String> positions) {
        return new Contract(null, null, "Full time", "Standard", 1000L, weeklyHours, vacationPerYear,
                department, positions);
    }

    @Test
    void toDtoWithNullPositionGivesEmptyPositions() {
        ContractEntity entity = new ContractEntity();
        entity.setPosition(null);

        assertThat(mapper.toDto(entity).positions()).isEmpty();
    }

    @Test
    void toDtoWithPositionGivesHexValues() {
        ContractEntity entity = new ContractEntity();
        entity.setId(255L);
        entity.setSeqNum(3);
        entity.setName("n");
        entity.setDepartment(171L);
        entity.setPosition(255L);

        Contract result = mapper.toDto(entity);

        assertThat(result.positions()).containsExactly("ff");
        assertThat(result.department()).isEqualTo("ab");
        assertThat(result.uuid()).isEqualTo("ff");
        assertThat(result.seqNum()).isEqualTo(3);
    }

    @Test
    void toEntityWithNullPositionsGivesNullPosition() {
        assertThat(mapper.toEntity(dto(40, 20, null, null)).getPosition()).isNull();
    }

    @Test
    void toEntityWithEmptyPositionsGivesNullPosition() {
        assertThat(mapper.toEntity(dto(40, 20, null, Set.of())).getPosition()).isNull();
    }

    @Test
    void toEntityWithOnePositionParsesHex() {
        assertThat(mapper.toEntity(dto(40, 20, null, Set.of("ff"))).getPosition()).isEqualTo(255L);
    }

    @Test
    void toEntityWithTwoPositionsThrows() {
        Contract two = dto(40, 20, null, Set.of("ff", "aa"));

        assertThatThrownBy(() -> mapper.toEntity(two))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("A contract has at most one position");
    }

    @Test
    void toEntityAppliesDefaults() {
        ContractEntity entity = mapper.toEntity(dto(null, null, null, null));

        assertThat(entity.getWeeklyHours()).isEqualTo(40);
        assertThat(entity.getVacationPerYear()).isEqualTo(20);
        assertThat(entity.getSeqNum()).isZero();
        assertThat(entity.getId()).isZero();
    }

    @Test
    void updateEntityAppliesDefaultsAndLeavesIdentityUntouched() {
        ContractEntity entity = new ContractEntity();
        entity.setId(7L);
        entity.setSeqNum(5);

        mapper.updateEntity(dto(null, null, "ab", Set.of("ff")), entity);

        assertThat(entity.getWeeklyHours()).isEqualTo(40);
        assertThat(entity.getVacationPerYear()).isEqualTo(20);
        assertThat(entity.getDepartment()).isEqualTo(171L);
        assertThat(entity.getPosition()).isEqualTo(255L);
        assertThat(entity.getId()).isEqualTo(7L);
        assertThat(entity.getSeqNum()).isEqualTo(5);
    }

    @Test
    void toEntityWithNullDepartmentKeepsDepartmentNull() {
        assertThat(mapper.toEntity(dto(40, 20, null, null)).getDepartment()).isNull();
    }

    @Test
    void updateEntityWithNullPositionsAndDepartmentClearsThem() {
        ContractEntity entity = new ContractEntity();
        entity.setId(7L);
        entity.setSeqNum(3);
        entity.setDepartment(255L);
        entity.setPosition(31L);

        mapper.updateEntity(dto(40, 20, null, null), entity);

        assertThat(entity.getDepartment()).isNull();
        assertThat(entity.getPosition()).isNull();
        assertThat(entity.getId()).isEqualTo(7L);
        assertThat(entity.getSeqNum()).isEqualTo(3);
    }

    @Test
    void departmentHexRoundTrips() {
        ContractEntity entity = mapper.toEntity(dto(40, 20, "1a2b3c", null));

        assertThat(entity.getDepartment()).isEqualTo(0x1a2b3cL);
        assertThat(mapper.toDto(entity).department()).isEqualTo("1a2b3c");
    }
}
