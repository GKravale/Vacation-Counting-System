package lv.venta.model;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    private Employee validEmployee() {
        Employee e = new Employee();
        e.setName("Anna");
        e.setSurname("Liepiņa");
        e.setEpasts("anna.liepina@example.com");
        e.setDeleted(false);
        e.setPamataAmats("Pētniece");
        return e;
    }

    @Test
    void shouldPassWhenEmployeeIsValid() {
        Employee e = validEmployee();

        Set<ConstraintViolation<Employee>> violations = validator.validate(e);

        assertTrue(violations.isEmpty(), "Valid Employee should have no violations");
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = { "An", "Anna1" })
    void shouldFailWhenNameIsInvalid(String invalidName) {
        Employee e = validEmployee();
        e.setName(invalidName);

        Set<ConstraintViolation<Employee>> violations = validator.validate(e);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("name")));
    }


    @ParameterizedTest
    @NullSource
    @ValueSource(strings = { "Oz", "Ozols@" })
    void shouldFailWhenSurnameIsInvalid(String invalidSurname) {
        Employee e = validEmployee();
        e.setSurname(invalidSurname);

        Set<ConstraintViolation<Employee>> violations = validator.validate(e);

        assertFalse(violations.isEmpty());
        assertTrue(
            violations.stream()
                .anyMatch(v -> v.getPropertyPath().toString().equals("surname"))
        );
    }


    @Test
    void shouldFailWhenEmailIsNull() {
        Employee e = validEmployee();
        e.setEpasts(null);

        Set<ConstraintViolation<Employee>> violations = validator.validate(e);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("epasts")));
    }

    @Test
    void shouldFailWhenEmailIsInvalidFormat() {
        Employee e = validEmployee();
        e.setEpasts("anna.liepina@");

        Set<ConstraintViolation<Employee>> violations = validator.validate(e);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("epasts")));
    }

    @Test
    void shouldPassWhenPamataAmatsIsNull() {
        Employee e = validEmployee();
        e.setPamataAmats(null);

        Set<ConstraintViolation<Employee>> violations = validator.validate(e);

        assertTrue(violations.isEmpty(), "pamataAmats can be null");
    }

    @Test
    void shouldFailWhenPamataAmatsTooShort() {
        Employee e = validEmployee();
        e.setPamataAmats("IT");

        Set<ConstraintViolation<Employee>> violations = validator.validate(e);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("pamataAmats")));
    }

    @Test
    void shouldFailWhenPamataAmatsHasInvalidCharacters() {
        Employee e = validEmployee();
        e.setPamataAmats("Pētniece1");

        Set<ConstraintViolation<Employee>> violations = validator.validate(e);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("pamataAmats")));
    }
}
