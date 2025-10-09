package newspapercrud.dao.jdbc;

import jakarta.enterprise.context.ApplicationScoped;
import newspapercrud.dao.NewspaperRepository;
import newspapercrud.dao.jdbc.mappers.NewspaperMapper;
import newspapercrud.dao.model.NewspaperEntity;
import newspapercrud.dao.utilities.DbConnection;

import java.util.List;

@ApplicationScoped
public class JdbcNewspaperRepository implements NewspaperRepository {

    private final NewspaperMapper mapper;
    private DbConnection dbConnection;

    public JdbcNewspaperRepository(NewspaperMapper mapper, DbConnection dbConnection) {
        this.mapper = mapper;
        this.dbConnection = dbConnection;
    }

    @Override
    public List<NewspaperEntity> getAll() {
        return List.of();
    }
}
