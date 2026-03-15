//TIP Для <b>запуска</b> кода нажмите <shortcut actionId="Run"/> или
// щелкните значок <icon src="AllIcons.Actions.Execute"/> в боковой области.
public class Main {
    public static void main(String[] args) {

        System.out.println("Задача 1");
        String firstName = " Ivan ";
        String middleName = " Ivanovich ";
        String lastName = " Ivanov ";
        String fullName = lastName + firstName + middleName;
        System.out.println("Ф. И. О. сотрудника — " + fullName + "\n");

        System.out.println("Задача 2");
        System.out.println("Данные Ф. И. О. сотрудника для заполнения отчета — " + fullName.toUpperCase() + "\n");

        System.out.println("Задача 3");
        String newFullName = " Иванов Семён Семёнович ";
        newFullName = newFullName.replace("ё", "е");
        System.out.println("Данные Ф. И. О. сотрудника — "  + newFullName);
    }
}