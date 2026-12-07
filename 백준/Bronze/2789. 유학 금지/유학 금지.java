import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String word = br.readLine();
        String banned = "CAMBRIDGE";

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            // banned 문자열에 현재 문자가 없으면(-1) StringBuilder에 추가
            if (banned.indexOf(ch) == -1) {
                sb.append(ch);
            }
        }

        System.out.println(sb.toString());
    }
}



//  #이렇게 해도됨#
//   Scanner sc = new Scanner(System.in);
//        String word = sc.next();
        
//        String result = word.replaceAll("[CAMBRIDGE]", "");
//        System.out.println(result);
//
//
