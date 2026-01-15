package p1;

public class P1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	    System.out.println(pot(3.1415,4));
	    double a=3.1415;
	    int b=4;
	    double c=1;
	    for(int i=b;i>0;i--) {
	    	c=c*a;
	    }
	    System.out.println(c);
     }
	 
    static double pot(double a,int b) {
	     if(b==0) return 1;
	     return a*pot(a,b-1);
    }
}
