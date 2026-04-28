package com.ktra2804.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "artworks")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Artwork {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Title không được để trống")
    @Size(min=5,max=150,message = "title từ 5-150 ký tự")
    private String title;
    @NotBlank(message = "Artist không được để trống")
    private String artist;
    @NotNull(message = "Date ko được để trống")
    @PastOrPresent(message = "Date ko được là tương lai")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;
}
