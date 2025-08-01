import java.util.*; 
class Person{
    int age; 
    double weight; 
    double height;
    String DOB;
    Person(int a,int w ,int h,String DOB){ 
    age=a;
    weight=w; height=h; 
    this.DOB=DOB;
    }
    void display(){
        System.out.println("Age :"+age); 
        System.out.println("Weight :"+weight); 
        System.out.println("Height :"+height); 
        System.out.println("DOB :"+DOB);
    }
    }
    
    
    
    
    class Employee extends Person{ 
    int salary;
    String DOJ;
    int experience;
    Employee(int a,int w,int h,String DOB,int sal,String DOJ,int exp){ 
        super(a,w,h,DOB);
        this.DOJ=DOJ; salary=sal; 
        experience=exp;
    }
    void display(){
        System.out.println("Age :"+age); 
        System.out.println("Weight :"+weight);
        System.out.println("Height :"+height); 
        System.out.println("DOB :"+DOB); 
        System.out.println("salary :"+salary); 
        System.out.println("DOJ :"+DOJ); 
        System.out.println("Experience :"+experience);
    }
    
}
class Technician extends Employee{
    Technician(int a,int w,int h,String DOB,int sal,String DOJ,int exp){ 
        super(a,w,h,DOB,sal,DOJ,exp);
    
    }
    void display(){ 
        System.out.println("Age :"+age);
        System.out.println("Weight :"+weight); 
        System.out.println("Height :"+height); 
        System.out.println("DOB :"+DOB); 
        System.out.println("salary :"+salary); 
        System.out.println("DOJ :"+DOJ); 
        System.out.println("Experience :"+experience);
    }
     
    }
    
    
    class Professor extends Employee{ 
        List<String> course=new LinkedList<>();;
        List<String> listOfAdvisee=new LinkedList<>(); 
        Scanner sc=new Scanner(System.in);
        Professor(int a,int w,int h,String DOB,int sal,String DOJ,int exp){ 
            super(a,w,h,DOB,sal,DOJ,exp);
        }
        public void AddDetails(){
            System.out.println("Add Course"); 
            String cname=sc.next(); 
            System.out.println("Enter advisee"); 
            String ad=sc.next(); 
            course.add(cname); 
            System.out.println("Course added");
            listOfAdvisee.add(ad);
            System.out.println("Advisee added");
    }
    
    
    public void removeDetails(String c,String a){ 
        for(int i=0;i<course.size();i++){
            if(course.get(i).equals(c)){ 
            course.remove(i);
         }
     
    }
    
    
    for(int i=0;i<listOfAdvisee.size();i++){ 
        if(listOfAdvisee.get(i).equals(a)) 
        listOfAdvisee.remove(i);
    
    }
    
    
    }
    
    
    void display(){ 
        System.out.println("Age :"+age);
        System.out.println("Weight :"+weight); 
        System.out.println("Height :"+height); 
        System.out.println("DOB :"+DOB); 
        System.out.println("salary :"+salary); 
        System.out.println("DOJ :"+DOJ); 
        System.out.println("Experience :"+experience); 
        System.out.println("Course enrolled");
        for(int i=0;i<course.size();i++){ 
            System.out.println(course.get(i));
        }
        System.out.println("List Of Advisee"); for(int i=0;i<listOfAdvisee.size();i++){
        System.out.println(listOfAdvisee.get(i));
        }
    }
     
}
    
    
class Student extends Person{ 
    int rollNo;
    List<String> listOfSubjects=new LinkedList<>(); 
    List<Integer> marks=new LinkedList<>(); 
    Student(int a,int w,int h,String DOB,int roll){
    super(a,w,h,DOB);
    Scanner sc=new Scanner(System.in);
    rollNo=roll;
    System.out.println("Enter the number of subjects"); 
    int n=sc.nextInt();
    for(int i=0;i<n;i++){
        System.out.println("Enter the subject name and its marks"); String name=sc.next();
        int subMarks=sc.nextInt(); 
        listOfSubjects.add(name); 
        marks.add(subMarks);
    }
    }
    public double cal_Grade(){
     
    double sum=0; 
    for(int it:marks){ 
        sum+=it;
    }
    return sum/marks.size();
    }
    void display(){
    System.out.println("Age :"+age); 
    System.out.println("Weight :"+weight); 
    System.out.println("Height :"+height); 
    System.out.println("DOB :"+DOB); 
    System.out.println("ROll Number :"+rollNo); 
    System.out.println("Subjects	Marks"); 
    for(int i=0;i<listOfSubjects.size();i++){
        System.out.println(listOfSubjects.get(i)+" "+marks.get(i));
    }
    System.out.println("Grade :"+this.cal_Grade());
    }
    
}
    
    
class Main{
    public static void main(String args[]){
    System.out.println("Details of a Person object`");
    Person p=new Person(20,60,165,"15/08/2005");
    p.display();
    System.out.println("Details of Employee");
    Employee e=new Employee(45, 65, 165, "30/3/2001", 80000, "21/5/2022", 3);
    e.display();
    System.out.println("Details of Technician object");
    Technician t=new Technician(35, 170, 170, "19/9/1990", 40000, "14/8/2006", 19);
    t.display();

    System.out.println("Details of Professor");
    
    Professor prof=new Professor(56, 175, 168, "16/11/1988", 90000, "15/8/2005", 20);
    prof.AddDetails();
    prof.display();
    Student s=new Student(16, 57, 165,"15/8/2005" , 1055);
    s.display();    
    }
    
}
    
    
    
