package recursion;

public class Summation {
	//Parametrised Recursion
	public static void summation1(int i, int sum) {
		if(i<1) {
			System.out.println(sum);
			return;
		}
		summation1(i-1,sum+i);	
	}
	
	public static int summation2(int n) {
		if(n==0) {
			return 0;
		}
		return n + summation2(n-1);	
	}
	
	public static int factorial(int n) {
		if(n == 0) {
			return 1;
		}
		return n * factorial(n-1);
	}
	
	
	public static void main(String[] args) {
		summation1(3,0);
		System.out.println(summation2(4));
		System.out.println(factorial(3));
	}

}
