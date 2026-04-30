public class TabuadaMultiplicacao implements Tabuada {

    @Override
    public void mostrarTabuada() {

        for (int num = 1; num <= 10; num++) {
            System.out.println("Tabuada do " + num);

            for (int i = 1; i <= 10; i++) {
                System.out.println(num + " x " + i + " = " + (num * i));
            }
            System.out.println();
        }
    }
}