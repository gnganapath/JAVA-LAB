//JavaArray.java
import java.util.Arrays;
public class JavaArray{
	
	public static void main(String[] args){
		
		
		int numeric;     // memory will allocated even the value is not defined

		int arrayDeclare[];
		int[] numArr = {};			// array - Variable declaration - for array  memory NOT alloted
		//System.out.println(numArr);
		int[] arrDeclareDEfine =  new int[]{1,2,3,4};        // array value get assigned
		System.out.println(Arrays.toString(arrDeclareDEfine));
		//numArr[4] =5;

		for (int i = 0; i < arrDeclareDEfine.length; i++) {
			System.out.println("Index " + i + " = " + arrDeclareDEfine[i]);
		}
		
		//System.out.println(numArr);
		Arrays.stream(arrDeclareDEfine).forEach(System.out::println);

		simpleArray sa = new simpleArray();
	}
	
}

class simpleArray{
	int[] nums = {10, 20, 30};
	simpleArray() {				// CONSTRUCTOR METHOD
        for (int n : nums) {
			System.out.println(n);
		}
	}
}