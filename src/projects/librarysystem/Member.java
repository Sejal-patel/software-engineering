public class Member extends User {
    
    private int borrowedBooksCount;
    private final static int MAX_BORROW_LIMIT = 5;

    public Member() {
        super();
        this.borrowedBooksCount = 0;
    }

    public Member(String name, String contactInfo) {
        super(name, contactInfo);
        this.borrowedBooksCount = 0;
    }

    public Member(User otherMember) {
        this(otherMember.getName(), otherMember.getContactInfo());
        this.borrowedBooksCount = 0;
    }


    @Override
    public void displayDashboard() {
        System.out.println("Member Dashboard");
        System.out.println("Borrowed Books Count: " + borrowedBooksCount);
    }

    @Override
    public boolean canBorrowBooks() {

        return borrowedBooksCount < MAX_BORROW_LIMIT;
    }


}
