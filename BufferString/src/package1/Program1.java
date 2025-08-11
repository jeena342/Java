package package1;

public class Program1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringBuffer sb=new StringBuffer("Hello World");
		
		sb.replace(0, 4, "Good");
		System.out.println("The string replace with: "+sb);
		sb.insert(11, "end");
		System.out.println("end is added to the String: "+sb);
		String sb1=sb.toString();
		String sb2=sb.reverse().toString();
		System.out.println("The String "+ sb1 + " reversed to "+sb2 );
		sb.delete(0, 4);
		System.out.println("the String from 0 to 4 is deleted :"+sb);
		sb.append("added");
		System.out.println("appended :"+ sb);

	}

}
