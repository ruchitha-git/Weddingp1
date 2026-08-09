package teamwedding.Weddingp1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import teamwedding.Weddingp1.Repositotary.*;

@SpringBootApplication
public class Weddingp1Application  implements CommandLineRunner {
	@Autowired
	private Users11Repo usersRepo;

	@Autowired
	private ThemesRepo themesRepo;

	@Autowired
	private WeddingRepo weddingRepo;

	@Autowired
	private VendorRepo vendorRepo;

	@Autowired
	private FoodRepositry foodRepositry;

	@Autowired
	private BudgetRepositry budgetRepositry;

	@Autowired
	private GuestRepo guestRepo;

	@Autowired
	private FeedbackRepo feedbackRepo;
	@Autowired
	private Expenserepo expenserepo;

	@Autowired
	private Bookingrepo bookingrepo;

	public static void main(String[] args) {
		SpringApplication.run(Weddingp1Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
//users
		/*Users user = new Users();
		user.setName("Raja Kumar");
		user.setEmail("raja@gmail.com");
		user.setPassword("Raja@123");
		user.setPhonenum(9876543210L);
		user.setRole("CUSTOMER");
		user.setCreatedAt(LocalDateTime.now());
		usersRepo.save(user);

		// THEMES
		Themes theme = new Themes();
		theme.setThemename("Royal Wedding");
		theme.setThemecategory("Traditional");
		theme.setEstimation_cost(200000);
		themesRepo.save(theme);


		// WEDDING
		Wedding wedding = new Wedding();
		wedding.setBride_name("Anu");
		wedding.setGroom_name("Ajay");
		wedding.setWedding_date("2026-12-10");
		wedding.setLocation("Bengaluru");
		wedding.setTotal_budget(1000000L);
		wedding.setVenue_cost(350000.0);
		wedding.setDecoration_cost(150000.0);
		wedding.setPhotography_cost(100000.0);
		wedding.setOther_cost(50000.0);
		wedding.setThemes(theme);
		wedding.setUsers(user);
		weddingRepo.save(wedding);


		// VENDOR
		Vendor vendor = new Vendor();
		vendor.setVendorname("Royal Caterers");
		vendor.setVendorcategory("Catering");
		vendor.setVendorcity("Bengaluru");
		vendor.setVendorcontact(9876543211L);
		vendor.setVendortrust_score(95);
		vendor.setVendoravailability("Available");
		vendor.setVendorbackup("Available");
		vendor.setVendorstatus("Active");
		vendorRepo.save(vendor);

		// GUEST
		Guests guest = new Guests();
		guest.setGuest_name("Priya Sharma");
		guest.setPhone_num(9123456789L);
		guest.setQR_CODE("QR123456");
		guest.setAttend_status("Confirmed");
		guest.setSeat_num("A12");
		guest.setWedding(wedding);
		guestRepo.save(guest);


		// FEEDBACK
		Feedback feedback = new Feedback();
		feedback.setRating("5");
		feedback.setComments("Excellent Wedding");
		feedback.setSentiment_results("Positive");
		feedback.setGuests(guest);
		feedbackRepo.save(feedback);

		// EXPENSE
		Expenses expense = new Expenses();
		expense.setCategory("Decoration");
		expense.setAmount(150000);
		expense.setExpensedate(new java.util.Date());
		expense.setPaymentstatus("Paid");
		expense.setWedding(wedding);
		expenserepo.save(expense);

		// BOOKING
		Bookings booking = new Bookings();
		booking.setBookingdate(new java.util.Date());
		booking.setAmount(50000);
		booking.setStatus("Booked");
		booking.setWedding(wedding);
		booking.setVendor(vendor);
		bookingrepo.save(booking);


		//Food
		Food food = new Food();
		food.setQuest_count(300);
		food.setVeg_count(180L);
		food.setNon_veg_count(120L);
		food.setVeg_plate_cost(450L);
		food.setNon_veg_plate_cost(650L);
		food.setEstimated_food_cost(50000L);
		food.setWedding(wedding);
		foodRepositry.save(food);

		//Budget
		Budget budget = new Budget();

		budget.setTotal_budget(800000.0);
		budget.setPredicated_expense(800000.0);
		budget.setSavings_suggestion("No Savings");
		budget.setBudget_status("Budget Limit Reached");
		budget.setWedding(wedding);

		budgetRepositry.save(budget);



	}*/
	}
}

