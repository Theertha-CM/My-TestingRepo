package firstPackage;

public class DemoClass {
	int sum = 0;
	
	public int total()
	{
		
		for(int i = 0; i<=10; i++)
		{
			sum = sum+i;
			
		}
		
		return sum;
	}
	

	public static void main(String[] args) {
		
		DemoClass d = new DemoClass();
		System.out.println("The total = " + d.total());

	}

}
