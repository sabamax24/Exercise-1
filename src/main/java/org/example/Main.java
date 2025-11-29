package org.example;

public class Main {
    static void main() {

        // სავარჯიშო #1

        int i = 0;
        int x = 3;

        while (i <= 10) {
            System.out.println("3 * " + i + " = " + i * x);
            i++;
        }

        // სავარჯიშო #2

        String name = "Mamba mentality";

        if (name.length() % 2 == 0) {
            System.out.println("ლუწი");
        } else
            System.out.println("კენტი");

        // სავარჯიშო #3

        int[] numbers = {1, 3, 5, 7, 8, 10, 12, 24};

        for (int j = 0; j < numbers.length; j++) {
            if (numbers[j] == numbers[4])
                continue;
            System.out.println(numbers[j]);
        }

        // სავარჯიშო #4

        String string = "Mamba mentality";

        char[] array = {'a', 'e', 'i', 'o', 'u'};

        int count = 0;

        for (int k = 0; k < string.length(); k++) {
            for (int n = 0; n < array.length; n++) {
                if (string.charAt(k) == array[n]) {
                    count++;
                }
            }
        }
        System.out.println("ხმოვნების რაოდენობა სტრინგში: " + count);

        // სავარჯიშო #5

        boolean isVowel = false;
        int ccountt = 0;

        String sstringg = "Mamba mentality";
        char[] arrrayy = {'a', 'e', 'i', 'o', 'u'};

        int z = 0;
        while (z < sstringg.length()) {
            isVowel = false;

            int y = 0;
            while (y < arrrayy.length) {
                if (sstringg.charAt(z) == arrrayy[y]) {
                    isVowel = true;

                }
                y++;
            }
            if (!isVowel && sstringg.charAt(z) != ' ') {
                ccountt++;
            }
            z++;

        }
        System.out.println("თანხმოვნების რაოდენობა სტრინგში: " + ccountt);
    }

}
