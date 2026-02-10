package com.gui;

import com.rest.Service;
import com.user.User;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class BankAWTDesign extends Frame {

    Label userLabel;
    Label balanceLabel;

    TextField amountField;
    TextArea historyArea;

    Button depositButton;
    Button withdrawButton;

    Service service = new Service();
    User user = service.creatingUser("Kirill", 578.90);

    
    public static void main(String[] args) {
        new BankAWTDesign();
    }


    public BankAWTDesign() {
        setTitle("Bank Account");
        setSize(620, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(12, 12));
        setBackground(new Color(245, 247, 250));

        // ===== TOP =====
        Panel top = new Panel(new BorderLayout(10, 0));
        top.setBackground(Color.WHITE);

        userLabel = new Label("User: " + user.getName());
        userLabel.setFont(new Font("Arial", Font.BOLD, 14));

        balanceLabel = new Label("Balance: " + user.getBalance() + "€", Label.RIGHT);
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 14));

        top.add(userLabel, BorderLayout.WEST);
        top.add(balanceLabel, BorderLayout.EAST);
        top.setPreferredSize(new Dimension(1, 45));

        add(top, BorderLayout.NORTH);

        // ===== CENTER =====
        Panel center = new Panel(new BorderLayout(10, 10));
        center.setBackground(Color.WHITE);

        // Input
        Panel inputPanel = new Panel(new BorderLayout(6, 4));
        inputPanel.setBackground(Color.WHITE);

        Label amountLabel = new Label("Amount");
        amountLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        amountField = new TextField();
        amountField.setFont(new Font("Arial", Font.PLAIN, 14));
        amountField.setPreferredSize(new Dimension(1, 32));

        inputPanel.add(amountLabel, BorderLayout.NORTH);
        inputPanel.add(amountField, BorderLayout.CENTER);

        // History
        historyArea = new TextArea("", 10, 40, TextArea.SCROLLBARS_VERTICAL_ONLY);
        historyArea.setEditable(false);
        historyArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        historyArea.setBackground(new Color(248, 250, 252));
        historyArea.setText("• Ready\n");

        center.add(inputPanel, BorderLayout.NORTH);
        center.add(historyArea, BorderLayout.CENTER);

        add(center, BorderLayout.CENTER);

        // ===== BOTTOM =====
        Panel bottom = new Panel(new BorderLayout());
        bottom.setBackground(Color.WHITE);

        depositButton = new Button("Deposit");
        depositButton.setBackground(new Color(34, 197, 94));
        depositButton.setForeground(Color.WHITE);
        depositButton.setFont(new Font("Arial", Font.BOLD, 13));
        depositButton.setPreferredSize(new Dimension(140, 36));

        withdrawButton = new Button("Withdraw");
        withdrawButton.setBackground(new Color(239, 68, 68));
        withdrawButton.setForeground(Color.WHITE);
        withdrawButton.setFont(new Font("Arial", Font.BOLD, 13));
        withdrawButton.setPreferredSize(new Dimension(140, 36));

        Panel left = new Panel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        left.setBackground(Color.WHITE);
        left.add(depositButton);

        Panel right = new Panel(new FlowLayout(FlowLayout.RIGHT, 10, 6));
        right.setBackground(Color.WHITE);
        right.add(withdrawButton);

        bottom.add(left, BorderLayout.WEST);
        bottom.add(right, BorderLayout.EAST);
        bottom.setPreferredSize(new Dimension(1, 55));

        add(bottom, BorderLayout.SOUTH);
        setResizable(false);
        setVisible(true);

        // Close
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        depositButton.addActionListener(e -> {
            try {
                double toDeposite = Double.parseDouble(amountField.getText().replace(",", "."));
                user.deposit(toDeposite);

                balanceLabel.setText(String.format("Balance: %.2f €", user.getBalance()));

                historyArea.setText(
                        String.format(
                                "%s deposited %.2f € and the balance is %.2f €",
                                user.getName(),
                                toDeposite,
                                user.getBalance()
                        )
                );
                amountField.setText("");

            } catch (NumberFormatException ex) {
                System.out.println("Enter a valid number");
            }
        });
        withdrawButton.addActionListener(e -> {
            try {
                double toWithdraw = Double.parseDouble(
                        amountField.getText().replace(",", ".")
                );

                if(user.withdraw(toWithdraw)){
                    balanceLabel.setText(String.format("Balance: %.2f €", user.getBalance()));

                    historyArea.setText(
                            String.format(
                                    "%s withdraw %.2f € and the balance is %.2f €",
                                    user.getName(),
                                    toWithdraw,
                                    user.getBalance()
                            )
                    );

                    amountField.setText("");

                } else {
                historyArea.setText("Not enough money!");}
                }catch (NumberFormatException ex) {
                historyArea.setText("Please enter a valid number");
                }
            });


        }



    }
