package org.example;

import java.util.Scanner;
import org.example.core.TextEncryptor;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TextEncryptor te = new TextEncryptor();

        label:
        while(true) {
            System.out.println(
                    "\nВыберите действие:\n1 - зашифровать послание;\n2 - дешифровать послание;\n3 - закрыть программу.\n"
            );
            try {
                int userChoice = Integer.parseInt(sc.nextLine());
                switch (userChoice) {
                    case 1:
                        System.out.println("\nВведите послание для зашифровки: ");
                        String phraseToEncrypt = sc.nextLine();
                        System.out.printf("\nЗашифрованная версия вашего послания: %s.\n", te.encrypt(phraseToEncrypt));
                        break;
                    case 2:
                        System.out.println("\nВведите послание для расшифровки (формат → xxxx-xxxx-... и т.д.): ");
                        String phraseToDecrypt = sc.nextLine();
                        System.out.printf("\nРасшифрованная версия вашего послания: %s.\n", te.decrypt(phraseToDecrypt));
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