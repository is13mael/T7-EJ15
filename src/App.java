public class App {
    public static void main(String[] args) throws Exception {
        int[] mesas = new int[10];
        for(int i = 0; i < mesas.length; i++){
            mesas[i] = (int)(Math.random()*5);
        }

        System.out.println("Estado inicial de las mesas:");
        verMesas(mesas);

        while(true){
            System.out.print("¿Cuántos son? (Introduzca -1 para salir del programa): ");
            
            int grupo = Integer.parseInt(System.console().readLine());

            if (grupo == -1) {
                System.out.println("¡Gracias por visitarnos!");
                break;
            }

            if (grupo > 4 || grupo < 1) {
                System.out.printf("Lo sentimos, no admitimos grupos de %d, haga grupos de 4 personas como máximo e intente de nuevo%n", grupo);
                continue;
            }

            int lugarMesa = buscaMesa(mesas, grupo);

            if (lugarMesa != -1) {
                mesas[lugarMesa] += grupo;
                System.out.printf("Por favor, siéntense en la mesa número %d.%n", (lugarMesa + 1));
                verMesas(mesas);
            } else {
                System.out.println("Lo siento, en estos momentos no tenemos ningún sitio asignable");
            }
        }
    }


    //Primero van las mesas vacías
    public static int buscaMesa(int[] mesas, int numero){
        for(int i = 0; i < mesas.length; i++){
            if (mesas[i] == 0) {
                return i;
            }
        }

        //Si no hay mesas vacías, buscamos mesas con huecos suficientes
        for(int i = 0; i < mesas.length; i++){
            int Libre = 4 - mesas[i];
            if (Libre >= numero) {
                return i;
            }
        }
        //No hay sitio disponible
        return -1;
    }

    //Estado actual en formato tabla
    public static void verMesas(int[] mesas){
        //Parte superior
        System.out.print("┌─────────");
        for(int i = 0; i < mesas.length; i++){
            System.out.print("┬────");
        }
        System.out.printf("┐%n");

        //Fila con nº de mesas
        System.out.print("│Mesa nº  ");
        for(int i = 0; i < mesas.length; i++){
            System.out.printf("│ %-2d ", (i+1));
        }
        System.out.printf("│%n");

        //Línea intermedia
        System.out.print("├─────────");
        for(int i = 0; i < mesas.length; i++){
            System.out.print("┼────");
        }
        System.out.printf("┤%n");

        //Fila con ocupación
        System.out.print("│Ocupación");
        for(int i = 0; i < mesas.length; i++){
            System.out.printf("│ %-2d ", mesas[i]);
        }
        System.out.printf("│%n");

        //Línea inferior
        System.out.print("└─────────");
        for(int i = 0; i < mesas.length; i++){
            System.out.print("┴────");
        }
        System.out.printf("┘%n");
    }
}
