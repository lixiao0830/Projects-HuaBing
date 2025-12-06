package com.hypaintbrush.app.helper;

import android.content.Context;
import com.hypaintbrush.app.base.AppConfig;
import com.hypaintbrush.app.objectbox.MyObjectBox;

import java.util.List;
import io.objectbox.Box;
import io.objectbox.BoxStore;
import io.objectbox.android.Admin;
import io.objectbox.query.Query;

public class ObjectBoxHelper {

    private BoxStore boxStore;

    private static ObjectBoxHelper instance;

    // 获取单例
    public static ObjectBoxHelper getInstance() {
        if (instance == null) {
            instance = new ObjectBoxHelper();
        }
        return instance;
    }

    // 初始化数据库
    public void init(Context context) {
        boxStore = MyObjectBox.builder()
                .androidContext(context.getApplicationContext())
                .build();
        // 启用调试功能（如 Admin 调试工具）
        if (AppConfig.isDebug()) {
            new Admin(boxStore).start(context);
        }
    }

    // 获取 BoxStore 实例
    public BoxStore getBoxStore() {
        return boxStore;
    }

    // 获取指定实体类的 Box
    private <T> Box<T> getBox(Class<T> clazz) {
        return boxStore.boxFor(clazz);
    }

    // 增：插入数据（常规插入）
    public <T> void insertData(T object, Class<T> clazz) {
        Box<T> box = getBox(clazz);
        box.put(object);
    }

    // 增：插入数据（确保数据唯一性）
//    public  SubscribeInfoEntity insertData(SubscribeInfoEntity entity, Class<SubscribeInfoEntity> clazz) {
//        Box<SubscribeInfoEntity> box = getBox(clazz);
//        SubscribeInfoEntity qEntity;
//        if (Constant.StreamTypeM3U==entity.getType()){
//            qEntity = box.query()
//                    .equal(SubscribeInfoEntity_.url, entity.getUrl(), QueryBuilder.StringOrder.CASE_INSENSITIVE)
//                    .equal(SubscribeInfoEntity_.subUrl, entity.getSubUrl(), QueryBuilder.StringOrder.CASE_INSENSITIVE).build().findFirst();
//        }else {
//            qEntity = box.query()
//                    .equal(SubscribeInfoEntity_.url, entity.getUrl(), QueryBuilder.StringOrder.CASE_INSENSITIVE)
//                    .equal(SubscribeInfoEntity_.subUrl, entity.getSubUrl(), QueryBuilder.StringOrder.CASE_INSENSITIVE)
//                    .equal(SubscribeInfoEntity_.username, entity.getUsername(), QueryBuilder.StringOrder.CASE_SENSITIVE)
//                    .equal(SubscribeInfoEntity_.password, entity.getPassword(), QueryBuilder.StringOrder.CASE_SENSITIVE)
//                    .build().findFirst();
//        }
//        if (qEntity==null){
//            long l = box.put(entity);
//            return box.get(l);
//        }
//        return null;
//    }

    // 增：插入数据（批量插入） 使用 runInTx() 可以将插入操作包装在一个事务中。这样，如果有插入失败的情况，整个事务都会回滚，从而保持数据的一致性和完整性
    public <T> void insertData(List<T> list, Class<T> clazz) {
        Box<T> box = getBox(clazz);
        box.getStore().runInTx(() -> box.put(list));
    }

    // 增：指定位置插入数据（支持将数据插入到指定位置）
    public <T> void insertData(T object, long position, Class<T> clazz) {
        if (position < 0 || position > getBox(clazz).count()) {
            throw new IllegalArgumentException("Position out of bounds");
        }
        Box<T> box = getBox(clazz);
        box.put(object);  // ObjectBox 不支持直接在某个位置插入对象，所以需要处理自定义插入逻辑
    }

    // 删：根据ID删除数据
    public <T> void deleteData(long id, Class<T> clazz) {
        Box<T> box = getBox(clazz);
        box.remove(id);
    }


    // 删：根据ID删除数据
    public <T> void deleteAllData(Class<T> clazz) {
        Box<T> box = getBox(clazz);
        if (box.isEmpty())return;
        box.removeAll();
    }

    // 改：根据ID修改数据
    public <T> void updateData(long id, T updatedObject, Class<T> clazz) {
        Box<T> box = getBox(clazz);
        T object = box.get(id);
        if (object != null) {
            box.put(updatedObject);
        }
    }

    // 查：根据ID查找数据
    public <T> T getData(long id, Class<T> clazz) {
        Box<T> box = getBox(clazz);
        return box.get(id);
    }

    // 查：获取所有数据
    public <T> List<T> getData(Class<T> clazz) {
        Box<T> box = getBox(clazz);
        return box.getAll();
    }


    // 查：分页查询数据
    public <T> List<T> getData(int page, int pageSize, Class<T> clazz) {
        Box<T> box = getBox(clazz);
        Query<T> query = box.query().build();
        return query.find((long) page * pageSize, pageSize); // 获取分页数据
    }

}
