package sec06._package.pack3;

import sec06._package.pack1.*;
import sec06._package.pack1.sub1.*;
//*로 쓰면 모든 것이 됨
import sec06._package.pack1.Human;
//pack1에 있는 Human 불러옴
//단, 같은 파일명이 있을 땐 하나만 불러 올 수 있음

public class HumanExam {

	public static void main(String[] args) {

//		new Human();
//		new sec06._package.pack1.Human h1 = new sec06._package.pack1.Human();
	
		Human h1 = new Human();
		Edu h2 = new Edu();
	
		//import sec06._package.pack1.*;
		//이거 쓰였음에도 su1안에 있는거라
		//못 가져옴 즉, 하위 패키지는 못 가져옴
//		new Sub1();
		
		//import java.lang.*
		//자동 선언 되어서 import 생략 가능 
		String a = "a";
		System.out.println(a+Math.random());
	}

}
