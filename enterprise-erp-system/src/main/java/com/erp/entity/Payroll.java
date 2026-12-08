package com.erp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Payroll {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String employeeName;

    @NotNull
    @PositiveOrZero
    @Column(precision = 19, scale = 2)
    private BigDecimal basicSalary;

    @PositiveOrZero
    @Column(precision = 19, scale = 2)
    private BigDecimal bonus;

    /** Set by the server as basic salary plus bonus; a value sent by the client is ignored. */
    @Column(precision = 19, scale = 2)
    private BigDecimal totalSalary;
}
