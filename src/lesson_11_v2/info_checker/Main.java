package lesson_11_v2.info_checker;

public class Main {
    public static void main(String[] args) {
        DataCheck<String> dtcheck = (str )->!str.isEmpty();
        DataCheck<Integer>   dtchec = (num)->num>0;
        System.out.println(dtchec.check(1));
        System.out.println(dtchec.check(-5));


    }

}
