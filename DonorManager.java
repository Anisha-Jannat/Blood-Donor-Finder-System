
package bdf;

public class DonorManager {

    Donor[] donors = new Donor[100];

    int count = 0;

    public void addDonor(Donor d) {

        if (count < 100) {

            donors[count] = d;

            count++;

        }

    }

    public void displayDonors() {

        for (int i = 0; i < count; i++) {

            System.out.println(donors[i].getName());

            System.out.println(donors[i].getPhone());

            System.out.println(donors[i].getAddress());

            System.out.println(donors[i].getBloodGroup());

        }

    }

    public String searchDonor(String bloodGroup) {

        String result = "";

        for (int i = 0; i < count; i++) {

            if (donors[i].getBloodGroup().equals(bloodGroup)) {

                result = result + "Name: " + donors[i].getName() + "\n";

                result = result + "Phone: " + donors[i].getPhone() + "\n";

                result = result + "Address: " + donors[i].getAddress() + "\n\n";

            }

        }

        if (result.equals("")) {

            return "No donor found";

        }

        return result;

    }

}
