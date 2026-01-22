package lv.venta.controller;

import static org.junit.jupiter.api.Assertions.*;

import lv.venta.service.ICRUDDepartmentService;

import org.junit.jupiter.api.Test;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.ui.Model;

class DepartmentCRUDControllerSimpleTest {

    @Test
    void getControllerCreateDepartment_shouldReturnCreatePageAndAddDepartmentToModel() {
        ICRUDDepartmentService service = org.mockito.Mockito.mock(ICRUDDepartmentService.class);
        DepartmentCRUDController controller = new DepartmentCRUDController(service);

        Model model = new ExtendedModelMap();

        String view = controller.getControllerCreateDepartment(model);

        assertEquals("create-department-page", view);
        assertTrue(model.containsAttribute("department"));
        assertNotNull(model.getAttribute("department"));
    }
}
