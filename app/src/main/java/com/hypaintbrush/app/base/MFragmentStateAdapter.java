package com.hypaintbrush.app.base;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import java.util.ArrayList;
import java.util.List;

public final class MFragmentStateAdapter<F extends Fragment>   extends FragmentStateAdapter {

    //Fragment 集合
    private final List<F> mFragmentSet = new ArrayList<>();
    //Fragment 标题
    private final List<CharSequence> mFragmentTitle = new ArrayList<>();

    //当前显示的 Fragment
    private F mShowFragment;

    //设置成懒加载模式
    private boolean mLazyMode = true;

    public MFragmentStateAdapter(@NonNull FragmentActivity activity) {
        super(activity);
    }

    public MFragmentStateAdapter(@NonNull Fragment fragment) {
        super(fragment);
    }

    public MFragmentStateAdapter(@NonNull FragmentActivity activity, @NonNull Lifecycle lifecycle) {
        super(activity.getSupportFragmentManager(), lifecycle);
    }

    //添加 Fragment
    public void addFragment(F fragment) {
        addFragment(fragment, null);
    }

    public void addFragment(F fragment, CharSequence title) {
        mFragmentSet.add(fragment);
        mFragmentTitle.add(title);

        notifyDataSetChanged();
    }

    // 清除数据
    public void clearFragment() {
        mFragmentSet.clear();
        notifyDataSetChanged();
    }


    //获取 Fragment
    public F getFragment(int position) {
        if (position < 0 || position >= mFragmentSet.size()) {
            return null;
        }
        return mFragmentSet.get(position);
    }

    //获取当前的 Fragment
    public F getShowFragment() {
        return mShowFragment;
    }

    //获取某个 Fragment 的索引（没有就返回 -1）
    public int getFragmentIndex(Class<? extends Fragment> clazz) {
        if (clazz == null) {
            return -1;
        }
        for (int i = 0; i < mFragmentSet.size(); i++) {
            if (clazz.getName().equals(mFragmentSet.get(i).getClass().getName())) {
                return i;
            }
        }
        return -1;
    }

    //获取 Fragment 标题
    public CharSequence getPageTitle(int position) {
        if (position < 0 || position >= mFragmentTitle.size()) {
            return null;
        }
        return mFragmentTitle.get(position);
    }

    //设置懒加载模式（ViewPager2 默认加载一页，可以根据需要调整）
    public void setLazyMode(boolean lazyMode) {
        mLazyMode = lazyMode;
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        if (position < 0 || position >= mFragmentSet.size()) {
            throw new IllegalStateException("Invalid position: " + position);
        }
        return mFragmentSet.get(position);
    }

    @Override
    public int getItemCount() {
        return mFragmentSet.size();
    }
}