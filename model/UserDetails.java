package model;

public class UserDetails {
    private String userName;
    private String dob;
    private long phone;
    private String password;
    private final TransactionRepository txnStore;

    public UserDetails(String userName, String dob, long phone, String password,
                       TransactionRepository txnStore) {
        this.userName = userName;
        this.dob = dob;
        this.phone = phone;
        this.password = password;
        this.txnStore = (txnStore==null)? new TransactionStore():txnStore;
    }

    public String getName() { return userName;}
    public String getDob() {return dob;}
    public long getPhone() {return phone;}
    public String getPassword() {return password;}
    public TransactionRepository getTxnStore() { return txnStore; }

    public void setName(String name) throws Exception {
        if (name==null || name.isBlank()){
            throw new Exception("No name typed");
        }
        else{
            userName=name;
            System.out.println("User Name : "+userName);
        }
          
    }

    public void setDob(String dob) throws Exception {
        if (dob==null || dob.isBlank()){
            throw new Exception("No DOB entered");
        }
        else{
            this.dob=dob;
            System.out.println("DOB : "+ this.dob);
        }         
    }

    public void setPhone(long phone) throws Exception {
        if (phone <= 0) {
            throw new Exception("Invalid phone number");
        }
        this.phone = phone;
    }

    public void setPassword(String password) throws Exception {
        if (password == null || password.length() < 8 || password.length() > 14) {
            throw new Exception("Password must be between 8 and 14 characters long");
        }
        this.password = password;
    }
}
                
