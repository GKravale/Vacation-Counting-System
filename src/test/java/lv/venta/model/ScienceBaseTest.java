package lv.venta.model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Set;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import org.junit.jupiter.api.Test;

class ScienceBaseTest {

    @Test
    void noArgsConstructor_shouldSetDeletedDefaultFalse() {
        ScienceBase sb = new ScienceBase();
        assertFalse(sb.isDeleted()); // default false
    }

    @Test
    void allArgsConstructor_shouldSetFields() {
        StructuralUnit su = new StructuralUnit();
        Employee approver = new Employee();

        ScienceBase sb = new ScienceBase("Pētnieks", su, approver, true);

        assertEquals("Pētnieks", sb.getPositionTitle());
        assertSame(su, sb.getStructuralUnit());
        assertSame(approver, sb.getApprover());
        assertTrue(sb.isDeleted());
    }

    @Test
    void settersAndGetters_shouldWork() {
        ScienceBase sb = new ScienceBase();

        StructuralUnit su = new StructuralUnit();
        Employee approver = new Employee();

        sb.setIdScienceBase(123);
        sb.setPositionTitle("Asistents");
        sb.setStructuralUnit(su);
        sb.setApprover(approver);
        sb.setDeleted(true);

        assertEquals(123, sb.getIdScienceBase());
        assertEquals("Asistents", sb.getPositionTitle());
        assertSame(su, sb.getStructuralUnit());
        assertSame(approver, sb.getApprover());
        assertTrue(sb.isDeleted());
    }

    @Test
    void validation_shouldFailForInvalidPositionTitle() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Validator validator = factory.getValidator();

        ScienceBase sb = new ScienceBase();
        sb.setPositionTitle("12");
        sb.setStructuralUnit(new StructuralUnit());
        sb.setApprover(new Employee());

        Set<ConstraintViolation<ScienceBase>> violations = validator.validate(sb);

        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("positionTitle")));

        factory.close();
    }

    @Test
    void validation_shouldPassForValidPositionTitle() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Validator validator = factory.getValidator();

        ScienceBase sb = new ScienceBase();
        sb.setPositionTitle("Vecākais pētnieks");
        sb.setStructuralUnit(new StructuralUnit());
        sb.setApprover(new Employee());

        Set<ConstraintViolation<ScienceBase>> violations = validator.validate(sb);

        assertTrue(violations.isEmpty());

        factory.close();
    }
}
