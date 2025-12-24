package com.example.lab3_db;

import java.sql.*;

public class SecureDAO {
    private Connection connection;

    public SecureDAO(Connection connection) {
        this.connection = connection;
    }

    // --- 1. РОБОТА З ОБЛАСТЯМИ
    public void createRegion(String name) {
        String sql = "INSERT INTO region (name) VALUES (?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.executeUpdate();
            System.out.println(">> Успішно додано область: " + name);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteRegion(int id) {
        String sql = "DELETE FROM region WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            if (rows > 0) System.out.println(">> Область з ID " + id + " видалено.");
            else System.out.println(">> Область з таким ID не знайдено.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // --- 2. РОБОТА З РАЙОНАМИ
    public void createDistrict(String name, int regionId) {
        String sql = "INSERT INTO district (name, region_id) VALUES (?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setInt(2, regionId);
            pstmt.executeUpdate();
            // ТУТ БУЛА ПОМИЛКА, ТЕПЕР ВИПРАВЛЕНО:
            System.out.println(">> Успішно додано район: " + name);
        } catch (SQLException e) {
            System.out.println("Помилка: перевірте, чи існує region_id=" + regionId);
            e.printStackTrace();
        }
    }

    public void deleteDistrict(int id) {
        String sql = "DELETE FROM district WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            if (rows > 0) System.out.println(">> Район з ID " + id + " видалено.");
            else System.out.println(">> Район з таким ID не знайдено.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // --- 3. РОБОТА З ЕКОПРОБЛЕМАМИ
    public void createEcoProblem(String description, String status, int districtId) {
        String sql = "INSERT INTO eco_problem (description, solution_status, district_id) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, description);
            pstmt.setString(2, status);
            pstmt.setInt(3, districtId);
            pstmt.executeUpdate();
            System.out.println(">> Успішно додано екопроблему: " + description);
        } catch (SQLException e) {
            System.out.println("Помилка: перевірте, чи існує district_id=" + districtId);
            e.printStackTrace();
        }
    }

    public void deleteEcoProblem(int id) {
        String sql = "DELETE FROM eco_problem WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            if (rows > 0) System.out.println(">> Проблему з ID " + id + " видалено.");
            else System.out.println(">> Проблему з таким ID не знайдено.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}