package lv.venta.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@ToString
@Entity
@Table(name = "project_leave_order")
public class ProjectLeaveOrder {

    //TODO


    private int idProjectLeaveOrder;

    private int orderNr;

    private LocalDate orderDate;

    private float leaveDays;

    private LocalDate periodStartDate;

    private LocalDate periodEndDate;

}
