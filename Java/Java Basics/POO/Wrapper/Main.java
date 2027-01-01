class Main {
    public static void main(String[] args) {
       //Wrapper classes are used to convert primitive data types (int, boolean, double, etc.) into objects. 
       // Each primitive data type has a corresponding wrapper class in Java. 
       // The wrapper classes are part of the java.lang package and provide methods to manipulate the values of the primitive data types.

        // normal primitive data types
        int num = 10; 
        double decimal = 5.5;
        boolean flag = true;

        // wrapping the primitive types into their corresponding wrapper classes deprecated way
        Integer wrappedNum = Integer.valueOf(10); // Wrapping the primitive int into an Integer object
        Double wrappedDecimal = Double.valueOf(5.5); // Wrapping the primitive double into a Double object
        Boolean wrappedFlag = Boolean.valueOf(true); // Wrapping the primitive boolean into a Boolean object

        // autoboxing, this is the process of automatically converting a primitive data type into its corresponding wrapper class object.
        Integer a = 20;
        Double b = 5.5;
        Character c = 'A';
        Boolean d = false;

        // unboxing is the process of converting an object of a wrapper class back into its corresponding primitive data type.
        int unboxedNum = a;
        double unboxedDecimal = b;
        char unboxedChar = c;
        boolean unboxedFlag = d;

        String aStr = Integer.toString(unboxedNum);
        String bStr = Double.toString(unboxedDecimal);
        String cStr = Character.toString(unboxedChar);
        String dStr = Boolean.toString(unboxedFlag);

        String x = aStr + bStr + cStr + dStr;

        System.out.println(x);



        // Parsing is the process of converting a string representation of a value into its corresponding primitive data type or wrapper class object.
        String numStr = "100";
        int parsedNum = Integer.parseInt(numStr); // Parsing the string into an int
        String decimalStr = "3.14";
        double parsedDecimal = Double.parseDouble(decimalStr); // Parsing the string into a double
        String booleanStr = "true";
        boolean parsedBoolean = Boolean.parseBoolean(booleanStr); // Parsing the string into a boolean

        System.out.println("Parsed Integer: " + parsedNum);
        System.out.println("Parsed Double: " + parsedDecimal);
        System.out.println("Parsed Boolean: " + parsedBoolean);

        // Char does not have a parse method, but you can use the charAt() method to convert a string to a char.
        String charStr = "A";
        char parsedChar = charStr.charAt(0); // Parsing the string into a char

        System.out.println("Parsed Char: " + parsedChar);

    }
}