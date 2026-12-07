package recursion;


public class kanoi {
static int moves;
	static void move(int n,char start,char help,char goal) 
	{

		if (n==1) {
			System.out.println("OT " + start + " na "+goal);
			
		}
		else {
			move(n-1,start,goal,help);
			System.out.println("OT "+ start + " na " + goal);
			move(n-1,help,start,goal);
			
			
		}
		moves++;
		
	
	}
	
	public static void main(String[] args) { 
		move(5,'A','B','C');
		System.out.println("Moves " + moves);
		
		

	}
}
