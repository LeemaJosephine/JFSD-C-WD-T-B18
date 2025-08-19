package day2;

import java.util.Scanner;

public class StringConversion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		int type = sc.nextInt();
		int pos = sc.nextInt();
		
		String result = performConversion(str, type, pos);
		System.out.println(result);
	}
	
	public static String performConversion(String s, int type, int pos) {
		
		StringBuilder result = new StringBuilder();
		
		for(int i=0; i< s.length(); i++) {
			char c =s.charAt(i);
			
			if((i + 1) % pos == 0) {
				
				if(type == 1) {
					
					result.append(Character.toLowerCase(c));
				} else if(type == 2) {
					
					result.append(Character.toUpperCase(c));
				}
			} else {
				
				result.append(c);
			}
		}
		
		return result.toString();
	}

}
