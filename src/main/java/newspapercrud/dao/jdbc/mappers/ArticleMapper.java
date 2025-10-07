package newspapercrud.dao.jdbc.mappers;

import newspapercrud.dao.model.ArticleEntity;
import newspapercrud.dao.model.TypeEntity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ArticleMapper {
    public List<ArticleEntity> map(ResultSet rs) throws SQLException {
        List<ArticleEntity> list = new ArrayList<ArticleEntity>();
        while (rs.next()) {
            try {
                ArticleEntity article = new ArticleEntity();
                article.setId(rs.getInt("id"));
                article.setName(rs.getString("name"));
                TypeEntity type = new TypeEntity();
                type.setId(rs.getInt("type_id"));
                type.setDescription(rs.getString("type_description"));
                article.setType(type);
                article.setNpaperId(rs.getInt("newspaper_id"));
                list.add(article);
            } catch (Exception e) {
                e.printStackTrace(System.err);
            }
        }
        return list;
    }
}
