package com.backEnd.testing;

public class B {

	public B a() {
		System.out.println("execute method a");
		return new B();
	}

	public B b() {
		System.out.println("execute method b");
		return new B();
	}

	public A c() {
		System.out.println("execute method c");
		return new A();
	}
}
