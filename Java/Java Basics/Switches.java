class Switches {
    public static void main(String[] args) {

        //Switches are used to execute one block of code among many options based on the value of a variable.
        //Similar to if-else statements, but often more readable when dealing with multiple conditions.

        int day = 3;
        String dayName = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            case 7 -> "Sunday";
            default -> day + " is an invalid day";
        };
        System.out.println(dayName);

        //Enhanced switch statements can also return values and can be used with multiple labels for a single case.
        int month = 2;
        String monthName = switch (month) {
            case 1, 2, 3 -> "First Quarter";
            case 4, 5, 6 -> "Second Quarter";
            case 7, 8, 9 -> "Third Quarter";
            case 10, 11, 12 -> "Fourth Quarter";
            default -> "Invalid month";
        };
        System.out.println(monthName);
    }
}