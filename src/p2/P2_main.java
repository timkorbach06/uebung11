package p2;

public class P2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(log(32));
		int a=32;
		int c=0;
		while(a>2) {
			a=a/2;
			c++;
		}
		System.out.println(c);
	}
	static int log(int a) {
		if(a==2) return 0;
		return 1+log(a/2);
	}
}
