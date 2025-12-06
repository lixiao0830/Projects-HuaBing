package com.allesplayer.library.action;

import androidx.annotation.StringRes;

import com.allesplayer.library.toast.Toaster;


/**
 *   吐司意图
 */
public interface ToastAction {

    default void toast(CharSequence text) {
        Toaster.showShort(text);
    }

    default void toastLong(CharSequence text) {
        Toaster.showLong(text);
    }

    default void toast(@StringRes int id) {
        Toaster.showShort(id);
    }

    default void toastLong(@StringRes int id) {
        Toaster.showLong(id);
    }

    default void toast(Object object) {
        Toaster.showShort(object);
    }

    default void toastLong(Object object) {
        Toaster.showLong(object);
    }
}