import java.util.ArrayList;
import java.util.Scanner;

enum Roles{
    Admin, User
}

class User{
    private String name;
    private String email;
    private Roles role;
    User(String name, String email, Roles role){
        this.name = name;
        this.email = email;
        this.role = role;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Roles getRole(){
        return role;
    }
}

class UserManager{
    private final ArrayList<User> users = new ArrayList<>();

    public void addUser(User user){
        users.add(user);
        System.out.println("Пользователь добавлен!");
    }
    public void removeUser(User user){
        users.remove(user);
        System.out.println("Пользователь удален!");
    }
    public void updateUser(Scanner sc){
        System.out.print("Имя пользователя - ");
        String name = sc.nextLine();
        for (User u : users) {
            if (name.equals(u.getName())) {
                System.out.print("Что изменить? - ");
                String update = sc.nextLine();
                switch (update) {
                    case "email":
                        System.out.print("Введите новый email - ");
                        String email = sc.nextLine();
                        u.setEmail(email);
                        return;
                    case "name":
                        System.out.print("Введите новое имя - ");
                        String name1 = sc.nextLine();
                        u.setName(name1);
                        return;
                    default:
                        System.out.println("Неизвестное поле");
                        return;
                }
            }
        }
    }

    public void printUsers() {
        for (User u : users){
            System.out.println("Имя: " + u.getName() +"\nПочта: " + u.getEmail() + "\nРоль: " + u.getRole() + "\n");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserManager manager = new UserManager();
        User user1 = new User("Абдульазиз", "aziz.aziz@mail.ru", Roles.Admin);
        User user2 = new User("Юрий", "yuri.yuri@gmail.com", Roles.User);
        User user3 = new User("Альфред", "alfred.alfred@inbox.ru", Roles.User);

        manager.addUser(user1);
        manager.addUser(user2);
        manager.addUser(user3);
        manager.printUsers();
        manager.updateUser(sc);
        manager.removeUser(user2);
        manager.printUsers();
    }
}