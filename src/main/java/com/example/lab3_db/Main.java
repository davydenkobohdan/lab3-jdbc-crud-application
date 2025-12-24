package com.example.lab3_db;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {


        try (Connection conn = DBConnection.getConnection()) {
            System.out.println("\n==========================================");
            System.out.println("      LAB 3: JDBC (FULL HIERARCHY)        ");
            System.out.println("==========================================");

            VulnerableDAO vulnerableDAO = new VulnerableDAO(conn);
            SecureDAO secureDAO = new SecureDAO(conn);
            Scanner scanner = new Scanner(System.in);

            while (true) {
                System.out.println("------------------------------------------");
                System.out.println("1. [ВРАЗЛИВО] Ручний SQL (Пункт 1.3.2)");
                System.out.println("2. insert region (name='...')");
                System.out.println("3. insert district (name='...', region_id='...')");
                System.out.println("4. insert eco_problem (desc='...', status='...', district_id='...')");
                System.out.println("5. delete region / district / eco_problem (id='...')");
                System.out.println("6. exit");
                System.out.println("------------------------------------------");
                System.out.print("> ");

                String input = scanner.nextLine();
                if (input.equalsIgnoreCase("exit") || input.equals("6")) break;

                // 1. Ручний SQL (Вразливий)
                if (input.equals("1")) {
                    System.out.print("SQL > ");
                    String rawSql = scanner.nextLine();
                    vulnerableDAO.executeRawSQL(rawSql);
                }

                // 2. INSERT (Безпечний) - ВИПРАВЛЕНИЙ ПОРЯДОК
                else if (input.startsWith("insert")) {
                    // Спочатку перевіряємо eco_problem, бо вона містить слово "district_id"
                    if (input.contains("eco_problem")) {
                        Pattern p = Pattern.compile("desc='(.*?)', status='(.*?)', district_id='(\\d+)'");
                        Matcher m = p.matcher(input);
                        if (m.find()) secureDAO.createEcoProblem(m.group(1), m.group(2), Integer.parseInt(m.group(3)));
                        else System.out.println("Помилка формату insert eco_problem");
                    }
                    // Потім district
                    else if (input.contains("district")) {
                        Pattern p = Pattern.compile("name='(.*?)', region_id='(\\d+)'");
                        Matcher m = p.matcher(input);
                        if (m.find()) secureDAO.createDistrict(m.group(1), Integer.parseInt(m.group(2)));
                        else System.out.println("Помилка формату insert district");
                    }
                    // В кінці region
                    else if (input.contains("region")) {
                        Pattern p = Pattern.compile("name='(.*?)'");
                        Matcher m = p.matcher(input);
                        if (m.find()) secureDAO.createRegion(m.group(1));
                        else System.out.println("Помилка формату insert region");
                    }
                }

                // 3. DELETE (Безпечний) - ТАКОЖ КРАЩЕ ВПОРЯДКУВАТИ
                else if (input.startsWith("delete")) {
                    Pattern p = Pattern.compile("id='(\\d+)'");
                    Matcher m = p.matcher(input);
                    if (m.find()) {
                        int id = Integer.parseInt(m.group(1));
                        if (input.contains("eco_problem")) secureDAO.deleteEcoProblem(id);
                        else if (input.contains("district")) secureDAO.deleteDistrict(id);
                        else if (input.contains("region")) secureDAO.deleteRegion(id);
                    } else {
                        System.out.println("Помилка формату delete");
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}