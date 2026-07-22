package LESSON_11.info_checker;

public class Main {
    public static void main(String[] args) {
        DataCheck <String>  dtcheck = (str)->!str.isEmpty();
        System.out.println(dtcheck.check("test"));
        System.out.println(dtcheck.check(""));

        DataCheck <Integer>  dtchec = (num)->num>0;
        System.out.println(dtchec.check(1));
        System.out.println(dtchec.check(-5));


    }

}
