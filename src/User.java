
public abstract class User {
    private String name;
    private String PhoneNumber;
    private String email;
    private String dateOfBirth;
    private int age;

    public User(String name, int age, String phoneNumber, String email, String dateOfBirth) {
        this.name = name;
        this.age = age;
        this.PhoneNumber = phoneNumber;
        this.email = email;
        this.dateOfBirth = dateOfBirth;
    }

    // get
    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return PhoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }

    // set
    public void setName(String name) {
        this.name = name;
    }

    public void setPhoneNumber(String phoneNumber) {
            this.PhoneNumber = phoneNumber;l
        }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public void CalculateAge() {
        age = 2024 - Integer.parseInt(dateOfBirth.substring(dateOfBirth.length() - 4));
    }

    public void updateProfile(String name, String phoneNumber, String email, String dateOfBirth) {
        setName(name);
        setPhoneNumber(phoneNumber);
        setEmail(email);
        setDateOfBirth(dateOfBirth);
        CalculateAge();
        System.out.println("Profile updated successfully!");

    }

    public void viewProfile() {
        System.out.println("Name: " + name);
        System.out.println("Phone Number: " + PhoneNumber);
        System.out.println("Email: " + email);
        System.out.println("Date of Birth: " + dateOfBirth);
        System.out.println("Age: " + age);
    }
}
