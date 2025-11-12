package h3;

public class H3_main {

	public static void main(String[] args) {
		float celsiusFloat=14.2f;
		float fahrenheitFloat=73;
      double celsiusDouble=14.2;
      double fahrenheitDouble=73;
      
      fahrenheitFloat=celsiusFloat*(9f/5f)+32f;
      fahrenheitDouble=celsiusDouble*(9.0/5.0)+32.0;
      
      System.out.println(fahrenheitDouble+" "+fahrenheitFloat);
      System.out.println(9/5);
	}

}
