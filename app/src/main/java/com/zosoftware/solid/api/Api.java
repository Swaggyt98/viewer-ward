package com.zosoftware.solid.api;
//这段代码主要用于处理API请求它使用了OkHttp库来发送HTTP请求，并使用了Qianfan库来与ERNIE-Bot-4模型进行交互。
import android.content.Context;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baidubce.qianfan.Qianfan;
import com.baidubce.qianfan.model.chat.ChatResponse;
import com.zosoftware.solid.BuildConfig;
import com.zosoftware.solid.utils.Utils;

import java.util.concurrent.TimeUnit;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;

public class Api {
    public static String ipaddr = "";
    public static String port = "";
    public static String baseaddr = "http://" + ipaddr + ":" + port;
    public static String baseaddr_port = "http://" + ipaddr + ":" + port;
    public static String basehttpaddr = "http://" + ipaddr + ":" + port + "/";
    public static String loginurl = baseaddr + "/user/login";
    public static String addlog = baseaddr + "/api/addlog";
    public static String adduserinfo = baseaddr + "/api/addUserInfo";
    public static String adduserdata = baseaddr + "/api/addUserData";
    public static String bleuuid = "";

    public static void seturl(){
        baseaddr = "http://" + ipaddr + ":" + port;
        baseaddr_port = "http://" + ipaddr + ":" + port;
        basehttpaddr = "http://" + ipaddr + ":" + port + "/";
        loginurl = baseaddr + "/user/login";
        addlog = baseaddr + "/api/addlog";
        adduserinfo = baseaddr + "/api/addUserInfo";
        adduserdata = baseaddr + "/api/addUserData";
        Utils.loginfo(loginurl);
    }

    public static void Get(Context context, String url, Callback callback) {
        MediaType JSON = MediaType.parse("application/json; charset=utf-8");
        OkHttpClient client = new OkHttpClient.Builder().readTimeout(5, TimeUnit.SECONDS).build();
        Request request = new Request
                .Builder()
                .url(url)
                .addHeader("authorization", context.getSharedPreferences("app", Context.MODE_PRIVATE).getString("token", ""))
                .get().build();
        Call call = client.newCall(request);
        call.enqueue(callback);
    }

    public static void Post(Context context, String url, JSONObject jsonObject, Callback callback) {
        OkHttpClient okHttpClient = new OkHttpClient();
        MediaType JSON = MediaType.parse("application/json; charset=utf-8");
        RequestBody requestBody = RequestBody.create(JSON, jsonObject.toJSONString());
        Request request = new Request
                .Builder()
                .addHeader("authorization", context.getSharedPreferences("app", Context.MODE_PRIVATE).getString("token", ""))
                .post(requestBody)  // Post请求的参数传递
                .url(url)
                .build();
        okHttpClient.newCall(request).enqueue(callback);
    }

    public static String callchatgpt(String question) {
        if (BuildConfig.QIANFAN_ACCESS_KEY.isEmpty() || BuildConfig.QIANFAN_SECRET_KEY.isEmpty()) {
            return "Qianfan credentials are not configured.";
        }

        Qianfan qianfan = new Qianfan(BuildConfig.QIANFAN_ACCESS_KEY, BuildConfig.QIANFAN_SECRET_KEY);
        ChatResponse response = qianfan.chatCompletion()
                .model("ERNIE-Bot-4") // 使用model指定预置模型
                // .endpoint("completions_pro") // 也可以使用endpoint指定任意模型 (二选一)
                .addMessage("user", question) // 添加用户消息 (此方法可以调用多次，以实现多轮对话的消息传递)
                .temperature(0.7) // 自定义超参数
                .execute(); // 发起请求
        return response.getResult();

    }
}
