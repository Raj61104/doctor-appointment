
package com.doctor.Entities;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AppointmentHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long historyId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = true)
    private AppointmentStatus oldStatus;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AppointmentStatus newStatus;

    @Column(nullable = false)
    private Long changedBy;

    @Column(length = 255)
    private String remarks;

    @Column(name = "changed_at", nullable = false)
    private LocalDateTime changedAt;

    @ManyToOne
    @JoinColumn(name = "appointment_id", nullable = false)
    private Appointment appointment;

    @PrePersist
    public void onCreate() {
        this.changedAt = LocalDateTime.now();
    }
}
 