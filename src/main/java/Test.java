public class Test {

    public static void main(String[] args) {

        System.out.println(formatLicenseKey("5F3Z-2e-9-w", 4)); //5F3Z -2E9W
        System.out.println(formatLicenseKey("2-5g-3-J", 2));    // 2-5G-3J
        System.out.println(formatLicenseKey("--a-a-a-a--", 2)); // AA-AA
        System.out.println(formatLicenseKey("--", 3));

    }

    private static String formatLicenseKey(String s, final int k) {

        s = s.replaceAll("-", "").toUpperCase();
        int kTimes = k;

        StringBuilder sb = new StringBuilder();
        for (int i = s.length() - 1; i >= 0; i--) {

            sb.insert(0, s.charAt(i));
            kTimes--;

            if(kTimes == 0 && i > 0){
                sb.insert(0, '-');
                kTimes = k;
            }
        }
        return sb.toString();
    }
}
