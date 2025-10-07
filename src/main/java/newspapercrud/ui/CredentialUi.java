package newspapercrud.ui;

import jakarta.inject.Inject;
import newspapercrud.domain.model.CredentialDTO;
import newspapercrud.domain.service.CredentialService;

public class CredentialUi {

    private final CredentialService credentialService;

    @Inject
    public CredentialUi(CredentialService credentialService) {
        this.credentialService = credentialService;
    }
    public boolean checklogin(CredentialDTO credentialDTO) {
        return credentialService.checklogin(credentialDTO);
    }
}
