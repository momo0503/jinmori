import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

	public static void main(String[] args) throws IOException{
			
		
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		
		
		// 참가자수 N 
		int N = Integer.parseInt(br.readLine());
		
		
		
	     //티셔츠 사이즈별 신청자 수 (6종류) 입력
        int[] sizes = new int[6];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < 6; i++) {
            sizes[i] = Integer.parseInt(st.nextToken());
        }

		

		// 티셔츠 T장씩 최소 몇묶음 주문해야되는지 ,  펜을 P 자루씩 최대 몇 묶음 주문할 수 있는지와, 그 때 펜을 한 자루씩 몇 개 주문하는지 구하세요.
		StringTokenizer st2 = new StringTokenizer(br.readLine());				
		int T = Integer.parseInt(st2.nextToken());		
		int P = Integer.parseInt(st2.nextToken());
		
        int tBundles = 0;
        for (int i = 0; i < 6; i++) {
            tBundles += sizes[i] / T;
            if (sizes[i] % T != 0) {
                tBundles++; // 나머지가 있으면 한 묶음 추가
            }
        }
		
		
		//23
		//3 1 4 1 5 9
		//5 7 
		
		//7
		//3 2 
		
		
		//출력
		// 
		//  N/p N%p
		
		System.out.println(tBundles);
		System.out.println(N/P +" "+N%P);

	}
	
}
