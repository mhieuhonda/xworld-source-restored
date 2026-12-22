package com.xb.library.stats;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import he.f;
import j$.util.Objects;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import wa.a;

/* JADX INFO: loaded from: classes6.dex */
public class StatsHelper {
    private static final String FOLDER_NAME = "Stats";
    public static final int LOG_TYPE_SO = 1;
    public static final int LOG_TYPE_UI = 0;
    public static final String LTAG = "Stats";
    public static final long MAX_LOG_FILE_LENGTH = 10240;
    private static StatsHelper mStatsHelp;
    private ExecutorService insertExecutorService;
    private DiskLogCache mDiskLogCache;
    private MemoryLogCache mMemoryLogCache;
    private StatsConfig mStatsConfig;
    private ExecutorService uploadExecutorService;

    public interface ILogStore {
        String getUploadLogName();

        List<String> getUploadLogNames();

        String getUploadingLog(String str);

        boolean insertLog(int i10, String str);

        boolean recover2Upload(String str);

        boolean removeUploadingLog(String str);

        boolean trans2Uploading(String str);

        boolean transStore2Upload();
    }

    public interface StatsConfig {
        Map<String, Object> getExtraParams();

        String getProcessName();

        String getSource();

        boolean needUploadLog(StatsEvent statsEvent);

        Map<String, String> requestHeaders(String str);

        String requestUrl(String str);
    }

    public static class UploadLogRunnable implements Runnable {
        private String mLogName;
        private ILogStore mLogStore;
        private StatsConfig mStatsConfig;

        public UploadLogRunnable(StatsConfig statsConfig, ILogStore iLogStore, String str) {
            this.mStatsConfig = statsConfig;
            this.mLogStore = iLogStore;
            this.mLogName = str;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            Map<String, String> mapRequestHeaders;
            this.mLogStore.trans2Uploading(this.mLogName);
            try {
                String uploadingLog = this.mLogStore.getUploadingLog(this.mLogName);
                if (uploadingLog == null) {
                    return;
                }
                String strEvents2Content = StatsHelper.events2Content(this.mStatsConfig, uploadingLog.split(f.LINE_SEPARATOR_UNIX));
                byte[] bytes = strEvents2Content.getBytes();
                byte[] bArrGzip = StatsHelper.gzip(bytes);
                int length = bytes.length;
                a.C0703a c0703a = new a.C0703a(this.mStatsConfig.requestUrl(strEvents2Content));
                c0703a.header("Content-Type", "application/json;charset=UTF-8");
                if (bArrGzip != null) {
                    c0703a.body(bArrGzip);
                    c0703a.header("Content-Encoding", "gzip");
                    mapRequestHeaders = this.mStatsConfig.requestHeaders(strEvents2Content);
                } else {
                    c0703a.body(bytes);
                    mapRequestHeaders = this.mStatsConfig.requestHeaders(strEvents2Content);
                }
                if (mapRequestHeaders != null) {
                    for (Map.Entry<String, String> entry : mapRequestHeaders.entrySet()) {
                        c0703a.header(entry.getKey(), entry.getValue());
                    }
                }
                Objects.toString(mapRequestHeaders);
                a.b bVarPostExt = c0703a.postExt();
                if (bVarPostExt.code == 200) {
                    this.mLogStore.removeUploadingLog(this.mLogName);
                    return;
                }
                Log.e("Stats", this.mLogName + ", upload failed: " + bVarPostExt.code + ((String) bVarPostExt.data) + ", resume file name: " + this.mLogStore.recover2Upload(this.mLogName));
            } catch (Exception e10) {
                Log.e("Stats", this.mLogName + ", upload failed: " + e10.getMessage() + ", resume file name: " + this.mLogStore.recover2Upload(this.mLogName));
            }
        }
    }

    public static class UploadStatsRunnable implements Runnable {
        private StatsEvent[] mEvents;
        private StatsConfig mStatsConfig;

