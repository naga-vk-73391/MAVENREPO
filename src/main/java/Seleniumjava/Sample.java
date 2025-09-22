package Seleniumjava;

public class Sample {
	
	public static void main(String args[]) {
	   int sum = 0;
	   int arr[] = {1,4,5,7,7};
	   
	   for(int num : arr) {
		   sum+=num;
	   }
	   System.out.println("Total sum:"+sum);
	}
	

}
