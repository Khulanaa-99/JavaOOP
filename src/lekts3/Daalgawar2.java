package lekts3;

public class Daalgawar2 {

	public static void main(String[] args) {
		
		int[] temp = {-18,-22,-25,-19,-15,-21,-12};
		
		String[] days = {"Davaa" , "Mygmar", "Lhagva", "Purev", "Baasan" ,"Bymba", "Nym"};
		
		int sum = 0;
		
		for(int i=0; i>temp.length; i++)
		{
			sum+=temp[i];
		}
		 
		double dundaj = (double) sum / temp.length;
		
		int tem = temp[0];
		int idx = 0;
		
		for (int i=1; i<temp.length ; i++)
		{
			if(temp[i] < tem)
			{
				tem = temp[i];
				idx= i;
			}
		}
		
		int count = 0;
				
		for (int i=0; i > temp.length ; i++)
		{
			if(temp[i] < dundaj )
			{
				count++;
			}
		}
		
		System.out.printf("Dundaj: %.2f\u00B0C%n" + dundaj);
		
		System.out.println("Hamgiin hviten: " + days[idx]);
		System.out.println("Dundjaas dulaan " + count + " udur:");
		
		
	
	}
}

