package p3;

public class P3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(zins(1004,10));
	}
	public static int zins(int kapital,int n) {
		if (n==0) return kapital;
		int zinsen=(int) (kapital*0.05);
		return zins(kapital+zinsen,n-1);
	}
}
