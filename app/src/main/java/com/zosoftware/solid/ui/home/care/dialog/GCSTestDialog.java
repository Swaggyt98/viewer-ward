package com.zosoftware.solid.ui.home.care.dialog;
//这个 GCSDialog 类是一个自定义的对话框，用于展示和选择与 GCS（Glasgow Coma Scale）相关的评分项。GCSDialog 继承自 AppDialog 类，并使用 DialogGcsBinding 进行布局绑定。
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;

import com.zosoftware.solid.databinding.DialogGcsBinding;
import com.zosoftware.solid.ui.AppDialog;
import com.zosoftware.solid.utils.UserManager;
import com.zosoftware.solid.utils.Utils;

public class GCSTestDialog extends AppDialog<DialogGcsBinding> {

    public GCSTestDialog(@NonNull Context context, Activity activity) {
        super(context, activity);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setsmallwindow();
    }

    @Override
    public void init() {
        binding.cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dismiss();
            }
        });

        binding.startgcstest.setOnClickListener(view -> {
            if(UserManager.getCurrentUser()!=null){
                if(binding.y1.isChecked())
                    UserManager.getCurrentUser().gcs_eye = 1;
                if(binding.y2.isChecked())
                    UserManager.getCurrentUser().gcs_eye = 2;
                if(binding.y3.isChecked())
                    UserManager.getCurrentUser().gcs_eye = 3;
                if(binding.y4.isChecked())
                    UserManager.getCurrentUser().gcs_eye = 4;


                if(binding.l1.isChecked())
                    UserManager.getCurrentUser().gcs_voice = 1;
                if(binding.l2.isChecked())
                    UserManager.getCurrentUser().gcs_voice = 2;
                if(binding.l3.isChecked())
                    UserManager.getCurrentUser().gcs_voice = 3;
                if(binding.l4.isChecked())
                    UserManager.getCurrentUser().gcs_voice = 4;
                if(binding.l5.isChecked())
                    UserManager.getCurrentUser().gcs_voice = 5;

                if(binding.s1.isChecked())
                    UserManager.getCurrentUser().gcs_move = 1;
                if(binding.s2.isChecked())
                    UserManager.getCurrentUser().gcs_move = 2;
                if(binding.s3.isChecked())
                    UserManager.getCurrentUser().gcs_move = 3;
                if(binding.s4.isChecked())
                    UserManager.getCurrentUser().gcs_move = 4;
                if(binding.s5.isChecked())
                    UserManager.getCurrentUser().gcs_move = 5;
                if(binding.s6.isChecked())
                    UserManager.getCurrentUser().gcs_move = 6;
                UserManager.getCurrentUser().gcs_score =
                        UserManager.getCurrentUser().gcs_eye +
                                UserManager.getCurrentUser().gcs_voice +
                                UserManager.getCurrentUser().gcs_move;
                binding.gcsScore.setText(String.valueOf(UserManager.getCurrentUser().gcs_score));
            }
            else {
                Utils.toastinfo(context, "请连接设备");
            }
        });
        if(UserManager.getCurrentUser()!=null){

            if(UserManager.getCurrentUser().gcs_eye == 1)
                binding.y1.setChecked(true);
            if(UserManager.getCurrentUser().gcs_eye == 2)
                binding.y2.setChecked(true);
            if(UserManager.getCurrentUser().gcs_eye == 3)
                binding.y3.setChecked(true);
            if(UserManager.getCurrentUser().gcs_eye == 4)
                binding.y4.setChecked(true);

            if(UserManager.getCurrentUser().gcs_voice == 1)
                binding.l1.setChecked(true);
            if(UserManager.getCurrentUser().gcs_voice == 2)
                binding.l2.setChecked(true);
            if(UserManager.getCurrentUser().gcs_voice == 3)
                binding.l3.setChecked(true);
            if(UserManager.getCurrentUser().gcs_voice == 4)
                binding.l4.setChecked(true);
            if(UserManager.getCurrentUser().gcs_voice == 5)
                binding.l5.setChecked(true);


            if(UserManager.getCurrentUser().gcs_move == 1)
                binding.s1.setChecked(true);
            if(UserManager.getCurrentUser().gcs_move == 2)
                binding.s2.setChecked(true);
            if(UserManager.getCurrentUser().gcs_move == 3)
                binding.s3.setChecked(true);
            if(UserManager.getCurrentUser().gcs_move == 4)
                binding.s4.setChecked(true);
            if(UserManager.getCurrentUser().gcs_move == 5)
                binding.s5.setChecked(true);
            if(UserManager.getCurrentUser().gcs_move == 6)
                binding.s6.setChecked(true);
            binding.gcsScore.setText(String.valueOf(UserManager.getCurrentUser().gcs_score));
        }
    }
//    public void setsize() {
//        getWindow().setWindowAnimations(R.style.BottomDialogAnimation);
//        getWindow().setGravity(Gravity.CENTER);
//        WindowManager wm = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
//        DisplayMetrics dm = new DisplayMetrics();
//        wm.getDefaultDisplay().getMetrics(dm);
//        int width = dm.widthPixels/2 + dm.widthPixels/4 ;// 屏幕宽度（像素）
//        int height= dm.heightPixels/2+ dm.heightPixels/3 + dm.heightPixels/20 ; // 屏幕高度（像素）
//        float density = dm.density;//屏幕密度（0.75 / 1.0 / 1.5）
//        int densityDpi = dm.densityDpi;//屏幕密度dpi（120 / 160 / 240）
//        WindowManager.LayoutParams layoutParams = getWindow().getAttributes();
//        //这个地方可以用ViewGroup.LayoutParams.MATCH_PARENT属性，各位试试看看有没有效果
//        layoutParams.width = width;
//        layoutParams.height = height;
//        getWindow().setAttributes(layoutParams);
//    }
}
