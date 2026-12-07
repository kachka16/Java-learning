public class MethodParameters {
    public static void main(String[] args) {
        BankAccount bankAccount =new BankAccount();
        bankAccount.balance = 1000;
        bankAccount.owner = "Артем";
        System.out.println("Ім'я: " + bankAccount.owner +"\nБаланс: " + bankAccount.balance);
        bankAccount.transfer(350,"Іван");
        System.out.println("Ім'я: " + bankAccount.owner +"\nБаланс: " + bankAccount.balance);
    }
}
class BankAccount{
    String owner;
    double balance;
    void transfer(double amount, String recipient){
        if(amount <=0){
            return;
        }
        else if(balance >=amount){
            balance-=amount;
            System.out.println("Переказ успішний");
        }
        else{
            System.out.println("Невистачає грошей");
        }
    }
}