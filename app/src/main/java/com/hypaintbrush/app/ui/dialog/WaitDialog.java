package com.hypaintbrush.app.ui.dialog;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;

import com.allesplayer.library.BaseDialog;
import com.hypaintbrush.app.databinding.DialogWaitBinding;
import com.hypaintbrush.app.helper.AnimUtils;


/**
 * 等待加载对话框
 */
public final class WaitDialog {

    public static final class Builder
            extends BaseDialog.Builder<Builder> {

        DialogWaitBinding viewBing;

        public Builder(Context context, boolean isShowEdit) {
            super(context);
            viewBing = DialogWaitBinding.inflate(LayoutInflater.from(context), new FrameLayout(context), false);
            setContentView(viewBing.getRoot());
            setAnimStyle(BaseDialog.ANIM_IOS);
            setBackgroundDimEnabled(false);
            setCancelable(false);
            viewBing.lvAnim.playAnimation();
            if (isShowEdit) {
                addOnShowListener(dialog -> {
                    // 获取当前焦点的视图
                    View currentFocus = ((Activity) context).getCurrentFocus();
                    if (currentFocus != null) {
                        InputMethodManager imm = (InputMethodManager) context.getSystemService(Context.INPUT_METHOD_SERVICE);
                        if (imm != null) {
                            imm.showSoftInput(currentFocus, InputMethodManager.SHOW_IMPLICIT);
                        }
                    }
                });
            }
            addOnDismissListener(dialog -> {
                viewBing.lvAnim.cancelAnimation();
                viewBing.lvAnim.setVisibility(View.GONE);
                AnimUtils.hideAnim(viewBing.lvAnim);
            });
        }
    }
}