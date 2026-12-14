
package model;

public class Donor extends Person {

    private String donorId;
    private String bloodGroup;
    private String city;

    public Donor(String donorId, String name,
            int age, String phone,
            String bloodGroup, String city) {

        super(name, age, phone);

        this.donorId = donorId;
        this.bloodGroup = bloodGroup;
        this.city = city;
    }

    public String getDonorId() {
        return donorId;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getCity() {
        return city;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public void displayDetails() {

        System.out.println("Donor ID: " + donorId);
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Phone: " + getPhone());
        System.out.println("Blood Group: " + bloodGroup);
        System.out.println("City: " + city);
    }
}
