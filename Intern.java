import java.util.*;
class Intern
{
public static void main(String args[])
{
ArrayList<Student> students = new ArrayList<>();
Scanner s=new Scanner(System.in);
int choice;
do
{
System.out.println("1.enter student details");
System.out.println("2.Display");
System.out.println("3.search student by ID");
System.out.println("4.Delete student by ID");
System.out.println("5.update student details by ID");
System.out.println("6.count students");
System.out.println("7.Exit");
System.out.println("Enter your choice:");
choice=s.nextInt();
s.nextLine();
switch(choice)
{
case 1:Student st=new Student();
	System.out.println("Enter ID:");
	st.id=s.nextInt();
	s.nextLine();
	System.out.println("Enter Name:");
	st.name=s.nextLine();
	
	
	System.out.println("Enter Branch:");
	st.branch=s.nextLine();
	students.add(st);
	break;
case 2:
    if(students.isEmpty())
    {
        System.out.println("No Students Available");
    }
    else
    {
        System.out.println("Student Details:");
        int count = 1;

        for(Student student : students)
        {
            System.out.println("Student " + count);
            System.out.println("ID:" + student.id);
            System.out.println("Name:" + student.name);
            System.out.println("Branch:" + student.branch);
            count++;
        }
    }
    break;

case 3:
    System.out.println("Enter student ID:");
    int search = s.nextInt();
    boolean found = false;

    for(Student student : students)
    {
        if(student.id == search)
        {
            System.out.println("ID:" + student.id);
            System.out.println("Name:" + student.name);
            System.out.println("Branch:" + student.branch);
            found = true;
            break;
        }
    }

    if(!found)
    {
        System.out.println("Student Not Found");
    }
    break;
case 4:
    System.out.println("Enter Student ID:");
    int delete = s.nextInt();
    found = false;

    for(int i = 0; i < students.size(); i++)
    {
        if(students.get(i).id == delete)
        {
            students.remove(i);
            System.out.println("Student Deleted Successfully");
            found = true;
            break;
        }
    }

    if(!found)
    {
        System.out.println("Student Not Found");
    }
    break;
case 5:System.out.println("Enter student ID:");
	int update=s.nextInt();
	s.nextLine();
	found=false;
	for(Student student:students)
	{
	if(student.id==update)
	{
	System.out.println("enter new name:");
	student.name=s.nextLine();
	System.out.println("enter new branch:");
	student.branch=s.nextLine();
	found=true;
	}
	}
	if(!found)
	{
	System.out.println("Student Not Found");
	}

	break;
case 6:int cunt=0;
	for(int i=0;i<students.size();i++)
	{
	cunt++;
	}
	System.out.println("total students:"+cunt);

	break;
case 7:System.out.println("program Exited");
	break;
default :System.out.println("Invalid choice");
	break;
}
}while(choice!=7);
}
}
class Student
{
int id;
String name;
String branch;

}