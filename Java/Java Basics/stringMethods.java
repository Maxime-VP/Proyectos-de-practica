class stringMethods {
    public static void main(String[] args) {
        String str = "Hello, World!";
        int length = str.length();
        System.out.println("The length of the string is: " + length);

        char letter = str.charAt(0);
        System.out.println("The character at index 0 is: " + letter);

        int index = str.indexOf('W');
        System.out.println("The index of 'W' is: " + index);

        int lastIndex = str.lastIndexOf('o');
        System.out.println("The last index of 'o' is: " + lastIndex);

        String name = "Maxime";
        String emptyString = "";

        String upperCaseName = name.toUpperCase();
        System.out.println("Uppercase name: " + upperCaseName);

        String lowerCaseName = name.toLowerCase();
        System.out.println("Lowercase name: " + lowerCaseName);

        System.out.println(name.isEmpty()); // false
        System.out.println(emptyString.isEmpty()); // true

        String replacedName = name.replace("e", "o");
        System.out.println("Replaced name: " + replacedName);

        System.out.println(name.startsWith("Ma")); // true
        System.out.println(name.endsWith("ime")); // true
        System.out.println(name.contains("xi")); // true

        System.out.println(name.equals("Maxime")); // true
        System.out.println(name.equalsIgnoreCase("maxime")); // true
    }
}