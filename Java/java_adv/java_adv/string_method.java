public class string_method {
    public static void main(String[] args) {
        String name ="Parth";

        System.out.println(name);

       System.out.println( name.toLowerCase()); // string to lowercase 

       System.out.println(name.toUpperCase()); // string to uppercase 

       System.out.println(name.length());  // string length return 

       System.out.println(name.trim()); // remove space from start and end 

       System.out.println(name.substring(2));

       System.out.println(name.substring(1,3));

       System.out.println(name.startsWith("Pa"));

       System.out.println(name.endsWith("t"));

       System.out.println(name.charAt(4));

       System.out.println(name.indexOf("P"));

       System.out.println(name.equals("parth"));

       System.out.println(name.equalsIgnoreCase("parth"));

       System.out.println(name.replace('r','t' ));

    }
        
    
}
