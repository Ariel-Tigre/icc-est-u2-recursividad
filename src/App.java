public class App {
    public static void main(String[] args) throws Exception {
        //runEjemplo1();
        //runEjemplo2();
        //runEjemplo3();
        //runEjemplo4();
    }
    /* 
    private static void runEjemplo1() {
        int num = 5;
    int res = sumaEnteros(num);
    System.out.println("la suma de los enteros hasta " + num + " es: " + res);
   }*/

   private static int sumaEnteros(int num){
       if(num == 1)
          return 1;
    int res = num + sumaEnteros(num - 1);
    System.out.println(res);
    return res;
     
   }
   //contar los digitos
    //vamos a llamar a un met recursivo
    //contar digitos(num)
    //7351 -> 4
   /*private static void runEjemplo2() {
    int num = 7351;
    int res = contarDigitos(num);
    System.out.println("la cantidad de digitos " + num + " es: " + res);
   }
   private static int contarDigitos(int num){
    if(num >= 0 && num <= 10)
        return 1;

    return 1 + contarDigitos(num / 10);

     
   }*/
  //Maximo de un arreglo
 /*  private static void runEjemplo3() {
    int[] arr = new int []{10,99,5,6,3,11,22,4};
    int indice = 0;
    int max = maximo(arr,indice);

}

  private static int maximo(int[] arr, int indice) {
    if(arr == null || arr.length == 0)
        throw new IllegalArgumentException("El arreglo no puede ser nulo o vacío");
    if(indice == arr.length - 1)
    return arr[indice];
int maxRestante = maximo(arr, indice + 1);
return Math.max(arr[indice], maxRestante); 
*/

  }
//metodo para validar un texto palindromo
private static void runEjemplo4() {
    String text = "radar";
    boolean res = isPalindromo(text, 0, text.length() - 1);
    System.out.println("El texto es palindromo: " + (res ? "Sí" : "No"));
}
private static boolean isPalindromo(String text, int inicio, int fin) {
    if(inicio >= fin)
        return false;
    throw new UnsupportedOperationException("Unimplemented method 'isPalindromo'");
}
   






