package com.books.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AutorDTO {

    private Integer idAutor;

    @NotNull
    @Size(min = 2, max = 70)
    private String firstName;

    @NotNull
    @Size(min = 2, max = 70)
    private String lastName;

    @NotNull
    @Size(min = 2, max = 150)
    private String nationality;
}
