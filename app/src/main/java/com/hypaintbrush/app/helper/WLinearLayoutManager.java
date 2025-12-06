package com.hypaintbrush.app.helper;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;



public class WLinearLayoutManager extends LinearLayoutManager {
    private boolean isScrollEnabled = true;

    public WLinearLayoutManager(Context context) {
        super(context);
    }

    public WLinearLayoutManager(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    public WLinearLayoutManager(Context context, int orientation, boolean reverseLayout) {
        super(context, orientation, reverseLayout);
    }

    //... constructor
    @Override
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        }catch (IndexOutOfBoundsException e){
            e.printStackTrace();
        }catch (Exception e) {
            Logger.d("probe meet a IOOBE in RecyclerView");
            e.printStackTrace();
        }
    }

    @Override
    public boolean onRequestChildFocus(RecyclerView parent, RecyclerView.State state, View child, View focused) {
        scrollToPositionWithOffset(getPosition(child), 0); // 让焦点 Item 保持在屏幕中
        return super.onRequestChildFocus(parent, state, child, focused);
    }

    public void setScrollEnabled(boolean flag) {
        this.isScrollEnabled = flag;
    }

    @Override
    public boolean canScrollVertically() {
        return isScrollEnabled && super.canScrollVertically();
    }
}