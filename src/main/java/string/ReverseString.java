package string;



public class ReverseString {
    static void main() {
        int in = 12345;
        String input = String.valueOf(in);
        char[] charArray = input.toCharArray();
        char[] reverseArray = new char[charArray.length];
        int i = 1;
        for(char c: input.toCharArray()) {
            reverseArray[charArray.length-i] = c;
          //  System.out.println(c);
           // System.out.println(reverseArray);
            i++;
        }
        System.out.println(Integer.valueOf(new String(reverseArray)));
        System.out.println(charArray);
    }
}
