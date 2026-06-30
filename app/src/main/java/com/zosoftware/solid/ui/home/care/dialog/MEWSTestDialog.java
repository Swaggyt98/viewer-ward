package com.zosoftware.solid.ui.home.care.dialog;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;

import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.annotation.NonNull;

import com.zosoftware.solid.R;
import com.zosoftware.solid.databinding.MewsTestDialogBinding;
import com.zosoftware.solid.ui.AppDialog;

import com.zosoftware.solid.utils.MEWSCalculator;
import com.zosoftware.solid.utils.UserManager;
import com.zosoftware.solid.utils.Utils;


public class MEWSTestDialog extends AppDialog<MewsTestDialogBinding> {
    public MEWSTestDialog(@NonNull Context context, Activity activity) {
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
        // 开始计算按钮点击事件
        binding.startmewstest.setOnClickListener(view -> {
            if(UserManager.getCurrentUser()!=null) {
                if (binding.radioOption1.isChecked())
                    UserManager.getCurrentUser().conscious = 0;
                if (binding.radioOption2.isChecked())
                    UserManager.getCurrentUser().conscious = 1;
                if (binding.radioOption3.isChecked())
                    UserManager.getCurrentUser().conscious = 2;
                if (binding.radioOption4.isChecked())
                    UserManager.getCurrentUser().conscious = 3;

                int consciousnessLevel = UserManager.getCurrentUser().conscious;
                int hr = Integer.parseInt((UserManager.getCurrentUser().hr));
                int sbp = Integer.parseInt(UserManager.getCurrentUser().sbpressure);
                int bp = Integer.parseInt((UserManager.getCurrentUser().bp));
                double temp = Double.parseDouble(UserManager.getCurrentUser().temp);
                //计算MEWS评分
                UserManager.getCurrentUser().mews_score = MEWSCalculator.calculateEwsScore(hr, sbp, bp, temp, consciousnessLevel);
                UserManager.getCurrentUser().risk_level = MEWSCalculator.getRiskLevel(UserManager.getCurrentUser().mews_score);
                binding.mewsScore.setText(String.valueOf(UserManager.getCurrentUser().mews_score));
                binding.riskLevel.setText(UserManager.getCurrentUser().risk_level);
            }
            else {
                Utils.toastinfo(context, "请连接设备");
            }
        });
        if(UserManager.getCurrentUser()!=null) {
            if (UserManager.getCurrentUser().conscious == 0)
                binding.radioOption1.setChecked(true);
            if (UserManager.getCurrentUser().conscious == 1)
                binding.radioOption2.setChecked(true);
            if (UserManager.getCurrentUser().conscious == 2)
                binding.radioOption3.setChecked(true);
            if (UserManager.getCurrentUser().conscious == 3)
                binding.radioOption4.setChecked(true);
            binding.mewsScore.setText(String.valueOf(UserManager.getCurrentUser().mews_score));
            binding.riskLevel.setText(UserManager.getCurrentUser().risk_level);
        }
    }
}

