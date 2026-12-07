import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.HashSet;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        // 1. 빠른 입력을 위한 BufferedReader 선언
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken()); // 집합 S에 포함된 문자열 개수
        int M = Integer.parseInt(st.nextToken()); // 검사해야 하는 문자열 개수

        // 2. 집합 S를 저장할 HashSet 생성 (중복 제거 및 O(1) 탐색 속도)
        HashSet<String> set = new HashSet<>();
        for (int i = 0; i < N; i++) {
            set.add(br.readLine());
        }

        // 3. M개의 문자열을 입력받으며 집합 S에 포함되는지 카운트
        int count = 0;
        for (int i = 0; i < M; i++) {
            String str = br.readLine();
            if (set.contains(str)) {
                count++;
            }
        }

        // 4. 결과 출력
        System.out.println(count);
    }
}