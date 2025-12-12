package Java;

import java.util.Scanner;

public class second {
	String intro() {
		System.out.println("give your introduction:\n");
		Scanner sc=new Scanner(System.in);
		System.out.print("enter name:");
		String name=sc.next();
		return name;
	}
}
