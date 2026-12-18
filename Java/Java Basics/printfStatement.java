class printfStatement {
    public static void main(String[] args) {

        /* 
        printf() is a method in Java that allows you to format output in a specific way.

        %[flags][width][.precision][specifier-character]

        %s - String
        %c - Character
        %d - Decimal integer
        %f - Floating-point number
        %b - Boolean

        */ 

       String name = "John";
       char gender = 'M';
       int age = 25;
       double height = 1.92;
       boolean isStudent = true;

       System.out.printf("Hello %s\n", name);
       System.out.printf("Your gender is %c\n", gender);
       System.out.printf("You are %d years old.\n", age);
       System.out.printf("Height: %.1f meters tall\n", height);
       System.out.printf("Is Student: %b\n", isStudent);

       System.out.printf("Name: %s, Gender: %c, Age: %d, Height: %.1f, Is Student: %b\n", name, gender, age, height, isStudent);

       // Now precision
       double pi = 3.14159265359;
       System.out.printf("Pi: %.2f\n", pi); // Prints Pi with 2 decimal places
       System.out.printf("Pi: %.7f\n", pi); // Prints Pi with 7 decimal places

       // , grouping separator
       int largeNumber = 1000000;
       System.out.printf("Large Number: %,d\n", largeNumber); // Prints 1,000,000

       // +, (
        int positiveNumber = 42;
        int negativeNumber = -42;
        System.out.printf("Positive Number: %+d\n", positiveNumber); // Prints +42
        System.out.printf("Negative Number: %+d\n", negativeNumber); // Prints -42
        System.out.printf("Negative Number: %(d\n", negativeNumber); // Prints (42)

        // space
        int number = 42;
        System.out.printf("Number with space: % d\n", number); // Prints " 42" useful for aligning numbers in columns

        // 0 (es como padding pero con ceros)
        System.out.printf("Number with leading zeros: %05d\n", number); // Prints "00042"

        // width
        int id1 = 1, id2 = 22, id3 = 333;
        System.out.printf("Number with width 5: %5d\n", id1); // Prints "     1" (padded with spaces)
        System.out.printf("Number with width 5: %5d\n", id2); // Prints "    22" (padded with spaces)
        System.out.printf("Number with width 5: %5d\n", id3); // Prints "   333" (padded with spaces)

        System.out.printf("Number with width 5: %-5d\n", id1); // Prints "     1" (padded with spaces)
        System.out.printf("Number with width 5: %-5d\n", id2); // Prints "    22" (padded with spaces)
        System.out.printf("Number with width 5: %-5d\n", id3); // Prints "   333" (padded with spaces)
    }
}