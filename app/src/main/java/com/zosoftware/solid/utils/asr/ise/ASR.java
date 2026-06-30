package com.zosoftware.solid.utils.asr.ise;

import android.content.Context;

import com.tencent.aai.AAIClient;
import com.tencent.aai.audio.data.AudioRecordDataSource;
import com.tencent.aai.auth.LocalCredentialProvider;
import com.tencent.aai.exception.ClientException;
import com.tencent.aai.exception.ServerException;
import com.tencent.aai.listener.AudioRecognizeResultListener;
import com.tencent.aai.listener.AudioRecognizeStateListener;
import com.tencent.aai.model.AudioRecognizeConfiguration;
import com.tencent.aai.model.AudioRecognizeRequest;
import com.tencent.aai.model.AudioRecognizeResult;
import com.zosoftware.solid.BuildConfig;
import com.zosoftware.solid.utils.Utils;

public class ASR {
    static int appid = 1254309396;
    static int projectid = 0; //此参数固定为0；
    public interface ASRCallBack {
        void docallback(String result);
    }
    public  static ASRCallBack asrCallBack = null;
    static AAIClient aaiClient = null;

    public static void dovoicereco(Context context){
        try {
            if (BuildConfig.TENCENT_ASR_SECRET_ID.isEmpty() || BuildConfig.TENCENT_ASR_SECRET_KEY.isEmpty()) {
                if(asrCallBack != null){
                    asrCallBack.docallback("Tencent ASR credentials are not configured.");
                }
                return;
            }

            /**直接鉴权**/
            // 1. 签名鉴权类，sdk中给出了一个本地的鉴权类，您也可以自行实现CredentialProvider接口，在您的服务器上实现鉴权签名
            aaiClient = new AAIClient(context, appid, projectid, BuildConfig.TENCENT_ASR_SECRET_ID ,new LocalCredentialProvider(BuildConfig.TENCENT_ASR_SECRET_KEY));





            AudioRecognizeRequest.Builder builder = new AudioRecognizeRequest.Builder();
            // 2、初始化语音识别请求。
            final AudioRecognizeRequest audioRecognizeRequest = builder
                    //设置数据源，数据源要求实现PcmAudioDataSource接口，您可以自己实现此接口来定制您的自定义数据源，例如从第三方推流中获
                    .pcmAudioDataSource(new AudioRecordDataSource(false)) // 使用SDK内置录音器作为数据源,false:不保存音频
                    .setEngineModelType("16k_zh") // 设置引擎参数("16k_zh" 通用引擎，支持中文普通话+英文)
                    .setFilterDirty(0)  // 0 ：默认状态 不过滤脏话 1：过滤脏话
                    .setFilterModal(0) // 0 ：默认状态 不过滤语气词  1：过滤部分语气词 2:严格过滤
                    .setFilterPunc(0) // 0 ：默认状态 不过滤句末的句号 1：滤句末的句号
                    .setConvert_num_mode(1) //1：默认状态 根据场景智能转换为阿拉伯数字；0：全部转为中文数字。
                    .setNeedvad(1) //0：关闭 vad，1：默认状态 开启 vad。语音时长超过一分钟需要开启,如果对实时性要求较高,并且时间较短的输入,建议关闭
                    // .setHotWordId("")//热词 id。用于调用对应的热词表，如果在调用语音识别服务时，不进行单独的热词 id 设置，自动生效默认热词；如果进行了单独的热词 id 设置，那么将生效单独设置的热词 id。
                    //.setCustomizationId("")//自学习模型 id。如果设置了该参数，那么将生效对应的自学习模型
                    .build();


            // 3、初始化语音识别结果监听器。
            final AudioRecognizeResultListener audioRecognizeResultlistener = new AudioRecognizeResultListener() {


                @Override
                public void onSliceSuccess(AudioRecognizeRequest request, AudioRecognizeResult result, int seq) {
                    //返回分片的识别结果，此为中间态结果，会被持续修正
                }


                @Override
                public void onSegmentSuccess(AudioRecognizeRequest request, AudioRecognizeResult result, int seq) {
                    //返回语音流的识别结果，此为稳定态结果，可做为识别结果用与业务
                }


                @Override
                public void onSuccess(AudioRecognizeRequest request, String result) {
                    //识别结束回调，返回所有的识别结果
                    if(asrCallBack != null){
                        asrCallBack.docallback(result);
                    }
                }


                @Override
                public void onFailure(AudioRecognizeRequest request, final ClientException clientException, final ServerException serverException, String response) {
                    // 识别失败
                    if(asrCallBack != null){
                        asrCallBack.docallback(response);
                    }
                }
            };


            // 4、自定义识别配置
            final AudioRecognizeConfiguration audioRecognizeConfiguration = new AudioRecognizeConfiguration.Builder()
                    //分片默认40ms，可设置40-5000，如果您不了解此参数不建议更改
                    //.sliceTime(40)
                    // 是否使能静音检测，
                    .setSilentDetectTimeOut(true)
                    // 静音检测超时停止录音可设置>2000ms，setSilentDetectTimeOut为true有效，超过指定时间没有说话将关闭识别；需要大于等于sliceTime，实际时间为sliceTime的倍数，如果小于sliceTime，则按sliceTime的时间为准
                    .audioFlowSilenceTimeOut(5000)
                    // 音量回调时间，需要大于等于sliceTime，实际时间为sliceTime的倍数，如果小于sliceTime，则按sliceTime的时间为准
                    .minVolumeCallbackTime(80)
                    .build();


            // 5、启动语音识别
            new Thread(new Runnable() {
                @Override
                public void run() {
                    if (aaiClient!=null) {
                        aaiClient.startAudioRecognize(audioRecognizeRequest,
                                audioRecognizeResultlistener,
                                null,
                                audioRecognizeConfiguration);
                    }
                }
            }).start();


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void stop(){
        Utils.loginfo("stop asr");
        new Thread(new Runnable() {
            @Override
            public void run() {
                if (aaiClient!=null){
                    //停止语音识别，等待最终识别结果
                    aaiClient.stopAudioRecognize();
                }
            }
        }).start();
    }
    public static void cancel(){
        new Thread(new Runnable() {
            @Override
            public void run() {
                if (aaiClient!=null){
                    //停止语音识别，等待最终识别结果
                    aaiClient.cancelAudioRecognize();
                }
            }
        }).start();
    }
}
