public abstract class User {
    private String userId;
    private String name;
    private String contactInfo;
    private static int totalUsers = 0;
    private static int idCounter = 0;

    public User() {
        System.out.println("Default constructor - User created");
        userId = generateUserId();
        totalUsers++;
    }

    public User(String name, String contactInfo) {
        this();
        this.name = name;
        this.contactInfo = contactInfo;
    }

    public User(User otherUser) {
        this.userId = otherUser.userId;
        this.name = otherUser.name;
        this.contactInfo = otherUser.contactInfo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public String getUserId() {
        return userId;
    }

    private final String generateUserId() {
        return String.valueOf(idCounter++);
    }

    public static int getTotalUsers(){
        return totalUsers;
    }

    public abstract void displayDashboard();

    public abstract boolean canBorrowBooks();
    
}