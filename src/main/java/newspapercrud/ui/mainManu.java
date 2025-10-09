package newspapercrud.ui;

import jakarta.enterprise.inject.se.SeContainer;
import jakarta.enterprise.inject.se.SeContainerInitializer;
import newspapercrud.domain.model.CredentialDTO;

import java.util.Scanner;

public class mainManu {
    public static void main(String[] args) {
        //Dependency Injection
        SeContainerInitializer initializer = SeContainerInitializer.newInstance();
        SeContainer container = initializer.initialize();
        CredentialUi credentialUi = container.select(CredentialUi.class).get();
        ArticleUi articleUi = container.select(ArticleUi.class).get();


        Scanner sc=new Scanner(System.in);
        String name= "root";
        String password="root";
        int option = 0;
        boolean correct=false;
        while (!correct){
            System.out.print("Enter username:");
            String user=sc.nextLine();
            System.out.print("Enter password:");
            String pass=sc.nextLine();

            correct= credentialUi.checklogin(new CredentialDTO(user, pass));
            if(!correct){
                System.out.println("Incorrect username or password. Please try again.");
            }
        }



        if(correct) {
            System.out.println("Login Successful");
            while (option != 13) {
                System.out.println("1. Get all articles\n2. Add article\n3. Updaate article\n4. Delete article\n5. Get all newspapers\n6. Get all readers\n7. Get readers of an article\n8. Get reader by id\n" +
                        "9. Add rating to an article\n10. Modify rating of an article\n11. Delete rating of an article\n12. Get all types\n13. Exit");
                option = sc.nextInt();
                switch (option) {
                    case 1:
                        System.out.println(articleUi.getAllArticles());
                        break;
                    case 2:
                        System.out.println(articleUi.addArticle());

                        break;
                    case 3:
                        System.out.println(articleUi.updateArticle());
                        break;
                    case 4:
                        System.out.println(articleUi.deleteArticle());
                        break;
                }
            }
        }

    }
}
