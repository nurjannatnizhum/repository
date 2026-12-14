
package service;

import java.util.ArrayList;
import model.Donor;

public class BloodBankService {

    private ArrayList<Donor> donors = new ArrayList<>();

    public void addDonor(Donor donor) {
        donors.add(donor);
    }

    public ArrayList<Donor> getAllDonors() {
        return donors;
    }

    public Donor searchDonor(String id) {
        for (Donor donor : donors) {
            if (donor.getDonorId().equalsIgnoreCase(id)) {
                return donor;
            }
        }
        return null;
    }

    public boolean deleteDonor(String id) {
        Donor donor = searchDonor(id);

        if (donor != null) {
            donors.remove(donor);
            return true;
        }

        return false;
    }

    public boolean updateDonor(String id, String name,
            int age, String phone, String bloodGroup, String city) {

        Donor donor = searchDonor(id);

        if (donor != null) {
            donor.setName(name);
            donor.setAge(age);
            donor.setPhone(phone);
            donor.setBloodGroup(bloodGroup);
            donor.setCity(city);

            return true;
        }

        return false;
    }
}
