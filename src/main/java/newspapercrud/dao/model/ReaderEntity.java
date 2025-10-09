package newspapercrud.dao.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ReaderEntity {

    private int id;
    private String name;
    private Date birth_date;
}
