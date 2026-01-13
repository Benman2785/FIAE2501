public class test {
    public static void main(String[] args) {
        int[] arr = {3,3,3,1,2,5,2,0,4};
        int pz = ermittlePruefziffer(arr);
        System.out.println("Prüfziffer = " + pz);
    }

    public static int ermittlePruefziffer(int[] arr) {
        int summe = 0;
        boolean ungerade = false;

        for (int i = 0; i < arr.length; i++) {
            if (ungerade) {
                summe += arr[i] * 1;
            } else {
                summe += arr[i] * 3;
            }
            ungerade = !ungerade;
        }

        return summe % 10;
    }
}