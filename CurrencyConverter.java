package currency;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;
public class CurrencyConverter extends JFrame {
 private JComboBox<String> fromCurrency;
 private JComboBox<String> toCurrency;
 private JTextField amountField;
 private JLabel resultLabel;
 private Map<String, Double> exchangeRates;
 private Map<String, String> currencySymbols;
 public CurrencyConverter() {
 setTitle("Currency Converter");
 setSize(450, 250);
 setResizable(false); // Fixed size output screen
 setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 setLayout(new GridBagLayout());
 exchangeRates = new HashMap<>();
 currencySymbols = new HashMap<>();
 loadExchangeRates();
 fromCurrency = new JComboBox<>(exchangeRates.keySet().toArray(new 
String[0]));
 toCurrency = new JComboBox<>(exchangeRates.keySet().toArray(new 
String[0]));
 amountField = new JTextField(15); // Enlarge the size of the 

 resultLabel = new JLabel("Result:");
 JButton convertButton = new JButton("Convert");
 convertButton.addActionListener(new ActionListener() {
 @Override
 public void actionPerformed(ActionEvent e) {
 convertCurrency();
 }
 });
 JButton reverseButton = new JButton("Reverse");
 reverseButton.addActionListener(new ActionListener() {
 @Override
 public void actionPerformed(ActionEvent e) {
 reverseCurrencies();
 }
 });
 JButton exitButton = new JButton("Exit");
 exitButton.addActionListener(new ActionListener() {
 @Override
 public void actionPerformed(ActionEvent e) {
 System.exit(0);
 }
 });
 GridBagConstraints gbc = new GridBagConstraints();
 gbc.insets = new Insets(5, 5, 5, 5);
 gbc.gridx = 0;
 gbc.gridy = 0;
 gbc.gridwidth = 1;
 gbc.anchor = GridBagConstraints.CENTER;
 add(new JLabel("From:"), gbc);
 gbc.gridx = 1;
 add(fromCurrency, gbc);
 gbc.gridx = 0;
 gbc.gridy = 1;
 add(new JLabel("To:"), gbc);
 gbc.gridx = 1;
 add(toCurrency, gbc);
 gbc.gridx = 0;
 gbc.gridy = 2;
 add(new JLabel("Amount:"), gbc);
 gbc.gridx = 1;
 add(amountField, gbc);
 gbc.gridx = 0;
 gbc.gridy = 3;
 gbc.gridwidth = 2;
 gbc.anchor = GridBagConstraints.CENTER;
 add(resultLabel, gbc);
 gbc.gridy = 4;
 gbc.gridwidth = 1;
 gbc.anchor = GridBagConstraints.CENTER;
 add(convertButton, gbc);
 gbc.gridx = 1;
 gbc.anchor = GridBagConstraints.CENTER;
 add(reverseButton, gbc);
 gbc.gridx = 1;
 gbc.gridy = 5;
 gbc.anchor = GridBagConstraints.CENTER;
 add(exitButton, gbc);
 }
 private void loadExchangeRates() {
 exchangeRates.put("USD(US Dollars)", 1.0);
 exchangeRates.put("EUR(Euros)", 0.93);
 exchangeRates.put("GBP(British Pound Sterling)", 0.78);
 exchangeRates.put("JPY(Japanese Yen)", 161.10);
 exchangeRates.put("INR(Indian Rupees)", 83.51);
 currencySymbols.put("USD(US Dollars)", "$");
 currencySymbols.put("EUR(Euros)", "€");
 currencySymbols.put("GBP(British Pound Sterling)", "£");
 currencySymbols.put("JPY(Japanese Yen)", "¥");
 currencySymbols.put("INR(Indian Rupees)", "₹");
 }
 private void convertCurrency() {
 try {
 String from = (String) fromCurrency.getSelectedItem();
 String to = (String) toCurrency.getSelectedItem();
 double amount = Double.parseDouble(amountField.getText());
 double rate = exchangeRates.get(to) / 
exchangeRates.get(from);
 double result = amount * rate;
 resultLabel.setText("Result: " + currencySymbols.get(to) + 
String.format("%.2f", result));
 } catch (NumberFormatException e) {
 JOptionPane.showMessageDialog(this, "Please enter a valid number.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
 } catch (Exception e) {
 JOptionPane.showMessageDialog(this, "Error during conversion.", "Error", JOptionPane.ERROR_MESSAGE);
 }
 }
 private void reverseCurrencies() {
 int fromIndex = fromCurrency.getSelectedIndex();
 fromCurrency.setSelectedIndex(toCurrency.getSelectedIndex());
 toCurrency.setSelectedIndex(fromIndex);
 }
 public static void main(String[] args) {
 SwingUtilities.invokeLater(new Runnable() {
 @Override
 public void run() {
 new CurrencyConverter().setVisible(true);
 }
 });
 }
}