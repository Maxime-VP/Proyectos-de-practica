class MatrixesWithArrays {

    public static void main(String[] args) {

        // 2D array: una matriz creada a partir de un array donde cada elemento es otro array

        String[] frutas = {"manzana", "fresa", "pera"}; 
        String[] verduras = {"jicama", "zanahoria", "papa"}; 
        String[] carnes = {"pollo", "pezcado", "res"};

        String[][] comida = {frutas, verduras, carnes};
        // Esta es otra forma valida de hacer una matriz
        String[][] comida2 = {{"manzana", "fresa", "pera"}, 
                            {"jicama", "zanahoria", "papa"}, 
                            {"pollo", "pezcado", "res"}};


        printMatrix(comida);
        System.out.println("-----  Imprimir la otra matriz  ------");
        printMatrix(comida2);

        // Para acceder a algun elemento de la matriz se usan dos [] para especificar el indice, recordando que empiezan en 0
        // en el primer [] va el numero de lista (fila)
        // en el segundo [] va el numero de elemento (columna)
        // Lo de fila y columna puede ser confuso porque no siempre son matrices uniformes

        System.out.println(comida[1][2]); // papa, lista2 columna 3

    }

    static void printMatrix(String[][] matrix) {
        for (String[] lista : matrix){
            for(String elemento : lista){
                System.out.print(elemento + " ");
            }
        System.out.println("");
        }
        System.out.println("");
    }

}