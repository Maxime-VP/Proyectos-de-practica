class VariableArguments {

    // varargs permite a un metodo aceptar un numero variado de argumentos, lo que permite no usar overloaded methods
    // Java pone estos argumentos en un array

    public static void main(String[] args) {

        double[] numbers = {1,2,3,4,5};
        //double[] numbers2 = {};

        System.out.println(add(numbers));

        System.out.println(average(numbers));
        
    }

    static double add(double... numbers){
        
        double sum = 0;

        for(double number : numbers){
            sum += number;
        }

        return sum;
    }

    static double average(double... numbers){
        
        double sum = add(numbers);
        int len = numbers.length;

        if (len>0){
            return sum/len;
        } else {
            return 0;
        }
        
    }

}