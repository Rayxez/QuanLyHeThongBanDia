/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

/**
 *
 * @author HOAI NAM
 */
import javax.swing.*;
import java.awt.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainFrame extends JFrame {

    JPanel mainPanel;      // Panel chứa nội dung thay đổi
    CardLayout cardLayout; // Layout giúp chuyển nội dung nhanh

    public MainFrame() {
        setTitle("Quản lý nhập hàng");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ===== Menu bên trái =====
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new GridLayout(3, 1));
        JButton btnNhapHang = new JButton("Nhập hàng");
        JButton btnPhieuNhap = new JButton("Phiếu nhập");
        JButton btnNhaCungCap = new JButton("Nhà cung cấp");

        menuPanel.add(btnNhapHang);
        menuPanel.add(btnPhieuNhap);
        menuPanel.add(btnNhaCungCap);
        add(menuPanel, BorderLayout.WEST);

        // ===== Panel chính bên phải =====
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Tạo các panel nội dung
        JPanel panelNhapHang = createPanel(Color.PINK, "Panel Nhập Hàng");
        JPanel panelPhieuNhap = createPanel(Color.CYAN, "Panel Phiếu Nhập");
        JPanel panelNhaCungCap = createPanel(Color.LIGHT_GRAY, "Panel Nhà Cung Cấp");

        // Thêm các panel vào mainPanel với tên
        mainPanel.add(panelNhapHang, "NhapHang");
        mainPanel.add(panelPhieuNhap, "PhieuNhap");
        mainPanel.add(panelNhaCungCap, "NhaCungCap");

        add(mainPanel, BorderLayout.CENTER);

        // ===== Xử lý sự kiện nút menu =====
        btnNhapHang.addActionListener(e -> cardLayout.show(mainPanel, "NhapHang"));
        btnPhieuNhap.addActionListener(e -> cardLayout.show(mainPanel, "PhieuNhap"));
        btnNhaCungCap.addActionListener(e -> cardLayout.show(mainPanel, "NhaCungCap"));
    }

    // Tạo panel mẫu với màu nền và tiêu đề
    private JPanel createPanel(Color color, String title) {
        JPanel panel = new JPanel();
        panel.setBackground(color);
        JLabel label = new JLabel(title);
        label.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(label);
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });
    }
}


