public class EmployeeController {
    private Employee e;
    private EmployeeView ev;

    public EmployeeController(Employee employee, EmployeeView view) {
        this.e = employee;
        this.ev = view;
    }

    public void setEmployeeName(String name) { e.setName(name); }
    public String getEmployeeName() { return e.getName(); }

    public void setEmployeeEmail(String email) { e.setEmail(email); }
    public String getEmployeeEmail() { return e.getEmail(); }

    public void setEmployeeId(int id) { e.setId(id); }
    public int getEmployeeId() { return e.getId(); }

    public void updateView() {
        ev.printEmployeeDetails(e);
    }
}