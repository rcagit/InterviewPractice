package interview;

public class MethodNameTranslator {

    static void main() {

        String input= "getAccountName";

        String expectedOutput = "User";

        System.out.println(translateMethodName("getCurrency"));
        System.out.println(translateMethodName("getAccountName"));
        System.out.println(translateMethodName("getLongAccountName"));
        System.out.println(translateMethodName("getTradeID"));
        System.out.println(translateMethodName("getSWIFTCode"));


        System.out.println(translateMethodName("getTradeID"));
        System.out.println(translateMethodName("getSWIFTCode"));

    }

    public static String translateMethodName(String input) {

        String output = null;

        if(input.startsWith("get")) {
            output = input.substring(3);

            char[] charArray = output.toCharArray();
            int i = 0;
            StringBuffer sb = new StringBuffer();
            boolean capitalFound = false;
            for(char c : charArray) {

                if(i>0 && c >= 'A' && c <= 'Z' && !capitalFound) {
                    sb.append('_');
                    sb.append(c);
                    capitalFound = true;
                }
                else {
                    sb.append(c);
                    capitalFound = false;
                }
                i++;
            }
            output = sb.toString();


        }

        return output;
    }
}
