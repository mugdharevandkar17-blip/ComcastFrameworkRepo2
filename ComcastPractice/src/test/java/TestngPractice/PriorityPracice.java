package TestngPractice;

import org.testng.annotations.Test;

public class PriorityPracice {	
	@Test(invocationCount = 5)
	public void add() {
		System.out.println("add");		
	}
	@Test(enabled = false)
	public void substract() {
		System.out.println("substract");		
	}
	@Test
	public void multiplication() {
		int a=5,b=0,c=a/b;
		System.out.println(c);
		}
    @Test(dependsOnMethods = "multiplication")
	public void division() {
		System.out.println("division");		
	}

}
