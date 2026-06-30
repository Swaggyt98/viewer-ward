package com.zosoftware.solid.utils;

import android.bluetooth.BluetoothDevice;

import com.zosoftware.solid.MyApplication;
import com.zosoftware.solid.bean.User;

import org.eclipse.paho.client.mqttv3.MqttMessage;

import java.util.ArrayList;
import java.util.List;

public class UserManager {
    public interface Datacallback {
        void dealdata(float data);
    }
    public static MqttManager mqttManager;
    public static String MQTT_TOPIC = "test/2"; // MQTT 发送主题

    public static Datacallback ecgdatacallback ;
    public static Datacallback respdatacallback ;
    public static Datacallback bvpdatacallback ;
    public static int sel_ind = -1;
    public static List<User> userList = new ArrayList<>();

    public static void stopAllThread() {
        for (User u: userList) {
            u.stop = true;
            u.closeThread();
        }
    }

    public static User getCurrentUser(){
        if (sel_ind == -1)
            return null;
        else
            return userList.get(sel_ind);
    }
    public static void disconnectDev(BluetoothDevice device){
        for (int i =0;i<userList.size();i++) {
            if(userList.get(i).device.getAddress().equals(device.getAddress())){
                if(sel_ind == i)
                    sel_ind=-1;
                userList.get(i).disConnGatt();
                userList.remove(i);
                break;
            }
        }
    }
    public static void removeCurrentUser(){
        if (sel_ind != -1){
            MqttManager mqttManager = MyApplication.getMqttManager();
            mqttManager.sendOfflineMessage(userList.get(sel_ind).deviceId);
            userList.get(sel_ind).disConnGatt();
            userList.remove(sel_ind);
            sel_ind = -1;
        }
    }

    // 存储波形数据并发送至 MQTT
    public static void sendWaveformData(float ecg, float resp, float bvp) {
        // 将波形数据转换为 JSON 格式
        String json = "{\"ecg\":" + ecg + ",\"resp\":" + resp + ",\"bvp\":" + bvp + "}";
        // 通过 MQTT 发送
        if (mqttManager != null && mqttManager.getMqttAndroidClient() != null && mqttManager.getMqttAndroidClient().isConnected()) {
            try {
                MqttMessage message = new MqttMessage();
                message.setPayload(json.getBytes());
                message.setQos(0);
                message.setRetained(false);
                mqttManager.getMqttAndroidClient().publish(MQTT_TOPIC, message);
                Utils.loginfo("put message:" + message);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
