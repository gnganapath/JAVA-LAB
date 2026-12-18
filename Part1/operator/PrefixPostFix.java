
class prefixPostFix {

    public static void main(String[] args) {
        int a = 5;

        System.out.println("Prefix increment: " + ++a); // 6
        System.out.println("Postfix increment: " + a++); // 6
        System.out.println("Value of a after postfix increment: " + a); // 7

        int score = 78;
        String result = (score >= 50) ? "Pass" : "Fail";
        System.out.println(result); // Pass
    }
}


//output:
//Prefix increment: 6
//Postfix increment: 6
//Value of a after postfix increment: 7


// Equality operator : == or !=  - return type is boolean

// logical operator : && or ||  - return type is boolean

// ternary operator : ? :  - return type is any data type based on the condition