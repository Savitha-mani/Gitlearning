package codingpractise;

public class min {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	int[] arr= {1,2,3,4,5};
	int min=Integer.MAX_VALUE;
	for(int num :arr) {
		if(num<min) {
			min=num;
		}
	}
	System.out.println(min);

	}

}
