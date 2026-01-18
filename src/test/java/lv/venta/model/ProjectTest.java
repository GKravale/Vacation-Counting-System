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

class ProjectTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    private Project validProject() {
        Project p = new Project();
        p.setTitle("Projekts1");
        p.setNumber("P-001");
        p.setStartDate(LocalDate.now());
        p.setEndDate(LocalDate.now().plusDays(10));
        p.setDeleted(false);
        return p;
    }

    @Test
    void shouldPassWhenProjectIsValid() {
        Project p = validProject();

        Set<ConstraintViolation<Project>> violations = validator.validate(p);

        assertTrue(violations.isEmpty(), "Valid Project should have no violations");
    }

    @Test
    void shouldFailWhenTitleIsTooShort() {
        Project p = validProject();
        p.setTitle("Ab");

        Set<ConstraintViolation<Project>> violations = validator.validate(p);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("title")));
    }

    @Test
    void shouldFailWhenNumberHasInvalidCharacters() {
        Project p = validProject();
        p.setNumber("P@001");

        Set<ConstraintViolation<Project>> violations = validator.validate(p);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("number")));
    }

    @Test
    void shouldFailWhenDatesAreNull() {
        Project p = validProject();
        p.setStartDate(null);
        p.setEndDate(null);

        Set<ConstraintViolation<Project>> violations = validator.validate(p);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("startDate")));
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("endDate")));
    }
}
