public class Primes{
    public static void main(String[] args){
    
        assert isPrime(2) == true : "El numero es primo";
        printPrimes(Integer.parseInt(args[0]));
    }
    public static void printPrimes(int limite){
        int cont = 0;
        for(int i =2;i<=limite;i++){
            if (isPrime(i)){
                if(cont<10){
                    System.out.print(i+" ");
                    cont+=1;
                }else{
                    System.out.println("");
                    cont = 0;
                }
                
            }
        }
    }
    public static boolean isPrime(int numero){
        if(numero>1){
            for(int i=2;i<numero;i++){
                if(numero%i==0){
                    return false;
                }
            }
            return true;
        }else{
            System.out.println("Debe ingresar un numero mayor a 1");
        }
        return false;
    }
}