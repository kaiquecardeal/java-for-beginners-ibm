public class InitialArray {
    public static void main(String[] args) {

        int[] n = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        System.out.println(n[0]);
        System.out.println(n[1]);
        System.out.println(n[2]);
        System.out.println(n[3]);
        System.out.println(n[4]);
        System.out.println(n[5]);
        System.out.println(n[6]);
        System.out.println(n[7]);
        System.out.println(n[8]);
        System.out.println(n[9]);

        for (int i = 0; i < n.length; i++) {
            System.out.println(n[i]);
        }

        String s = "Hello";
        s.toCharArray();

        for (int i = 0; i < s.length(); i++) {
            System.out.println(s.charAt(i));
        }
    }
}