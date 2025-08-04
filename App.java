import java.util.Scanner;

class App{

	// constants
	static final int MAX_CUSTOMERS = 100;
	static final int MAX_PRODUCTS = 100;
	static final int MAX_ORDERS = 200;
	static final int MAX_ORDER_DETAILS = 100;

	// customer arrays
	static int[] customerIds = new int[MAX_CUSTOMERS];
	static String[] customerNames = new String[MAX_CUSTOMERS];
	static String[] customerAddresses = new String[MAX_CUSTOMERS];
	static double[] customerSalaries = new double[MAX_CUSTOMERS];
	static int customerCount = 0;

	// product arrays
	static String[] productCodes = new String[MAX_PRODUCTS];
	static String[] productDescriptions = new String[MAX_PRODUCTS];
	static double[] productUnitPrices = new double[MAX_PRODUCTS];
	static int[] qtyOnHand = new int[MAX_PRODUCTS];
	static int productCount = 0;

	// order arrays
	static int[] orderIds = new int[MAX_ORDERS];
	static String[] orderDates = new String[MAX_ORDERS];
	static double[] orderAmounts = new double[MAX_ORDERS];
	static int[] orderCustomerIds = new int[MAX_PRODUCTS];
	static int orderCount = 0;

	// order details arrays
	static int[] detailsOrderIds = new int[MAX_ORDER_DETAILS];
	static String[] detailsProductCodes = new String[MAX_ORDER_DETAILS];
	static String[] detailsDates = new String[MAX_ORDER_DETAILS];
	static int[] detailsQtys = new int[MAX_ORDER_DETAILS];
	static double[] detailUnitPrices = new double[MAX_ORDER_DETAILS];
	static int orderDetailCount = 0;

	static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args){
		initializeSampleData();	
	}

	// Initialize sample data
	public static void initializeSampleData(){
		// Sample customers
		customerIds[0] = 1; customerNames[0] = "Kamal Silva"; customerAddresses[0] = "Colombo"; customerSalaries[0] = 25000;
		customerIds[1] = 2; customerNames[1] = "Jagath Kumara"; customerAddresses[1] = "Kaluthara"; customerSalaries[1] = 50000;
		customerIds[2] = 3; customerNames[2] = "Nihal Bandara"; customerAddresses[2] = "Kandy"; customerSalaries[2] = 45000;
	
		// sample products
		productCodes[0] = "P001"; productDescriptions[0] = "Laptop"; productUnitPrices[0] = 12000; qtyOnHand[0] = 20;
		productCodes[1] = "P002"; productDescriptions[1] = "Mobile Phone"; productUnitPrices[1] = 5000; qtyOnHand[1] = 50;
		productCodes[2] = "P003"; productDescriptions[2] = "Tablet"; productUnitPrices[2] = 8000; qtyOnHand[2] = 30;
		productCodes[3] = "P004"; productDescriptions[3] = "Smart Watch"; productUnitPrices[3] = 3000; qtyOnHand[3] = 40;
		productCodes[4] = "P005"; productDescriptions[4] = "Headphones"; productUnitPrices[4] = 1500; qtyOnHand[4] = 100;
	
		System.out.println("Sample data initialized successfully.");
		System.out.println("3 Customers and 5 products have been added to the system.");
	
	}

}