package com.erp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 255)
    private String employeeName;

    /** ISO date, for example 2026-12-01. */
    @NotNull
    private LocalDate date;

    /** For example PRESENT, ABSENT or LEAVE. */
    @NotBlank
    @Size(max = 32)
    private String status;
}
