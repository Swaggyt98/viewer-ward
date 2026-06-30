package com.zosoftware.solid.ui.home.care;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.util.Log;
import android.view.View;

import android.app.AlertDialog;
import android.widget.EditText;
import android.text.InputType;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import com.github.mikephil.charting.data.Entry;

import com.zosoftware.solid.MyApplication;
import com.zosoftware.solid.R;
import com.zosoftware.solid.api.Api;
import com.zosoftware.solid.bean.User;
import com.zosoftware.solid.bean.UserData;
import com.zosoftware.solid.bean.UserInfo;
import com.zosoftware.solid.databinding.FragmentCareBinding;
import com.zosoftware.solid.ui.AppFragment;
import com.zosoftware.solid.ui.home.care.dialog.GCSTestDialog;
import com.zosoftware.solid.ui.home.care.dialog.MEWSTestDialog;

import com.zosoftware.solid.utils.MqttManager;
import com.zosoftware.solid.ui.home.care.dialog.BPTestDialog;
import com.zosoftware.solid.ui.home.care.dialog.NetworkDialog;
import com.zosoftware.solid.ui.home.care.dialog.SystemDialog;

import com.zosoftware.solid.utils.UserManager;
import com.zosoftware.solid.utils.Utils;

import java.text.SimpleDateFormat;
import java.util.ArrayList;

import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import java.util.concurrent.Executors;

import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import com.zosoftware.solid.utils.ChartHelper;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

public class CareFragment extends AppFragment<FragmentCareBinding> implements View.OnClickListener {
    private List<Entry> mData1 = new ArrayList<>();
    private List<Entry> mData2 = new ArrayList<>();
    private List<Entry> mData3 = new ArrayList<>();
    boolean drawing = true;
    public static String hr_min = "";
    public static String hr_max = "";
    public static String rpm_min = "";
    public static String rpm_max = "";
    public static String bo_min = "";
    public static String bo_max = "";
    public static String tp_min = "";
    public static String tp_max = "";
    public static String sbp_min = "";
    public static String sbp_max = "";
    public static String dbp_min = "";
    public static String dbp_max = "";
    public static String map_min = "";
    public static String map_max = "";

    private static int respminYValue;
    private static int respmaxYValue;
    private static int initialized_chat = 0;
    private static int respmaxCount = 1000;
    private ScheduledExecutorService autoUploadExecutor;
    private boolean isAutoUploading = false;
    private boolean isUserDataInitialized = false;
    private boolean frozen1 = false;
    private boolean frozen2 = false;
    private boolean frozen3 = false;
    private boolean hr_isconnected = false;
    private final int valueColor1 = Color.parseColor("#90EE90"); //ECG
    private final int valueColor2 = Color.parseColor("#FFFF00"); //RP
    private final int valueColor3 = Color.parseColor("#2979FF"); //BVP
    private String[] last_bp = {"XXX","XX","XX"};
    private String[] new_bp = {"XXX","XX","XX"};
    private String last_time = "2025/5/XX XX:XX";
    private String new_time = "2025/5/XX XX:XX";
    // 报警相关
    private final Alert tempAlert = new Alert("体温");
    private final Alert hrAlert = new Alert("心率");
    private final Alert rpmAlert = new Alert("呼吸率");
    private final Alert boAlert = new Alert("血氧");

