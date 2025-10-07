package newspapercrud.domain.service;

import jakarta.inject.Inject;
import newspapercrud.dao.ArticleRepository;
import newspapercrud.dao.model.ArticleEntity;
import newspapercrud.dao.basic.BasicArticleRepository;
import newspapercrud.dao.model.TypeEntity;
import newspapercrud.domain.mapper.ArticleDtoMapper;
import newspapercrud.domain.model.ArticleDTO;
import newspapercrud.domain.model.TypeDTO;

import java.util.ArrayList;
import java.util.List;

public class ArticleService {
    private ArticleRepository articleRepository;
    private ArticleDtoMapper articleDtoMapper;

    @Inject
    public ArticleService(ArticleRepository articleRepository, ArticleDtoMapper articleDtoMapper) {
        this.articleRepository = articleRepository;
        this.articleDtoMapper = articleDtoMapper;
    }
    public List<ArticleDTO> getAllArticles() {
        List<ArticleEntity> artList = articleRepository.getAll();
        //Create a list of ArticleDTO from ArticleEntity
        List<ArticleDTO> articleDTOList = new ArrayList<>();
        if (artList != null) {
            for (ArticleEntity articleEntity : artList) {
                articleDTOList.add(articleDtoMapper.map(articleEntity));
            }
        }
        return articleDTOList;

    }

    public int addArticle(ArticleDTO articleDTO) {
        ArticleEntity articleEntity = new ArticleEntity(articleDTO.getId(), articleDTO.getName(), new TypeEntity(articleDTO.getTypeUI().getId(),articleDTO.getTypeUI().getName()), articleDTO.getNpaperId());

        return articleRepository.save(articleEntity);
    }

    public void deleteArticle(int id) {
        ArticleEntity articleEntity = articleRepository.get(id);
        articleRepository.delete(articleEntity);
    }

    public void updateArticle(ArticleDTO articleDTO) {
        ArticleEntity articleEntity = new ArticleEntity(articleDTO.getId(), articleDTO.getName(), null, articleDTO.getNpaperId());
        articleRepository.update(articleEntity);
    }
}
