package com.minhquan.busbooking.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;

@Entity
@Table(name = "buses")
@Getter
@Setter
@NoArgsConstructor
public class Bus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Biển số không được để trống")
    @Size(max = 20, message = "Biển số tối đa 20 ký tự")
    @Column(nullable = false, unique = true, length = 20)
    private String licensePlate;

    @NotBlank(message = "Loại xe không được để trống")
    @Size(max = 50, message = "Loại xe tối đa 50 ký tự")
    @Nationalized
    @Column(nullable = false, length = 50)
    private String busType;

    @Min(value = 1, message = "Số ghế phải từ 1 đến 60")
    @Max(value = 60, message = "Số ghế phải từ 1 đến 60")
    private int totalSeats;
}