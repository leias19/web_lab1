public class Validator {

    public static boolean validate(Request request) {
        if (!validateX(request.getX())) return false;
        if (!validateY(request.getY())) return false;
        if (!validateR(request.getR())) return false;

        return true;
    }

    private static boolean validateX(double x) {
        return !(x < -3 || x > 3);
    }

    private static boolean validateY(double y) {
        return (y == -2 || y == -1.5 || y == -1 || y == -0.5 || y == 0 ||
                y == 0.5 || y == 1 || y == 1.5 || y == 2);
    }

    private static boolean validateR(double r) {
        return r > 0;
    }
}
