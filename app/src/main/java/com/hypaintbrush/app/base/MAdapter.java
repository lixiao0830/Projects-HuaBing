package com.hypaintbrush.app.base;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DiffUtil;

import com.allesplayer.library.BaseAdapter;
import com.hypaintbrush.app.helper.ItemComparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


/**
 * RecyclerView 适配器基类
 */
public abstract class MAdapter<T> extends BaseAdapter<BaseAdapter<?>.ViewHolder> {

    private final List<T> mDataSet = new ArrayList<>();
    private final ItemComparator<T> itemComparator;
    private boolean autoNotify = true; // 是否启用 DiffUtil 增量更新

    public MAdapter(@NonNull Context context, @NonNull ItemComparator<T> itemComparator) {
        super(context);
        this.itemComparator = itemComparator;
    }

    @Override
    public int getItemCount() {
        return mDataSet.size();
    }

    /**
     * 获取当前数据，返回不可变集合，避免外部修改
     */
//    @NonNull
//    public List<T> getData() {
//        return Collections.unmodifiableList(mDataSet);
//    }

    @Nullable
    public List<T> getData() {
        return mDataSet;
    }

    /**
     * 切换 DiffUtil 自动增量更新开关
     */
    public void setAutoNotify(boolean autoNotify) {
        this.autoNotify = autoNotify;
    }

    /**
     * 核心方法：设置数据（支持增量刷新）
     */
    public void setData(@Nullable List<T> newData) {
        if (newData == null) {
            clearData();
            return;
        }

        if (autoNotify) {
            diffUpdate(newData);
        } else {
            directUpdate(newData);
        }
    }

    /**
     * 差异计算并刷新
     */
    private void diffUpdate(@NonNull List<T> newData) {
        DiffUtil.DiffResult diffResult = DiffUtil.calculateDiff(new DiffUtil.Callback() {

            @Override
            public int getOldListSize() {
                return mDataSet.size();
            }

            @Override
            public int getNewListSize() {
                return newData.size();
            }

            @Override
            public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
                T oldItem = mDataSet.get(oldItemPosition);
                T newItem = newData.get(newItemPosition);
                return itemComparator.areItemsTheSame(oldItem, newItem);
            }

            @Override
            public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
                T oldItem = mDataSet.get(oldItemPosition);
                T newItem = newData.get(newItemPosition);
                return itemComparator.areContentsTheSame(oldItem, newItem);
            }
        });

        mDataSet.clear();
        mDataSet.addAll(newData);
        diffResult.dispatchUpdatesTo(this);
    }

    /**
     * 直接刷新（不做 Diff 比较，直接全量刷新）
     */
    private void directUpdate(@NonNull List<T> newData) {
        mDataSet.clear();
        mDataSet.addAll(newData);
        notifyDataSetChanged();
    }

    /**
     * 增量添加数据（分页加载）
     */
    public void addData(@NonNull List<T> data) {
        if (data.isEmpty()) return;

        List<T> newData = new ArrayList<>(mDataSet);
        newData.addAll(data);
        setData(newData);
    }

    /**
     * 添加单条数据
     */
    public void addItem(@NonNull T item) {
        List<T> newData = new ArrayList<>(mDataSet);
        newData.add(item);
        setData(newData);
    }

    /**
     * 删除单条数据
     */
    public void removeItem(@NonNull T item) {
        if (!mDataSet.contains(item)) return;

        List<T> newData = new ArrayList<>(mDataSet);
        newData.remove(item);
        setData(newData);
    }

    /**
     * 删除指定位置的 item
     */
    public void removeItem(int position) {
        if (position < 0 || position >= mDataSet.size()) return;

        List<T> newData = new ArrayList<>(mDataSet);
        newData.remove(position);
        setData(newData);
    }

    /**
     * 清空数据
     */
    public void clearData() {
        if (mDataSet.isEmpty()) return;

        List<T> emptyList = Collections.emptyList();
        setData(emptyList);
    }

    /**
     * 获取单个 Item
     */
    public T getItem(int position) {
        return mDataSet.get(position);
    }

    /**
     * 更新某个 Item（根据位置）
     */
    public void updateItem(int position, @NonNull T newItem) {
        if (position < 0 || position >= mDataSet.size()) return;

        List<T> newData = new ArrayList<>(mDataSet);
        newData.set(position, newItem);
        setData(newData);
    }
}

