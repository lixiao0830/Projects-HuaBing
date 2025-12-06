package com.hypaintbrush.app.ui.activity;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.activity.OnBackPressedCallback;
import com.hypaintbrush.app.R;
import com.hypaintbrush.app.aop.SingleClick;
import com.hypaintbrush.app.base.BaseActivity;
import com.hypaintbrush.app.databinding.ActivityMainBinding;

public class MainActivity extends BaseActivity<ActivityMainBinding> {

    @Override
    protected ActivityMainBinding getViewBinding() {
        return ActivityMainBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void initData() {
        setOnClickListener(viewBinding.rlMenu,viewBinding.rlConfirm,viewBinding.rlSave,viewBinding.rlDelete,viewBinding.rlShare,
                viewBinding.undo,viewBinding.redo,viewBinding.bucketFill,viewBinding.eraser,viewBinding.eyeDropper,viewBinding.colorPicker,
                viewBinding.llOpenFile,viewBinding.llGenggaiBjs,viewBinding.llDayin,viewBinding.llShezhi,viewBinding.vEmpty);
        registerBackPressed();
    }

    @SingleClick
    @Override
    public void onClick(View view) {
        if (view==viewBinding.rlMenu){
            loadAnimation(R.anim.left_in_window, true);
        }else if (view==viewBinding.rlConfirm){

        }else if (view==viewBinding.rlSave){

        }else if (view==viewBinding.rlDelete){

        }else if (view==viewBinding.rlShare){

        }else if (view==viewBinding.undo){
            viewBinding.myCanvas.undo();
        }else if (view==viewBinding.redo){
            viewBinding.myCanvas.redo();
        }else if (view==viewBinding.bucketFill){

        }else if (view==viewBinding.eraser){

        }else if (view==viewBinding.eyeDropper){

        }else if (view==viewBinding.colorPicker){

        }else if (view==viewBinding.llOpenFile){
            loadAnimation(R.anim.left_out_window, false);
        }else if (view==viewBinding.llGenggaiBjs){
            loadAnimation(R.anim.left_out_window, false);
        }else if (view==viewBinding.llDayin){
            loadAnimation(R.anim.left_out_window, false);
        }else if (view==viewBinding.llShezhi){
            SettingActivity.start(getActivity());
        } else if (view == viewBinding.vEmpty) {
            loadAnimation(R.anim.left_out_window, false);
        }
    }

    private void loadAnimation(int animaId, boolean isShow) {
        Animation animation = AnimationUtils.loadAnimation(getContext(), animaId);
        viewBinding.llDrawlayout.startAnimation(animation);
        viewBinding.llDrawlayout.setVisibility(isShow ? View.VISIBLE : View.GONE);
    }


    private void registerBackPressed() {
        OnBackPressedCallback callback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (viewBinding.llDrawlayout.getVisibility()==View.VISIBLE) {
                    loadAnimation(R.anim.left_out_window, false);
                } else {
                    finish();
                }
            }
        };
        getOnBackPressedDispatcher().addCallback(this, callback);
    }
}
