package Util;

public class Employee implements  Cloneable{
    String deptName;
    Long EmployeeId;
    Birthday bday;

    public Employee() {
    }

    public Employee(String deptName, Long employeeId, Birthday bday) {
        this.deptName = deptName;
        EmployeeId = employeeId;
        this.bday = bday;
    }

    public Object clone()
    {
        return new Employee(this.deptName,this.getEmployeeId(),this.getBday());
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public Long getEmployeeId() {
        return EmployeeId;
    }

    public void setEmployeeId(Long employeeId) {
        EmployeeId = employeeId;
    }

    public Birthday getBday() {
        return bday;
    }

    public void setBday(Birthday bday) {
        this.bday = bday;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "deptName='" + deptName + '\'' +
                ", EmployeeId=" + EmployeeId +
                ", bday=" + bday +
                '}';
    }
}