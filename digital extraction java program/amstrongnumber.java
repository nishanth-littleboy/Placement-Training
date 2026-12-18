
public class amstrongnumber {

	public static void main(String[] args) {
		int n=153;
		int temp=n;
		int sum=0;
		while(n>0) {
			int digit =n%10;
			sum=sum+(int)math.pow(digit,3);
			n=n/10;
		}
		if(temp=sum) {
			system.out.println("Amstrong");
		}else {
			system.out.println("Not Amstrong");
		}

	}

}
