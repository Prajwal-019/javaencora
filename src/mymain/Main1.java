package mymain;
interface IA {
    void methodA();
}

interface IB {
    void methodB();
}

// Interface IZ extends both IA and IB
interface IZ extends IA, IB {
    void methodZ();
}

// Class implements IZ, so must implement all methods from IA, IB, and IZ
class MyClass implements IZ {
    @Override
    public void methodA() {
        System.out.println("methodA implementation");
    }

    @Override
    public void methodB() {
        System.out.println("methodB implementation");
    }

    @Override
    public void methodZ() {
        System.out.println("methodZ implementation");
    }
}
public class Main1 {
	public static void main(String[] args) {
        MyClass obj = new MyClass();
        obj.methodA();
        obj.methodB();
        obj.methodZ();
    }
}

