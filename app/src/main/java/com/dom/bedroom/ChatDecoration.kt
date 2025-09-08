package com.dom.bedroom

import android.content.Context
import android.graphics.Point
import android.graphics.Rect
import android.util.Log
import android.view.View
import android.view.WindowManager
import androidx.recyclerview.widget.RecyclerView

class ChatDecoration(private val context: Context) : RecyclerView.ItemDecoration() {

    override fun getItemOffsets(outRect: Rect, view: View, parent: RecyclerView, state: RecyclerView.State) {
        super.getItemOffsets(outRect, view, parent, state)

        val position = parent.getChildAdapterPosition(view)
        val itemCount = state.itemCount

        if (position == itemCount - 1 && itemCount >= 2) {
            // 获取倒数第二个 item 的 View
            val secondLastItemView = parent.layoutManager?.findViewByPosition(itemCount - 2) ?: return

            // 获取最后一个 item 的 View
            val lastItemView = view

            // 计算倒数第二个 item 的 top 位置
            val secondLastItemTop = secondLastItemView.height

            // 计算最后一个 item 的 bottom 位置
            val lastItemBottom = lastItemView.height

            // 计算高度差
            val heightDiff = lastItemBottom + secondLastItemTop

            // 计算 ItemDecoration 的高度
            val screenHeight = getScreenHeight(context)
            val decorationHeight = screenHeight - heightDiff

            // 设置 outRect.bottom
            outRect.bottom = decorationHeight - 400
            Log.e("!!!-height", "height is " + outRect.bottom)
        } else {
            outRect.bottom = 0
        }
    }

    // 获取屏幕高度
    private fun getScreenHeight(context: Context): Int {
        val wm = context.getSystemService(Context.WINDOW_SERVICE) as WindowManager
        val display = wm.defaultDisplay
        val size = Point()
        display.getSize(size)
        return size.y
    }
}