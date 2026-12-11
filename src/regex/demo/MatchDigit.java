package regex.demo;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MatchDigit
{

    private static void example_1()
    {
        String regex = "[0-9]";
        String input = "Hello123";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);

        System.out.println(matcher.find());
    }

    // find all digits
    private static void example_2()
    {
        String regex = "[0-9]";
        // String regex = "[\\d]";
        String input = "My age is 25";

        // Pattern pattern = Pattern.compile(regex);
        // Matcher matcher = pattern.matcher(input);

        Matcher matcher = Pattern.compile(regex).matcher(input);

        while (matcher.find())
        {
            System.out.println(matcher.group());
        }
        // find - next occurence
        // group - returns matched text.

    }

    // Negated / ignore character
    private static void example_3()
    {
        //String regex = "[^0-9]"; // <-- check ^
        String regex = "[\\D]";
        String input = "Java123";

        Matcher matcher = Pattern.compile(regex).matcher(input);

        while (matcher.find())
        {
            System.out.println(matcher.group());
        }
    }

    // demo of *
    private static void example_4()
    {
        String regex = "a*";
        String[] inputs = {"", "a", "aa", "aaa", "b"};

        for (String input : inputs)
        {
            System.out.println(input + " : " + Pattern.matches(regex, input)); // matches is a method which compiles and matches
            // input
        }
    }

    // demo of +
    private static void example_5()
    {
        String regex = "a+";
        String[] inputs = {"", "a", "aa", "aaa", "b"};

        for (String input : inputs)
        {
            System.out.println(input + " : " + Pattern.matches(regex, input)); // matches is a method which compiles and matches
            // input
        }
    }

    // demo of ?
    private static void example_6()
    {
        String regex = "colou?r"; // u? optional
        String[] inputs = {"color", "colour", "colouur",};

        for (String input : inputs)
        {
            System.out.println(input + " : " + Pattern.matches(regex, input)); // matches is a method which compiles and matches
            // input
        }
    }

    // validate mobile number
    private static void example_7()
    {
        String regex = "\\d{10}";
        String[] inputs = {"1234567890", "9503152699", "79878", "12345678901", "95031abc99"};

        for (String input : inputs)
        {
            System.out.println(input + " : " + Pattern.matches(regex, input)); // matches is a method which compiles and matches
            // input
        }
    }

    // Anchors ^ -> beginning , $ -> end
    private static void example_8()
    {
        String regex = "^Java$";
        String[] inputs = {"Java", "Java Programming", "Go Java", "java",};

        for (String input : inputs)
        {
            System.out.println(input + " : " + Pattern.matches(regex, input)); // matches is a method which compiles and matches
            // input
        }
    }

    // Matchers method
    private static void example_9()
    {
        String regex = "Java";
        String input = "Java is good";

        Matcher matcher = Pattern.compile(regex).matcher(input);

        System.out.println("find : " + matcher.find());
        System.out.println("matches : " + matcher.matches());
        System.out.println("lookingAt : " + matcher.lookingAt());
        System.out.println("group : " + matcher.group());
    }

    // Operators - OR
    private static void example_10()
    {
        String regex = "Java|Python";
        String[] inputs = {"Java", "Python", "C++", "Java Python", "Go"};

        for (String input : inputs)
        {
            System.out.println(input + " : " + Pattern.matches(regex, input));
        }
    }

    // Operators - Group
    private static void example_11()
    {
        String regex = "(Java|Python)";
        // String input = "Java is good";
        // String input = "Most used lang is Python";
        // String input = "Most used lang is Go";
        // String input = "Most used lang is Java and Python";
        String input = "Most used lang is Python and Java";

        Matcher matcher = Pattern.compile(regex).matcher(input);
        if (matcher.find())
        {
            System.out.println(input + " : " + matcher.group());
        }
    }

    private static void example_12()
    {
        String regex = "^[6-9]\\d{9}$";
        String[] inputs = {"1234567890", "9503152699", "79878", "12345678901", "95031abc99",
        "6234567890", "5234567890", "7234567890", "0234567890"
        };

        for (String input : inputs)
        {
            System.out.println(input + " : " + Pattern.matches(regex, input));
        }
    }

    // simple email validator
    private static void example_13()
    {
        //               userName       @ domainName     .  in/com/org
        String regex = "[a-zA-Z0-9_.%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}";

        String[] inputs = {
            // Original entries (Valid)
            "support@gmail.com",
            "admin@yahoo.com",

            // Valid matches (Returns true)
            "john.doe@example.com",
            "user%name+tag@sub.domain.co.in",
            "123-456@my-site.org",
            "a@b.co",
            "..double..dots..@--weird--.com", // Edge case allowed by regex
            "user_name@example.com",

            // Invalid matches (Returns false)
            "john.doe@example.c",             // Fails: TLD under 2 letters
            "john.doe@example.123",           // Fails: numbers in TLD
            "john.doe@example",               // Fails: missing dot and TLD
            "@example.com",                   // Fails: missing username
            "john doe@example.com",           // Fails: contains space
            "user@@example.com"               // Fails: multiple @ symbols
        };

        for (String input : inputs)
        {
            System.out.println(input + " : " + Pattern.matches(regex, input));
        }
    }

    // String methods
    private static void example_14()
    {
        String regex = "\\d+";
        String[] inputs = {"1234567890", "9503152699", "abc" };

        for (String input : inputs)
        {
            System.out.println(input + " : " + input.matches(regex));
        }
    }

    // String methods - all replace methods
    private static void example_15()
    {
        String input = "Java123Programming456";
        String result = input.replaceAll("\\d", "");
        System.out.println(result);

        result = input.replaceFirst("\\d+", "");
        System.out.println(result);

        input = "Java,Python,C++,JS,NET;Go;Rust Dart Android,C";
        String[] output = input.split("[,;\\s]+");

        for (String lang : output)
        {
            System.out.println(lang);
        }

    }


    public static void main(String[] args)
    {
        example_15();
    }
}
