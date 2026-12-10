import javax.swing.*;
public class Gui {
    public Gui() {

        JFrame frame = new JFrame("Double Integral Calculator");

        JTextField func = new JTextField("x^2 + y^2");

        JTextField ax = new JTextField("0");
        JTextField bx = new JTextField("y"); // allowed function

        JTextField ay = new JTextField("0");
        JTextField by = new JTextField("1"); // allowed function in reverse

        JTextField nx = new JTextField("10");
        JTextField ny = new JTextField("10");

        JComboBox<String> mode =
                new JComboBox<>(new String[]{"dx dy", "dy dx (reverse)"});

        JButton btn = new JButton("Calculate");
        JLabel result = new JLabel("Result: ");

        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));

        frame.add(new JLabel("f(x,y):"));
        frame.add(func);

        frame.add(new JLabel("ax (function of y allowed):"));
        frame.add(ax);

        frame.add(new JLabel("bx (function of y allowed):"));
        frame.add(bx);

        frame.add(new JLabel("ay (function of x allowed in reverse):"));
        frame.add(ay);

        frame.add(new JLabel("by (function of x allowed in reverse):"));
        frame.add(by);

        frame.add(new JLabel("nx, ny (must be even):"));
        frame.add(nx);
        frame.add(ny);

        frame.add(new JLabel("Mode:"));
        frame.add(mode);

        frame.add(btn);
        frame.add(result);

        btn.addActionListener(e -> {

            try {
                int nxVal = Integer.parseInt(nx.getText());
                int nyVal = Integer.parseInt(ny.getText());

                if (nxVal % 2 != 0 || nyVal % 2 != 0) {
                    result.setText("nx & ny must be even!");
                    return;
                }

                String f = func.getText();

                double res;

                if (mode.getSelectedItem().equals("dx dy")) {

                    double ayVal = Double.parseDouble(ay.getText());
                    double byVal = Double.parseDouble(by.getText());

                    res = IntegralCalculator.simpson2D(
                            f,
                            ax.getText(),
                            bx.getText(),
                            ayVal,
                            byVal,
                            nxVal,
                            nyVal
                    );

                } else {

                    double axVal = Double.parseDouble(ax.getText());
                    double bxVal = Double.parseDouble(bx.getText());

                    res = IntegralCalculator.simpson2DReverse(
                            f,
                            axVal,
                            bxVal,
                            ay.getText(),
                            by.getText(),
                            nxVal,
                            nyVal
                    );
                }

                result.setText("Result: " + res);

            } catch (NumberFormatException ex) {
                result.setText("Error: numeric fields only!");
            } catch (Exception ex) {
                result.setText("Function error!");
            }
        });

        frame.setSize(900, 700);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

}

