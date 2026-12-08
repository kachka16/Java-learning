public class Encapsulation {
    public static void main(String[] arg){
        User user = new User();
        user.setName("Maria");
        user.setAge(78);
        user.setEmail("email@gmail.com");
        System.out.println(user.getName() + "\n" + user.getAge() + "\n" + user.getEmail());
    }
}

class User{
    private String username;
    private int age;
    private String email;

    public void setName(String userName){
        if(userName.isEmpty()){
            System.out.println("Введіть ім'я!");
        }
        username = userName;
    }
    public String getName(){
        return username;
    }
    public void setAge(int userAge){
        if(userAge < 0 || userAge > 120){
            System.out.println("Невірний вік!");
        }
        age = userAge;
    }
    public int getAge(){
        return age;
    }

    public void setEmail(String userEmail){
        if(userEmail.isEmpty()){
            System.out.println("Введіть електрону пошту!");
        }
        email = userEmail;
    }
    public String getEmail(){
        return email;
    }
}