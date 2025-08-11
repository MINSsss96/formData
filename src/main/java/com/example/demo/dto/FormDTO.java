package com.example.demo.dto;

import lombok.*;

import java.time.DayOfWeek;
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
    private List<String> hobbies;//다중체크박스
    private String language; //radio-button 결과
    // 요일을 담는 Enum 타입 변수
    private Day day;
}

