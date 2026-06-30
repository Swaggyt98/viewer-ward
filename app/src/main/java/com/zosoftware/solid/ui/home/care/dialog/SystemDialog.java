package com.zosoftware.solid.ui.home.care.dialog;
//这个 NetworkDialog 类是一个自定义对话框，用于配置网络设置和蓝牙 UUID。NetworkDialog 继承自 AppDialog 类，并使用 DialogNetworksettingBinding 进行布局绑定。
import static android.content.Context.MODE_PRIVATE;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;

import com.zosoftware.solid.databinding.DialogSystemsettingBinding;
import com.zosoftware.solid.ui.AppDialog;
import com.zosoftware.solid.ui.home.care.CareFragment;

public class SystemDialog extends AppDialog<DialogSystemsettingBinding> {

    public SystemDialog(@NonNull Context context, Activity activity) {
        super(context, activity);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setsmallwindow();
    }

    @Override
    public void init() {
        loadCurrentValues();
        binding.cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dismiss();
            }
        });

        binding.confirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                saveValues();
                dismiss();
            }
        });

        binding.reset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                resetToDefaultValues();
            }
        });

    }
    private void loadCurrentValues() {
        SharedPreferences prefs = context.getSharedPreferences("range", MODE_PRIVATE);

        binding.hrMin.setText(prefs.getString("hr_min", "50"));
        binding.hrMax.setText(prefs.getString("hr_max", "100"));
        binding.rpmMin.setText(prefs.getString("rpm_min", "12"));
        binding.rpmMax.setText(prefs.getString("rpm_max", "30"));
        binding.boMin.setText(prefs.getString("bo_min", "95"));
        binding.boMax.setText(prefs.getString("bo_max", "100"));
        binding.tempMin.setText(prefs.getString("temp_min", "36.0"));
        binding.tempMax.setText(prefs.getString("temp_max", "37.2"));
        binding.sbpMin.setText(prefs.getString("sbp_min", "90"));
        binding.sbpMax.setText(prefs.getString("sbp_max", "139"));
        binding.dbpMin.setText(prefs.getString("dbp_min", "60"));
        binding.dbpMax.setText(prefs.getString("dbp_max", "89"));
        binding.mapMin.setText(prefs.getString("map_min", "70"));
        binding.mapMax.setText(prefs.getString("map_max", "105"));
    }

    private void saveValues() {
        SharedPreferences.Editor editor = context.getSharedPreferences("range", MODE_PRIVATE).edit();
        editor.putString("hr_min", binding.hrMin.getText().toString().trim());
        editor.putString("hr_max", binding.hrMax.getText().toString().trim());
        editor.putString("rpm_min", binding.rpmMin.getText().toString().trim());
        editor.putString("rpm_max", binding.rpmMax.getText().toString().trim());
        editor.putString("bo_min", binding.boMin.getText().toString().trim());
        editor.putString("bo_max", binding.boMax.getText().toString().trim());
        editor.putString("temp_min", binding.tempMin.getText().toString().trim());
        editor.putString("temp_max", binding.tempMax.getText().toString().trim());
        editor.putString("sbp_min", binding.sbpMin.getText().toString().trim());
        editor.putString("sbp_max", binding.sbpMax.getText().toString().trim());
        editor.putString("dbp_min", binding.dbpMin.getText().toString().trim());
        editor.putString("dbp_max", binding.dbpMax.getText().toString().trim());
        editor.putString("map_min", binding.mapMin.getText().toString().trim());
        editor.putString("map_max", binding.mapMax.getText().toString().trim());
        editor.apply();
        editor.commit();

        // 更新 CareFragment 中的静态变量
        updateCareFragmentValues();
    }

    @SuppressLint("SetTextI18n")
    private void resetToDefaultValues() {
        binding.hrMin.setText("50");
        binding.hrMax.setText("100");
        binding.rpmMin.setText("12");
        binding.rpmMax.setText("30");
        binding.boMin.setText("95");
        binding.boMax.setText("100");
        binding.tempMin.setText("36.0");
        binding.tempMax.setText("37.2");
        binding.sbpMin.setText("90");
        binding.sbpMax.setText("139");
        binding.dbpMin.setText("60");
        binding.dbpMax.setText("89");
        binding.mapMin.setText("70");
        binding.mapMax.setText("105");
    }

    private void updateCareFragmentValues() {
        CareFragment.hr_min = context.getSharedPreferences("range", MODE_PRIVATE).getString("hr_min", "50");
        CareFragment.hr_max = context.getSharedPreferences("range", MODE_PRIVATE).getString("hr_max", "100");
        CareFragment.rpm_min = context.getSharedPreferences("range", MODE_PRIVATE).getString("rpm_min", "12");
        CareFragment.rpm_max = context.getSharedPreferences("range", MODE_PRIVATE).getString("rpm_max", "30");
        CareFragment.bo_min = context.getSharedPreferences("range", MODE_PRIVATE).getString("bo_min", "95");
        CareFragment.bo_max = context.getSharedPreferences("range", MODE_PRIVATE).getString("bo_max", "100");
        CareFragment.tp_min = context.getSharedPreferences("range", MODE_PRIVATE).getString("temp_min", "36.0");
        CareFragment.tp_max = context.getSharedPreferences("range", MODE_PRIVATE).getString("temp_max", "37.2");
        CareFragment.sbp_min = context.getSharedPreferences("range", MODE_PRIVATE).getString("sbp_min", "90");
        CareFragment.sbp_max = context.getSharedPreferences("range", MODE_PRIVATE).getString("sbp_max", "139");
        CareFragment.dbp_min = context.getSharedPreferences("range", MODE_PRIVATE).getString("dbp_min", "60");
        CareFragment.dbp_max = context.getSharedPreferences("range", MODE_PRIVATE).getString("dbp_max", "89");
        CareFragment.map_min = context.getSharedPreferences("range", MODE_PRIVATE).getString("map_min", "70");
        CareFragment.map_max = context.getSharedPreferences("range", MODE_PRIVATE).getString("map_max", "105");
    }

    // 定义回调接口
    public interface OnDialogDismissListener {
        void onDialogDismiss();
    }

    private OnDialogDismissListener mListener;
    // 设置回调接口
    public void setOnDialogDismissListener(OnDialogDismissListener listener) {
        mListener = listener;
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        // 如果需要在按下返回键关闭对话框时也触发回调，可以在这里调用
        if (mListener != null) {
            mListener.onDialogDismiss();
        }
    }

    @Override
    public void dismiss() {
        super.dismiss();
        // 在对话框关闭时触发回调
        if (mListener != null) {
            mListener.onDialogDismiss();
        }
    }
}
