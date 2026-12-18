//Data Type -PrimitiveTypes.java

public class PrimitiveTypes {

	public static void main(String[] args) {

		// interger family
		byte b = 2;

		short s = 1;

		int i = 3;

		long l = 4;

		// float family
		float decimal = 10.2f;

		double longdecimal = 1200.232;


		// other but only 8 Primitive data types
		char shortname = 'J';

		boolean bool = true;


		//string, array, objects are refrences not primitive data types

		System.out.println("Int family:" + b + ", " + s + ", " + i + ", " + l);

		System.out.println("float family:" + decimal + ", " + longdecimal);

		System.out.println("other type:" + shortname + ", " + bool);
	}


}

//o/p:
//Int family:2, 1, 3, 4
//float family:10.2, 1200.232
//other type:J, true