class Person {
    protected String name;
    protected int age;

    public void setPersonDetails(String n, int a) {
        name = n;
        age = a;
    }
}

class Employee extends Person {
    int empId;

    void setEmpId(int empId) {
        this.empId = empId;
    }
}

class Manager extends Employee {
    int teamSize;

    void setTeamSize(int teamSize) {
        this.teamSize = teamSize;
    }

    void display() {
        System.out.println(name + " " + age + " " + empId + " " + teamSize);
    }
}