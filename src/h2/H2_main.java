package h2;

public class H2_main {

	public static void main(String[] args) {
		boolean a=true;
		boolean b=true;
		boolean c=false;
		boolean x=false;
		boolean y=true;
		int input= 1;
		
		
		if(input==10 | input==11) {
			x=true;
		}else {
			x=false;
		}

		if(input==11 | input==1) {
			y=true;
			c=false;
		}else {
			y=false;
			c=true;
		}
		
		if(x==true &  y==true) {
		a=true;	
		}else {
		a=false;	
		}
		if(x==true| x!=y) {
		b=true;
		}else {
		b=false;	
		}
		
		System.out.println(a+" "+b+" "+c+" "+x+" "+y );
		
	}

}
