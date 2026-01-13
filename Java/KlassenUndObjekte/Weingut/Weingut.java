public class Weingut {
    static int[] arr;
    public static void main(String[] args) {
        int[][] verkaufszahlen = {
            {123, 456, 78, 9, 46},
            {333, 125, 20, 4, 998},
            {111, 222, 55, 7, 150},
            {444, 333, 60, 2, 320},
            {555, 125, 90, 5, 210},
            {555, 222, 90, 5, 910}
        };
        System.out.println("BarCode: " + sucheTopseller(verkaufszahlen) + ermittlePruefziffer(arr));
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
        String barcode = "";
        int indexMaxPreis = 0;
        int maxPreis = 0;
        for (int i = 0; i < verkaufszahlen.length; i++) {
            if (verkaufszahlen[i][4] > maxPreis) {
                maxPreis = verkaufszahlen[i][4];
                indexMaxPreis = i;
            }
        }
        java.util.ArrayList<Integer> digits = new java.util.ArrayList<>();
        for (int k = 0; k < verkaufszahlen[indexMaxPreis].length - 1; k++) {
            int value = verkaufszahlen[indexMaxPreis][k];

            barcode += value + "-";

            for (char c : String.valueOf(value).toCharArray()) {
                digits.add(Character.getNumericValue(c));
            }
        }
        arr = new int[digits.size()];
        for (int i = 0; i < digits.size(); i++) {
            arr[i] = digits.get(i);
        }
        return barcode;
    }
}