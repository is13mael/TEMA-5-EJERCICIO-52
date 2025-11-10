public class App {
    public static void main(String[] args) throws Exception {
        try {
            System.out.print("Introduzca un núemro: ");
            long numero = Long.parseLong(System.console().readLine());

            long Original = numero;
            int longitud = 0;

            while (Original > 0) {
                Original /= 10;
                longitud++;
            }

            int primero = (int) (numero / Math.pow(10, longitud - 1));
            long si = (long) (primero * Math.pow(10, longitud - 1));
            long resultado = (numero - si) * 10 + primero;
            System.out.printf("El número resultante es %d", resultado);
        } catch (NumberFormatException e) {
            System.out.println("Número mal introducido.");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error inesperado.");
        }
    }
}