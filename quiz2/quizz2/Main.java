public class Main {
    public static void main(String[] args) {

        Foundation[] arr = new Foundation[4];

        arr[0] = new Formulas1(2, 4, 3);
        arr[1] = new Formulas1(1, 2, 2);

        arr[2] = new Formulas2(3, 1, 2, 4);
        arr[3] = new Formulas2(2, 1, 3, 4);

        for (int i = 0; i < arr.length; i++) {
            System.out.println("Foundation " + (i + 1));
            System.out.println("Delta: " + arr[i].delta());
            System.out.println("Alpha: " + arr[i].alpha());

            if (arr[i] instanceof Formulas1) {
                System.out.println("Theta: " + ((Formulas1) arr[i]).theta());
            }

            if (arr[i] instanceof Formulas2) {
                System.out.println("Omega: " + ((Formulas2) arr[i]).omega(5));
            }

            System.out.println("---");
        }
    }
}
