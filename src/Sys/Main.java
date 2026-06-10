package Sys;
import java.util.*;


public class Main {
	 private static ArrayList<student> students = new ArrayList<>();
	 private  static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		    while(true) {
			
			System.out.println("\n=====STUDENT MANAGEMENT SYSTEM=====");
			System.out.println("1.Add Student");
			System.out.println("2.View Studnets");
			System.out.println("3.search Student");
			System.out.println("4.Update the Student");
			System.out.println("5.Delete the Student");
			System.out.println("6.the Stuedent in Id to Order list");
			System.out.println("7.Total Student Count ");
			System.out.println("8.Highest Age Student");
			System.out.println("9.Lowest Age Student");
			System.out.println("10. exit");
			
			System.out.println("Enter your opption : ");
			
			int ch = sc.nextInt();
			
			switch(ch) {
			
			case 1 :
				    addStudent();
				    System.out.println("Succesfully added ....");
				    break;
				    
			case 2:
				   displayStudents();
				   break;
			case 3:
				
				  searchStudent();
		           break;
				      
			case 4:
				   updateStudent();
				   break;
			case 5:
				  removeStudent();
				  break;
				   
			case 6: 
				     sortList();
				    break;
			case 7:
				    count();
				    break;
			case 8:
				   highestAge();
				   break;
			case 9:
				  lowestAge();
				  break;
				      
		    case 10:
				     System.out.println("Thank you ......");
				    sc.close();
				     System.exit(0);
				     
			default :
				System.out.println("invalid input");
			}
		}  
		
	

	}
	
	static void addStudent() {
		 System.out.println("Enter the Id :");
		    int id = sc.nextInt();
		    sc.nextLine(); 
		    
		    System.out.println("Enter the Name :");
		    String name = sc.nextLine();
		     
		    System.out.println("Enter the Age :");
		    
		    int age = sc.nextInt();
		   
		    
		    students.add(new student(name,age,id));
		    
	}
	static void displayStudents() {
		if(students.isEmpty()) {
		    System.out.println("No Students Found");
		    return;
		}
		 for(student s : students)
			   s.display();
		   
	}
	static void searchStudent() {

	    System.out.println("Enter the student Id");
	    int sid = sc.nextInt();
	      boolean f = false;
	      
	       for(student s : students) {
	    	  
	    	  if(sid == s.getId()) {
	                 f= true;
	    	        s.display();
	    	        break;
	    	  }
	    	}
	       if(!f)
	    	   System.out.println("Stuent is not Found...");
	     
		
	}
	
	static void  updateStudent() {
		 System.out.println("Enter the Update Student id :");
	      int n = sc.nextInt();
	      boolean  an = false;
	      for(student s : students) {
	    	   if(n== s.getId()) {
	    		   an = true;
	    		   System.out.println("Enter the Age :");
	    		    int Age = sc.nextInt();
	    		    sc.nextLine();
	    		   System.out.println("Enter the studnt name :");
	    		    String name1 = sc.nextLine();
	    		    s.setName(name1);
	    		    s.setAge(Age);
	    		    System.out.println("Successfully Updated....");
	    		    break;
	    		 }
	    	 }
	      if(!an) {
   		   System.out.println("Student Id is Not Found..");
   	   }
	    
		
	}
	static void  removeStudent() {
		  System.out.println("Enter the Student id :");
		   int sidd = sc.nextInt();
		   boolean d = false;
		   
		   for(student s : students) {
			    if(sidd==s.getId()) {
			    	d=true;
			    	remove(s);
			    	break;
			    }
		   }
		  if(!d) {
			   System.out.println("the Student is not Found");
		   }
		
		
	}
	
	static void remove(student s) {
		
		students.remove(s);
		
	}
	
	static void  sortList() {
		 System.out.println("Sort Student by ID");
		   
		  students.sort((s1,s2)->Integer.compare(s1.getId(),s2.getId()));
		  
		  for(student s :students)
			    s.display();
		
	}
	
	static void count() {
		
		int count =0;
		for(student s : students) {
			count++;
		}
		System.out.println("the Total count is :"+ count);
	}
	
	static void  highestAge() {
		
		int max = 0;
		String name = "";
		
		for(student s : students) {
			 
			if(s.getAge()>max) {
				max = s.getAge();
				name = s.getName();
			}
		}
		System.out.println("Highest age Student :" + name + "->"+max);
	}
	static void lowestAge() {
		  
		int min =students.get(0).getAge();
		String name ="";
		for(student s : students) {
			if(s.getAge()<min) {
				min = s.getAge();
				name = s.getName();
			}
		}
		System.out.println("Highest age Student :" + name + "->"+min);
	}

}