        public UploadStatsRunnable(StatsConfig statsConfig, StatsEvent[] statsEventArr) {
            this.mStatsConfig = statsConfig;
            this.mEvents = statsEventArr;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            Map<String, String> mapRequestHeaders;
            int length = this.mEvents.length;
            try {
                StatsEvent[] statsEventArr = this.mEvents;
                if (statsEventArr.length == 0) {
                    return;
                }
                String strEvents2Content = StatsHelper.events2Content(this.mStatsConfig, statsEventArr);
                byte[] bytes = strEvents2Content.getBytes();
                byte[] bArrGzip = StatsHelper.gzip(bytes);
                int length2 = bytes.length;
                a.C0703a c0703a = new a.C0703a(this.mStatsConfig.requestUrl(strEvents2Content));
                c0703a.header("Content-Type", "application/json;charset=UTF-8");
                if (bArrGzip != null) {
                    c0703a.body(bArrGzip);
                    c0703a.header("Content-Encoding", "gzip");
                    mapRequestHeaders = this.mStatsConfig.requestHeaders(strEvents2Content);
                } else {
                    c0703a.body(bytes);
                    mapRequestHeaders = this.mStatsConfig.requestHeaders(strEvents2Content);
                }
                if (mapRequestHeaders != null) {
                    for (Map.Entry<String, String> entry : mapRequestHeaders.entrySet()) {
                        c0703a.header(entry.getKey(), entry.getValue());
                    }
                }
                Objects.toString(mapRequestHeaders);
                a.b bVarPostExt = c0703a.postExt();
                if (bVarPostExt.code == 200) {
                    return;
                }
                StatsHelper.asyncInsertStat(this.mEvents);
                Log.e("Stats", "UploadStats, upload failed: " + bVarPostExt.code + ", saveEvents2Store.");
            } catch (Exception e10) {
                StatsHelper.asyncInsertStat(this.mEvents);
                Log.e("Stats", "UploadStats, upload failed: " + e10.getMessage() + ", saveEvents2Store.");
            }
        }
    }

    private StatsHelper(Context context, StatsConfig statsConfig) {
        this.mStatsConfig = statsConfig;
        String storePath = getStorePath(context);
        this.mMemoryLogCache = new MemoryLogCache();
        String processName = statsConfig.getProcessName();
        if (processName == null) {
            getProcessName();
        }
        this.mDiskLogCache = new DiskLogCache(TextUtils.equals(processName, context.getPackageName()), processName, storePath);
        this.insertExecutorService = Executors.newSingleThreadExecutor();
        this.uploadExecutorService = Executors.newCachedThreadPool();
    }

    public static void asyncInsertStat(final StatsEvent[] statsEventArr) {
        if (checkInitialized()) {
            mStatsHelp.insertExecutorService.execute(new Runnable() { // from class: com.xb.library.stats.StatsHelper.3
                @Override // java.lang.Runnable
                public void run() {
                    for (StatsEvent statsEvent : statsEventArr) {
                        StatsHelper.insertStat(statsEvent);
                    }
                }
            });
        }
    }

    public static void asyncUploadStats(StatsEvent[] statsEventArr) {
        if (checkInitialized()) {
            ArrayList arrayList = new ArrayList();
            for (StatsEvent statsEvent : statsEventArr) {
                if (isNeedSave(statsEvent)) {
                    arrayList.add(statsEvent);
                } else {
                    Log.w("Stats", "event not insert: " + statsEvent.getEventName());
                }
            }
            StatsHelper statsHelper = mStatsHelp;
            statsHelper.uploadExecutorService.execute(new UploadStatsRunnable(statsHelper.mStatsConfig, (StatsEvent[]) arrayList.toArray(new StatsEvent[arrayList.size()])));
        }
    }

    private static boolean checkInitialized() {
        return mStatsHelp != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String events2Content(StatsConfig statsConfig, String[] strArr) {
        JsonObject jsonObject = new JsonObject();
        for (Map.Entry<String, Object> entry : statsConfig.getExtraParams().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                jsonObject.addProperty(key, (String) value);
            } else if (value instanceof Boolean) {
                jsonObject.addProperty(key, (Boolean) value);
            } else if (value instanceof Number) {
                jsonObject.addProperty(key, (Number) value);
            } else if (value instanceof Character) {
                jsonObject.addProperty(key, (Character) value);
            }
        }
        JsonArray jsonArray = new JsonArray();
        for (String str : strArr) {
            try {
                jsonArray.add(new JsonParser().parse(str));
            } catch (Exception unused) {
            }
        }
        jsonObject.add("stats", jsonArray);
        return jsonObject.toString();
    }

