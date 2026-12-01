package string.examples;

public class BuilderBuffer {

    public static void main(String[] args) {


        // String
        String s = "Java";
        s.concat(" programming");

        System.out.println(s);

        // StringBuilder
        StringBuilder sb = new StringBuilder("Java");
        sb.append(" programming");
        System.out.println(sb);

        // StringBuffer
        StringBuffer sf = new StringBuffer("Java");
        sf.append(" programming");
        System.out.println(sf);

    }

}
