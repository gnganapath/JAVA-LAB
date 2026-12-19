public class SwitchStatement{

    public static void main(String[] args){

        ClassicSwitchExample cse = new ClassicSwitchExample();

        SwitchFalseThorughExample.run();
        //SwitchYieldExample.run();
        Java14SwitchExample.run();
    }
}


class ClassicSwitchExample{
    ClassicSwitchExample(){
        String  day = "Monday";


        switch(day){
            case "Monday":
                System.out.println("Today is Monday");
                break;
            case "Tuesday":
                System.out.println("Today is Tuesday");
                break;
            case "Wednesday":
                System.out.println("Today is Wednesday");
                break;
            case "Thursday":
                System.out.println("Today is Thursday");
                break;
            case "Friday":
                System.out.println("Today is Friday");
                break;
            case "Saturday":
                System.out.println("Today is Saturday");
                break;
            case "Sunday":
                System.out.println("Today is Sunday");
                break;
            default:
                System.out.println("Invalid day");
        }
    }
}

class SwitchFalseThorughExample {

    static void run() {
        int num = 2;

        switch (num) {
            case 1:
                System.out.println("One");
            case 2:
                System.out.println("Two");
            case 3: {
                System.out.println("---> unsessary excetution --");

                System.out.println("Three");
            }
            default:
                System.out.println("Invalid number");
        }
    }
}

        // There is bug- until the break statement is not used, the control will fall through to the next case. So, it will print all the cases after the matching case.

    // Today is Monday
    //Two
    //---> unsessary excetution --
    //Three


//class SwitchYieldExample{
//
//   static void run() {
//       int a = 10;
//       int b = 20;
//
//       String result = switch (a > b) {    // error: selector type boolean is not allowed - Compiler error in JAVA 8, but in JAVA 21, we can use the new switch expression with yield keyword to avoid the fall through issue.
//           String result = switch (a > b) {
//           case true -> "A is greater";
//           case false -> "B is greater or equal";
//       };
//
//       System.out.println(result);
//   }
//    }
//  //  in JAVA 21, we can use the new switch expression with yield keyword to avoid the fall through issue.
//
//}

//switch (Integer.compare(a, b)) {
//        case 1:
//            System.out.println("A is greater");
//            break;
//        case -1:
//            System.out.println("B is greater");
//            break;
//        case 0:
//            System.out.println("Both are equal");
//            break;
//    }

class Java14SwitchExample {
    static void run() {

        int day = 2;

        String result = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            default -> "Invalid";
        };

        System.out.println(result);
    }
}

