import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * Exercise (Chapter 4: GUIs with Swing) — matching a layout.
 *
 * Each name field gets its own row. The button row goes underneath so Submit
 * and Cancel stay together. Run {@code main} to compare it with the screenshot.
 *
 * There is no automated test for this exercise: you check it by running it and
 * comparing with the picture. See "4.5 Testing UI code" for why UI layout is
 * usually verified by eye rather than by a test.
 *
 * Relevant reading: 4.1 Creating and showing a window, 4.2 Java Swing visual
 * components.
 */
public class RegistrationForm {

  /**
   * Puts the three rows in one panel.
   *
   * @return the form's root panel
   */
  public static JPanel buildForm() {
    JPanel form = new JPanel();
    form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
    form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

    JPanel firstNameRow = new JPanel();
    firstNameRow.add(new JLabel("First name:"));
    firstNameRow.add(new JTextField(12));
    form.add(firstNameRow);

    JPanel lastNameRow = new JPanel();
    lastNameRow.add(new JLabel("Last name:"));
    lastNameRow.add(new JTextField(12));
    form.add(lastNameRow);

    JPanel buttonRow = new JPanel();
    buttonRow.add(new JButton("Submit"));
    buttonRow.add(new JButton("Cancel"));
    form.add(buttonRow);
    return form;
  }

  /** Shows the form in a window so you can compare it with the target picture. */
  public static void main(String[] args) {
    SwingUtilities.invokeLater(
        () -> {
          JFrame frame = new JFrame("Registration");
          frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          frame.setContentPane(buildForm());
          frame.pack();
          frame.setVisible(true);
        });
  }
}
