package mathsbasic;

public class Reverse {
	public static int reverseDigit(int N) {
		int revNum = 0;
		while (N>0) {
			int lastDigit = N%10;
			N = N/10;
			revNum = revNum*10+lastDigit;
			
		}
		return revNum;
	
	}
	public static void main(String[] args) {
		System.out.println(reverseDigit(9987));
}
}
