
public class StringofArray {

	public static void main(String[] args) {
		String courses[] = {"Java Web Services","Spring Data REST","Hibernate","Spring in easy steps"};
		
		int j =courses.length;
		
		System.out.println(j);
		
		/*
		 * for(String course:courses) { System.out.println(course); }
		 */
		
		for(int i = courses.length-1;i>=0;i--) {
			System.out.println(courses[i]);
		}
	}

}
