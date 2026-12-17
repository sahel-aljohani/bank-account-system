import java.util.Date;

/**
 * Base bank account: ID, balance, creation date, deposit and withdraw.
 */
public class Account {
	private int id = 0;
	private double balance = 0;
	private Date dateCreated;

	public Account(){
	this.dateCreated = new Date();
	}

	public Account(int id, double initialBalance){
		this.id = id;
		this.balance = initialBalance;
		this.dateCreated = new Date();
	}

	public void setId(int id){
		this.id = id;
	}

	public int getId(){
		return this.id;
	}

	public void setBalance(double balance){
		this.balance = balance;
	}

	public double getBalance(){
		return this.balance;
	}

	public Date getDateCreated(){
		return this.dateCreated;
	}

	// No balance check here; subclasses add their own rules
	public void withdraw(double takeMoney){
		this.balance = this.balance - takeMoney;
	}

	public void deposit(double addMoney){
		this.balance = this.balance + addMoney;
	}

	@Override
	public String toString() {
		return "This is an account";
	}
}
