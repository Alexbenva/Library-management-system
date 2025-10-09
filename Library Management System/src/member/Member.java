package member;

public class Member {
    private String memberId;
    private String name;
    private String department;
    private String email;

    // Constructor
    public Member(String memberId, String name, String department, String email) {
        this.memberId = memberId;
        this.name = name;
        this.department = department;
        this.email = email;
    }

    // Getters and Setters
    public String getMemberId() { return memberId; }
    public void setMemberId(String memberId) { this.memberId = memberId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return "Member [ID=" + memberId + ", Name=" + name + ", Department=" + department + ", Email=" + email + "]";
    }
}
