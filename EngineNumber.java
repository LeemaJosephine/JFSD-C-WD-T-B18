package day2;

import java.util.Scanner;

public class EngineNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		
		int engineNumber = calculateEngineNumber(str);
		System.out.println(engineNumber);
	}
	
	public static int calculateEngineNumber(String str) {
		
		int engineNumber =0 ;
		for(int i=0; i < str.length(); i++) {
			char c = str.charAt(i);
			if(Character.isDigit(c)) {
				engineNumber +=  Character.getNumericValue(c);
			}
		}
		return engineNumber;
	}

}
