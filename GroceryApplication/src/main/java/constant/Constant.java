package constant;

public class Constant {
	

	public static final String CONFIGFILE = System.getProperty("user.dir")+ "\\src\\main\\resources\\config.properties";
	public static final String TESTDATA = System.getProperty("user.dir") + "\\src\\test\\resources\\GroceryProjectExcel.xlsx";
	public static final String ERROR_MESSAGE_FOR_VALID_CREDENTIAL= "User is unable to login with valid credentials";
    public static final String ERROR_MESSAGE_FOR_INVALID_CREDENTIAL = "User is able to login with invalid credentials";
    public static final String ERROR_MESSAGE_FOR_INVALID_USERNAME_CREDENTIAL="User is able to login with invalid username";
    public static final String ERROR_MESSAGE_FOR_INVALID_PASSWORD_CREDENTIAL="User is able to login with invalid username";
    
    public static final String ERROR_MESSAGE_FOR_LOGOUT = "User is unable to logout";
   
    public static final String ERROR_MESSAGE_FOR_DELIVERY_PAGE  ="Unable to create new delivery boy details";
    public static final String ERROR_MESSAGE_FOR_DELIVERY_SEARCH  ="Unable to search delivery boy details";
    
    public static final String ERROR_MESSAGE_FOR_MANAGE_PAGE ="Unable to add data to ManagePage";
    public static final String ERROR_MESSAGE_FOR_MANAGE_PAGE_SEARCH ="Unable to search data from ManagePage";
    
    public static final String ERROR_MESSAGE_FOR_USER="unable to create the new user";
    public static final String ERROR_MESSAGE_FOR_USER_SEARCH="Unable to search user data";
   
    
}
