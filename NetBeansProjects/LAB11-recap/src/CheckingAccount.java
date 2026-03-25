public class CheckingAccount extends Account {
    private double credit;



    public CheckingAccount() {

        super(0, "");

        this.credit = 0;

    }



    public CheckingAccount(double balance, String name, double credit) {

        super(balance, name);

        this.credit = credit;

    }



    // Setter

    public void setCredit(double credit) {

        if (credit > 0) {

            this.credit = credit;

        } else {

            System.out.println("Input number must be a positive integer.");

        }

    }



    // Getter

    public double getCredit() {

        return credit;

    }





    @Override

    public String toString() {

        return "The " + name + " account has " + balance + " baht and " + credit + " credits.";

    }
}