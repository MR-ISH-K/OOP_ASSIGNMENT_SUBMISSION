package utils;

public class InputValidator {

    public static boolean isEmpty(String input) {
        return input == null || input.trim().equals("");
    }

    public static boolean isValidPhone(String phone) {
        if (isEmpty(phone)) return false;
        String cleaned = phone.trim().replace("-", "").replace(" ", "");
        if (cleaned.length() < 10 || cleaned.length() > 15) return false;
        for (int i = 0; i < cleaned.length(); i++) {
            char c = cleaned.charAt(i);
            if (c < '0' || c > '9') return false;
        }
        return true;
    }

    public static boolean isValidEmail(String email) {
        if (isEmpty(email)) return false;
        int atIndex = email.indexOf('@');
        int dotIndex = email.lastIndexOf('.');
        return atIndex > 0 && dotIndex > atIndex + 1 && dotIndex < email.length() - 1;
    }

    public static boolean isPositiveInt(String input) {
        if (isEmpty(input)) return false;
        for (int i = 0; i < input.trim().length(); i++) {
            char c = input.trim().charAt(i);
            if (c < '0' || c > '9') return false;
        }
        int val = Integer.parseInt(input.trim());
        return val > 0;
    }

    public static boolean isPositiveDouble(String input) {
        if (isEmpty(input)) return false;
        boolean hasDot = false;
        String s = input.trim();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '.' && !hasDot) { hasDot = true; continue; }
            if (c < '0' || c > '9') return false;
        }
        return Double.parseDouble(s) > 0;
    }

    public static boolean isValidBusType(String type) {
        if (isEmpty(type)) return false;
        String t = type.trim().toLowerCase();
        return t.equals("citybus") || t.equals("expressbus") || t.equals("luxurybus")
            || t.equals("schoolbus") || t.equals("touristbus") || t.equals("electricbus");
    }

    public static boolean isValidPaymentMethod(String method) {
        if (isEmpty(method)) return false;
        String m = method.trim().toLowerCase();
        return m.equals("cash") || m.equals("card") || m.equals("mobilepay");
    }
}
