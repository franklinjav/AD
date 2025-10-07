package newspapercrud.domain.mapper;

import newspapercrud.dao.model.ArticleEntity;
import newspapercrud.dao.model.TypeEntity;
import newspapercrud.domain.model.ArticleDTO;
import newspapercrud.domain.model.TypeDTO;

public class ArticleDtoMapper {
    public ArticleDTO map(ArticleEntity article) {
        TypeEntity type = article.getType();
        TypeDTO typeDTO = null;
        if (type != null) {
            typeDTO = new TypeDTO(type.getId(), type.getDescription());
        }
        return new ArticleDTO(article.getId(), article.getName(), typeDTO, article.getNpaperId(), 5);
    }
}
