package com.core.exception;
import java.util.Scanner;

public class MainApp {
	static void validateUserName(String userName) throws InvalidUserNameException {
		if(userName.length() < 8 || userName.length() > 12) {
			throw new InvalidUserNameException("user name must be in between 8 to 12");
		} else {
			System.out.println("valid username");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter username = ");
		String userName = sc.nextLine();
		
		try {
			validateUserName(userName);
		} catch (InvalidUserNameException e) {
			System.out.println("Error= "+ e.getMessage());
		}
		sc.close();
	}

}
