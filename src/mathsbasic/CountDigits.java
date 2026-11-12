package mathsbasic;
public class CountDigits{
	public static void main(String[] args) {
		int n= 1112;
		int cnt = 0;
		
		if(n == 0) {
			cnt = 1;
			}
		while(n > 0) {
			cnt = cnt + 1;
			n = n / 10;
		}
		
		System.out.println(cnt);
		}
		
}