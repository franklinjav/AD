package newspapercrud.dao.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ReaderArticleEntity {
    private int reader_id;
    private int article_id;
    private int rating;
}
