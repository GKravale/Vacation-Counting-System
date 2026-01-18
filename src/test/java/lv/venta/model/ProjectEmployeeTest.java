package lv.venta.model;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ProjectEmployeeTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    private ProjectEmployee validProjectEmployee() {
        ProjectEmployee pe = new ProjectEmployee();
        pe.setPosition("Izstrādātājs");
        pe.setStartDate(LocalDate.now());
        pe.setEndDate(LocalDate.now().plusDays(100));
        pe.setDeleted(false);
        return pe;
    }

    @Test
    void shouldPassWhenProjectEmployeeIsValid() {
        ProjectEmployee pe = validProjectEmployee();

        Set<ConstraintViolation<ProjectEmployee>> violations = validator.validate(pe);

        assertTrue(violations.isEmpty());
    }

    @Test
    void shouldFailWhenPositionIsNull() {
        ProjectEmployee pe = validProjectEmployee();
        pe.setPosition(null);

        Set<ConstraintViolation<ProjectEmployee>> violations = validator.validate(pe);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("position")));
    }

    @Test
    void shouldFailWhenPositionDoesNotMatchPattern() {
        ProjectEmployee pe = validProjectEmployee();
        pe.setPosition("izstrādātājs"); 
        
        Set<ConstraintViolation<ProjectEmployee>> violations = validator.validate(pe);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("position")));
    }

    @Test
    void shouldFailWhenDatesAreNull() {
        ProjectEmployee pe = validProjectEmployee();
        pe.setStartDate(null);
        pe.setEndDate(null);

        Set<ConstraintViolation<ProjectEmployee>> violations = validator.validate(pe);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("startDate")));
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("endDate")));
    }
}
