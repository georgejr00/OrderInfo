/*
 George Charimba*/
package za.ac.cput.orderinfo;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.HeadlessException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

/**
 *
 * @author geoch
 */
public class OrderGui extends JFrame implements ActionListener{

    private JFrame mainframe;
    private JPanel panelNorth, panelEast, panelWest, panelSouth;
    private JLabel heading;

    private JLabel lblOrderID;
    private JLabel lblCustomerID;
    private JLabel lblEmployeeID;
    private JLabel lblOrderDate;
    private JLabel lblRequiredDate;
    private JLabel lblShippedDate;
    private JLabel lblShipVia;
    private JLabel lblFreight;
    private JLabel lblShipName;
    private JLabel lblShipAddress;
    private JLabel lblShipCity;

    private JTextField txtOrderID;
    private JTextField txtCustomerID;
    private JTextField txtEmployeeID;
    private JTextField txtOrderDate;
    private JTextField txtRequiredDate;
    private JTextField txtShippedDate;
    private JTextField txtShipVia;
    private JTextField txtFreight;
    private JTextField txtShipName;
    private JTextField txtShipAddress;
    private JTextField txtShipCity;

    private JButton btnUpdate;
    private JButton btnReset;
    private JButton btnDelete;
    private JButton btnExit;

    private Font font;

    public OrderGui() {
        mainframe = new JFrame("Order");
        heading = new JLabel("Order Information");
        panelNorth = new JPanel();
        panelEast = new JPanel();
        panelWest = new JPanel();
        panelSouth = new JPanel();

        lblOrderID = new JLabel("Order ID: ");
        txtOrderID = new JTextField(100);

        lblCustomerID = new JLabel("Customer ID: ");
        txtCustomerID = new JTextField(100);

        lblEmployeeID = new JLabel("Employee ID: ");
        txtEmployeeID = new JTextField(100);

        lblOrderDate = new JLabel("Order Date: ");
        txtOrderDate = new JTextField(100);
        
        lblRequiredDate = new JLabel("Required Date: ");
        txtRequiredDate = new JTextField(100);
        
        lblShippedDate = new JLabel("ShippedDate: ");
        txtShippedDate = new JTextField(100);
        
        lblShipVia = new JLabel("Ship Via: ");
        txtShipVia = new JTextField(100);
        
        lblFreight = new JLabel("Freight: ");
        txtFreight = new JTextField(100);
        
        lblShipName = new JLabel("Ship Name: ");
        txtShipName = new JTextField(100);
        
        lblShipAddress = new JLabel("Ship Address: ");
        txtShipAddress = new JTextField(100);
        
        lblShipCity = new JLabel("Ship City: ");
        txtShipCity = new JTextField(100);

        btnUpdate = new JButton("Update");
        btnReset = new JButton("Reset");
        btnDelete = new JButton("Delete");
        btnExit = new JButton("Exit");

        font = new Font("Arial", Font.PLAIN, 20);
    }

