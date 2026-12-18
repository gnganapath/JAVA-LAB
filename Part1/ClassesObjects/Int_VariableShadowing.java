// using this keyword we can create a variable with same name as instance variable
// but it will be treated as local variable and will not affect the instance variable


class Int_VariableShadowing{

    int seats = 7;
    int wheels =4;

    boolean canSeat( int seats) {
      //  this.seats > seats; // instance variable is shadowed by local variable
      System.out.println("Instance variable seats accepts: " + (this.seats > seats));
        return this.seats > seats;
    }

    public static void main(String[] args) {
        Int_VariableShadowing obj = new Int_VariableShadowing();
        obj.canSeat(5);
    }
}