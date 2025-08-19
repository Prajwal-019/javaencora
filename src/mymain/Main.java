package mymain;
interface IA {
    void methodA();
}

interface IB {
    void methodB();
}
class MyClass implements IA, IB {
    @Override
    public void methodA() {
        System.out.println("Implementation of methodA from IA");
    }

    @Override
    public void methodB() {
        System.out.println("Implementation of methodB from IB");
    }
}
public class Main {
	public static void main(String[] args) {
        MyClass obj = new MyClass();
        obj.methodA();
        obj.methodB();
    }
}

