package stringlearning;
import java.util.regex.*;
import java.util.*;

public class valid_or_not {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter Mobile Number:");
	String mobile=sc.nextLine();
	if(mobile.matches("[0-9]{10}")) {
		System.out.println("Valid Mobile Number");
	}else {
		System.out.println("Invalid");
	}

	}

}
