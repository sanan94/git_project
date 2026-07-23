package lesson_11_v2.info_checker;

public class Main {
    public static void main(String[] args) {
        DataCheck dtcheck = (str )->!str.isEmpty();

        DataCheck dt = new DataCheck() {
            @Override
            public boolean check(Object data) {
                return false;
            }
        };
        System.out.println(dt.check("test"));
        System.out.println(dt.check(""));

       // DataCheck<Integer>   dtchec = (num)->num>0;
        //System.out.println(dtchec.check(1));
        //System.out.println(dtchec.check(-5));
        //var vr = new StringBuilder();


    }

}
