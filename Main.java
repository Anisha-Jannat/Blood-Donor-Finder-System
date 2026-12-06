
package bdf;

public class Main {

    public static void main(String[] args) {

        DonorManager manager = new DonorManager();

        DonorTablePanel table = new DonorTablePanel(manager);

        RegistrationPanel registration = new RegistrationPanel(manager, table);

        SearchPanel search = new SearchPanel(manager);

        
        registration.setLocation(225, 30);

        
        table.setLocation(100, 330);

    
        search.setLocation(500, 330);
    }
}
