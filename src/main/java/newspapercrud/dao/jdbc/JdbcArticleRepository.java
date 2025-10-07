package newspapercrud.dao.jdbc;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import newspapercrud.dao.ArticleRepository;
import newspapercrud.dao.jdbc.mappers.ArticleMapper;
import newspapercrud.dao.model.ArticleEntity;
import newspapercrud.dao.utilities.DbConnection;
import newspapercrud.dao.utilities.SqlQuerys;
import newspapercrud.domain.error.AppError;
import newspapercrud.domain.error.DatabaseError;

import java.sql.*;
import java.util.List;

@ApplicationScoped
public class JdbcArticleRepository implements ArticleRepository {

    private final ArticleMapper articleMapper;

    private DbConnection dbConnection;

    @Inject
    public JdbcArticleRepository(ArticleMapper articleMapper, DbConnection dbConnection) {
        this.articleMapper = articleMapper;
        this.dbConnection = dbConnection;
    }

    @Override
    public List<ArticleEntity> getAll() {
        try (Connection conection = dbConnection.getConnection(); Statement pstmt = conection.createStatement()) {
            ResultSet rs = pstmt.executeQuery(SqlQuerys.SELECT_ALL_ARTICLES);
            return articleMapper.map(rs);
        } catch (SQLException e) {
            throw new DatabaseError(e.getMessage());
        } catch (Exception e) {
            throw new AppError(e.getMessage());
        }
    }

    @Override
    public ArticleEntity get(int id) {
        try (Connection conection = dbConnection.getConnection()) {
            PreparedStatement pstmt = conection.prepareStatement(SqlQuerys.SELECT_ARTICLE_BY_ID);
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            List<ArticleEntity> articles = articleMapper.map(rs);
            if (articles != null && !articles.isEmpty()) {
                return articles.get(0);
            }
        } catch (SQLException e) {
            e.printStackTrace(System.err);
        } catch (Exception e) {
            e.printStackTrace(System.err);
        }
        return null;
    }

    @Override
    public int save(ArticleEntity article) {
        int rowsAfected = 0;
        try (Connection conection = dbConnection.getConnection();
                PreparedStatement preparedStatement = conection.prepareStatement(SqlQuerys.INSERT_ARTICLE)) {

            preparedStatement.setInt(1, article.getType().getId());
            preparedStatement.setString(2, article.getName());
            preparedStatement.setInt(3, article.getNpaperId());
            rowsAfected = preparedStatement.executeUpdate();

        } catch (SQLException e) {
            System.err.format("SQL State: %s\n%s", e.getSQLState(), e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rowsAfected;

    }

    @Override
    public void delete(ArticleEntity article) {

    }

    @Override
    public void update(ArticleEntity article) {

    }
}
