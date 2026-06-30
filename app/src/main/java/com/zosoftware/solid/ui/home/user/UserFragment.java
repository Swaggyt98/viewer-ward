package com.zosoftware.solid.ui.home.user;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.chad.library.adapter4.viewholder.QuickViewHolder;
import com.google.zxing.integration.android.IntentIntegrator;
import com.zosoftware.solid.R;
import com.zosoftware.solid.api.Api;
import com.zosoftware.solid.bean.User;
import com.zosoftware.solid.bean.UserData;
import com.zosoftware.solid.bean.UserInfo;
import com.zosoftware.solid.databinding.FragmentUserBinding;
import com.zosoftware.solid.ui.AppFragment;
import com.zosoftware.solid.ui.home.care.dialog.NetworkDialog;
import com.zosoftware.solid.ui.home.device.DeviceActivity;
import com.zosoftware.solid.utils.UserManager;
import com.zosoftware.solid.utils.Utils;

import java.io.IOException;
import java.util.Arrays;
import java.util.Objects;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

public class UserFragment extends AppFragment<FragmentUserBinding> implements View.OnClickListener {
    public interface Scancallback   {
        void doScanQRCodecallback(String code) ;
    }

    public static Scancallback scancallback;
    @Override
    public void init() {
        binding.addDev.setOnClickListener(this);
        binding.rmvDev.setOnClickListener(this);
        binding.unsDev.setOnClickListener(this);
        binding.devicerecycleview.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false));
        binding.devicerecycleview.setAdapter(useradapter);
        useradapter.submitList(UserManager.userList);
        useradapter.addOnItemChildClickListener(R.id.scanusercode, (baseQuickAdapter, view, i) -> {
            IntentIntegrator integrator = new IntentIntegrator(getActivity());
            integrator.initiateScan();
            scancallback = new Scancallback() {
                @Override
                public void doScanQRCodecallback(String code) {
                    Utils.loginfo(code);
                    //parseuserinfo(code,i);
                    parseuserinfo(code, i); //静态解码
                }
            };
        });

        useradapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            @Override
            public void onClick(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
                if (UserManager.sel_ind ==-1) {
                    UserManager.sel_ind = i;
                }
                useradapter.submitList(UserManager.userList);
            }
        });
    }
    @SuppressLint("NotifyDataSetChanged")
    private void parseuserinfo(String code, int i) {
        String[] userlist1 = code.split("\n");
        String[] userlist2 = code.split(" ");
        Utils.loginfo("userlist1:" + Arrays.toString(userlist1));
        Utils.loginfo("userlist1.length:" + userlist1.length);
        Utils.loginfo("userlist2:" + Arrays.toString(userlist2));
        Utils.loginfo("userlist2.length:" + userlist2.length);
        String[] userlist = new String[0];
        if (userlist1.length > 10) {
            userlist = userlist1;
        }
        else{
            if (userlist2.length > 10){
                userlist = userlist2;
            }
            else {
                Utils.loginfo("二维码格式有误");
            }
        }
        try {
            for (String lin : userlist) {
                lin = lin.trim();
                if (lin.isEmpty()) {
                    continue; // 跳过空内容
                }
                if (!lin.contains("：")) {
                    Utils.loginfo("无效的行格式: " + lin);
                    continue; // 跳过格式不正确的行
                }
                String[] parts = lin.split("：");
                if (parts.length < 2) {
                    Utils.loginfo("无效的行格式: " + lin);
                    continue; // 跳过格式不正确的行
                }
                String key = parts[0].trim();
                String value = parts[1].trim();

                Utils.loginfo("key: " + key + ", value: " + value);
                if (key.equals("ID号")) {
                    UserManager.userList.get(i).userid = value;
                }
                if (key.equals("姓名")) {
                    UserManager.userList.get(i).username = value;
                }
                if (key.equals("性别")) {
                    UserManager.userList.get(i).gender = value;
                }
                if (key.equals("年龄")) {
                    UserManager.userList.get(i).ageStr = value;
                    UserManager.userList.get(i).age = 10;
                }
                if (key.equals("出生日期")) {
                    UserManager.userList.get(i).birthdate = value;
                }
                if (key.equals("身份证号")) {
                    UserManager.userList.get(i).ID_number = value;
                }
                if (key.equals("籍贯")) {
                    UserManager.userList.get(i).native_place = value;
                }
                if (key.equals("住址")) {
                    UserManager.userList.get(i).home_address = value;
                }
                if (key.equals("床号")) {
                    UserManager.userList.get(i).bednum = value;
                    UserManager.userList.get(i).deviceId = value;
                }
                if (key.equals("住院号")) {
                    UserManager.userList.get(i).inpatient_number = value;
                }
                if (key.equals("入院日期")) {
                    UserManager.userList.get(i).inpatient_date = value;
                }
                if (key.equals("血型")) {
                    UserManager.userList.get(i).bloodtype = value;
                }
                if (key.equals("科室")) {
                    UserManager.userList.get(i).department = value;
                }
                if (key.equals("药物过敏史")) {
                    UserManager.userList.get(i).allergies = value;
                }
                if (key.equals("联系人")) {
                    UserManager.userList.get(i).person2contact = value;
                }
                if (key.equals("联系电话")) {
                    UserManager.userList.get(i).phone2contact = value;
                }
            }
            Utils.loginfo("doScanQRCodecallback: " + UserManager.userList.get(i));
            useradapter.notifyDataSetChanged();
        } catch (Exception e) {
            e.printStackTrace();
            Utils.loginfo("二维码信息错误！");
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        useradapter.submitList(UserManager.userList);

        if(UserManager.userList.size()>0) {
            binding.nodevnotify.setVisibility(View.GONE);
            binding.devicerecycleview.setVisibility(View.VISIBLE);
        }else {
            binding.nodevnotify.setVisibility(View.VISIBLE);
            binding.devicerecycleview.setVisibility(View.GONE);
        }
    }

    BaseQuickAdapter useradapter = new BaseQuickAdapter<User, QuickViewHolder>() {

        @NonNull
        @Override
        protected QuickViewHolder onCreateViewHolder(@NonNull Context context, @NonNull ViewGroup viewGroup, int i) {
            return new QuickViewHolder(R.layout.useritem, viewGroup);
        }

        @SuppressLint("MissingPermission")
        @Override
        protected void onBindViewHolder(@NonNull QuickViewHolder quickViewHolder, int i, @Nullable User user) {
            if( UserManager.sel_ind == i) {
                ((LinearLayout) quickViewHolder.findView(R.id.topbar)).setBackgroundResource(R.drawable.bluegreenbtn);
                ((ImageView) quickViewHolder.findView(R.id.selimg)).setImageResource(R.drawable.check);
            }else {
                ((LinearLayout) quickViewHolder.findView(R.id.topbar)).setBackgroundResource(R.drawable.nobg);
                ((ImageView) quickViewHolder.findView(R.id.selimg)).setImageResource(R.drawable.round2);
            }
            if(user.device != null)
                if (user.device.getName() != null) {
                    ((TextView) quickViewHolder.findView(R.id.deviceid)).setText(user.device.getName());
                }
                else {
                    ((TextView) quickViewHolder.findView(R.id.deviceid)).setText(user.device_name);
                } //逻辑待修改
            if(user.userid == null) {
                quickViewHolder.findView(R.id.connectuserinfoview).setVisibility(View.VISIBLE);
                quickViewHolder.findView(R.id.userinfo).setVisibility(View.GONE);
            }else {
                quickViewHolder.findView(R.id.connectuserinfoview).setVisibility(View.GONE);
                quickViewHolder.findView(R.id.userinfo).setVisibility(View.VISIBLE);

                ((TextView) Objects.requireNonNull(quickViewHolder.findView(R.id.userid))).setText(user.userid);
                ((TextView) Objects.requireNonNull(quickViewHolder.findView(R.id.username))).setText(user.username);
                ((TextView) Objects.requireNonNull(quickViewHolder.findView(R.id.gender))).setText(user.gender);
                ((TextView) Objects.requireNonNull(quickViewHolder.findView(R.id.age))).setText(user.ageStr);
                ((TextView) Objects.requireNonNull(quickViewHolder.findView(R.id.birthdate))).setText(user.birthdate);
                ((TextView) Objects.requireNonNull(quickViewHolder.findView(R.id.ID_number))).setText(user.ID_number);
                ((TextView) Objects.requireNonNull(quickViewHolder.findView(R.id.native_place))).setText(user.native_place);
                ((TextView) Objects.requireNonNull(quickViewHolder.findView(R.id.home_address))).setText(user.home_address);
                ((TextView) Objects.requireNonNull(quickViewHolder.findView(R.id.bednum))).setText(user.bednum);
                ((TextView) Objects.requireNonNull(quickViewHolder.findView(R.id.inpatient_number))).setText(user.inpatient_number);
                ((TextView) Objects.requireNonNull(quickViewHolder.findView(R.id.inpatient_date))).setText(user.inpatient_date);
                ((TextView) Objects.requireNonNull(quickViewHolder.findView(R.id.bloodtype))).setText(user.bloodtype);
                ((TextView) Objects.requireNonNull(quickViewHolder.findView(R.id.department))).setText(user.department);
                ((TextView) Objects.requireNonNull(quickViewHolder.findView(R.id.allergies))).setText(user.allergies);
                ((TextView) Objects.requireNonNull(quickViewHolder.findView(R.id.person2contact))).setText(user.person2contact);
                ((TextView) Objects.requireNonNull(quickViewHolder.findView(R.id.phone2contact))).setText(user.phone2contact);
            }
            if(user.battary_val_state == 4)
                ((ImageView) quickViewHolder.findView(R.id.battery_val)).setImageResource(R.drawable.ele1);
            if(user.battary_val_state == 3)
                ((ImageView) quickViewHolder.findView(R.id.battery_val)).setImageResource(R.drawable.ele2);
            if(user.battary_val_state == 2)
                ((ImageView) quickViewHolder.findView(R.id.battery_val)).setImageResource(R.drawable.ele3);
            if(user.battary_val_state == 1)
                ((ImageView) quickViewHolder.findView(R.id.battery_val)).setImageResource(R.drawable.ele4);
            if(user.battary_val_state == 0)
                ((ImageView) quickViewHolder.findView(R.id.battery_val)).setImageResource(R.drawable.ele5);
        }
    };
    @Override
    public void initdata() {

    }

    @Override
    public void onClick(View view) {
        if(view.getId()== R.id.add_dev){
            startActivity(new Intent(context, DeviceActivity.class));
        }
        if(view.getId()== R.id.rmv_dev){
            if (UserManager.sel_ind == -1) {
                Utils.toastinfo(context,"未选择设备");
            }
            else{
                UserManager.removeCurrentUser();
                Utils.toastinfo(context,"设备移除成功");
            }
            useradapter.submitList(UserManager.userList);
        }
        if(view.getId()== R.id.uns_dev){
            UserManager.sel_ind = -1;
            useradapter.submitList(UserManager.userList);
        }
    }
}