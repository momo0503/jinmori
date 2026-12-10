import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {

	
	//1. map 의 구성 , 2. 방문여부 배열(visited) ,  3. 탐색 대기열 
	
	static int N,M;
	static int[][] map;
	static boolean[][] visited;
	
	//상 하 좌 우
	static int[] dx = {-1,1,0,0};
	static int[] dy = {0,0,-1,1};
	
	public static void main(String[] args) throws IOException{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());

		map = new int[N][M];
		visited =new boolean[N][M];
		
		
		for(int i=0;i<N;i++) {
			
			String line = br.readLine();
			for(int j=0;j<M;j++) {
				map[i][j] = line.charAt(j)-'0';
			}
		}
        
		bfs(0,0);
			
		System.out.println(map[N-1][M-1]);
	}
	
	static void bfs(int x, int y) {
		
		Queue<int[]> queue = new LinkedList<>();
	
		queue.offer(new int[] {x,y});
		
		visited[x][y] = true; 
		
		while(!queue.isEmpty()) {
			
			int[] current = queue.poll();
			
			int cx = current[0];
			int cy = current[1];
			
			for(int i=0;i<4;i++) {
				
				int nx = cx +dx[i];	
				int ny  = cy +dy[i]; 
				
				if(nx<0||ny<0||nx>=N||ny>=M) {
					continue;
				}
				
				if(map[nx][ny] == 0 || visited[nx][ny] == true) continue;
				
				visited[nx][ny] = true; 
				map[nx][ny] = map[cx][cy] +1;
				queue.offer(new int[] {nx,ny});					
				
				
			}//for
			
			
			
			
			
		}//while
	
	
	
	
	
	
	}

}
