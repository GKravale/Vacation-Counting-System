package lv.venta.controller;

import jakarta.validation.Valid;
import lv.venta.model.AccountantCalendarDay;
import lv.venta.model.CalendarDayType;
import lv.venta.service.IAccountantCalendarDayService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("admin/calendarday")
public class AccountantCalendarDayController {

    private final IAccountantCalendarDayService calendarDayService;

    public AccountantCalendarDayController(IAccountantCalendarDayService calendarDayService) {
        this.calendarDayService = calendarDayService;
    }

    @GetMapping("/show/all")
    public String getControllerShowAllCalendarDays(Model model) {
        model.addAttribute("calendarDays", calendarDayService.retrieveAll());
        return "show-all-calendar-days-page";
    }

    @GetMapping("/show/all/{id}")
    public String getControllerShowCalendarDayById(@PathVariable(name = "id") Integer id, Model model) {
        try {
            model.addAttribute("calendarDay", calendarDayService.retrieveById(id));
            return "show-one-calendar-day-page";
        } catch (Exception e) {
            model.addAttribute("message", e.getMessage());
            return "show-one-calendar-day-page";
        }
    }

    @GetMapping("/remove/{id}")
    public String getControllerRemoveCalendarDay(@PathVariable(name = "id") int id, Model model) {
        try {
            calendarDayService.deleteById(id);
            return "redirect:/admin/calendarday/show/all";
        } catch (Exception e) {
            model.addAttribute("message", e.getMessage());
            return "show-one-calendar-day-page";
        }
    }

    @GetMapping("/create")
    public String getCreateCalendarDay(Model model) {
        model.addAttribute("createCalendarDay", new AccountantCalendarDay());
        model.addAttribute("calendarDayTypes", CalendarDayType.values());
        return "create-calendar-day-page";
    }

    @PostMapping("/create")
    public String postControllerCreateCalendarDay(@Valid AccountantCalendarDay calendarDay, BindingResult result,
                                                  Model model) {
        if (result.hasErrors()) {
            model.addAttribute("createCalendarDay", calendarDay);
            model.addAttribute("message", result.getAllErrors());
            return "create-calendar-day-page";
        } else {
            try {
                calendarDayService.create(calendarDay.getDate(), calendarDay.getType(), calendarDay.getDescription());
                return "redirect:/admin/calendarday/show/all";
            } catch (Exception e) {
                model.addAttribute("message", e.getMessage());
                model.addAttribute("createCalendarDay", calendarDay);
                model.addAttribute("calendarDayTypes", CalendarDayType.values());
                return "create-calendar-day-page";
            }
        }
    }

    @GetMapping("/update/{id}")
    public String getControllerUpdateCalendarDay(@PathVariable(name = "id") int id, Model model) {
        try {
            model.addAttribute("updateCalendarDay", calendarDayService.retrieveById(id));
            model.addAttribute("calendarDayTypes", CalendarDayType.values());
            return "update-calendar-day-page";
        } catch (Exception e) {
            model.addAttribute("message", e.getMessage());
            return "update-calendar-day-page";
        }
    }

    @PostMapping("/update/{id}")
    public String postControllerUpdateCalendarDay(@Valid AccountantCalendarDay calendarDay, BindingResult result,
                                                  @PathVariable(name = "id") int id, Model model) {
        if (calendarDay == null) {
            model.addAttribute("error", "Nav iegūta aizpildītā kalendārā diena");
            return "update-calendar-day-page";
        }
        if (result.hasErrors()) {
            try {
                AccountantCalendarDay getCalendarDay = calendarDayService.retrieveById(id);
                calendarDay.setDate(getCalendarDay.getDate());
                calendarDay.setType(getCalendarDay.getType());
                calendarDay.setDescription(getCalendarDay.getDescription());
                model.addAttribute("updateCalendarDay", calendarDay);
                return "update-calendar-day-page";
            } catch (Exception e) {
                model.addAttribute("message", e.getMessage());
                return "update-calendar-day-page";
            }
        } else {
            try {
                calendarDayService.update(id, calendarDay.getDate(), calendarDay.getType(),
                        calendarDay.getDescription());
                return "redirect:/admin/calendarday/show/all";
            } catch (Exception e) {
                model.addAttribute("message", e.getMessage());
                return "update-calendar-day-page";
            }
        }
    }
}
