import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BMILoanCalculator extends JFrame implements ActionListener {

    JTextField heightField, weightField;
    JTextField loanField, rateField, yearField;
    JButton bmiButton, emiButton;

    JLabel bmiResult, emiResult;

    public BMILoanCalculator() {

        setTitle("BMI & Loan Calculator");
        setSize(450, 500);
        setLayout(new GridLayout(0,2,10,10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // BMI Section
        add(new JLabel("Height (cm):"));
        heightField = new JTextField();
        add(heightField);

        add(new JLabel("Weight (kg):"));
        weightField = new JTextField();
        add(weightField);

        bmiButton = new JButton("Calculate BMI");
        add(bmiButton);

        bmiResult = new JLabel("");
        add(bmiResult);


        // Loan Section
        add(new JLabel("Loan Amount:"));
        loanField = new JTextField();
        add(loanField);

        add(new JLabel("Interest Rate (%):"));
        rateField = new JTextField();
        add(rateField);

        add(new JLabel("Loan Period (Years):"));
        yearField = new JTextField();
        add(yearField);


        emiButton = new JButton("Calculate EMI");
        add(emiButton);

        emiResult = new JLabel("");
        add(emiResult);


        bmiButton.addActionListener(this);
        emiButton.addActionListener(this);

        setVisible(true);
    }


    public void actionPerformed(ActionEvent e) {

        try {

            // BMI Calculation
            if(e.getSource() == bmiButton) {

                double height = Double.parseDouble(heightField.getText());
                double weight = Double.parseDouble(weightField.getText());

                double heightMeter = height / 100;

                double bmi = weight / (heightMeter * heightMeter);

                String category;

                if(bmi < 18.5)
                    category = "Underweight";

                else if(bmi < 25)
                    category = "Normal";

                else if(bmi < 30)
                    category = "Overweight";

                else
                    category = "Obese";


                bmiResult.setText(
                    String.format("BMI %.2f (%s)", bmi, category)
                );
            }


            // EMI Calculation
            if(e.getSource() == emiButton) {

                double loan = Double.parseDouble(loanField.getText());
                double rate = Double.parseDouble(rateField.getText());
                int years = Integer.parseInt(yearField.getText());


                double monthlyRate = rate / 12 / 100;

                int months = years * 12;


                double emi = 
                (loan * monthlyRate * Math.pow(1 + monthlyRate, months))
                /
                (Math.pow(1 + monthlyRate, months) - 1);


                double totalPayment = emi * months;


                emiResult.setText(
                    String.format("EMI ₹%.2f", emi)
                );


                JOptionPane.showMessageDialog(
                    this,
                    "Monthly EMI: ₹" + String.format("%.2f", emi)
                    + "\nTotal Payment: ₹" 
                    + String.format("%.2f", totalPayment)
                );

            }


        } catch(Exception ex) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter valid values!"
            );
        }
    }


    public static void main(String[] args) {

        new BMILoanCalculator();

    }
}