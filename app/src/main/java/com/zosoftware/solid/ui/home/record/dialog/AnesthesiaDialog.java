package com.zosoftware.solid.ui.home.record.dialog;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;

import com.zosoftware.solid.databinding.DialogAnestBinding;
import com.zosoftware.solid.ui.AppDialog;
import com.zosoftware.solid.ui.home.record.AnesthesiaTimer;
import com.zosoftware.solid.utils.UserManager;
import com.zosoftware.solid.utils.Utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;


public class AnesthesiaDialog extends AppDialog<DialogAnestBinding> {
    private final AnesthesiaTimer timer = AnesthesiaTimer.get();

    public AnesthesiaDialog(@NonNull Context context, Activity activity) {
        super(context, activity);
    }
    @SuppressLint("SetTextI18n")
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
        binding.ansetstart.setOnClickListener(view -> {
            if (!UserManager.getCurrentUser().is_anesthetized) {
                UserManager.getCurrentUser().is_anesthetized = true;
                UserManager.getCurrentUser().record.anesthesia_begin = new SimpleDateFormat("HH:mm:ss", Locale.getDefault())
                        .format(new Date());
                Utils.toastinfo(context,"麻醉开始时间：" + UserManager.getCurrentUser().record.anesthesia_begin);
            }
        });
        binding.surgerystart.setOnClickListener(view -> {
            if (UserManager.getCurrentUser().is_anesthetized) {
                timer.start();
                refresh();
                UserManager.getCurrentUser().record.operate_begin = new SimpleDateFormat("HH:mm:ss", Locale.getDefault())
                        .format(new Date());
                Utils.toastinfo(context,"手术开始时间：" + UserManager.getCurrentUser().record.operate_begin);
                binding.state.setText("手术中");
            }
        });
        binding.out.setOnClickListener(view -> {
            if (UserManager.getCurrentUser().is_anesthetized) {
                UserManager.getCurrentUser().record.out_time = new SimpleDateFormat("HH:mm:ss", Locale.getDefault())
                        .format(new Date());
                Utils.toastinfo(context,"拔管时间：" + UserManager.getCurrentUser().record.out_time);
            }
        });
        binding.in.setOnClickListener(view -> {
            if (UserManager.getCurrentUser().is_anesthetized) {
                UserManager.getCurrentUser().record.in_time = new SimpleDateFormat("HH:mm:ss", Locale.getDefault())
                        .format(new Date());
                Utils.toastinfo(context,"插管时间：" + UserManager.getCurrentUser().record.in_time);
            }
        });
        binding.surgeryend.setOnClickListener(view -> {
            if (UserManager.getCurrentUser().is_anesthetized) {
                UserManager.getCurrentUser().is_anesthetized = false;
                timer.stop();
                refresh();
                UserManager.getCurrentUser().record.operate_end = new SimpleDateFormat("HH:mm:ss", Locale.getDefault())
                        .format(new Date());
                Utils.toastinfo(context,"手术结束时间：" + UserManager.getCurrentUser().record.operate_end);
                binding.state.setText("未开始");
            }
        });
        binding.recordoutput.setOnClickListener(view -> {
            if (!UserManager.getCurrentUser().is_anesthetized) {
                Utils.toastinfo(context,"麻醉记录保存成功！");
                Utils.loginfo("record:" + UserManager.getCurrentUser().record);
            }
        });
    }
    @Override
    protected void onStart() {
        super.onStart();
        // 每次打开都监听刷新
        timer.setTickCallback(this::refresh);
    }

    @Override
    protected void onStop() {
        super.onStop();
        // 取消回调，但计时器仍在跑
        timer.setTickCallback(null);
    }

    private void refresh() {
        binding.time.setText(timer.formatted());
    }
}
