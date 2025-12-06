package com.hypaintbrush.app.helper;

public interface ItemComparator<T> {
    /**
     * 判断是不是同一个 Item，通常比较唯一 ID
     */
    boolean areItemsTheSame(T oldItem, T newItem);

    /**
     * 判断 Item 内容是否相等
     */
    boolean areContentsTheSame(T oldItem, T newItem);
}