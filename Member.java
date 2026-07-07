package library;

public class Member {

    private int memberId;
    private String memberName;
    private String phoneNumber;

   
    public Member(int memberId, String memberName, String phoneNumber) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.phoneNumber = phoneNumber;
    }

    
    public int getMemberId() {
        return memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

   
    public void displayMember() {
        System.out.println("-----------------------------------");
        System.out.println("Member ID   : " + memberId);
        System.out.println("Member Name : " + memberName);
        System.out.println("Phone No    : " + phoneNumber);
        System.out.println("-----------------------------------");
    }
}