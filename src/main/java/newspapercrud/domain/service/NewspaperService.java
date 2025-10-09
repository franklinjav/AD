package newspapercrud.domain.service;

import jakarta.inject.Inject;
import newspapercrud.dao.NewspaperRepository;
import newspapercrud.domain.mapper.NewspaperDtoMapper;
import newspapercrud.domain.model.NewspaperDTO;

import java.util.ArrayList;
import java.util.List;

public class NewspaperService {
    private NewspaperRepository newspaperRepository;
    private NewspaperDtoMapper newspaperDtoMapper;

    @Inject
    public NewspaperService(NewspaperRepository newspaperRepository, NewspaperDtoMapper newspaperDtoMapper) {
        this.newspaperRepository = newspaperRepository;
        this.newspaperDtoMapper = newspaperDtoMapper;
    }

    public List<NewspaperDTO> getAllNewspaper() {
        List<NewspaperDTO> newspaperDTOList =


    }
}
