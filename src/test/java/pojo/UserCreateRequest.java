package pojo;

public class UserCreateRequest {
    private String name;
    private String job;

    public UserCreateRequest() {}
    public UserCreateRequest(String name, String job) {
        this.name = name; this.job = job;
    }
    public String getName() { return name; }
    public String getJob()  { return job; }
    public void setName(String name) { this.name = name; }
    public void setJob(String job) { this.job = job; }
}
