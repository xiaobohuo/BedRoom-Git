package com.dom.bedroom;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.RecyclerView;

public class CustomLayoutManager extends RecyclerView.LayoutManager {

    private static final String TAG = "CustomLayoutManager";
    private int verticalScrollOffset = 0;
    private int itemHeight = 200; // 假设每个 item 的高度是 200dp，需要根据实际情况调整
    private int lastItemBottom = 0;

    public CustomLayoutManager(Context context) {
        // 可以根据需要进行初始化
    }

    @Override
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
    }

    @Override
    public boolean canScrollVertically() {
        return true;
    }

    @Override
    public int scrollVerticallyBy(int dy, RecyclerView.Recycler recycler,
                                  RecyclerView.State state) {
        int scrolled = dy;
        if (verticalScrollOffset + dy < 0) {
            scrolled = -verticalScrollOffset;
        } else if (verticalScrollOffset + dy > lastItemBottom - getHeight()) {
            scrolled = lastItemBottom - getHeight() - verticalScrollOffset;
        }

        verticalScrollOffset += scrolled;
        offsetChildrenVertical(-scrolled);

        return dy;
    }

    @Override
    public void onLayoutChildren(RecyclerView.Recycler recycler,
                                 RecyclerView.State state) {
        if (state.getItemCount() == 0) {
            removeAndRecycleAllViews(recycler);
            return;
        }

        // 移除所有旧的 View
        detachAndScrapAttachedViews(recycler);

        int itemCount = state.getItemCount();
        int availableWidth = getWidth() - getPaddingLeft() - getPaddingRight();
        int currentHeight = getPaddingTop() - verticalScrollOffset;
        lastItemBottom = 0;

        for (int i = 0; i < itemCount; i++) {
            View view = recycler.getViewForPosition(i);
            addView(view);

            measureChildWithMargins(view, 0, 0);
            int measuredWidth = getDecoratedMeasuredWidth(view);
            int measuredHeight = getDecoratedMeasuredHeight(view);

            int left = getPaddingLeft();
            int top;

            if (i == itemCount - 2) { // 倒数第二个 item
                top = getPaddingTop(); // 置顶
            } else if (i == itemCount - 1) { // 最后一个 item
                top = currentHeight;
                measuredHeight = getHeight() - currentHeight - getPaddingBottom(); // 充满剩余空间
            } else { // 其他 item
                top = currentHeight;
            }

            layoutDecoratedWithMargins(view, left, top, left + measuredWidth,
                    top + measuredHeight);
            currentHeight += measuredHeight;

            lastItemBottom = top + measuredHeight;
        }
    }
}