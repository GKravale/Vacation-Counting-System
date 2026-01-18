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

class ScienceBaseElectionTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    private ScienceBaseElection validElection() {
        ScienceBaseElection e = new ScienceBaseElection();
        e.setStartDate(LocalDate.now());
        e.setEndDate(LocalDate.now().plusDays(30));
        e.setDeleted(false);
        return e;
    }

    @Test
    void shouldPassWhenDatesArePresent() {
        ScienceBaseElection e = validElection();

        Set<ConstraintViolation<ScienceBaseElection>> violations = validator.validate(e);

        assertTrue(violations.isEmpty());
    }

    @Test
    void shouldFailWhenStartDateIsNull() {
        ScienceBaseElection e = validElection();
        e.setStartDate(null);

        Set<ConstraintViolation<ScienceBaseElection>> violations = validator.validate(e);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("startDate")));
    }

    @Test
    void shouldFailWhenEndDateIsNull() {
        ScienceBaseElection e = validElection();
        e.setEndDate(null);

        Set<ConstraintViolation<ScienceBaseElection>> violations = validator.validate(e);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("endDate")));
    }
}
