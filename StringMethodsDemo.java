public class StringMethodsDemo {
    public static void main(String[] args) {
        
        String str = "Hello, Java Programming!";
        
    
        System.out.println("=== length() Demo ===");
        System.out.println("String: " + str);
        System.out.println("Length: " + str.length());
        
        
        System.out.println("\n=== substring(int, int) Demo ===");
        System.out.println("Substring (0, 5): " + str.substring(0, 5));
        
        
        System.out.println("\n=== toUpperCase() Demo ===");
        System.out.println("Uppercase: " + str.toUpperCase());
        
       
        System.out.println("\n=== replace(CharSequence, CharSequence) Demo ===");
        System.out.println("Replace 'Java' with 'World': " + str.replace("Java", "World"));
        
        
        System.out.println("\n=== indexOf(String) Demo ===");
        System.out.println("Index of 'Programming': " + str.indexOf("Programming"));
        System.out.println("Index of 'Python': " + str.indexOf("Python"));
    }
}