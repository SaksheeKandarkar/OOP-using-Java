
public class DateDemo {
	public static void main(String[] args) {
		Date d = new Date(23,5,1989);
		System.out.println(d);
		
		Date d1= new Date(25,6,1984) {
			public String toString()
			{
				return dd+":"+mm+":"+yy;
			}
			
		};
		
		System.out.println(d1);
	}

}
