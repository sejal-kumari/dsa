package recursion;

public class Palindrome {
	public static boolean isPalindrome(int i ,String s ) {
		int n = s.length();
		if(i>=n/2) {
			return true;
		}
		
		if(s.charAt(i)!= s.charAt(n-1-i)) {
			return false;
		}
		
		return isPalindrome(i+1,s);
		
		}
	
	public static void main(String[] args) {
		System.out.println(isPalindrome(0,"seju"));
		
	}

}


