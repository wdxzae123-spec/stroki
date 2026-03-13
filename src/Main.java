
public static void main(String[] args) {
    {
        System.out.println("Задача1");
        String firstName = "Ivan";
        String middleName = "Ivanovich";
        String lastName = "Ivanov";
        String fullName = lastName + " " + firstName + " " + middleName;
        System.out.println("Ф. И. О. сотрудника — " + fullName);
    }
    {
        System.out.println("Задача2");
        String fullName = "Ivanov Ivan Ivanovich";
        String upperCaseFullName = fullName.toUpperCase();
        System.out.println("Данные Ф. И. О. сотрудника для заполнения отчета — " + upperCaseFullName);
    }
    {
        System.out.println("Задача3");
        String fullName = "Иванов Семён Семёнович";
        String correctedFullName = fullName.replace('ё', 'е');
        System.out.println("Данные Ф. И. О. сотрудника — " + correctedFullName);
    }
}