    private static String getProcessName() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File("/proc/" + Process.myPid() + "/cmdline")));
            String strTrim = bufferedReader.readLine().trim();
            bufferedReader.close();
            return strTrim;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    private static String getStorePath(Context context) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getFilesDir());
        String str = File.separator;
        sb2.append(str);
        sb2.append("Stats");
        File file = new File(sb2.toString());
        if (!file.exists() || !file.isDirectory()) {
            if (!file.mkdirs()) {
                return null;
            }
            file.setReadable(true, false);
            file.setExecutable(true, false);
        }
        if (!file.exists()) {
            file = new File(context.getExternalCacheDir() + str + "Stats");
            if (!file.exists() || !file.isDirectory()) {
                if (!file.mkdirs()) {
                    return null;
                }
                file.setReadable(true, false);
                file.setExecutable(true, false);
            }
        }
        return file.getAbsolutePath();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0021: MOVE (r1 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:34), block:B:12:0x0021 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] gzip(byte[] r4) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "Stats"
            r1 = 0
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L1d
            r2.<init>()     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L1d
            java.util.zip.GZIPOutputStream r3 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L1d
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L1d
            r3.write(r4)     // Catch: java.lang.Throwable -> L20 java.lang.Exception -> L23
            r3.flush()     // Catch: java.lang.Throwable -> L20 java.lang.Exception -> L23
            r3.close()     // Catch: java.lang.Throwable -> L20 java.lang.Exception -> L23
            byte[] r4 = r2.toByteArray()     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L1d
            return r4
        L1b:
            r4 = move-exception
            goto L3a
        L1d:
            r4 = move-exception
            r3 = r1
            goto L24
        L20:
            r4 = move-exception
            r1 = r3
            goto L3a
        L23:
            r4 = move-exception
        L24:
            java.lang.String r4 = r4.getMessage()     // Catch: java.lang.Throwable -> L20
            android.util.Log.e(r0, r4)     // Catch: java.lang.Throwable -> L20
            if (r3 == 0) goto L39
            r3.close()     // Catch: java.lang.Exception -> L31
            goto L39
        L31:
            r4 = move-exception
            java.lang.String r4 = r4.getMessage()
            android.util.Log.e(r0, r4)
        L39:
            return r1
        L3a:
            if (r1 == 0) goto L48
            r1.close()     // Catch: java.lang.Exception -> L40
            goto L48
        L40:
            r1 = move-exception
            java.lang.String r1 = r1.getMessage()
            android.util.Log.e(r0, r1)
        L48:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xb.library.stats.StatsHelper.gzip(byte[]):byte[]");
    }

    public static void initialize(Context context, StatsConfig statsConfig) {
        if (mStatsHelp == null) {
            mStatsHelp = new StatsHelper(context, statsConfig);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void insertStat(StatsEvent statsEvent) {
        if (checkInitialized()) {
            if (!isNeedSave(statsEvent)) {
                Log.w("Stats", "event not insert: " + statsEvent.getEventName());
                return;
            }
            String string = statsEvent.toJsonTree().toString();
            if (mStatsHelp.mDiskLogCache.insertLog(0, string)) {
                return;
            }
            Log.e("Stats", "disk log cache insert error");
            mStatsHelp.mMemoryLogCache.insertLog(0, string);
        }
    }

    private static boolean isNeedSave(StatsEvent statsEvent) {
        return mStatsHelp.mStatsConfig.needUploadLog(statsEvent);
    }

    public static void startUpload() {
        if (checkInitialized()) {
            for (String str : mStatsHelp.mMemoryLogCache.getUploadLogNames()) {
                StatsHelper statsHelper = mStatsHelp;
                statsHelper.uploadExecutorService.execute(new UploadLogRunnable(statsHelper.mStatsConfig, statsHelper.mMemoryLogCache, str));
            }
            mStatsHelp.insertExecutorService.execute(new Runnable() { // from class: com.xb.library.stats.StatsHelper.2
                @Override // java.lang.Runnable
                public void run() {
                    Iterator<String> it = StatsHelper.mStatsHelp.mDiskLogCache.getUploadLogNames().iterator();
                    while (it.hasNext()) {
                        StatsHelper.mStatsHelp.uploadExecutorService.execute(new UploadLogRunnable(StatsHelper.mStatsHelp.mStatsConfig, StatsHelper.mStatsHelp.mDiskLogCache, it.next()));
                    }
                }
            });
        }
    }

    public static void transSaveFiles2Upload() {
        if (checkInitialized()) {
            mStatsHelp.insertExecutorService.execute(new Runnable() { // from class: com.xb.library.stats.StatsHelper.1
                @Override // java.lang.Runnable
                public void run() {
                    StatsHelper.mStatsHelp.mMemoryLogCache.transStore2Upload();
                    StatsHelper.mStatsHelp.mDiskLogCache.transStore2Upload();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String events2Content(StatsConfig statsConfig, StatsEvent[] statsEventArr) {
        JsonObject jsonObject = new JsonObject();
        for (Map.Entry<String, Object> entry : statsConfig.getExtraParams().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                jsonObject.addProperty(key, (String) value);
            } else if (value instanceof Boolean) {
                jsonObject.addProperty(key, (Boolean) value);
            } else if (value instanceof Number) {
                jsonObject.addProperty(key, (Number) value);
            } else if (value instanceof Character) {
                jsonObject.addProperty(key, (Character) value);
            }
        }
        JsonArray jsonArray = new JsonArray();
        for (StatsEvent statsEvent : statsEventArr) {
            jsonArray.add(statsEvent.toJsonTree());
        }
        jsonObject.add("stats", jsonArray);
        return jsonObject.toString();
    }
}
