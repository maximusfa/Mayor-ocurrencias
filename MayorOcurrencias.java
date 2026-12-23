import java.util.*;

public class MayorOcurrencias {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> numeros = new ArrayList<>();
        boolean error = false;

        for(int i = 0; i < 10; i++){
            System.out.println("Introduzca el " + (i+ 1) + "º núemro:");
            int numIntroducido = sc.nextInt();
            if (numIntroducido < 1 || numIntroducido > 9) {
                error = true;
                break;
            }
            numeros.add(numIntroducido);
        }
        if(error){
            System.out.println("El número tiene que estar entre 1 y 9.");
            return;
        }
        Set<Integer> conjuntoUnico = new HashSet<>(numeros);
        int maxFrecuencia = 0;
        List<Integer>masRepetidos = new ArrayList<>();
        for(int numero : conjuntoUnico){
            int frecuencia = Collections.frequency(numeros, numero);
            if(frecuencia > maxFrecuencia){
                maxFrecuencia = frecuencia;
                masRepetidos.clear();
                masRepetidos.add(numero);
            } else if(frecuencia == maxFrecuencia){
                masRepetidos.add(numero);
            }
        }
        System.out.println("La mayor ocurriencia es: " + maxFrecuencia);
        if(masRepetidos.size() == 1){
            System.out.println("El número que más se repite es: " + masRepetidos.get(0));
        } else{
            System.out.println("Empate entre los números que más se repiten: " + masRepetidos);
        }
        sc.close();
    }
}