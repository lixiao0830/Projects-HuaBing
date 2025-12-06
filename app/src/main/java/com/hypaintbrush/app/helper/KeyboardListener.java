package com.hypaintbrush.app.helper;

public interface KeyboardListener {
    void onKeyboardWidthHeightReceived(int height,int width);
    void onKeyboardVisibilityChanged(boolean visibility);
}
