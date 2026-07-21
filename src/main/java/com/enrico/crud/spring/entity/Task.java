package com.enrico.crud.spring.entity;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
public class Task {
    private long id;
    private String title;
    private String description;
}
