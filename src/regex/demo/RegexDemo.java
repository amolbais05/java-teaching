package regex.demo;

import oops.Payment;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexDemo
{
    public static void main(String[] args)
    {
        String regex = "cat";
        String input = "I have a cat";

        Pattern pattern = Pattern.compile(regex);

        Matcher matcher = pattern.matcher(input);

        if (matcher.matches())
        {
            System.out.println("Pattern found");
        }
        else
        {
            System.out.println("Pattern not found");
        }

    }
}
