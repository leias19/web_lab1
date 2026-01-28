public class Checker {
    private boolean inArea;

    public Checker(Request request) {
        this.inArea = calculatePoint(request);
    }
    public static boolean calculatePoint(Request request) {
        double x = request.getX();
        double y = request.getY();
        double r = request.getR();

        if (x > 0 && y > 0) {
            return false;
        }
        if ((x > (-r)) && (x <= 0) && (y < r) && (y >= 0)) {
            return true;
        }
        if (((x * x + y * y) <= ((r / 2) * (r / 2))) && x >= 0 && y <= 0) {
            return true;
        }
        if (x <= 0 && y <= 0 && y >= -r / 2 && x >= -r && y >= (0.5 * x - r / 2)) {
            return true;
        }
        return false;
    }
    @Override
    public String toString() {
        if (inArea) {
            return "Находится в области";
        } else {
            return "Вне области(";
        }
    }
}