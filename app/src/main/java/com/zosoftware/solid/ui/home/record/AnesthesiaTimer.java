package com.zosoftware.solid.ui.home.record;

import android.os.Handler;
import android.os.Looper;

import java.util.Locale;
import java.util.concurrent.TimeUnit;

public final class AnesthesiaTimer {
    private static volatile AnesthesiaTimer INSTANCE;

    private long startMs = 0;          // 第一次点击“开始”的系统时间
    private boolean running = false;   // 是否正在计时

    private final Handler handler = new Handler(Looper.getMainLooper());
    private Runnable tickCallback;     // 由 Dialog 注入，用于刷新界面

    private AnesthesiaTimer() {}

    public static AnesthesiaTimer get() {
        if (INSTANCE == null) {
            synchronized (AnesthesiaTimer.class) {
                if (INSTANCE == null) INSTANCE = new AnesthesiaTimer();
            }
        }
        return INSTANCE;
    }

    /* 开始计时：只能启动一次，除非先 stop */
    public void start() {
        if (running) return;
        startMs = System.currentTimeMillis();
        running = true;
        postTick();
    }

    /* 停止计时并清零 */
    public void stop() {
        running = false;
        handler.removeCallbacksAndMessages(null);
        startMs = 0;
        if (tickCallback != null) tickCallback.run(); // 刷最后一次 00:00:00
    }

    /* 当前已经跑了多少毫秒（实时） */
    public long elapsedMs() {
        return running ? System.currentTimeMillis() - startMs : 0;
    }

    /* 转成 HH:mm:ss */
    public String formatted() {
        long e = elapsedMs();
        long h = TimeUnit.MILLISECONDS.toHours(e);
        long m = TimeUnit.MILLISECONDS.toMinutes(e) - TimeUnit.HOURS.toMinutes(h);
        long s = TimeUnit.MILLISECONDS.toSeconds(e) - TimeUnit.MINUTES.toSeconds(
                TimeUnit.MILLISECONDS.toMinutes(e));
        return String.format(Locale.getDefault(), "%02d:%02d:%02d", h, m, s);
    }

    /* Dialog 打开时注册一个回调，用于每 200 ms 刷新界面 */
    public void setTickCallback(Runnable r) {
        tickCallback = r;
        if (running) postTick();
    }

    private void postTick() {
        if (!running || tickCallback == null) return;
        tickCallback.run();
        handler.postDelayed(this::postTick, 200);
    }
    public void restore(long beginMs, long endMs) {
        startMs  = beginMs;
        running  = endMs == 0 && beginMs > 0;
    }

    public long getStartMs() { return startMs; }
    public long getEndMs()   { return running ? 0 : System.currentTimeMillis(); }
    public boolean isRunning() {
        return running;
    }
}
