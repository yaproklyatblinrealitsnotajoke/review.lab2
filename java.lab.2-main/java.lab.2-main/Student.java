public class Student {
    private String name;
    private int[] grade;//имена переменных заменены на более инфрормативные

    public Student(String name, int[] grade){
        this.name = name;//добавлены пробелы между =
        this.grade = grade.clone();//добавлены пробелы между =
    }

    public Student(String name{
        int[] a = { };
        this.name = name;//добавлены пробелы между =
        this.grade = a;//добавлены пробелы между =
    }

    public int[] getO() {
        return grade.clone();
    }

    public void setO(int[] o) {
        this.grade=grade.clone();
    }

    public double averageScore() {//добавлен пробел перед { и имена переменных заменены на более инфрормативные
        int i = 0;//добавлены пробелы между =
        int sum = 0;
        for (int contact : grade) {//добавлен пробел перед { и перед :
            sum += contact;
            i++;
        }
        if (i == 0)//добавлен пробелы между == и после if
            return 0;
        else
            return sum/i;
    }

    public String isExcellentStudent() {//добавлен пробел перед { и имена переменных заменены на более инфрормативные
        if (averageScore() == 5)//добавлен пробелы между ==
            return "Отличник";
        else
            return "Не Отличник";
    }

    public String toString() {//добавлен пробел перед {
        String list = "";
        for (int contact : grade){//добавлен пробел перед :
            list += contact + " ";
        }


        return name + ":" + list;

    }
}
