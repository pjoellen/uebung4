package h3;

public class H3_main {
	public static void main(String[] args) {
		float celsiusFloat=14.2F;
		float fahrenheitFloat=12F;
		double celsiusDouble=14.2D;
		double fahrenheitDouble=18.3D;
				;
		 
		fahrenheitDouble=celsiusDouble*9D/5D+32D;
		fahrenheitFloat=celsiusFloat*9F/5F+32F;
		
		System.out.println("float  ="	+fahrenheitDouble);
		System.out.println("double ="	+fahrenheitFloat);
		
	}

}
