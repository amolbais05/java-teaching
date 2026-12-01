package string.examples;

import jdk.swing.interop.SwingInterOpUtils;

public class SringMethods
{
    public static void main(String[] args) {

        String text = "Hello Java Programming";

        // length
        System.out.println(text.length());

        // character at particulat index
        System.out.println(text.charAt(0));

        // upper case
        System.out.println(text.toUpperCase());

        // lower case
        System.out.println(text.toLowerCase());

        // contain
        System.out.println(text.contains("Java"));

        // check starting
        System.out.println(text.startsWith("Hello"));

        // check ending
        System.out.println(text.endsWith("Progream"));

        // substring : startIndex = inclusive, endIndex = exclusive
        String language = "Programming";
        System.out.println(language.substring(0 , 4));
        System.out.println(language.substring(2 , 6));

        // replace
        String newString = text.replace("Java", "Python");
        System.out.println(newString);

        // trim
        String str = " Rishikesh  ";
        System.out.println(str.trim());

        // equals / equalsIgnoreCase
        System.out.println(str.equals(" Rishikesh  "));
        System.out.println(str.equalsIgnoreCase(" RISHIKESH  "));

        // indexOf
        System.out.println(str.indexOf("R"));

        System.out.println(language.lastIndexOf("g"));



    }
}
