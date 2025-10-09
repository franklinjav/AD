package newspapercrud.dao;

import newspapercrud.dao.model.ArticleEntity;
import newspapercrud.dao.model.NewspaperEntity;

import java.util.List;

public interface NewspaperRepository {
    List<NewspaperEntity> getAll();
}
