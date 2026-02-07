public class Student {
	int rollno;
	String name;
	String department;
	int year;
	
	Student(int rollno, String name, String department, int year){
		this.rollno = rollno;
		this.name =name;
		this.department = department;
		this.year =year;
	}
	
	int getRollno() {
		return rollno;
	}
	
    String getName() {
		return name;
	}
	
    String getdepartment() {
		return department;
	}
	
    int getyear() {
		return year;
	}
    
    void setName(String name) {
    	this.name= name;
    }
    
    void setDepartment(String department) {
    	this.department=department;
    }
    
    void setYear(int year) {
    	if (year>0)
    		this.year=year;
    }
      
    void display() {
    	System.out.printf("%d  | %-15s  |  %-10s  |  %d" , rollno, name,department, year);
    }


	public static void main(String[] args) {		
	}
}
