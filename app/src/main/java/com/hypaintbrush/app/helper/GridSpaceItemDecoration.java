package com.hypaintbrush.app.helper;
import android.graphics.Rect;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;


/**
 * 给 GridLayoutManager or StaggeredGridLayoutManager 设置间距，可设置去除首尾间距个数
 */

public class GridSpaceItemDecoration extends RecyclerView.ItemDecoration {

    private int mSpanCount;
    private int mSpacing;
    private boolean mIncludeEdge;
    private int mStartFromSize = 0;
    private int mEndFromSize = 0; // 默认值是1
    private int fullPosition = -1; // 默认值 -1

    public GridSpaceItemDecoration(int spacing) {
        this(spacing, true);
    }

    public GridSpaceItemDecoration(int spacing, boolean includeEdge) {
        this.mSpacing = spacing;
        this.mIncludeEdge = includeEdge;
    }

    @Override
    public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
        int lastPosition = state.getItemCount() - 1;
        int position = parent.getChildAdapterPosition(view);

        // 判断是否需要处理当前项的间距
        if (mStartFromSize <= position && position <= lastPosition - mEndFromSize) {

            int column = 0;
            boolean fullSpan = false;
            int spanGroupIndex = -1;

            RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                GridLayoutManager.SpanSizeLookup spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
                int spanCount = gridLayoutManager.getSpanCount();
                int spanSize = spanSizeLookup.getSpanSize(position);

                mSpanCount = spanCount / spanSize;
                int spanIndex = spanSizeLookup.getSpanIndex(position, spanCount);
                column = spanIndex / spanSize;
                spanGroupIndex = spanSizeLookup.getSpanGroupIndex(position, spanCount) - mStartFromSize;
            } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager.LayoutParams params = (StaggeredGridLayoutManager.LayoutParams) view.getLayoutParams();
                column = params.getSpanIndex();
                fullSpan = params.isFullSpan();
                mSpanCount = ((StaggeredGridLayoutManager) layoutManager).getSpanCount();
            }

            position -= mStartFromSize;

            if (mIncludeEdge) {
                if (fullSpan) {
                    outRect.left = 0;
                    outRect.right = 0;
                } else {
                    outRect.left = mSpacing - column * mSpacing / mSpanCount;
                    outRect.right = (column + 1) * mSpacing / mSpanCount;
                }

                if (spanGroupIndex > -1) {
                    if (spanGroupIndex < 1 && position < mSpanCount) {
                        outRect.top = mSpacing; // 第一行才有上间距
                    }
                } else {
                    if (fullPosition == -1 && position < mSpanCount && fullSpan) {
                        fullPosition = position;
                    }
                    if ((fullPosition == -1 || position < fullPosition) && position < mSpanCount) {
                        outRect.top = mSpacing; // 第一行才有上间距
                    }
                }

                outRect.bottom = mSpacing;
            } else {
                if (fullSpan) {
                    outRect.left = 0;
                    outRect.right = 0;
                } else {
                    outRect.left = column * mSpacing / mSpanCount;
                    outRect.right = mSpacing - (column + 1) * mSpacing / mSpanCount;
                }

                if (spanGroupIndex > -1) {
                    if (spanGroupIndex >= 1) {
                        outRect.top = mSpacing; // 超过第0行都显示上间距
                    }
                } else {
                    if (fullPosition == -1 && position < mSpanCount && fullSpan) {
                        fullPosition = position;
                    }

                    boolean isStaggerShowTop = position >= mSpanCount || (fullSpan && position != 0) || (fullPosition != -1 && position != 0);
                    if (isStaggerShowTop) {
                        outRect.top = mSpacing; // 超过第0行都显示上间距
                    }
                }
            }
        }
    }

    public GridSpaceItemDecoration setStartFrom(int startFromSize) {
        this.mStartFromSize = startFromSize;
        return this;
    }

    public GridSpaceItemDecoration setEndFromSize(int endFromSize) {
        this.mEndFromSize = endFromSize;
        return this;
    }

    public GridSpaceItemDecoration setNoShowSpace(int startFromSize, int endFromSize) {
        this.mStartFromSize = startFromSize;
        this.mEndFromSize = endFromSize;
        return this;
    }
}

