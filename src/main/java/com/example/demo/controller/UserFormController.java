package com.example.demo.controller;

import com.example.demo.dto.Day;
import com.example.demo.dto.FormDTO;
import com.example.demo.dto.Language;
import lombok.Getter;
import org.apache.tomcat.util.net.jsse.JSSEUtil;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.HashMap;
import java.util.Map;

@Controller

public class UserFormController {
    @GetMapping("/form")
    public String showForm(Model model) {
        model.addAttribute("dto", new FormDTO());
        return "/form";
    }

    @PostMapping("/form")
    public String form(@ModelAttribute("dto") FormDTO dto, Model model) {
        model.addAttribute("dto", dto);
        for (String x : dto.getHobbies()) {
            System.out.println(x);
        }
        dto.setDay(Day.MON);
        model.addAttribute("dto", dto);
        return "/result";
    }

    //Enum Type 데이터를 @ModelAttribute로 보내기
    @ModelAttribute("language")
    private Language[] languages(){
        return Language.values();

    }

    // 메서드에 정의된 @ModelAttribute는
    // form html 호출할 때 같이 데이터를 보낼 대 사용

    @ModelAttribute("hobbies")
    private Map<String, String> favorite() {

        Map<String, String> map = new HashMap<>();
        map.put("movie", "영화보기");
        map.put("music", "음악듣기");
        map.put("running", "러닝");
        map.put("game", "게임하기");
        return map;
    }


    @GetMapping("/getName")
    public String getName(@RequestParam("name") String name) {
        System.out.println("name" + name);
        return "redirect:/form";

    }

    @PostMapping("/getName")
    public String postName(FormDTO dto) {
        System.out.println("postName =" + dto.getName());
        return "redirect:/form";
    }

    @GetMapping("/form2")
    // th:field 가 있는 GetMapping은 껍데기 DTO를 보내야 한다.
    public String showForm2(Model model) {
        model.addAttribute("data", new FormDTO());
        return "/form2";
    }

    @PostMapping("/form2")
    public String postForm2(@ModelAttribute("data") FormDTO dto) {
        System.out.println(dto.getName());
        System.out.println(dto.getAge());
        return null;
    }

}


