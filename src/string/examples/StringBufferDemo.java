package string.examples;

public class StringBufferDemo {

    public static void main(String[] args) {
        StringBuffer msg = new StringBuffer("Hello");
        System.out.println(msg);

        msg.append(" World!");
        System.out.println(msg);

        msg.append(" How are you?");
        System.out.println(msg);

        // -----------
        StringBuffer sb = new StringBuffer("Hello World!");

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
        sb = new StringBuffer("Java");
        sb.reverse();
        System.out.println(sb);

        // capacity
        sb = new StringBuffer();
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
