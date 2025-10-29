public class MyString {
    public static void main(String[] args) {
        String s1 = "hello";
        String s2 = "hello";

        //String s3 = new String("hello");
        //System.out.println(s1 == s2);
        //System.out.println(s1 == s3);
        //System.out.println(s1.equals(s3));

        String s = "Hello";
        s1 = s1.concat(" World");
        System.out.println(s1);

        //string methods
        System.out.println(s1.length());
        System.out.println(s1.toUpperCase());
        System.out.println(s1.toLowerCase());
        System.out.println(s1.trim());

        // stringBuilder and StringBuffer
        StringBuilder sb = new StringBuilder("Hello");
        sb.append("   World");
        System.out.println(sb);
    }

}
