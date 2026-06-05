package ro.krumpi.demo.model.employee;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "leave_request")
public class LeaveRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endDate;

    @Column(nullable = false)
    private Integer requestedDays;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LeaveStatus status = LeaveStatus.PENDING;

    @Column
    private String reason;

    @Column
    private String leaveType = "VACATION";

    @Builder
    public LeaveRequest(Long id, Employee employee, LocalDate startDate, LocalDate endDate, Integer requestedDays, LeaveStatus status, String reason, String leaveType) {
        this.id = id;
        this.employee = employee;
        this.startDate = startDate;
        this.endDate = endDate;
        this.requestedDays = requestedDays;
        this.status = status != null ? status : LeaveStatus.PENDING;
        this.reason = reason;
        this.leaveType = leaveType != null ? leaveType : "VACATION";
    }
}
