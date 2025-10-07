package newspapercrud.dao.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ArticleEntity {
    private int id;
    private String name;
    private TypeEntity type;
    private int npaperId;
}
