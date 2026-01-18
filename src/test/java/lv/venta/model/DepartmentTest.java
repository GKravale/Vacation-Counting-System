package lv.venta.model;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class DepartmentValidationTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    private Department validDepartment() {
        Department d = new Department();
        d.setTitle("Personala nodala");
        d.setDeleted(false);
        return d;
    }

    @Test
    void shouldPassWhenDepartmentIsValid() {
        Department d = validDepartment();

        Set<ConstraintViolation<Department>> violations = validator.validate(d);

        assertTrue(violations.isEmpty(), "Valid Department should have no violations");
    }

    @Test
    void shouldFailWhenTitleIsNull() {
        Department d = validDepartment();
        d.setTitle(null);

        Set<ConstraintViolation<Department>> violations = validator.validate(d);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("title")));
    }

    @Test
    void shouldFailWhenTitleIsTooShort() {
        Department d = validDepartment();
        d.setTitle("Ab");

        Set<ConstraintViolation<Department>> violations = validator.validate(d);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("title")));
    }

    @Test
    void shouldFailWhenTitleHasInvalidCharacters() {
        Department d = validDepartment();
        d.setTitle("Nodala@1");

        Set<ConstraintViolation<Department>> violations = validator.validate(d);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("title")));
    }
}
