package lesson_11_v2.task1;
@FunctionalInterface
public interface Calculate {
     String b="interface_variable";
    void calc(int l, int r);

    default void calc2(){
        System.out.println("test");
    };

}
