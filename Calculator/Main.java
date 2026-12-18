package Calculator;


enum OperationType {
    ADDITION, SUBSTRACTION, MULTIPICATION, DIVISION
}

interface OperationStrategy {
    int operation(int val1, int val2);
}

class Additon implements  OperationStrategy{
    public int operation(int val1, int val2) {
        return val1 + val2;
    }
}

class Substration implements  OperationStrategy{
    public int operation(int val1, int val2) {
        return val1 - val2;
    }
}


class Multipication implements OperationStrategy{
    public int operation(int val1, int val2) {
        return val1 * val2;
    }
}

class Division implements  OperationStrategy{
    public int operation(int val1, int val2) {
        if (val2 == 0)
            throw new ArithmeticException("cannot divide by zero");
        return val1 / val2;
    }
}



class OperationFactory {
    public static OperationStrategy getOperation(OperationType type){
        switch (type) {
            case ADDITION: return new Additon();
            case SUBSTRACTION: return new Substration();
            case MULTIPICATION: return new Multipication();
            case DIVISION: return new Division();
        
            default:
                throw new IllegalArgumentException("Enter valid Operation-Type");
        }
    }
}




class Calculator{
    public void calculate(OperationType operation, int val1, int val2) {
        OperationStrategy strategy = new OperationFactory().getOperation(operation, val1, val2);

        return strategy.operation(val1, val2);
    }
}




public class Main {
    
}
