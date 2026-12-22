package pro.xworld.host;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Vibrator;
import android.view.MotionEvent;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/**
 * Tro ly tu dong cho game CrashX (ban test noi bo).
 *
 * Diem nol do server hash quyet dinh -> khong the biet chinh xac truoc.
 * Heuristic: uong do dai bay (flightSec, mac dinh 12s, chinh duoc), khi con
 * leadSec giay (mac dinh 5s) truoc diem nol du doan thi tu cham nut
 * cuoc/rut tien o chinh giua man hinh (dispatchTouchEvent truc tiep vao
 * WebView, khong phu thuoc origin cua iframe game).
 */
public final class AutoCrashX {

    private static final String JS =
            "(function(){if(window.__xwAutoInstalled)return;window.__xwAutoInstalled=true;" +
            "function scan(){var l=document.querySelectorAll('iframe');" +
            "for(var i=0;i<l.length;i++){var f=l[i];" +
            "if(!f.getAttribute('data-xw')){f.setAttribute('data-xw','1');" +
            "f.addEventListener('load',function(){try{XWTest.onGameLoaded('iframe')}catch(e){}});}}}" +
            "scan();setInterval(scan,2000);" +
            "try{XWTest.log('XW test assistant ready')}catch(e){}" +
            "})();";

    private final WeakReference<Activity> activity;
    private WeakReference<WebView> webRef;
    private final Handler main = new Handler(Looper.getMainLooper());

    private volatile boolean enabled;
    private volatile boolean running;
    private volatile int phase;
    private volatile int leadSec = 5;
    private volatile int flightSec = 12;

    private final StringBuilder log = new StringBuilder();
    private TextView logView;

    private final Runnable cycleStep = new Runnable() {
        @Override
        public void run() {
            if (!running || !enabled) {
                return;
            }
            if (phase == 0) {
                // dau vong: dat cuoc
                tapCenter(true);
                phase = 1;
                main.postDelayed(this, (flightSec - leadSec) * 1000L);
            } else {
                // dang bay: rut tien ~leadSec giay truoc diem nol du doan
                tapCenter(false);
                phase = 0;
                main.postDelayed(this, (leadSec + 3) * 1000L);
            }
        }
    };

    public AutoCrashX(Activity activity, WebView web) {
        this.activity = new WeakReference<>(activity);
        this.webRef = new WeakReference<>(web);
    }

    public void setWebView(WebView web) {
        this.webRef = new WeakReference<>(web);
    }

    public void injectInto(WebView web) {
        web.evaluateJavascript(JS, null);
    }

    public void setLogView(TextView view) {
        this.logView = view;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public int getLeadSec() {
        return leadSec;
    }

    public int getFlightSec() {
        return flightSec;
    }

    public void setLeadSec(int v) {
        leadSec = clamp(v, 1, 10);
    }

    public void setFlightSec(int v) {
        flightSec = clamp(v, 6, 30);
    }

    public void setEnabled(boolean on) {
        enabled = on;
        if (on) {
            startCycle();
        } else {
            stopCycle();
        }
    }

    public void startCycle() {
        if (running) {
            return;
        }
        running = true;
        phase = 0;
        appendLog("Auto CrashX: bắt đầu (bay ~" + flightSec + "s, rút trước " + leadSec + "s)");
        main.postDelayed(cycleStep, 500L);
    }

    public void stopCycle() {
        running = false;
        main.removeCallbacks(cycleStep);
        appendLog("Auto CrashX: dừng");
    }

    /** Cham tay dung mot vong: dat cuoc ngay, tu rut sau flight-lead giay. */
    public void armRound() {
        tapCenter(true);
        main.postDelayed(() -> tapCenter(false), (flightSec - leadSec) * 1000L);
        appendLog("Arm 1 vòng: cược đã đặt, rút sau " + (flightSec - leadSec) + "s");
    }

    private void tapCenter(boolean isBet) {
        WebView web = webRef.get();
        if (web == null) {
            return;
        }
        int cx = web.getWidth() / 2;
        int cy = (int) (web.getHeight() * 0.86f);
        long now = SystemClock.uptimeMillis();
        MotionEvent down = MotionEvent.obtain(now, now, MotionEvent.ACTION_DOWN, cx, cy, 0);
        MotionEvent up = MotionEvent.obtain(now, now + 60L, MotionEvent.ACTION_UP, cx, cy, 0);
        try {
            web.dispatchTouchEvent(down);
            web.dispatchTouchEvent(up);
        } finally {
            down.recycle();
            up.recycle();
        }
        appendLog(isBet ? "TAP cược (chính giữa)" : "TAP rút tiền T-" + leadSec + "s");
        vibrate(40L);
    }

    private void vibrate(long ms) {
        try {
            Activity a = activity.get();
            if (a == null) {
                return;
            }
            Vibrator v = (Vibrator) a.getSystemService(Context.VIBRATOR_SERVICE);
            if (v != null && v.hasVibrator()) {
                v.vibrate(ms);
            }
        } catch (Throwable ignored) {
        }
    }

    private void appendLog(String msg) {
        synchronized (log) {
            log.insert(0, msg + "\n");
            if (log.length() > 4000) {
                log.delete(4000, log.length());
            }
        }
        final TextView lv = logView;
        if (lv != null) {
            main.post(() -> lv.setText(getLogText()));
        }
    }

    public String getLogText() {
        synchronized (log) {
            return log.toString();
        }
    }

    @JavascriptInterface
    public void log(String msg) {
        appendLog("JS: " + msg);
    }

    @JavascriptInterface
    public void onGameLoaded(String info) {
        appendLog("game loaded: " + info);
        if (enabled && !running) {
            main.post(this::startCycle);
        }
    }

    private static int clamp(int v, int min, int max) {
        return Math.max(min, Math.min(max, v));
    }
}
