package string.examples;

public class StringBuilderDemo {

    public static void main(String[] args) {
        String message = "Hello";
        message = message + " ";
        message = message + "Rishikesh";
        message = message + " !";

        // ----------------

        StringBuilder msg = new StringBuilder("Hello");
        System.out.println(msg);

        msg.append(" World!");
        System.out.println(msg);

        msg.append(" How are you?");
        System.out.println(msg);

        // -----------
        StringBuilder sb = new StringBuilder("Hello World!");

        // insert
        sb.insert(6, "Java ");
        System.out.println(sb);

        // replace
        sb.replace(6, 10, "Python");
        System.out.println(sb);

        // delete
        sb.delete(6, 12);
        System.out.println(sb);

        // reverse
        sb = new StringBuilder("Java");
        sb.reverse();
        System.out.println(sb);

        // capacity
        sb = new StringBuilder();
        System.out.println(sb.capacity());

        sb.append("amol ");
        sb.append("amol ");

        System.out.println(sb.capacity());

        // length
        System.out.println(sb.length());

        System.out.println(sb);

        // toString
        String result = sb.toString();
        System.out.println(result);
        //

    }
}
