public class Emp extends Person{
    private int empId;
    private String designation;
    private float salary;

    public Emp(String name, int age , Address address, int empId, String designation, float salary) {
        super(name,age,address);
        this.empId = empId;
        this.designation = designation;
        this.salary = salary;

    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public float getSalary() {
        return salary;
    }

    public void setSalary(float salary) {
        this.salary = salary;
    }
    void onLeave(){
        System.out.println(getName()+" On leave");
    }

    @Override
    public String toString() {
        return "Employee : {" +
                super.toString()+
                ", empId=" + empId +
                ", designation='" + designation + '\'' +
                ", salary=" + salary +
                "} " ;
    }
}
