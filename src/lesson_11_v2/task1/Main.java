package lesson_11_v2.task1;

public class Main {
    public static void main(String[] args) {
        Calculate cL = new Calculate() {
            @Override
            public void calc(int l, int r) {
                System.out.println(l+r);
                System.out.println(l*r);
            }
        };
        cL.calc(10,20);

        Calculate calc2 = (x,y) ->{
            System.out.println(x+y);
            System.out.println(x*y);
        };
                calc2.calc(15,8) ;


    }
}
