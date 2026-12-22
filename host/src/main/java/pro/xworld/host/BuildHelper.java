package pro.xworld.host;

import android.os.Handler;
import android.os.Looper;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Bo cong cu tu dong hoa Build cho nhan vien test: tu dong check-in, nhan nhiem vu hang ngay,
 * nhiem vu newbie, claim phan thuong CPL, nhan lucky drop, thu hoach pet... tat ca qua API chinh
 * thuc cua game (host product.3games.io, auth dung session dang nhap hien tai trong WebView).
 *
 * Tinh nang an toan: chi doc (GET/POST claim) — khong tu rut tien, khong tu nap.
 */
public final class BuildHelper {

    private static final String API_BASE = "https://product.3games.io";

    private final WeakReference<MainActivity> activityRef;
    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());
    private final StringBuilder log = new StringBuilder();
    private volatile String userId = "";
    private volatile String secretKey = "";
    private volatile boolean autoRefreshEnabled;

    public interface Listener {
        void onLog(String line);
    }

    private Listener listener;

    public BuildHelper(MainActivity activity) {
        this.activityRef = new WeakReference<>(activity);
    }

    public void setListener(Listener l) {
        this.listener = l;
    }

    /** Lay session dang nhap tu localStorage cua WebView roi bat dau. */
    public void captureSessionAndRun(final String[] flows) {
        MainActivity a = activityRef.get();
        if (a == null || a.getWebView() == null) {
            appendLog("WebView chua san sang");
            return;
        }
        a.getWebView().evaluateJavascript(
                "(function(){try{return JSON.stringify({id:localStorage.getItem('xb_user_id')||'',k:localStorage.getItem('xb_user_secret_key')||''})}catch(e){return '{}'}})()",
                value -> {
                    try {
                        JSONObject o = new JSONObject(strip(value));
                        userId = o.optString("id", "");
                        secretKey = o.optString("k", "");
                    } catch (Exception ignored) {
                    }
                    if (userId.isEmpty() || secretKey.isEmpty()) {
                        appendLog("Chua dang nhap: khong thay session (xb_user_id). Hay dang nhap truoc khi chay Build Helper.");
                        return;
                    }
                    appendLog("Session OK (user " + userId + ") — chay " + flows.length + " luot tu dong");
                    io.execute(() -> runFlows(flows));
                });
    }

    private void runFlows(String[] flows) {
        for (String f : flows) {
            switch (f) {
                case "daily_checkin":
                    dailyCheckin();
                    break;
                case "daily_missions":
                    dailyMissions();
                    break;
                case "newbie_step":
                    newbieStep();
                    break;
                case "newbie_missions":
                    newbieMissions();
                    break;
                case "daily_duration":
                    reclaimDailyDuration();
                    break;
                case "cpl_claim":
                    cplClaim();
                    break;
                case "lucky_receive":
                    luckyReceive();
                    break;
                case "pet_vigor":
                    petRestoreVigor();
                    break;
                case "pet_luckydrop":
                    petReclaimLuckydrop();
                    break;
            }
            sleep(600);
        }
        appendLog("Hoan tat tat ca luot Build Helper");
    }

    // ============ cac luot tu dong ============

    /** Check-in hang ngay. */
    private void dailyCheckin() {
        Resp r = post("/api/daily_mission/daily_checkin", new JSONObject());
        appendLog("[check-in] " + r.summary());
        if (r.ok()) {
            appendLog("[check-in] Da check-in thanh cong");
        }
    }

    /** Nhan phan thuong tat ca nhiem vu hang ngay co the nhan. */
    private void dailyMissions() {
        Resp list = post("/api/daily_mission/get_daily_mission_list", new JSONObject());
        appendLog("[nhiem vu] danh sach: " + list.summary());
        if (!list.ok() || !rDataArray(list)) {
            return;
        }
        for (int i = 0; i < rArr.length(); i++) {
            JSONObject m = rArr.optJSONObject(i);
            if (m == null) {
                continue;
            }
            String title = m.optString("title", "?");
            int st = m.optInt("status", 0);
            String id = m.optString("mission_id", m.optString("id", ""));
            if (st == 2 || "1".equals(m.optString("can_claim")) || m.optBoolean("can_claim")) {
                // status 2 / can_claim: da hoan thanh, cho phep reclaim
                JSONObject body = new JSONObject();
                try {
                    if (!id.isEmpty()) {
                        body.put("mission_id", id);
                    }
                    body.put("type", m.optString("type", ""));
                } catch (Exception ignored) {
                }
                Resp claim = post("/api/daily_mission/reclaim_daily_mission", body);
                appendLog("[nhiem vu] claim '" + title + "': " + claim.summary());
                sleep(500);
            } else {
                appendLog("[nhiem vu] '" + title + "' chua hoan thanh (status=" + st + "), bo qua");
            }
        }
    }

    /** Nhiem vu newbie step: reclaim reward + tu dong take next den het chuoi. */
    private void newbieStep() {
        for (int guard = 0; guard < 40; guard++) {
            Resp cur = post("/api/newbie_step/get_current_mission", new JSONObject());
            if (!cur.ok()) {
                appendLog("[newbie-step] lay nhiem vu hien tai that bai: " + cur.summary());
                return;
            }
            JSONObject mission = cur.data();
            if (mission == null || mission.length() == 0) {
                appendLog("[newbie-step] het nhiem vu");
                return;
            }
            String title = mission.optString("title", mission.optString("name", "?"));
            appendLog("[newbie-step] hien tai: '" + title + "'");
            int st = mission.optInt("status", 0);
            if (st == 2 || mission.optBoolean("can_reclaim") || mission.optBoolean("finished")) {
                Resp claim = post("/api/newbie_step/reclaim_reward", new JSONObject());
                appendLog("[newbie-step] nhan thuong '" + title + "': " + claim.summary());
            }
            Resp next = post("/api/newbie_step/take_next_mission", new JSONObject());
            appendLog("[newbie-step] chuyen nhiem vu ke: " + next.summary());
            if (!next.ok()) {
                return;
            }
            sleep(700);
        }
    }

    /** Nhiem vu newbie mission: lay danh sach va nhan phan thuong nhung nhiem vu da xong. */
    private void newbieMissions() {
        Resp list = post("/api/newbie_mission/get_newbie_mission_list", new JSONObject());
        appendLog("[newbie-mission] danh sach: " + list.summary());
        if (!list.ok() || !rDataArray(list)) {
            return;
        }
        for (int i = 0; i < rArr.length(); i++) {
            JSONObject m = rArr.optJSONObject(i);
            if (m == null) {
                continue;
            }
            int st = m.optInt("status", 0);
            String title = m.optString("title", "?");
            if (st == 2 || m.optBoolean("can_reclaim")) {
                JSONObject body = new JSONObject();
                try {
                    body.put("mission_id", m.optString("mission_id", m.optString("id", "")));
                } catch (Exception ignored) {
                }
                Resp claim = post("/api/newbie_mission/reclaim_newbie_mission", body);
                appendLog("[newbie-mission] claim '" + title + "': " + claim.summary());
                sleep(400);
            }
        }
    }

    /** Nhan thoi gian su dung hang ngay (daily duration). */
    private void reclaimDailyDuration() {
        Resp r = post("/api/reclaim_daily_duration", new JSONObject());
        appendLog("[thoi-gian-online] " + r.summary());
    }

    /** Claim nhiem vu CPL (offer task) da hoan thanh. */
    private void cplClaim() {
        Resp list = post("/cpl/product_complete_list", new JSONObject());
        appendLog("[cpl] hoan thanh danh sach: " + list.summary());
        if (!list.ok() || !rDataArray(list)) {
            return;
        }
        for (int i = 0; i < rArr.length(); i++) {
            JSONObject m = rArr.optJSONObject(i);
            if (m == null) {
                continue;
            }
            String offerId = m.optString("xbOfferId", m.optString("offer_id", m.optString("id", "")));
            if (offerId.isEmpty()) {
                continue;
            }
            JSONObject body = new JSONObject();
            try {
                body.put("xbOfferId", offerId);
                body.put("userId", userId);
                body.put("user_id", userId);
            } catch (Exception ignored) {
            }
            Resp take = post("/cpl/take_task", body);
            appendLog("[cpl] take " + offerId + ": " + take.summary());
            sleep(400);
            Resp audit = post("/cpl/submit_audit", body);
            appendLog("[cpl] submit " + offerId + ": " + audit.summary());
            sleep(600);
        }
    }

    /** Nhan lucky drop chua nhan. */
    private void luckyReceive() {
        Resp pending = post("/lottery/my_luck_pending", new JSONObject());
        appendLog("[lucky-drop] cho nhan: " + pending.summary());
        if (!pending.ok() || !rDataArray(pending)) {
            return;
        }
        for (int i = 0; i < rArr.length(); i++) {
            JSONObject m = rArr.optJSONObject(i);
            if (m == null) {
                continue;
            }
            String luckId = m.optString("luck_id", m.optString("id", ""));
            if (luckId.isEmpty()) {
                continue;
            }
            JSONObject body = new JSONObject();
            try {
                body.put("luck_id", luckId);
            } catch (Exception ignored) {
            }
            Resp recv = post("/lottery/receive_one_luck", body);
            appendLog("[lucky-drop] nhan " + luckId + ": " + recv.summary());
            sleep(500);
        }
    }

    /** Ho phuc sinh luc pet. */
    private void petRestoreVigor() {
        Resp r = post("/pet_nft/restore_vigor", new JSONObject());
        appendLog("[pet] ho phuc sinh luc: " + r.summary());
    }

    /** Nhan lucky drop cua pet. */
    private void petReclaimLuckydrop() {
        Resp r = post("/pet_nft/reclaim_luckydrop", new JSONObject());
        appendLog("[pet] nhan lucky drop: " + r.summary());
    }

    // ============ HTTP + tien ich ============

    private static final class Resp {
        final int code;
        final String body;

        Resp(int code, String body) {
            this.code = code;
            this.body = body == null ? "" : body;
        }

        boolean ok() {
            return code >= 200 && code < 300 && body.contains("\"code\":0");
        }

        JSONObject data() {
            try {
                JSONObject o = new JSONObject(body);
                return o.optJSONObject("data");
            } catch (Exception e) {
                return null;
            }
        }

        JSONArray dataArray() {
            try {
                JSONObject o = new JSONObject(body);
                Object d = o.opt("data");
                if (d instanceof JSONArray) {
                    return (JSONArray) d;
                }
                if (d instanceof JSONObject) {
                    for (String k : new String[]{"list", "missions", "items", "records"}) {
                        JSONArray a = ((JSONObject) d).optJSONArray(k);
                        if (a != null) {
                            return a;
                        }
                    }
                }
            } catch (Exception ignored) {
            }
            return null;
        }

        String summary() {
            String s = "HTTP " + code;
            String msg = jsonStr(body, "msg");
            if (msg != null) {
                s += " msg=" + msg;
            } else {
                s += " (" + body.length() + "B)";
            }
            return s;
        }
    }

    private static String jsonStr(String body, String key) {
        try {
            JSONObject o = new JSONObject(body);
            String v = o.optString(key, null);
            return v;
        } catch (Exception e) {
            return null;
        }
    }

    private JSONArray rArr; // ket qua phan tich tam cho rDataArray()

    private boolean rDataArray(Resp r) {
        rArr = r.dataArray();
        if (rArr == null) {
            appendLog("khong doc duoc danh sach (data rong)");
            return false;
        }
        appendLog("tim thay " + rArr.length() + " muc");
        return true;
    }

    private Resp post(String path, JSONObject body) {
        HttpURLConnection c = null;
        try {
            URL url = new URL(API_BASE + path);
            c = (HttpURLConnection) url.openConnection();
            c.setRequestMethod("POST");
            c.setConnectTimeout(15000);
            c.setReadTimeout(15000);
            c.setDoOutput(true);
            c.setRequestProperty("Content-Type", "application/json");
            c.setRequestProperty("User-Id", userId);
            c.setRequestProperty("User-Secret-Key", secretKey);
            c.setRequestProperty("Xb-Language", "vi-VN");
            c.setRequestProperty("User-Agent", "XWorld-Test/0.1");
            byte[] out = body.toString().getBytes(StandardCharsets.UTF_8);
            c.setFixedLengthStreamingMode(out.length);
            try (java.io.OutputStream os = c.getOutputStream()) {
                os.write(out);
            }
            int code = c.getResponseCode();
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            InputStream is = code >= 400 ? c.getErrorStream() : c.getInputStream();
            byte[] buf = new byte[4096];
            int n;
            while (is != null && (n = is.read(buf)) > 0) {
                bos.write(buf, 0, n);
            }
            return new Resp(code, new String(bos.toByteArray(), StandardCharsets.UTF_8));
        } catch (Exception e) {
            appendLog("HTTP loi " + path + ": " + e.getMessage());
            return new Resp(-1, "{\"msg\":\"network\"}");
        } finally {
            if (c != null) {
                c.disconnect();
            }
        }
    }

    private void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        }
    }

    private void appendLog(String msg) {
        synchronized (log) {
            log.insert(0, msg + "\n");
            if (log.length() > 6000) {
                log.delete(6000, log.length());
            }
        }
        final Listener l = listener;
        if (l != null) {
            main.post(() -> l.onLog(getLogText()));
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

    private static String strip(String s) {
        if (s == null) {
            return "null";
        }
        return s.startsWith("\"") && s.endsWith("\"") && s.length() >= 2
                ? s.substring(1, s.length() - 1).replace("\\\"", "\"").replace("\\\\", "\\")
                : s;
    }
}
