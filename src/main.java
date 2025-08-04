public class main {
    public static void main(String[] args) {
        Employee e=new Employee();

        e.setEmpName("Sanat Mahajan");
        e.setEmpAddress("Kormangala");
        e.setEmpDesignation("Senior Software Developer");
        e.setEmpSalary(100000);
        e.setEmpDOB("05/03/2003");
//        for(int i=0;i<5;i++) {
//            System.out.println(e.toString());
//        }
        int n=5;
        int i=0;
        while ( i<n){
            System.out.println(e.toString());
            i++;
        }
    }
}
