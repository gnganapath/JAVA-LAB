public class CallByValyeCallByRef{


    public static void main(String[] args){

        int a = 10;
        int b = 20;

        System.out.println("Before calling method - a: "+a+" b: "+b);

        // call by value
        swap(a, b);

        System.out.println("After calling method - a: "+a+" b: "+b);

        Before method call: Car{seat=4, wheels=4}
        After method call:  Car{seat=5, wheels=4}
        Copied car:         Car{seat=5, wheels=4}


    }
}

//Java uses call by Value for all primitive data types. When you pass a primitive data type to a method, a copy of the value is made and passed to the method. Any changes made to the parameter inside the method do not affect the original value.