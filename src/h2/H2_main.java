package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		benchmark(20);
	}
	public static int fibonacci(int n) {
		if(n<=2) return 1;
		return fibonacci(n-2)+fibonacci(n-1);
	}
    static int[] cache;
	public static int fibonacciCached(int n) {
		if (cache == null) {
		       cache = new int[1000];
		}
		if(n<=2) return 1;
		if(cache[n]!=0) return cache[n];
	    cache[n]=fibonacciCached(n-2)+fibonacciCached(n-1);
	    return cache[n];
	}
	public static int fib(int n) {
		int c=0,a=1,b=1;
		if(n<=2) return 1;
		for(int i=0;i<n-2;i++) {
			c=a+b;
			a=b;
			b=c;
		}
		return c;
	}
	public static void benchmark(int n) {
		cache=null;
		long x=java.lang.System.nanoTime();
		int r1=fibonacci(n);
		long y=java.lang.System.nanoTime();
		long z=y-x;
		System.out.println("Elapsed nanoseconds (fibonacci):" + z);
		System.out.println("Result (fibonacci)= " + r1);
		long i=java.lang.System.nanoTime();
		int r2=fibonacciCached(n);
		long j=java.lang.System.nanoTime();
		long k=j-i;
		System.out.println("Elapsed nanoseconds (fibonacciCached):" + k);
		System.out.println("Result (fibonacciCached)= " + r2);
		long a=java.lang.System.nanoTime();
		int r3=fib(n);
		long b=java.lang.System.nanoTime();
		long c=b-a;
		System.out.println("Elapsed nanoseconds (fib):" + c);
		System.out.println("Result (fib"
				+ ")= " + r3);
	}
}
