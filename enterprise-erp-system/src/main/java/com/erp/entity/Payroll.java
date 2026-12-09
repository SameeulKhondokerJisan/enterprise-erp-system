package com.erp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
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
    @Size(max = 255)
    private String employeeName;

    @NotNull
    @PositiveOrZero
    @Digits(integer = 16, fraction = 2, message = "must have at most 2 decimal places")
    @DecimalMax(value = "9999999999999999.99", message = "is too large")
    @Column(precision = 19, scale = 2)
    private BigDecimal basicSalary;

    @PositiveOrZero
    @Digits(integer = 16, fraction = 2, message = "must have at most 2 decimal places")
    @DecimalMax(value = "9999999999999999.99", message = "is too large")
    @Column(precision = 19, scale = 2)
    private BigDecimal bonus;

    /** Set by the server as basic salary plus bonus; a value sent by the client is ignored. */
    @Column(precision = 19, scale = 2)
    private BigDecimal totalSalary;
}