    MqttManager mqttManager = MyApplication.getMqttManager();
    @SuppressLint("SetTextI18n")
    @Override
    public void init() {
        binding.sendmessage.setOnClickListener(this);
        binding.networksetting.setOnClickListener(this);
        binding.bptest.setOnClickListener(this);
        binding.systemsetting.setOnClickListener(this);
        binding.mewscalculate.setOnClickListener(this);
        binding.gcscalculate.setOnClickListener(this);
        binding.freeze1.setOnClickListener(this);
        binding.freeze2.setOnClickListener(this);
        binding.freeze3.setOnClickListener(this);
//        binding.anaesthetize.setOnClickListener(this);
        // 开始发送数据
        mqttManager.startSendingMessages();
        UserManager.mqttManager = mqttManager;
        // 波形初始化
        initChart();
        // 初始化报警阈值显示（默认值）
        binding.hrMax.setText(hr_max.isEmpty()?"100":hr_max);
        binding.hrMin.setText(hr_min.isEmpty()?"50":hr_min);
        binding.tpMax.setText(tp_max.isEmpty()?"37.2":tp_max);
        binding.tpMin.setText(tp_min.isEmpty()?"36.0":tp_min);
        binding.rpmMax.setText(rpm_max.isEmpty()?"30":rpm_max);
        binding.rpmMin.setText(rpm_min.isEmpty()?"12":rpm_min);
        binding.boMax.setText(rpm_max.isEmpty()?"100":bo_max);
        binding.boMin.setText(rpm_min.isEmpty()?"95":bo_min);
        binding.sbpMax.setText(sbp_max.isEmpty()?"139":sbp_max);
        binding.sbpMin.setText(sbp_min.isEmpty()?"90":sbp_min);
        binding.dbpMax.setText(dbp_max.isEmpty()?"89":dbp_max);
        binding.dbpMin.setText(dbp_min.isEmpty()?"60":dbp_min);
        binding.mapMax.setText(map_max.isEmpty()?"105":map_max);
        binding.mapMin.setText(map_min.isEmpty()?"70":map_min);
//        binding.bpHistory.setText(last_bp[0]+"/"+last_bp[1]);
//        binding.mapHistory.setText("("+last_bp[2]+")");
//        binding.timeHistory.setText(last_time);
        // 初始化输入框
        initEditableTextViews();
        // 使用线程池来处理数据更新
        ExecutorService executor = Executors.newSingleThreadExecutor();

        UserManager.ecgdatacallback = ecg -> {
            executor.execute(() -> {
                try {
                    if (drawing) {
                        activity.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                // Set data to the chart
                                //Utils.loginfo("testecg:" + ecg);
                                if (ecg > 30000 || ecg < -20000) {
                                    binding.sensor1.setVisibility(View.VISIBLE);
                                    binding.waveView1.setVisibility(View.GONE);
                                    binding.sensor1text.setTextColor(Color.YELLOW);
                                    hr_isconnected = false;
                                }
                                else{
                                    binding.sensor1.setVisibility(View.GONE);
                                    binding.waveView1.setVisibility(View.VISIBLE);
                                    ChartHelper.addEntry(mData1, binding.waveView1, valueColor1, ecg, 1000);
                                    hr_isconnected = true;
                                }
                                //ChartHelper.addEntry(mData1, binding.waveView1, valueColor1, ecg, 1000);
                                InitUserInformation();
                                updatePhysiologicalData();
                                ResetPhysiologicalData();
                            }

                        });
                    } else {
                        // Handle the non-drawing state
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
        };

        UserManager.respdatacallback = resp -> {
            try {
                if (drawing) {
                    activity.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            // Set data to the chart
                            if (initialized_chat == 0) {
                                respminYValue = 300;
                                respmaxYValue = -300;
                                ChartHelper.deinitChart(binding.waveView2);
                                ChartHelper.initChart(mData2, binding.waveView2, valueColor2, respmaxYValue, respminYValue, respmaxCount);
                                initialized_chat = 1;
                            }
                            if (resp < 2000 && resp > -2000 && hr_isconnected) {
                                binding.sensor2.setVisibility(View.GONE);
                                binding.waveView2.setVisibility(View.VISIBLE);
                                ChartHelper.addEntry(mData2, binding.waveView2, valueColor2, resp, respmaxCount);
                                if (resp < respminYValue || resp > respmaxYValue) {
                                    int baseValue = (int) resp / 20 * 20;
                                    respminYValue = baseValue;
                                    respmaxYValue = baseValue + 600;
                                    ChartHelper.deinitChart(binding.waveView2);
                                    ChartHelper.initChart(mData2, binding.waveView2, valueColor2, respmaxYValue, respminYValue, respmaxCount);
                                }
//                                Log.d("testdataresp", "呼吸波值: " + resp);
                            }
                            else {
                                binding.sensor2.setVisibility(View.VISIBLE);
                                binding.waveView2.setVisibility(View.GONE);
                                ChartHelper.addEntry(mData2, binding.waveView2, valueColor2, resp, 1000);
                                //ChartHelper.addEntry(mData2, binding.waveView2, valueColor2, 0, respmaxCount);
                            }
//                            if (resp < 20000) {
//                                if (initialized_chat == 0) {
//                                    int baseValue = (int) resp / 20 * 20;
//                                    respminYValue = baseValue;
//                                    respmaxYValue = baseValue + 40;
//                                    ChartHelper.deinitChart(binding.waveView2);
//                                    ChartHelper.initChart(mData2, binding.waveView2, valueColor2, respmaxYValue, respminYValue, 3000);
//                                    initialized_chat = 1;
//                                }
//                                ChartHelper.addEntry(mData2, binding.waveView2, valueColor2, resp, 2000);
//                                if (resp < respminYValue || resp > respmaxYValue) {
//                                    int baseValue = (int) resp / 20 * 20;
//                                    respminYValue = baseValue;
//                                    respmaxYValue = baseValue + 40;
//                                    ChartHelper.deinitChart(binding.waveView2);
//                                    ChartHelper.initChart(mData2, binding.waveView2, valueColor2, respmaxYValue, respminYValue, 3000);
//                                }
//                                Log.d("testdataresp", "呼吸波值: " + resp);
//                            }
//                            else{
//                                binding.sensor2.setVisibility(View.VISIBLE);
//                                binding.waveView2.setVisibility(View.GONE);
//                                binding.sensor2text.setTextColor(Color.YELLOW);
//                            }
                        }
                    });
                } else {
                    // Handle the non-drawing state
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        };

        UserManager.bvpdatacallback = bvp -> {
            try {
                if (drawing) {
                    activity.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            // Set data to the chart
                            if (bvp == 0) {
                                binding.sensor3.setVisibility(View.VISIBLE);
                                binding.waveView3.setVisibility(View.GONE);
                                binding.sensor3text.setTextColor(Color.YELLOW);
                            }
                            else{
//                                executor.schedule(() -> {
//                                    // 这里放置需要延时执行的代码
//                                    if (ecg <100000 && ecg>-100000){
//                                        binding.sensor1.setVisibility(View.GONE);
//                                        binding.waveView1.setVisibility(View.VISIBLE);
//                                        ChartHelper.addEntry(mData, binding.waveView1, ecg);
//                                    }
//                                }, 1, TimeUnit.SECONDS);
                                binding.sensor3.setVisibility(View.GONE);
                                binding.waveView3.setVisibility(View.VISIBLE);
                                ChartHelper.addEntry(mData3, binding.waveView3, valueColor3, bvp, 1000);
                            }
                            //ChartHelper.addEntry(mData3, binding.waveView3, valueColor3, bvp, 1000);
                            //Log.d("testdatabvp", "脉搏波值: " + bvp);
                        }
                    });
                } else {
                    // Handle the non-drawing state
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        };
    }

    private void initChart() {
        ChartHelper.initChart(mData1,binding.waveView1, valueColor1, 25000, -15000, 1000);
        ChartHelper.initChart(mData2,binding.waveView2, valueColor2, 4000, 3000, respmaxCount);
        ChartHelper.initChart(mData3,binding.waveView3, valueColor3, 150, 0, 1000);
    }
    private void clearChart() {
        mData1.clear();
        mData2.clear();
        mData3.clear();
        ChartHelper.showEntry(mData1, binding.waveView1, valueColor1);
        ChartHelper.showEntry(mData2, binding.waveView2, valueColor2);
        ChartHelper.showEntry(mData3, binding.waveView3, valueColor3);
    }
    @SuppressLint("SetTextI18n")
    private void updatePhysiologicalData() {
        User currentUser = UserManager.getCurrentUser();
        if (currentUser == null) {
            return;
        }
        // Get physiological data from current user
        String tempStr = currentUser.temp;
        String hrStr = currentUser.hr;
        String rpmStr = currentUser.bp;
        String sbpStr = currentUser.sbpressure;
        String dbpStr = currentUser.dbpressure;
        String mapStr = currentUser.mapressure;
        String boStr = currentUser.bo;
        String[] bpStr = {sbpStr,dbpStr,mapStr};
        String timeStr = getCurrentFormattedTime();
//        if (!Objects.equals(sbpStr, new_bp[0])) {
//            last_time = new_time;
//            new_time = timeStr;
//            last_bp = new_bp;
//            new_bp = bpStr;
//            Utils.loginfo("last_bp:" + Arrays.toString(last_bp));
//            Utils.loginfo("new_bp:" + Arrays.toString(new_bp));
//            Utils.loginfo("last_time:" + last_time);
//            Utils.loginfo("new_time:" + new_time);
//        }
        binding.temp.setText(tempStr);
        binding.bpm.setText(hrStr);
        //binding.rpm.setText(Integer.parseInt(rpmStr)<1000?rpmStr:"0");
        binding.rpm.setText(rpmStr);
        binding.sbp.setText(sbpStr + "/");
        binding.dbp.setText(dbpStr);
        binding.map.setText("(" + mapStr + ")");
        binding.bo.setText(boStr);
//        binding.bpHistory.setText(last_bp[0]+"/"+last_bp[1]);
//        binding.mapHistory.setText("("+last_bp[2]+")");
//        binding.timeHistory.setText(last_time);
        // Convert to numerical values with default values for empty strings
        double temp = tempStr.isEmpty() ? 0.0 : Double.parseDouble(tempStr);
        int hr = hrStr.isEmpty() ? 0 : Integer.parseInt(hrStr);
        int rpm = rpmStr.isEmpty() ? 0 : Integer.parseInt(rpmStr);
        int sbp = sbpStr.isEmpty() ? 0 : (int) Float.parseFloat(sbpStr);
        int dbp = dbpStr.isEmpty() ? 0 : (int) Float.parseFloat(dbpStr);
        int map = dbpStr.isEmpty() ? 0 : (int) Float.parseFloat(mapStr);
        int bo = boStr.isEmpty() ? 0 : (int) Float.parseFloat(boStr);
        int warningColor = Color.RED;

        //double temp = Double.parseDouble(currentUser.temp);
        double temp_l = tp_min.isEmpty() ? 36.0 : Double.parseDouble(tp_min);
        double temp_h = tp_max.isEmpty() ? 37.2 : Double.parseDouble(tp_max);
        if (temp == 99.0){
            binding.temp.setVisibility(View.GONE);
            binding.tpsensor.setVisibility(View.VISIBLE);
        }
        else{
            binding.temp.setVisibility(View.VISIBLE);
            binding.tpsensor.setVisibility(View.GONE);
            if (temp < temp_l || temp > temp_h) {
                binding.temp.setTextColor(warningColor);
                tempAlert.alertResponse();
            } else {
                binding.temp.setTextColor(Color.WHITE);
                tempAlert.reset();
            }
        }

        //int hr = Integer.parseInt(currentUser.hr);
        if (hr == 0){
            binding.bpm.setVisibility(View.GONE);
            binding.hrsensor.setVisibility(View.VISIBLE);
        }
        else{
            binding.bpm.setVisibility(View.VISIBLE);
            binding.hrsensor.setVisibility(View.GONE);
            int hr_l = hr_min.isEmpty() ? 50 : Integer.parseInt(hr_min);
            int hr_h = hr_max.isEmpty() ? 100 : Integer.parseInt(hr_max);
            if (hr < hr_l || hr > hr_h) {
                binding.bpm.setTextColor(warningColor);
                hrAlert.alertResponse();
            } else {
                binding.bpm.setTextColor(Color.parseColor("#90EE90"));
                hrAlert.reset();
            }
        }

        //int rpm = Integer.parseInt(currentUser.bp);
        if (!hr_isconnected){
            binding.rpm.setVisibility(View.GONE);
            binding.rrsensor.setVisibility(View.VISIBLE);
        }
        else{
            binding.rpm.setVisibility(View.VISIBLE);
            binding.rrsensor.setVisibility(View.GONE);
            int rpm_l = rpm_min.isEmpty() ? 12 : Integer.parseInt(rpm_min);
            int rpm_h = rpm_max.isEmpty() ? 30 : Integer.parseInt(rpm_max);
            if (rpm < rpm_l || rpm > rpm_h) {
                binding.rpm.setTextColor(warningColor);
                rpmAlert.alertResponse();
            } else {
                binding.rpm.setTextColor(Color.parseColor("#FFFF00"));
                rpmAlert.reset();
            }
        }

        //int sbp = Integer.parseInt(currentUser.sbpressure);
        int sbp_l = sbp_min.isEmpty() ? 90 : Integer.parseInt(sbp_min);
        int sbp_h = sbp_max.isEmpty() ? 139 : Integer.parseInt(sbp_max);
        if (sbp < sbp_l || sbp > sbp_h) {
            binding.sbp.setTextColor(warningColor);
        } else {
            binding.sbp.setTextColor(Color.parseColor("#d2691e"));
        }

        //int dbp = Integer.parseInt(currentUser.dbpressure);
        int dbp_l = dbp_min.isEmpty() ? 60 : Integer.parseInt(dbp_min);
        int dbp_h = dbp_max.isEmpty() ? 89 : Integer.parseInt(dbp_max);
        if (dbp < dbp_l || dbp > dbp_h) {
            binding.dbp.setTextColor(warningColor);
        } else {
            binding.dbp.setTextColor(Color.parseColor("#d2691e"));
        }

        //int map = Integer.parseInt(currentUser.mapressure);
        int map_l = map_min.isEmpty() ? 70 : Integer.parseInt(map_min);
        int map_h = map_max.isEmpty() ? 105 : Integer.parseInt(map_max);
        if (map < map_l || map > map_h) {
            binding.map.setTextColor(warningColor);
        } else {
            binding.map.setTextColor(Color.parseColor("#d2691e"));
        }

        //int bo = Integer.parseInt(currentUser.bo);
        if (bo == 0){
            binding.bo.setVisibility(View.GONE);
            binding.bosensor.setVisibility(View.VISIBLE);
        }
        else{
            binding.bo.setVisibility(View.VISIBLE);
            binding.bosensor.setVisibility(View.GONE);
            int bo_l = bo_min.isEmpty() ? 95 : Integer.parseInt(bo_min);
            int bo_h = bo_max.isEmpty() ? 100 : Integer.parseInt(bo_max);
            if (bo < bo_l || bo > bo_h) {
                binding.bo.setTextColor(warningColor);
                boAlert.alertResponse();
            } else {
                binding.bo.setTextColor(Color.parseColor("#87CEEB"));
                boAlert.reset();
            }
        }
    }
    private void initEditableTextViews() {
        // 为每个需要编辑的TextView设置点击监听器
        binding.username.setOnClickListener(this::showEditDialog);
        binding.gender.setOnClickListener(this::showEditDialog);
        binding.age.setOnClickListener(this::showEditDialog);
        binding.department.setOnClickListener(this::showEditDialog);
        binding.bloodtype.setOnClickListener(this::showEditDialog);
        binding.bednum.setOnClickListener(this::showEditDialog);
    }
    @SuppressLint("SetTextI18n")
    private void ResetPhysiologicalData() {
        User currentUser = UserManager.getCurrentUser();
        if (currentUser == null) {
            drawing = false;
            binding.bpm.setText("HR");
            binding.bpm.setTextColor(Color.parseColor("#90EE90"));
            binding.temp.setText("TP");
            binding.temp.setTextColor(Color.WHITE);
            binding.rpm.setText("RR");
            binding.rpm.setTextColor(Color.parseColor("#FFFF00"));
            binding.sbp.setText("118/");
            binding.sbp.setTextColor(Color.parseColor("#d2691e"));
            binding.dbp.setText("76");
            binding.dbp.setTextColor(Color.parseColor("#d2691e"));
            binding.map.setText("(90)");
            binding.map.setTextColor(Color.parseColor("#d2691e"));
            binding.bo.setText("BO");
            binding.bo.setTextColor(Color.parseColor("#87CEEB"));
            binding.tpsensor.setVisibility(View.GONE);
            binding.temp.setVisibility(View.VISIBLE);
            binding.hrsensor.setVisibility(View.GONE);
            binding.bpm.setVisibility(View.VISIBLE);
            binding.rrsensor.setVisibility(View.GONE);
            binding.rpm.setVisibility(View.VISIBLE);
            binding.bosensor.setVisibility(View.GONE);
            binding.bo.setVisibility(View.VISIBLE);
            binding.tpsensor.setVisibility(View.GONE);
            binding.temp.setVisibility(View.VISIBLE);
            binding.sensor1.setVisibility(View.GONE);
            binding.waveView1.setVisibility(View.VISIBLE);
            binding.sensor2.setVisibility(View.GONE);
            binding.waveView2.setVisibility(View.VISIBLE);
            binding.sensor3.setVisibility(View.GONE);
            binding.waveView3.setVisibility(View.VISIBLE);
//        binding.mapHistory.setText("("+last_bp[2]+")");
//        binding.timeHistory.setText(last_time);

            clearChart();
        }
        else {
            drawing = true;
            return;
        }
    }
    private void showEditDialog(View view) {
        // 创建一个输入框对话框
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        EditText input = new EditText(context);
        input.setInputType(InputType.TYPE_CLASS_TEXT);

        // 设置输入框的默认值为当前TextView的值
        if (view.getId() == R.id.username) {
            input.setText(((TextView)view).getText());
            input.setInputType(InputType.TYPE_CLASS_TEXT);
        } else if (view.getId() == R.id.gender) {
            input.setText(((TextView)view).getText());
            input.setInputType(InputType.TYPE_CLASS_TEXT);
            input.setHint("请输入男或女");
        } else if (view.getId() == R.id.age) {
            input.setText(((TextView)view).getText());
            input.setInputType(InputType.TYPE_CLASS_NUMBER);
        } else if (view.getId() == R.id.department) {
            input.setText(((TextView)view).getText());
            input.setInputType(InputType.TYPE_CLASS_TEXT);
        } else if (view.getId() == R.id.bloodtype) {
            input.setText(((TextView)view).getText());
            input.setInputType(InputType.TYPE_CLASS_TEXT);
            input.setHint("请输入A、B、AB或O型");
        } else if (view.getId() == R.id.bednum) {
            input.setText(((TextView)view).getText());
            input.setInputType(InputType.TYPE_CLASS_NUMBER);
        }

        builder.setView(input);
        // 设置对话框标题
        String title = "";
        if (view.getId() == R.id.username) {
            title = "修改姓名";
        } else if (view.getId() == R.id.gender) {
            title = "修改性别";
        } else if (view.getId() == R.id.age) {
            title = "修改年龄";
        } else if (view.getId() == R.id.department) {
            title = "修改科室";
        } else if (view.getId() == R.id.bloodtype) {
            title = "修改血型";
        } else if (view.getId() == R.id.bednum) {
            title = "修改病床号";
        }
        builder.setTitle(title);
        builder.setPositiveButton("确定", (dialog, which) -> {
            String newValue = input.getText().toString();
            // 更新TextView的值
            ((TextView)view).setText(newValue);
            // 同步更新User对象中的值
            updateUserInformation();
        });
        builder.setNegativeButton("取消", (dialog, which) -> dialog.cancel());
        builder.show();
    }

    private void updateUserInformation() {
        User currentUser = UserManager.getCurrentUser();
        if (currentUser == null) {

            Utils.toastinfo(context,"请先连接设备再更新");
            return;
        }
        currentUser.username = binding.username.getText().toString();
        currentUser.gender = binding.gender.getText().toString();
        try {
            currentUser.age = Integer.parseInt(binding.age.getText().toString());
        } catch (NumberFormatException e) {
            Utils.toastinfo(context, "年龄必须是数字");
        }
        currentUser.department = binding.department.getText().toString();
        currentUser.bloodtype = binding.bloodtype.getText().toString();
        currentUser.bednum = binding.bednum.getText().toString();
    }
    private void InitUserInformation() {
        if (!isUserDataInitialized && UserManager.getCurrentUser()!=null && UserManager.getCurrentUser().userid!=null){
            binding.username.setText(UserManager.getCurrentUser().username);
            binding.gender.setText(UserManager.getCurrentUser().gender);
            binding.age.setText(UserManager.getCurrentUser().ageStr);
            binding.department.setText(UserManager.getCurrentUser().department);
            binding.bloodtype.setText(UserManager.getCurrentUser().bloodtype);
            binding.bednum.setText(UserManager.getCurrentUser().bednum);
            isUserDataInitialized = true;
        }
    }

    private void update2cloud() {
        if(UserManager.getCurrentUser() != null) {
            UserData userData = UserManager.getCurrentUser().toUserData();
            Utils.loginfo("currentData" + ":" + userData);
            UserInfo userInfo = UserManager.getCurrentUser().toUserInfo();
//            userData.userid = "2222";
//            userInfo.userid = "2222";
            JSONObject userInfoJson = (JSONObject) JSON.toJSON(userInfo);
            JSONObject userDataJson = (JSONObject) JSON.toJSON(userInfo);
            String info_api = Api.adduserinfo;
            String data_api = Api.adduserdata;
            // post userinfo
            Api.Post(context, info_api, userInfoJson, new Callback() {
                @Override
                public void onFailure(@NonNull Call call, @NonNull IOException e) {
                    activity.runOnUiThread(() -> Toast.makeText(context, "提交失败！", Toast.LENGTH_SHORT).show());
                    e.printStackTrace();
                }

                @Override
                public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                    try {
                        String info_result = response.body().string();
                        Utils.loginfo(info_api + ":" + info_result);
//                         post userdata
                        Api.Post(context, data_api, userDataJson, new Callback() {
                            @Override
                            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                                activity.runOnUiThread(() -> Toast.makeText(context, "提交失败！", Toast.LENGTH_SHORT).show());
                                e.printStackTrace();
                            }

                            @Override
                            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                                try {
                                    String data_result = response.body().string();
                                    Utils.loginfo(info_api + ":" + data_result);
                                    response.body().close();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        });
                        response.body().close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
        else {
            Utils.toastinfo(context,"未选择病人");
        }
    }
    private void startAutoUpload() {
        if (autoUploadExecutor == null) {
            autoUploadExecutor = Executors.newScheduledThreadPool(1);
        }
        autoUploadExecutor.scheduleWithFixedDelay(() -> {
            if (isAutoUploading) {
                update2cloud();
            }
        }, 0, 1, TimeUnit.SECONDS); // 每1秒上传一次
    }

    // 新增：停止自动上传的方法
    private void stopAutoUpload() {
        if (autoUploadExecutor != null) {
            autoUploadExecutor.shutdownNow();
            autoUploadExecutor = null;
        }
    }
    // 获取当前时间并格式化为"2025/5/11 14:13"形式
    private String getCurrentFormattedTime() {
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/M/d HH:mm", Locale.getDefault());
        return sdf.format(calendar.getTime());
    }

    @Override
    public void onPause() {
        super.onPause();
        stopAutoUpload();
    }

    @Override
    public void onResume() {
        super.onResume();
        showuserinfo();
        ResetPhysiologicalData();
    }

    private void showuserinfo() {
        if (UserManager.getCurrentUser() == null) {
            return;
        }
        drawing = true;
    }
    @Override
    public void onDestroy() {
        super.onDestroy();
        Log.d("TAG", "onDestroy: ");
        drawing = false;
    }

    @Override
    public void initdata() {

    }

    @Override
    public void onClick(View view) {
        if(view.getId()== R.id.sendmessage) {
            if(UserManager.getCurrentUser() != null) {
                if(UserManager.getCurrentUser().userid != null) {
                    // 切换自动上传状态
                    isAutoUploading = !isAutoUploading;

                    if (isAutoUploading) {
                        // 启动自动上传
                        startAutoUpload();
                        Utils.toastinfo(context, "开始自动上传");
                    } else {
                        // 停止自动上传
                        stopAutoUpload();
                        Utils.toastinfo(context, "停止自动上传");
                    }
                }
                else {
                    Utils.toastinfo(context,"请完善病人信息");
                }
            }
            else {
                Utils.toastinfo(context,"请连接设备");
            }
        }
        if(view.getId()== R.id.bptest) {
            BPTestDialog dialog =  new BPTestDialog(context,activity);
            dialog.callBack = result -> showuserinfo();
            dialog.show();
        }
        if(view.getId()== R.id.networksetting) {
            new NetworkDialog(context,activity).show();
        }
        if(view.getId()== R.id.systemsetting) {
            SystemDialog dialog = new SystemDialog(context, activity);
            // 设置回调接口
            dialog.setOnDialogDismissListener(new SystemDialog.OnDialogDismissListener() {
                @Override
                public void onDialogDismiss() {
                    binding.hrMax.setText(hr_max.isEmpty()?"100":hr_max);
                    binding.hrMin.setText(hr_min.isEmpty()?"50":hr_min);
                    binding.tpMax.setText(tp_max.isEmpty()?"37.2":tp_max);
                    binding.tpMin.setText(tp_min.isEmpty()?"36.0":tp_min);
                    binding.rpmMax.setText(rpm_max.isEmpty()?"30":rpm_max);
                    binding.rpmMin.setText(rpm_min.isEmpty()?"12":rpm_min);
                    binding.boMax.setText(rpm_max.isEmpty()?"100":bo_max);
                    binding.boMin.setText(rpm_min.isEmpty()?"95":bo_min);
                    binding.sbpMax.setText(sbp_max.isEmpty()?"139":sbp_max);
                    binding.sbpMin.setText(sbp_min.isEmpty()?"90":sbp_min);
                    binding.dbpMax.setText(dbp_max.isEmpty()?"89":dbp_max);
                    binding.dbpMin.setText(dbp_min.isEmpty()?"60":dbp_min);
                    binding.mapMax.setText(map_max.isEmpty()?"105":map_max);
                    binding.mapMin.setText(map_min.isEmpty()?"70":map_min);
                }
            });
            dialog.show();
        }
        if(view.getId()== R.id.mewscalculate) {
            new MEWSTestDialog(context,activity).show();
        }
        if(view.getId()== R.id.gcscalculate) {
            new GCSTestDialog(context,activity).show();
        }
//        if(view.getId()== R.id.anaesthetize) {
//            if(UserManager.getCurrentUser() != null) {
//                new AnesthesiaDialog(context, activity).show();
//            }
//            else {
//                Utils.toastinfo(context,"请连接设备");
//            }
//        }
        if(view.getId()== R.id.freeze1) {
            if (!frozen1) {
                // 冻结操作
                ChartHelper.freezeChart(binding.waveView1);
                frozen1 = true;
                binding.freeze1.setText("解冻");
            }
            else {
                // 解冻操作
                ChartHelper.unfreezeChart(binding.waveView1);
                frozen1 = false;
                binding.freeze1.setText("冻结");
            }
        }
        if(view.getId()== R.id.freeze2) {
            if (!frozen2) {
                // 冻结操作
                ChartHelper.freezeChart(binding.waveView2);
                frozen2 = true;
                binding.freeze2.setText("解冻");
            }
            else {
                // 解冻操作
                ChartHelper.unfreezeChart(binding.waveView2);
                frozen2 = false;
                binding.freeze2.setText("冻结");
            }
        }
        if(view.getId()== R.id.freeze3) {
            if (!frozen3) {
                // 冻结操作
                ChartHelper.freezeChart(binding.waveView3);
                frozen3 = true;
                binding.freeze3.setText("解冻");
            }
            else {
                // 解冻操作
                ChartHelper.unfreezeChart(binding.waveView3);
                frozen3 = false;
                binding.freeze3.setText("冻结");
            }
        }
    }
}