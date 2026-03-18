package week1.slide2;

public class DemoProgram {

	public static void main(String[] args) {
		
		final double IN2CM = 2.54;
		
		int height = 74, foot, inch;
		double centimeter;
		
		foot = height / 12;
		inch = height % 12;
		centimeter = height * IN2CM;
		
		System.out.println("Height of " + foot +
				" foot " + inch + " in metric is " + centimeter + " cm");
		
		// do/while Loop
		int count = 10;
		do
		{
		System.out.print(count + "  ");
		count--;   
		}
		while (count > 0);   
		System.out.println("Blast Off!!!");
		
		
	}

}
