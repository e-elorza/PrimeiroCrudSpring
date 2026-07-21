package com.enrico.crud.spring.entity;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.concurrent.atomic.AtomicLong;


@Getter
@Setter
@NoArgsConstructor

public class Task {
    private static final AtomicLong contador = new AtomicLong(0);
    private long id;
    private String title;
    private String description;

    public Task(long id, String title, String description) {
        this.id = contador.incrementAndGet();
        this.title = title;
        this.description = description;
    }
}
