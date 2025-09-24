import java.util.Scanner;

public class Area_Circel {

	public Area_Circel() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int r;
		double area;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Radius:");
		r=sc.nextInt();
		area = 3.14*r*r;
		
		System.out.println("Area of Circul is :"+area);

	}

}
