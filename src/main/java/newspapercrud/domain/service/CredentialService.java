package newspapercrud.domain.service;

import jakarta.inject.Inject;
import newspapercrud.dao.CredentialRepository;
import newspapercrud.dao.basic.BasicCredentialRepository;
import newspapercrud.dao.model.CredentialEntity;
import newspapercrud.domain.model.CredentialDTO;

public class CredentialService {

    private final CredentialRepository credentialRepository;

    @Inject
    public CredentialService (CredentialRepository credentialRepository) {
        this.credentialRepository = credentialRepository;
    }
    public boolean checklogin(CredentialDTO credentialDTO) {
        CredentialEntity credentialEntity = credentialRepository.get(credentialDTO.getUsername());
        boolean isValid = false;
        if (credentialEntity != null && credentialEntity.getPassword().equals(credentialDTO.getPassword())) {
            isValid = true;
        }
        return isValid;
    }
}
