package com.tilak.springbasics;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Dev1 {
	//field injection
	@Autowired
	Laptop lap;
	
	//constructor injection -> works without the annotation of autowired as well
//	public Dev1(Laptop lap) {
//		this.lap=lap;
//	}
	
	public void greet1() {
//		Laptop obj=new Laptop();
//		obj.greet2();
		lap.greet2();
		System.out.println("Hello form class Dev1");
		}
}
