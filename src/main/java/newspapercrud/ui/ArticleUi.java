package newspapercrud.ui;

import jakarta.inject.Inject;
import newspapercrud.domain.error.DatabaseError;
import newspapercrud.domain.model.ArticleDTO;
import newspapercrud.domain.model.TypeDTO;
import newspapercrud.domain.service.ArticleService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ArticleUi {

    Scanner sc = new Scanner(System.in);

    private final ArticleService articleService;

    @Inject
    public ArticleUi(ArticleService articleService) {
        this.articleService = articleService;

    }
    public List<ArticleDTO> getAllArticles() {
        List<ArticleDTO> list = new ArrayList<>();
        try {
            list = articleService.getAllArticles();
        } catch (DatabaseError e) {
            System.out.println("Database error getting all articles");
        }
        return list;
    }

    public int addArticle() {
        System.out.println("Introduzca el nombre del articulo");
        String articleName = sc.next();
        System.out.println("Introduzca el id del tipo de articulo");
        int typeId = sc.nextInt();
        System.out.println("Introduzca el nombre del tipo de articulo");
        String typeName = sc.next();
        System.out.println("Introduzca el id del periodico");
        int newspaperId = sc.nextInt();
        System.out.println("Introduzca la valoracion media");
        double avgRating = sc.nextDouble();

        return articleService.addArticle(new ArticleDTO(0, articleName, new TypeDTO(typeId, typeName), newspaperId, avgRating));
    }

    public boolean deleteArticle() {
        int id;
        System.out.println("Introduzca el id del articulo a borrar");
        id = sc.nextInt();
        articleService.deleteArticle(id);
        return true;
    }

    public boolean updateArticle() {
        int id;
        System.out.println("Introduzca el id del articulo a actualizar");
        id = sc.nextInt();
        System.out.println("Introduzca el nuevo nombre del articulo");
        String articleName = sc.next();
        System.out.println("Introduzca el id del tipo de articulo");
        int typeId = sc.nextInt();
        System.out.println("Introduzca el nombre del tipo de articulo");
        String typeName = sc.next();
        System.out.println("Introduzca el id del periodico");
        int newspaperId = sc.nextInt();
        System.out.println("Introduzca la valoracion media");
        double avgRating = sc.nextDouble();
        articleService.updateArticle(new ArticleDTO(id, articleName, new TypeDTO(typeId, typeName), newspaperId, avgRating));
        return true;
    }
}
