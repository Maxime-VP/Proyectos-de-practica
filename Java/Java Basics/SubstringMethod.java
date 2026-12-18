class SubstringMethod {
    public static void main(String[] args) {
        // .substring() method is used to extract a portion of a string based on specified indices.
        String email = "user@example.com";
        String domain = email.substring(email.indexOf('@') + 1); // Extracts the domain part after '@'
        System.out.println("Domain: " + domain);

        // Extracting a substring from a specific index to the end of the string, this is not flexible as the last example.
        String name = "John Doe";
        String firstName = name.substring(0, 4); // Extracts the first name
        System.out.println("First Name: " + firstName);

        String lastName = name.substring(5); // Extracts the last name
        System.out.println("Last Name: " + lastName);
    }
}