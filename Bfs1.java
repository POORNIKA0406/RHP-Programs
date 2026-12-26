import java.util.*;
public class BFS {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int row=sc.nextInt();
		int col=sc.nextInt();
		sc.nextLine();
		Queue<int[]> q= new LinkedList<>();
		char[][] arr = new char[row][col];
		for(int i=0;i<row;i++) {
			String s = sc.nextLine();
			for(int j=0;j<col;j++) {
				arr[i][j]=s.charAt(j);
				if(arr[i][j]=='R') q.add(new int[] {i,j,1});
			}
		}
		boolean[][] visited = new boolean[row][col];
		int[] dr = {-1,-1,-1,0,0,1,1,1};
		int[] dc = {-1,0,1,-1,1,-1,0,1};
		int count=-1;
		boolean found = false;
		while(!q.isEmpty() && !found) {
			int[] sr = q.poll();
			int r = sr[0];
			int c = sr[1];
			int dist = sr[2];
			visited[r][c]=true;
			for(int i=0;i<8;i++) {
				int x = r+dr[i];
				int y = c+dc[i];
				if( x>=0 && y>=0 && x<row && y<col && arr[x][y]!='1' && !visited[x][y] ) {
					if(arr[x][y]=='C') {
						count = dist;
						found = true;
					}
					visited[x][y]=true;
					q.add(new int[] {x,y,dist+1});
				}
			}
		}
		System.out.println(count);
		sc.close();
	}
}
