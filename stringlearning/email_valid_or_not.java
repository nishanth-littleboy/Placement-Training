package stringlearning;
import java.util.regex.*;
import java.util.*;

public class email_valid_or_not {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter Email Number:");
	String email=sc.nextLine();
	if(email.matches("[a-zA-Z0-9._%+-]+	@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")) {
		System.out.println("Valid Email Format");
	}else {
		System.out.println("Invalid");
	}

	}

}
