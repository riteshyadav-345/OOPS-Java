class Employee{
    private int empNo;
    private String empName;
    private int empBasic;

    Employee(int empNo,String empName,int empBasic ){
        this.empNo=empNo;
         this.empName=empName;
          this.empBasic=empBasic;

    }

    public int getEmpNo() {
        return empNo;
    }
    public String getEmpName() {
        return empName;
    }
    public int getEmpBasic() {
        return empBasic;
    }
}


public class Emp {
    public static void main(String[] args) {
        Employee e = new Employee(1,"Alice",10000);
        System.out.println("Employee Number: "+e.getEmpNo());
        System.out.println("Employee Number: "+e.getEmpName());
        System.out.println("Employee Number: "+e.getEmpBasic());
       
    }
}
