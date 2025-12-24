package model;

public class EmployeeModel {

    private int id;
    private String name;
    private String dept;
    private String design;
    private double salary;
    private String salaryBand;

    public EmployeeModel() {}

    public EmployeeModel(int id, String name, String dept,
                         String design, double salary) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.design = design;
        setSalary(salary);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDept() { return dept; }
    public void setDept(String dept) { this.dept = dept; }

    public String getDesign() { return design; }
    public void setDesign(String design) { this.design = design; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) {
        this.salary = salary;
        this.salaryBand = calculateSalaryBand(salary);
    }

    public String getSalaryBand() { return salaryBand; }

    private String calculateSalaryBand(double salary) {
        if (salary < 30000) return "Low";
        else if (salary <= 70000) return "Medium";
        else return "High";
    }
}
