package bdf;

public class Main {

    public static void main(String[] args) {

        DonorManager manager = new DonorManager();

        DonorTablePanel table = new DonorTablePanel(manager);
        new RegistrationPanel(manager, table);

        new SearchPanel(manager);

    }
}
 
