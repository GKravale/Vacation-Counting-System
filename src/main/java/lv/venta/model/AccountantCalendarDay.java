package lv.venta.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Setter
@Getter
@NoArgsConstructor
@ToString
@Entity
@Table(name = "accountant_calendar_day", uniqueConstraints = @UniqueConstraint(columnNames = "calendar_date"))
public class AccountantCalendarDay {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id_calendar_day")
    private int idCalendarDay;

    @NotNull
    @Column(name = "calendar_date")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate date;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "day_type")
    private CalendarDayType type;

    @Column(name = "description", length = 255)
    private String description;

    @Column(name = "is_deleted")
    private boolean deleted = false;

    public AccountantCalendarDay(LocalDate date, CalendarDayType type, String description) {
        setDate(date);
        setType(type);
        setDescription(description);
        setDeleted(false);
    }
}
