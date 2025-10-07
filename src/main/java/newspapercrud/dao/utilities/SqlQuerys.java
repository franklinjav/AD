package newspapercrud.dao.utilities;

public class SqlQuerys {
    public static final String SELECT_ALL_ARTICLES = "SELECT a.id, a.name, t.id AS type_id, t.description AS type_description, a.newspaper_id FROM article a JOIN type t ON a.type_id = t.id";
    public static final String SELECT_ARTICLE_BY_ID = "SELECT * FROM article WHERE id = ?";
    public static final String INSERT_ARTICLE = "INSERT INTO article (id, name, newspaper_id) VALUES (?, ?, ?)";
}
