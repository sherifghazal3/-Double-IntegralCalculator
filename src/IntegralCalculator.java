import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class IntegralCalculator {

    public static double simpson2D(String func, String axFunc, String bxFunc,
                                   double ay, double by, int nx, int ny) {

        Expression f = new ExpressionBuilder(func).variables("x", "y").build();
        Expression axExpr = new ExpressionBuilder(axFunc).variables("y").build();
        Expression bxExpr = new ExpressionBuilder(bxFunc).variables("y").build();

        double hy = (by - ay) / ny;
        double totalSum = 0;

        for (int j = 0; j <= ny; j++) {
            double y = ay + j * hy;
            int wy = (j == 0 || j == ny) ? 1 : (j % 2 == 0 ? 2 : 4);

            double ax = axExpr.setVariable("y", y).evaluate();
            double bx = bxExpr.setVariable("y", y).evaluate();
            double hx = (bx - ax) / nx;

            double innerSum = 0;
            for (int i = 0; i <= nx; i++) {
                double x = ax + i * hx;
                int wx = (i == 0 || i == nx) ? 1 : (i % 2 == 0 ? 2 : 4);

                innerSum += wx * f.setVariable("x", x).setVariable("y", y).evaluate();
            }
            totalSum += wy * (hx / 3.0) * innerSum;
        }

        return (hy / 3.0) * totalSum;
    }

    public static double simpson2DReverse(String func, double ax, double bx,
                                          String ayFunc, String byFunc,
                                          int nx, int ny) {

        Expression f = new ExpressionBuilder(func).variables("x", "y").build();
        Expression ayExpr = new ExpressionBuilder(ayFunc).variables("x").build();
        Expression byExpr = new ExpressionBuilder(byFunc).variables("x").build();

        double hx = (bx - ax) / nx;
        double totalSum = 0;

        for (int i = 0; i <= nx; i++) {
            double x = ax + i * hx;
            int wx = (i == 0 || i == nx) ? 1 : (i % 2 == 0 ? 2 : 4);

            double ay = ayExpr.setVariable("x", x).evaluate();
            double by = byExpr.setVariable("x", x).evaluate();
            double hy = (by - ay) / ny;

            double innerSum = 0;
            for (int j = 0; j <= ny; j++) {
                double y = ay + j * hy;
                int wy = (j == 0 || j == ny) ? 1 : (j % 2 == 0 ? 2 : 4);

                innerSum += wy * f.setVariable("x", x).setVariable("y", y).evaluate();
            }
            totalSum += wx * (hy / 3.0) * innerSum;
        }

        return (hx / 3.0) * totalSum;
    }
}