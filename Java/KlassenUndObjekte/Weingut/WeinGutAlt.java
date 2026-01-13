public class WeinGutAlt {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int[][] verkaufszahlen = {
            {123, 456, 78, 9, 46},
            {333, 125, 20, 4, 998},
            {111, 222, 55, 7, 150},
            {444, 333, 60, 2, 320},
            {555, 125, 90, 5, 210},
            {555, 222, 90, 5, 210}
        };
        System.out.print("BarCode: " + sucheTopseller(verkaufszahlen));
        // System.out.println(ermittlePruefziffer(arr));
    }

    public static int ermittlePruefziffer(int[] arr) {
        int pz;
        int summe = 0;
        int faktor;
        boolean flag = true;
        for (int i = 0; i < arr.length; i++) {
            if (flag) {
                faktor = 1;
            } else {
                faktor = 3;
            }
            summe += arr[i] * faktor;
            flag = !flag;
        }
        pz = summe % 10;
        return pz;
    }

    public static String sucheTopseller(int[][] verkaufszahlen) {
        String topseller = "";
        int indexMaxPreis = 0;
        int maxPreis = 0;
        for (int i = 0; i < (verkaufszahlen.length); i++) {
            for (int j = 0; j < (verkaufszahlen.length - 1); j++) {
                if (verkaufszahlen[i][4] > maxPreis) {
                    maxPreis = verkaufszahlen[i][4];
                    indexMaxPreis = i;
                }
            }
        }
        for (int j = 0; j < verkaufszahlen[indexMaxPreis].length - 1; j++) {
            topseller += verkaufszahlen[indexMaxPreis][j] + "-";
        }
        return topseller;
    }
}