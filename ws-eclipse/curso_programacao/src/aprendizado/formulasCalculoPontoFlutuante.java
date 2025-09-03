package aprendizado;

public class formulasCalculoPontoFlutuante {

	public static void main(String[] args) {
		
		//       		b = 6
		//		____________________
		//		|					\
		// h = 5|					 \
		//		|					  \
		//		|______________________\
		//				B = 8 
		// Fórmula para cálculo de trapésio: area = (b + B) / 2 x h
		
		double b, B, h, area;
		
		b = 6.0;
		B = 8.0;
		h = 5.0;
		
		area = (b + B) / 2.0 * 5;
		
		System.out.println(area);

	}

}
