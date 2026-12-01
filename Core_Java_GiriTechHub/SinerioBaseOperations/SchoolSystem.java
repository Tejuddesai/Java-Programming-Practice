
//12.A school system stores Student and Teacher details with some common properties. 
//How would you avoid duplicate code?


class classinfo
{
	int rating;
	String schoolName;
	int teacherCount;
	
	classinfo(int rating,String schoolName, String teacherCount)
	{
		this.rating= rating;
		this.schoolName = schoolName;
		this.teacherCount = teacherCount;
	}
}

class student extends classinfo
{
	int stdName;
	int stdAge;
	int std;
	
	student(int stdName, int stdAge, int std)
	{
		this.stdName = stdName;
		this.stdAge = stdAge;
		this.std = std;
	}
	
	void display()
	{
		System.out.println("School Name is :" + schoolName);
		System.out.println("Student name is :" + stdName);
		System.out.println("Student age is:" + stdAge);
		System.out.println("Teacher Name is: " + teacher_name);
		System.out.println("Student standard is :" + std +"std");
		System.out.println("School rating :" + rating);
	}
}

class teacher extends classinfo
{
	int teaching_SubjectNm;
	String teacher_name= teacher_name;
	int tAge;
	int teaching_classNm;
	
	teacher(int teaching_SubjectNm,String teacher_name ,int tAge,int teaching_classNm)
	{
		this.teaching_SubjectNm = teaching_SubjectNm;
		this.teacher_name= teacher_name;
		this.tAge = tAge;
		this.teaching_classNm = teaching_classNm;
	}
	
	void display()
	{
		System.out.println("School Name is :" + schoolName);
		System.out.println("Teacher Name is:" + teacher_name);
		System.out.println("Teacher Age is :" + tAge);
		System.out.println("Teaching subject is :" + teaching_SubjectNm);
		System.out.println("Teaching Standard is :" + teaching_classNm + "std");
		System.out.println("School rating :" + rating);
	}
}

public class SchoolSystem {
	
	public static void main (String[] args)
	{
		classinfo f = new classinfo(4,"sppu School pune", 20);
		
		studenst s = new Student();
		s.display("sppu School pune");
		s.display(13);
		s.display(2);
		
		teacher t = new teacher();
		t.display("Maths");
		t.display("priya");
		t.display(35);
		t.display(2);
	}
}