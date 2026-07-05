package com.example.practicespring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

@Controller//이 파일이 컨트롤러임을 선언
public class FirstController {
    @GetMapping("/hi")//url 주소->localhost:8080/hi
    public String niceToMeetYou(Model model) { //model 객체를 매개변수로 받아오기
        model.addAttribute("username", "hongpark");//모델에서 사용할 변수 등록
        return "greetings";//서버가 알아서 templeates 디렉터리에서 greetings.mustache 파일 찾아 웹브라우저로 전송.->뷰템플릿 페이지 반환
    }

    @GetMapping("/bye")
    public String seeYouNext(Model model) {
        model.addAttribute("nickname", "홍길동");
        return "goodbye";
    }
}
