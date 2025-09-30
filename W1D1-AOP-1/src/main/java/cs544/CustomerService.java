package cs544;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerService implements ICustomerService {
	@Autowired
	private IEmailSender emailSender;
	@Autowired
	private ICustomerDAO customerDAO;

	public void addCustomer(String name, String email, String street,
			String city, String zip) {
//		System.out.println("CustomerService: adding customer "+name);
		Customer customer = new Customer(name, email);
		Address address = new Address(street, city, zip);
		customer.setAddress(address);
		customerDAO.save(customer);
		emailSender.sendEmail(email, "Welcome " + name + " as a new customer");
	}
}