    public void setGUI() {
        panelNorth.add(heading);
        panelEast.setLayout(new GridLayout(11, 1));
        panelWest.setLayout(new GridLayout(11, 1));
        panelSouth.setLayout(new GridLayout(1,4));

        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setIcon(new ImageIcon("order.png"));

        lblOrderID.setFont(font);
        lblCustomerID.setFont(font);
        lblEmployeeID.setFont(font);
        lblOrderDate.setFont(font);
        lblRequiredDate.setFont(font);
        lblShippedDate.setFont(font);
        lblShipVia.setFont(font);
        lblFreight.setFont(font);
        lblShipName.setFont(font);
        lblShipAddress.setFont(font);
        lblShipCity.setFont(font);

        btnUpdate.setFont(font);
        btnReset.setFont(font);
        btnDelete.setFont(font);
        btnExit.setFont(font);
        
        panelWest.add(lblOrderID);
        panelWest.add(lblCustomerID);
        panelWest.add(lblEmployeeID);
        panelWest.add(lblOrderDate);
        panelWest.add(lblRequiredDate);
        panelWest.add(lblShippedDate);
        panelWest.add(lblShipVia);
        panelWest.add(lblFreight);
        panelWest.add(lblShipName);
        panelWest.add(lblShipAddress);
        panelWest.add(lblShipCity);
        
        panelEast.add(txtOrderID);
        panelEast.add(txtCustomerID);
        panelEast.add(txtEmployeeID);
        panelEast.add(txtOrderDate);
        panelEast.add(txtRequiredDate);
        panelEast.add(txtShippedDate);
        panelEast.add(txtShipVia);
        panelEast.add(txtFreight);
        panelEast.add(txtShipName);
        panelEast.add(txtShipAddress);
        panelEast.add(txtShipCity);
        
        panelSouth.add(btnUpdate);
        panelSouth.add(btnReset);
        panelSouth.add(btnDelete);
        panelSouth.add(btnExit);
        
        btnUpdate.addActionListener(this);
        btnReset.addActionListener(this);
        btnDelete.addActionListener(this);
        btnExit.addActionListener(this);
        txtOrderID.addActionListener(this);
        
        mainframe.setVisible(true);
        mainframe.setSize(800, 500);
        mainframe.setDefaultCloseOperation(EXIT_ON_CLOSE);
        mainframe.add(panelNorth, BorderLayout.NORTH);
        mainframe.add(panelEast, BorderLayout.EAST);
        mainframe.add(panelWest, BorderLayout.WEST);
        mainframe.add(panelSouth, BorderLayout.SOUTH);
        mainframe.setLocationRelativeTo(null);
        
        Color yellow = new Color(255, 255, 0);
        Color yellowOrange = new Color(255, 168, 54);

        panelNorth.setBackground(yellowOrange);
        heading.setForeground(yellow);
        
        panelNorth.setPreferredSize(new Dimension(400, 80));
        panelEast.setPreferredSize(new Dimension(393, 800));
        panelWest.setPreferredSize(new Dimension(200, 200));
        panelSouth.setPreferredSize(new Dimension (100, 50));

        btnUpdate.setEnabled(false);
        btnReset.setEnabled(false);
        btnDelete.setEnabled(false);
        
    }
    
    public void clear() {
        txtOrderID.setText("");
        txtCustomerID.setText("");
        txtEmployeeID.setText("");
        txtOrderDate.setText("");
        txtRequiredDate.setText("");
        txtShippedDate.setText("");
        txtShipVia.setText("");
        txtFreight.setText("");
        txtShipName.setText("");
        txtShipAddress.setText("");
        txtShipCity.setText("");
        
        btnUpdate.setEnabled(false);
        btnReset.setEnabled(false);
        btnDelete.setEnabled(false);
        txtOrderID.setEnabled(true);
    }
    
    

    public void actionPerformed(ActionEvent e) {
        String orderID = txtOrderID.getText();
        String customerID = txtCustomerID.getText();
        String employeeID = txtEmployeeID.getText();
        String orderDate = txtOrderDate.getText();
        String requiredDate = txtRequiredDate.getText();
        String shippedDate = txtShippedDate.getText();
        String shipVia = txtShipVia.getText();
        String freight = txtFreight.getText();
        String shipName = txtShipName.getText();
        String shipAddress = txtShipAddress.getText();
        String shipCity = txtShipCity.getText();
        
        Order o = new Order(orderID, customerID, employeeID, orderDate, requiredDate, shippedDate, shipVia, freight, shipName, shipAddress, shipCity);

        try {
            if (e.getSource() == btnUpdate) {
                OrderDao.updateOrder(o);
                clear();
            }else if (e.getSource() == btnReset) {
                clear();
            } else if (e.getSource() == btnDelete){
                OrderDao.deleteOrder(o);
                clear();
            } else if (e.getSource() == btnExit) {
                System.exit(0);
            } else if (e.getSource() == txtOrderID){
                Order or = new Order(orderID);
                if (OrderDao.getOrder(or)){
                    txtCustomerID.setText(or.getCustomerID());
                    txtEmployeeID.setText(or.getEmployeeID());
                    txtOrderDate.setText(or.getOrderDate());
                    txtRequiredDate.setText(or.getRequiredDate());
                    txtShippedDate.setText(or.getShippedDate());
                    txtShipVia.setText(or.getShipVia());
                    txtFreight.setText(or.getFreight());
                    txtShipName.setText(or.getShipName());
                    txtShipAddress.setText(or.getShipAddress());
                    txtShipCity.setText(or.getShipCity());
                    btnUpdate.setEnabled(true);
                    btnReset.setEnabled(true);
                    btnDelete.setEnabled(true);
                    txtOrderID.setEnabled(false);
                }
            }
        } catch (HeadlessException actionEventException) {
            JOptionPane.showMessageDialog(this, "Error: " + actionEventException, "ERROR", JOptionPane.ERROR_MESSAGE);
        }
    }
}
