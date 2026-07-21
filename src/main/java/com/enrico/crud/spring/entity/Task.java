package com.enrico.crud.spring.entity;


import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@JsonPropertyOrder({"id", "title", "description"})
public class Task {
    private Long id;
    private String title;
    private String description;
}
