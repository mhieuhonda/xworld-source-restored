package pro.xworld.host;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Message;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.List;

/**
 * Host shell cho ban test noi bo: giu nguyen giao dien H5 (web.xworld.pro + assets xworld_h5),
 * cong them cong cu test nhan vien (nhan giu ~1s de mo panel).
 */
public class MainActivity extends Activity {

    private static final String HOME_URL = "https://web.xworld.pro/en";

    private WebView web;
    private AutoCrashX auto;
    private BuildHelper build;
    private final List<FrameLayout> popupFrames = new ArrayList<>();
    private GestureDetector detector;

    private final WebViewClient client = new WebViewClient() {
        @Override
        public void onPageFinished(WebView view, String url) {
            if (view == web && auto != null) {
                auto.injectInto(view);
            }
        }

        @Override
        public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
            // Renderer (GPU) crash: tai tao WebView thay vi de he thong kill app
            if (view == web) {
                recreateMainWebView();
            } else {
                removePopupFrameOf(view);
            }
            return true;
        }
    };

    private final WebChromeClient chrome = new WebChromeClient() {
        @Override
        public boolean onCreateWindow(WebView view, boolean isDialog, boolean isUserGesture, Message resultMsg) {
            WebView popup = buildWebView();
            FrameLayout frame = new FrameLayout(MainActivity.this);
            frame.addView(popup, new FrameLayout.LayoutParams(-1, -1));
            ((ViewGroup) web.getParent()).addView(frame, new FrameLayout.LayoutParams(-1, -1));
            popupFrames.add(frame);
            ((WebView.WebViewTransport) resultMsg.obj).setWebView(popup);
            resultMsg.sendToTarget();
            return true;
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        detector = new GestureDetector(this, new GestureDetector.SimpleOnGestureListener() {
            @Override
            public boolean onDown(MotionEvent e) {
                return true;
            }

            @Override
            public void onLongPress(MotionEvent e) {
                showTestPanel();
            }
        });
        web = buildWebView();
        auto = new AutoCrashX(this, web);
        web.addJavascriptInterface(auto, "XWTest");
        build = new BuildHelper(this);
        setContentView(web);
        if (savedInstanceState == null) {
            web.loadUrl(HOME_URL);
        }
    }

    /** WebView chinh de BuildHelper doc session dang nhap. */
    public WebView getWebView() {
        return web;
    }

    @SuppressLint("SetJavaScriptEnabled")
    private WebView buildWebView() {
        WebView w = new WebView(this);
        WebSettings s = w.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setDatabaseEnabled(true);
        s.setTextZoom(100);
        s.setCacheMode(WebSettings.LOAD_DEFAULT);
        s.setSaveFormData(true);
        s.setEnableSmoothTransition(true);
        s.setSupportMultipleWindows(true);
        s.setLoadWithOverviewMode(true);
        s.setUseWideViewPort(true);
        s.setMediaPlaybackRequiresUserGesture(false);
        s.setMixedContentMode(WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE);
        String ua = s.getUserAgentString();
        if (ua != null) {
            s.setUserAgentString(ua.replace("; wv", ""));
        }
        w.setBackgroundColor(0);
        w.setWebViewClient(client);
        w.setWebChromeClient(chrome);
        return w;
    }

    private void recreateMainWebView() {
        String url = web.getUrl();
        ViewGroup parent = (ViewGroup) web.getParent();
        int index = parent.indexOfChild(web);
        parent.removeView(web);
        try {
            web.destroy();
        } catch (Throwable ignored) {
        }
        for (FrameLayout frame : popupFrames) {
            ((ViewGroup) frame.getParent()).removeView(frame);
        }
        popupFrames.clear();
        web = buildWebView();
        auto.setWebView(web);
        web.addJavascriptInterface(auto, "XWTest");
        parent.addView(web, index);
        web.loadUrl(url != null ? url : HOME_URL);
        Toast.makeText(this, "Đã khôi phục WebView sau sự cố renderer", Toast.LENGTH_SHORT).show();
    }

    private void removePopupFrameOf(WebView popup) {
        View frame = popup.getParent() instanceof View ? (View) popup.getParent() : null;
        if (frame != null) {
            ViewGroup gp = (ViewGroup) frame.getParent();
            if (gp != null) {
                gp.removeView(frame);
            }
            popupFrames.remove(frame);
        }
        try {
            popup.destroy();
        } catch (Throwable ignored) {
        }
    }

    @Override
    public void onBackPressed() {
        if (!popupFrames.isEmpty()) {
            FrameLayout frame = popupFrames.remove(popupFrames.size() - 1);
            ((ViewGroup) frame.getParent()).removeView(frame);
            return;
        }
        if (web.canGoBack()) {
            web.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        if (detector != null) {
            detector.onTouchEvent(ev);
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override
    protected void onDestroy() {
        if (auto != null) {
            auto.setEnabled(false);
        }
        super.onDestroy();
    }

    private void showTestPanel() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        int pad = (int) (16 * getResources().getDisplayMetrics().density);
        root.setPadding(pad, pad, pad, pad);

        // ===== tab nhanh: chon nhanh cac luot Build Helper =====
        TextView buildTitle = new TextView(this);
        buildTitle.setText("▶ Build Helper — tự động cho nhân viên (không cần thao tác gì):");
        buildTitle.setPadding(0, pad, 0, pad / 2);
        buildTitle.setTypeface(Typeface.DEFAULT_BOLD);
        root.addView(buildTitle);

        final String[][] flows = {
                {"daily_checkin", "Check-in hàng ngày"},
                {"daily_missions", "Nhận thưởng nhiệm vụ hằng ngày"},
                {"newbie_step", "Chạy hết nhiệm vụ newbie (tự next)"},
                {"newbie_missions", "Nhận thưởng newbie mission"},
                {"daily_duration", "Nhận thời gian online hằng ngày"},
                {"cpl_claim", "Claim nhiệm vụ offer CPL"},
                {"lucky_receive", "Nhận lucky drop đang chờ"},
                {"pet_vigor", "Hồi sinh lực pet"},
                {"pet_luckydrop", "Nhận lucky drop pet"},
        };
        LinearLayout flowBox = new LinearLayout(this);
        flowBox.setOrientation(LinearLayout.VERTICAL);
        final List<CheckBox> flowChecks = new ArrayList<>();
        for (String[] flow : flows) {
            CheckBox cb = new CheckBox(this);
            cb.setText(flow[1]);
            cb.setTag(flow[0]);
            cb.setChecked("daily_checkin".equals(flow[0]) || "daily_missions".equals(flow[0])
                    || "daily_duration".equals(flow[0]) || "lucky_receive".equals(flow[0]));
            flowChecks.add(cb);
            flowBox.addView(cb);
        }
        root.addView(flowBox);

        Button runAll = new Button(this);
        runAll.setText("Chạy tất cả luồng đã chọn");
        runAll.setOnClickListener(v -> {
            List<String> sel = new ArrayList<>();
            for (CheckBox cb : flowChecks) {
                if (cb.isChecked()) {
                    sel.add((String) cb.getTag());
                }
            }
            if (sel.isEmpty()) {
                Toast.makeText(this, "Chưa chọn luồng nào", Toast.LENGTH_SHORT).show();
                return;
            }
            Toast.makeText(this, "Đang chạy " + sel.size() + " luồng Build Helper...", Toast.LENGTH_SHORT).show();
            build.captureSessionAndRun(sel.toArray(new String[0]));
        });
        root.addView(runAll);

        Button runOneKey = new Button(this);
        runOneKey.setText("🚀 ONE-KEY: chạy toàn bộ (9 luồng)");
        runOneKey.setOnClickListener(v -> {
            List<String> all = new ArrayList<>();
            for (String[] flow : flows) {
                all.add(flow[0]);
            }
            Toast.makeText(this, "ONE-KEY: chạy toàn bộ automation...", Toast.LENGTH_SHORT).show();
            build.captureSessionAndRun(all.toArray(new String[0]));
        });
        root.addView(runOneKey);

        TextView buildLog = new TextView(this);
        buildLog.setTypeface(Typeface.MONOSPACE);
        buildLog.setTextSize(10);
        buildLog.setText(build.getLogText());
        build.setListener(line -> runOnUiThread(() -> buildLog.setText(line)));
        root.addView(buildLog, new LinearLayout.LayoutParams(-1, -2));

        // ===== tro ly CrashX =====
        TextView cxTitle = new TextView(this);
        cxTitle.setText("▶ Trợ lý CrashX:");
        cxTitle.setPadding(0, pad, 0, pad / 2);
        cxTitle.setTypeface(Typeface.DEFAULT_BOLD);
        root.addView(cxTitle);

        CheckBox autoCheck = new CheckBox(this);
        autoCheck.setText("Trợ lý CrashX tự động");
        autoCheck.setChecked(auto.isEnabled());
        root.addView(autoCheck);

        final TextView flightLabel = new TextView(this);
        flightLabel.setText("Độ dài bay ước lượng: " + auto.getFlightSec() + "s");
        root.addView(flightLabel);
        SeekBar flightSeek = new SeekBar(this);
        flightSeek.setMax(24);
        flightSeek.setProgress(auto.getFlightSec() - 6);
        flightSeek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                auto.setFlightSec(progress + 6);
                flightLabel.setText("Độ dài bay ước lượng: " + (progress + 6) + "s");
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });
        root.addView(flightSeek);

        final TextView leadLabel = new TextView(this);
        leadLabel.setText("Rút trước khi nổ: " + auto.getLeadSec() + "s");
        root.addView(leadLabel);
        SeekBar leadSeek = new SeekBar(this);
        leadSeek.setMax(9);
        leadSeek.setProgress(auto.getLeadSec() - 1);
        leadSeek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                auto.setLeadSec(progress + 1);
                leadLabel.setText("Rút trước khi nổ: " + (progress + 1) + "s");
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });
        root.addView(leadSeek);

        Button armBtn = new Button(this);
        armBtn.setText("Chạy 1 vòng ngay");
        armBtn.setOnClickListener(v -> auto.armRound());
        root.addView(armBtn);

        TextView logView = new TextView(this);
        logView.setTypeface(Typeface.MONOSPACE);
        logView.setTextSize(11);
        logView.setText(auto.getLogText());
        auto.setLogView(logView);
        root.addView(logView, new LinearLayout.LayoutParams(-1, -2));

        autoCheck.setOnCheckedChangeListener((buttonView, isChecked) -> auto.setEnabled(isChecked));

        ScrollView scroll = new ScrollView(this);
        scroll.addView(root);

        new AlertDialog.Builder(this)
                .setTitle("XWorld — công cụ test nội bộ")
                .setView(scroll)
                .setPositiveButton("Đóng", (dialog, which) -> {
                    auto.setLogView(null);
                    build.setListener(null);
                })
                .show();
    }
}
