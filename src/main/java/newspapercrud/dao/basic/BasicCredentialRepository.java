package newspapercrud.dao.basic;

import newspapercrud.dao.CredentialRepository;
import newspapercrud.dao.model.CredentialEntity;

import javax.management.loading.ClassLoaderRepository;
import java.util.List;

public class BasicCredentialRepository implements CredentialRepository {
    @Override
    public List<CredentialEntity> getAll() {
        return List.of();
    }

    public CredentialEntity get(String username) {
        //Connect to DB and get the user by username
        //Send the query SQL and get the answer
        //Return the answer
        return new CredentialEntity("root", "root", 0);
    }

    @Override
    public int save(CredentialEntity credential) {
        return 0;
    }

    @Override
    public void delete(CredentialEntity credential) {

    }

    @Override
    public void update(CredentialEntity credential) {

    }
}
