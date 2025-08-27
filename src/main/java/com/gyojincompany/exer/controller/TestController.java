package com.gyojincompany.exer.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller //컨트롤러 클래스로 선언
@RequestMapping("/record")
public class TestController {
	
	@RequestMapping(value = "/hello") //value->클라이언트의 요청 문자열
	public String hello() {
		//hello.jsp가 해야될 작업
		
		return "hello"; //반환하는 문자열->실제 실행되는 jsp파일의 이름(.jsp는 표기하지 않음)
	}
	
	@RequestMapping(value = "/kbo") //value->클라이언트의 요청 문자열
	public String kbo(Model model) {
		//kbo.jsp 가 받을 데이터를 model 객체로 전달
		String rank1 = "한화"; //DB에서 가져온 데이터로 간주
		String rank2 = "LG";
		model.addAttribute("rank1", rank1);
		model.addAttribute("rank2", rank2);
		
		return "record/kbo"; //반환하는 문자열->실제 실행되는 jsp파일의 이름(.jsp는 표기하지 않음)->view
	}
}
