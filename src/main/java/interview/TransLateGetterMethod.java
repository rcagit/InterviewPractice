package interview;

import java.util.Arrays;

public class TransLateGetterMethod {
    static void main() {
        String[] getterMethod = {
                "getAccountNumber",
                "getUserName",
                "getTradeID",
                "getSWIFTCode"
        };

        Arrays.stream(getterMethod).map(st -> st.replaceAll("^get","").replaceAll("([a-z])([A-Z])", "$1_$2")
                .replaceAll("([A-Z])([A-Z][a-z])", "$1_$2")).forEach(System.out::println);
        translate(getterMethod);
    }

    public static void translate(String[] arr) {

        for(String input : arr) {
            System.out.println(input +" " +input.replaceAll("^get","").
                    replaceAll("([a-z])([A-Z])", "$1_$2").
                    replaceAll("([A-Z])([A-Z][a-z])", "$1_$2"));

        }

    }
}
