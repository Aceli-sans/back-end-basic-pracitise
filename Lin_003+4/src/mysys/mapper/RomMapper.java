package mysys.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

//orm:ResultSet rst
public interface RomMapper<T> {
    T mapper(ResultSet rst) throws SQLException;
}
