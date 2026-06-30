package com.zosoftware.solid.bean;

import static com.zosoftware.solid.utils.BleUtil.readUUID1;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothProfile;
import android.bluetooth.BluetoothSocket;
import android.content.Context;
import android.util.Log;

import com.zosoftware.solid.utils.BleUtil;
import com.zosoftware.solid.utils.UserManager;
import com.zosoftware.solid.utils.Utils;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class User {
    private static final String TAG = "user ";
    public Thread workthread;
    public BluetoothSocket socket;
    public BluetoothGatt bluetoothGatt;
    public BluetoothDevice device;
    public String deviceId;
    public String userid;
    public String username = "";
    public String gender;
    public String ageStr;
    public String birthdate;
    public String ID_number;
    public String native_place;
    public String home_address;
    public String bednum;
    public String inpatient_number;
    public String inpatient_date;
    public String bloodtype;
    public String department;
    public String allergies;
    public String person2contact;
    public String phone2contact;
    public int battary_val_state; //  4	4.2V: 100% ,3 4.0V: 75% ,2 3.7V: 50% ,1 3.4V: 25% ,0 3.0V: 0%
    public int conscious;
    public int mews_score;
    public String risk_level;
    public int gcs_score;
    public int gcs_eye;
    public int gcs_voice;
    public int gcs_move;
    public boolean stop = false;
    public String temp;
    public String sbpressure = "118"; // 收缩压
    public String dbpressure = "76"; // 舒张压
    public String mapressure = "90"; // 平均动脉血压
    //public String name;
    public int age;
    public String dutynurse;
    public String wardnum;
    public String hr; // 心率
    public String npb; // npb
    public String bo; // 血氧
    public String bp; //呼吸率
    public Float bp_float = 0f; //呼吸率
    public boolean isOnline;
    public float ecg = 0;
    public float resp = 0;
    public float bvp = 0;
    public String device_name;
    public List<Float> xindian = new ArrayList<>();
    public List<Double> bp_arr = new ArrayList<>();
    public int sendstart_BP_test = 0; // 0 idel , 1 start test ,2 testing , 3 test success , 4 test fail
    public boolean is_anesthetized = false;
    public long aneststart_time = 0;
    public long aneststop_time = 0;
    public String record_number;
    public List<Record> recordList = new ArrayList<>();
    public Record record = new Record();
    public int rcd_ind = -1;
    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", gender='" + gender + '\'' +
                ", age='" + age + '\'' +
                ", birthdate='" + birthdate + '\'' +
                ", userid='" + userid + '\'' +
                ", native_place='" + native_place + '\'' +
                ", home_address='" + home_address + '\'' +
                ", bednum='" + bednum + '\'' +
                ", inpatient_number='" + inpatient_number + '\'' +
                ", inpatient_date='" + inpatient_date + '\'' +
                ", bloodtype='" + bloodtype + '\'' +
                ", department='" + department + '\'' +
                ", allergies='" + allergies + '\'' +
                ", person2contact='" + person2contact + '\'' +
                ", phone2contact='" + phone2contact + '\'' +
                '}';
    }

    @SuppressLint("MissingPermission")
    public void disConnGatt() {
        if (bluetoothGatt != null) {
            bluetoothGatt.disconnect();
            bluetoothGatt.close();
            bluetoothGatt = null;
        }
    }

    public String command = "";
    //返回中央的状态和周边提供的数据
    @SuppressLint("MissingPermission")
    private BluetoothGattCallback mGattCallback = new BluetoothGattCallback() {

        @Override
        public void onConnectionStateChange(BluetoothGatt gatt, int status, int newState) {
            Log.e(TAG, "onConnectionStateChange");
            switch (newState) {
                case BluetoothProfile.STATE_CONNECTED:
                    Log.e(TAG, "STATE_CONNECTED");
                    gatt.discoverServices(); //搜索连接设备所支持的service
                    break;
                case BluetoothProfile.STATE_DISCONNECTED:
                    disConnGatt();
                    Log.e(TAG, "STATE_DISCONNECTED");
                    break;
                case BluetoothProfile.STATE_CONNECTING:
                    Log.e(TAG, "STATE_CONNECTING");
                    break;
                case BluetoothProfile.STATE_DISCONNECTING:
                    Log.e(TAG, "STATE_DISCONNECTING");
                    break;
            }
            super.onConnectionStateChange(gatt, status, newState);
        }

        @Override
        public void onServicesDiscovered(BluetoothGatt gatt, int status) {
            Log.d(TAG, "onServicesDiscovered");
            if (status == BluetoothGatt.GATT_SUCCESS) {
                //  开始监听特征的变化
                List<BluetoothGattService> serviceList = gatt.getServices();
                for (int i = 0; i < serviceList.size(); i++) {
                    BluetoothGattService theService = serviceList.get(i);
                    Log.e(TAG, "ServiceName:" + theService.getUuid());
                    List<BluetoothGattCharacteristic> characterList = theService.getCharacteristics();
                    for (int j = 0; j < characterList.size(); j++) {
                        String uuid = characterList.get(j).getUuid().toString();
                        Log.e(TAG, "---CharacterName:" + uuid);
                        if (uuid.equals(readUUID1)) {
                            BluetoothGattCharacteristic character1 = characterList.get(j);
                            boolean resp = gatt.setCharacteristicNotification(character1, true);

                            Log.e(TAG, "---setCharacteristicNotification :" + resp);
                            for (BluetoothGattDescriptor dp : character1.getDescriptors()) {
                                if (dp != null) {
                                    if ((character1.getProperties() & BluetoothGattCharacteristic.PROPERTY_NOTIFY) != 0) {
                                        dp.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
                                    } else if ((character1.getProperties() & BluetoothGattCharacteristic.PROPERTY_INDICATE) != 0) {
                                        dp.setValue(BluetoothGattDescriptor.ENABLE_INDICATION_VALUE);
                                    }
                                    gatt.writeDescriptor(dp);
                                }
                            }
                        }
                    }
                }
            }
            super.onServicesDiscovered(gatt, status);
        }

        @Override
        public void onCharacteristicRead(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic, int status) {

            byte[] data = characteristic.getValue();
            Utils.loginfo("onCharacteristicRead " + data + "");
            super.onCharacteristicRead(gatt, characteristic, status);
        }

        @Override
        public void onCharacteristicWrite(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic, int status) {
            Log.e(TAG, "onCharacteristicWrite  : status " + status);
            super.onCharacteristicWrite(gatt, characteristic, status);
        }

        @Override
        public void onCharacteristicChanged(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic) {

            byte[] data = characteristic.getValue();
            String recv = null;
            try {
                recv = new String(data, "UTF-8");
                for (int i = 0; i < recv.length(); i++) {
                    char s = recv.charAt(i);
                    if (',' == s) {

                        dealWithData(command);
                        command = "";
                        continue;
                    }
                    command += s;
                }

            } catch (Exception e) {
                throw new RuntimeException(e);
            }

//            receiveData(characteristic);
            super.onCharacteristicChanged(gatt, characteristic);
        }
    };


    @SuppressLint("MissingPermission")
    public void connectGatt(Context context) {
        bluetoothGatt = device.connectGatt(context, true, mGattCallback);

    }

    @SuppressLint("MissingPermission")
    public void sendCommandToDevice(String command) {
        Log.d (TAG,   "sendCommandToDevice: " + command);
        Utils.loginfo(command);
        if (bluetoothGatt != null) {
            BluetoothGattService service = bluetoothGatt.getService(UUID.fromString(BleUtil.serviceUUID1));
            if (service != null) {
                BluetoothGattCharacteristic characteristic = service.getCharacteristic(UUID.fromString(BleUtil.writeUUID1));
                if (characteristic != null) {
                    // 设置写入类型
                    characteristic.setWriteType(BluetoothGattCharacteristic.WRITE_TYPE_NO_RESPONSE);
                    characteristic.setValue(command.getBytes(StandardCharsets.UTF_8));
                    bluetoothGatt.writeCharacteristic(characteristic);
                }
            }
        }
    }

    public void dealWithData(String command) {

        //v:电池电压，单位V
        //t:温度，单位°C
        //b:压力传感器测得的压力值，单位mmgh
        //e:心电波形信号
        //r:呼吸率，单位rpm
        //x:呼吸波形信号
        //s:血氧，单位%
        //h:心率，单位次/分钟
        //m:脉搏波形信号

        try {

            command = command.trim();
            String[] val = command.split(":");

            if (val.length != 2) {
                Utils.loginfo("error command : " + command);
                return;
            }
            if (val[1].matches(".*[a-zA-Z]+.*")) {
                return;
            }
            if (command.contains("r")) {
                String str = command.split(":")[1];
//                if (Integer.parseInt(str)<100)
//                    bp = str.trim();
//                else
//                    bp ="15";
                bp = str.trim();
                //bp = "15";
            }
            if (command.contains("t")) {
                String str = command.split(":")[1];
                temp = str.trim();
            }

            if (command.contains("s")) {
                String str = command.split(":")[1];
                bo = str.trim();
            }
            if (command.contains("h")) {
                String str = command.split(":")[1];
                hr = str.trim();
            }
            if (command.contains("b")) {
                if (sendstart_BP_test == 2) {
                    String str = command.split(":")[1].trim();
                    Utils.loginfo("b:" + str);
                    Double bp_data_item = Double.parseDouble(str);
                    if (bp_data_item != 0 && bp_data_item < 185) {
                        Utils.loginfo(String.valueOf(bp_data_item));
                        bp_arr.add(bp_data_item);
                        if (bp_data_item >= 179)
                            sendstart_BP_test = 3;
                    }
                }
            }
            if (command.contains("v")) {
                String str = command.split(":")[1];
                float vol = Float.parseFloat(str);
                if (vol >= 3.0) {
                    battary_val_state = 0;
                }
                if (vol >= 3.4) {
                    battary_val_state = 1;
                }
                if (vol >= 3.7) {
                    battary_val_state = 2;
                }
                if (vol >= 4.0) {
                    battary_val_state = 3;
                }
                if (vol >= 4.2) {
                    battary_val_state = 4;
                }
            }
            if (command.contains("e")) {
                String x = command.split(":")[1];
                ecg = Float.parseFloat(x);
                UserManager.ecgdatacallback.dealdata(ecg);
                //UserManager.sendWaveformData(ecg, resp, bvp);
            }
            if (command.contains("x")) {
                String y = command.split(":")[1];
                resp = Float.parseFloat(y);
                UserManager.respdatacallback.dealdata(resp);
                //UserManager.sendWaveformData(ecg, resp, bvp);
            }
            if (command.contains("m")) {
                String z = command.split(":")[1];
                bvp = Float.parseFloat(z);
                UserManager.bvpdatacallback.dealdata(bvp);
                //UserManager.sendWaveformData(ecg, resp, bvp);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void closeThread() {
        try {
            stop = true;
            if (workthread != null)
                workthread.interrupt();

            if (socket != null)
                socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public UserData toUserData() {
        UserData userData = new UserData();
        userData.username = username;
        userData.userid = userid;
        userData.bloodtype = bloodtype;
        userData.gender = gender;
        userData.department = department;
        userData.temp = temp;
        userData.sbpressure = sbpressure;
        userData.dbpressure = dbpressure;
        userData.hr = hr;
        userData.npb = npb;
        userData.bo = bo;
        userData.bp = bp;
        userData.bp_float = bp_float;
        userData.age = String.valueOf(age);
        userData.ecg = ecg;

        return userData;
    }

    public UserInfo toUserInfo() {
        UserInfo userInfo = new UserInfo();
        userInfo.userid = userid;
        userInfo.username = username;
        userInfo.gender = gender;
        userInfo.age = ageStr;
        userInfo.birthdate = birthdate;
        userInfo.ID_number = ID_number;
        userInfo.native_place = native_place;
        userInfo.home_address = home_address;
        userInfo.bednum = bednum;
        userInfo.inpatient_number = inpatient_number;
        userInfo.inpatient_date = inpatient_date;
        userInfo.bloodtype = bloodtype;
        userInfo.department = department;
        userInfo.allergies = allergies;
        userInfo.person2contact = person2contact;
        userInfo.phone2contact = phone2contact;
        return userInfo;
    }
}
