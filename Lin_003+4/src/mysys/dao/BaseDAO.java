package mysys.dao;

import java.util.List;

public interface BaseDAO <T>{
    //查询所有情况
    List<T> selectALL();
    //根据id查询一条记录
    T selectById(int id);
    //根据姓名查询记录
    T selectByName(String name);
    //插入一条记录
    boolean add(T t);
    //删除一条记录
    boolean del(int id);
    //更新一条记录
    boolean upd(T t);

}
