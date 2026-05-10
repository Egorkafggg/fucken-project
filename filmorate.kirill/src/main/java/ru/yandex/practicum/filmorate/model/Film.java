package ru.yandex.practicum.filmorate.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Film {
	int id;
	@NotBlank(message = "Название не может быть пустым")
	String name;
	@Size(max = 200, message = "Максимальная длина описания — 200 символов")
	String description;
	@PastOrPresent
	LocalDate releaseDate;
	@Positive(message = "Продолжительность фильма должна быть положительной")
	int duration;
	Mpa mpa;
	List<Genre> genres;
}