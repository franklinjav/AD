package newspapercrud.dao.basic;

import newspapercrud.dao.ArticleRepository;
import newspapercrud.dao.model.ArticleEntity;
import newspapercrud.dao.model.TypeEntity;

import java.util.ArrayList;
import java.util.List;

public class BasicArticleRepository {
    private List<ArticleEntity> artList = new ArrayList<>();
    public BasicArticleRepository() {
        artList.add(new ArticleEntity(1, "Article 1", new TypeEntity(1, "Type 1"), 1));
        artList.add(new ArticleEntity(2, "Article 2", new TypeEntity(2, "Type 2"), 1));
        artList.add(new ArticleEntity(3, "Article 3", new TypeEntity(1, "Type 1"), 2));
        artList.add(new ArticleEntity(4, "Article 4", new TypeEntity(3, "Type 3"), 2));
    }
    public List<ArticleEntity> getAll() {

        return artList;
    }


    public ArticleEntity get(int id) {
        for (ArticleEntity article : artList) {
            if (article.getId() == id) {
                return article;
            }
        }
        return null;
    }


    public int save(ArticleEntity article) {
            artList.add(article);
        return 0;
    }


    public void delete(ArticleEntity article) {
        artList.remove(article);

    }


    public void update(ArticleEntity article) {

        for (int i = 0; i < artList.size(); i++) {
            if (artList.get(i).getId() == article.getId()) {
                artList.set(i, article);
            }
        }
    }
}
