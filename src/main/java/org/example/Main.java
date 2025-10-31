package org.example;

import java.util.Scanner;
import org.example.core.CryptographicManager;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CryptographicManager cm = new CryptographicManager();

        label:
        while(true) {
            System.out.println(
                    "\nВыберите действие:\n1 - зашифровать послание;\n2 - дешифровать послание;\n3 - закрыть программу.\n"
            );
            try {
                int userChoice = Integer.parseInt(sc.nextLine());
                switch (userChoice) {
                    case 1:
                        System.out.println("\nВведите текст для зашифровки: ");
                        String textToEncrypt = sc.nextLine();
                        System.out.printf("\nЗашифрованная версия вашего текста: %s.\n", cm.getEncrypt(textToEncrypt));
                        break;
                    case 2:
                        System.out.println("\nВведите текст для расшифровки (формат → xxxx-xxxx-... и т.д.): ");
                        String textToDecrypt = sc.nextLine();
                        System.out.printf("\nРасшифрованная версия вашего текста: %s.\n", cm.getDecrypt(textToDecrypt));
                        break;
                    case 3:
                        System.out.println("\nПрограмма завершена!");
                        break label;
                    default:
                        System.out.printf("\nКоманда %d - не поддерживается!\n", userChoice);
                        break;
                }
            } catch (NumberFormatException ex) {
                System.out.println("\nДля выбора команд используйте целые числа...");
            }
        }
    }
}