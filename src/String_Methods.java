public class String_Methods {
    public static void main(String[]args)
    {
        String name = "Ujala";
        System.out.println(name);

//        toLowerCase
        String lowerName = name.toLowerCase();
        System.out.println(lowerName);

//        toUpperCase
        String upperName = name.toUpperCase();
        System.out.println(upperName);

//        Length
        System.out.println(name.length());


//        Trim()
        String nonTrimmed = "    hello Ujala  ";
        System.out.println(nonTrimmed);
        String trimmed = nonTrimmed.trim();
        System.out.println(trimmed);


//        substring
        String name2 = "Where are you from";
        System.out.println(name2.substring(4));

        System.out.println(name2.substring(4,8));


//        replace
        System.out.println(name.replace('a','p'));
        System.out.println(name.replace("Uj","RA"));


//        startsWith

        System.out.println(name.startsWith("Uj"));
        System.out.println(name.startsWith("uj"));
        System.out.println(name.startsWith("U"));


//        endsWith

        System.out.println(name.endsWith("a"));
        System.out.println(name.endsWith("la"));
        System.out.println(name.endsWith("A"));


//        charAt

        System.out.println(name.charAt(2));
        System.out.println(name.charAt(4));

//        indexOf

        System.out.println(name.indexOf('a'));
        System.out.println(name.indexOf('l'));

//        lastIndexOf

        System.out.println(name.lastIndexOf('a'));
        System.out.println(name.lastIndexOf("lau"));

//        equals

        System.out.println(name.equals("ujala"));
        System.out.println(name.equals("Ujala"));
        System.out.println(name.equalsIgnoreCase("ujALa"));








    }
}
