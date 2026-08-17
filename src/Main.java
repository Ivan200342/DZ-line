//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задфние N 1");
        String firstName = ("Ivan ");
        String middleName = ("Ivanovich ");
        String lastName = ("Ivanov ");
        String fullName = (lastName + firstName + middleName);
        System.out.println("Ф. И. О. сотрудника — " + fullName);
        System.out.println("Задание N 2");
        String uppercase = fullName.toUpperCase();
        System.out.println("Данные Ф. И. О. сотрудника для заполнения отчета — " + uppercase);
        System.out.println("Задание N 3");
        fullName = fullName.replace("Ivanov Ivan Ivanovich", "Иванов Семён Семёнович");
        fullName = fullName.replace('ё', 'е');
        String newFullName = String.format("Данные Ф. И. О. сотрудника — %s", fullName);
        System.out.println(newFullName);
    }
}