package com.hypaintbrush.app.ui.dialog;

import android.content.Context;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;

import androidx.annotation.LayoutRes;
import androidx.annotation.StringRes;

import com.allesplayer.library.BaseDialog;
import com.hypaintbrush.app.databinding.DialogUiBinding;


/**
 *    Dialog 布局封装
 */
public final class CommonDialog {

    @SuppressWarnings("unchecked")
    public static class Builder<B extends Builder<?>>
            extends BaseDialog.Builder<B> {
        DialogUiBinding viewBing;
        private boolean mAutoDismiss = true;

        public Builder(Context context) {
            super(context);
            viewBing=DialogUiBinding.inflate(LayoutInflater.from(context),new FrameLayout(context),false);
            setContentView(viewBing.getRoot());
            setAnimStyle(BaseDialog.ANIM_IOS);
            setGravity(Gravity.CENTER);

            setOnClickListener(viewBing.tvUiCancel, viewBing.tvUiConfirm);
        }

        public B setCustomView(@LayoutRes int id) {
            return setCustomView(LayoutInflater.from(getContext()).inflate(id, viewBing.llUiContainer, false));
        }

        public B setCustomView(View view) {
            viewBing.llUiContainer.addView(view, 1);
            return (B) this;
        }

        public B setTitle(@StringRes int id) {
            return setTitle(getString(id));
        }
        public B setTitle(CharSequence text) {
            viewBing.tvUiTitle.setText(text);
            return (B) this;
        }

        public B setCancel(@StringRes int id) {
            return setCancel(getString(id));
        }
        public B setCancel(CharSequence text) {
            viewBing.tvUiCancel.setText(text);
            viewBing.vUiLine.setVisibility((text == null || "".equals(text.toString())) ? View.GONE : View.VISIBLE);
            return (B) this;
        }

        public B setConfirm(@StringRes int id) {
            return setConfirm(getString(id));
        }
        public B setConfirm(CharSequence text) {
            viewBing.tvUiConfirm.setText(text);
            return (B) this;
        }

        public B setAutoDismiss(boolean dismiss) {
            mAutoDismiss = dismiss;
            return (B) this;
        }

        public void autoDismiss() {
            if (mAutoDismiss) {
                dismiss();
            }
        }
    }
}