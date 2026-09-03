
//general class for splitting expenses
class SplitExpense {
   
}



class User {
    String userName;
    String userId;

    User(String userName) {
        this.userName = userName;
        this.userId = userName + Math.random();
    }
}


abstract class Split {
    protected User user;
    protected double amount;

    public Split(User user, double amount) {
        this.user = user;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getAmount() {
        return amount; 
    }

    public User getUser() {
        return user;
    }
}


class EqualSplit extends Split {
    public EqualSplit(User user){
        super(user);
    } 
}

class ExactSplit extends Split {
    public ExactSplit(User user, double amount) {
        super(user);
        this.amount = amount;
    }

}


class PercentageSplit extends Splits {
    protected double percentage;

    public PercentageSplit(User user, double percentage) {
        super(user);
        this.percentage = percentage;
    }
    
    public double getPercentage() {
        return percentage;
    }
}


class Expense {
    
}