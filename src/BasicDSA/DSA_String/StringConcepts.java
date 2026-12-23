package BasicDSA.DSA_String;

public class StringConcepts {
    public static void main(String[] args) {

        String prefix = "flower";
        int length = prefix.length() - 1;
        System.out.println(length);
        prefix = prefix.substring(0, prefix.length() - 1);
        System.out.println("Prefix: " + prefix);

        //String s = "interview";
        //System.out.println(s.substring(5));
        //System.out.println(s.substring(3, 5));

        //System.out.println(s.substring(9));
        //System.out.println(s.substring(10));

//        String a = "hello";
//        String c = a.substring(3, 1);
//        System.out.println(c);

//        System.out.println("abc".indexOf(""));
//        System.out.println("abc".contains(""));
//        System.out.println("abc".split("").length);

    }
}
