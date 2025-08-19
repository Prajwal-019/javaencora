package mymain;

abstract class Encora {
    abstract void Security();     // abstract method
    abstract void WearingMask();  // abstract method
    
    void security() {
        // default implementation (can be overridden)
    }

    void havingLunch1() {
        System.out.println("having lunch in office");
    }
}

class BatchOne extends Encora {

    @Override
    void Security() {
        System.out.println("BatchOne security check");
    }

    @Override
    void WearingMask() {
        System.out.println("BatchOne wearing mask");
    }

    @Override
    void havingLunch1() {
        super.havingLunch1();
    }

    @Override
    void security() {
        System.out.println("finger print scanner");
    }
}

class BatchTwo extends Encora {

    @Override
    void Security() {
        System.out.println("BatchTwo security check");
    }

    @Override
    void WearingMask() {
        System.out.println("BatchTwo wearing mask");
    }

    @Override
    void security() {
        System.out.println("retina scanner");
    }
}

public class Day4 {
    public static void main(String[] args) {
        BatchOne batchOne = new BatchOne();
        batchOne.security();  // Output: finger print scanner

        BatchTwo batchTwo = new BatchTwo();
        batchTwo.security();  // Output: retina scanner
    }
}
