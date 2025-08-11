package com.example.demo.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor

public class FormDTO {
    private String name;
    private int age;
    private boolean trueOrFalse;
    private List<String > hobbies;//다중체크박스
}

