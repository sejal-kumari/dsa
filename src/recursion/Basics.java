package recursion;

public class Basics {
	
	// print name n times
	public static void name(int count) {
		if(count == 0) {
			return;
		}
		System.out.println("sejal");
		count--;
		name(count);
		
	}
	
	public static void name2(int i, int n) {
		if(i>n) {
			return;
		}
		System.out.println("sakshi");
		name2(i+1,n);
	}
	
	public static void print1toN(int i,int n) {
		if(i>n) {
			return;
		}
		System.out.println(i);
		print1toN(i+1,n);
	}
	
	public static void printNto1(int i , int n) {
		if(n<i) {
			return;
		}
		System.out.println(n);
		printNto1(i,n-1);
		
	}
	
	public static void print1ton(int i ,int n) {
		if(i<1) {
			return;
		}
		System.out.println(i);
		print1ton(i-1,n);
	}
	
	//backtracting
	public static void backtrack1toN(int i,int n) {
		if(i<1) {
			return;
		}
		backtrack1toN(i-1,n);
		System.out.println(i);
	}
	
	public static void backtrackingNto1(int i,int n) {
		if(i>n) {
			return;
		}
		backtrackingNto1(i+1,n);
		System.out.println(i);
	}
	
	public static void main(String[] args) {
		name(5);
		name2(1,4);
		print1toN(1,4);
		printNto1(1,4);
		print1ton(4,4);
		backtrack1toN(5,5);
		backtrackingNto1(1,4);
		
	}
	

}

