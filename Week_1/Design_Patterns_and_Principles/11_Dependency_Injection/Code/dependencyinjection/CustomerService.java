package dependencyinjection;

public class CustomerService {

    private CustomerRepository repository;

    // Constructor Injection
    public CustomerService(CustomerRepository repository) {

        this.repository = repository;

    }

    public void displayCustomer() {

        System.out.println("Customer Name : " + repository.findCustomer());

    }

}