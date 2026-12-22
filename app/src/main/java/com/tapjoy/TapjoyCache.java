package com.tapjoy;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import android.text.TextUtils;
import com.tapjoy.internal.w1;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class TapjoyCache {
    public static final String CACHE_DIRECTORY_NAME = "Tapjoy/Cache/";
    public static final int CACHE_LIMIT = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static TapjoyCache f22197f = null;
    public static boolean unit_test_mode = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f22198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TapjoyCacheMap f22199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Vector<String> f22200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ExecutorService f22201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public File f22202e;

    public class CacheAssetThread implements Callable<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public URL f22203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f22204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f22205c;

        public CacheAssetThread(URL url, String str, long j10) {
            this.f22203a = url;
            this.f22204b = str;
            this.f22205c = j10;
            if (j10 <= 0) {
                this.f22205c = 86400L;
            }
            TapjoyCache.this.f22200c.add(TapjoyCache.this.a(url.toString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Not initialized variable reg: 5, insn: 0x01b8: MOVE (r10 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:63:0x01b8 */
        /* JADX WARN: Removed duplicated region for block: B:109:? A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:86:0x01f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:99:0x01fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // java.util.concurrent.Callable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Boolean call() throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 520
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.TapjoyCache.CacheAssetThread.call():java.lang.Boolean");
        }
    }

    public class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ JSONArray f22207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ TJCacheListener f22208b;

        public a(JSONArray jSONArray, TJCacheListener tJCacheListener) {
            this.f22207a = jSONArray;
            this.f22208b = tJCacheListener;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            StringBuilder sbA = w1.a("Starting to cache asset group size of ");
            sbA.append(this.f22207a.length());
            TapjoyLog.d("TapjoyCache", sbA.toString());
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < this.f22207a.length(); i10++) {
                try {
                    Future<Boolean> futureCacheAssetFromJSONObject = TapjoyCache.this.cacheAssetFromJSONObject(this.f22207a.getJSONObject(i10));
                    if (futureCacheAssetFromJSONObject != null) {
                        arrayList.add(futureCacheAssetFromJSONObject);
                    }
                } catch (JSONException unused) {
                    TapjoyLog.e("TapjoyCache", "Failed to load JSON object from JSONArray");
                }
            }
            Iterator it = arrayList.iterator();
            int i11 = 1;
            while (it.hasNext()) {
                try {
                } catch (InterruptedException e10) {
                    StringBuilder sbA2 = w1.a("Caching thread failed: ");
                    sbA2.append(e10.toString());
                    TapjoyLog.e("TapjoyCache", sbA2.toString());
                } catch (ExecutionException e11) {
                    StringBuilder sbA3 = w1.a("Caching thread failed: ");
                    sbA3.append(e11.toString());
                    TapjoyLog.e("TapjoyCache", sbA3.toString());
                }
                if (!((Boolean) ((Future) it.next()).get()).booleanValue()) {
                    i11 = 2;
                }
            }
            TapjoyLog.d("TapjoyCache", "Finished caching group");
            TJCacheListener tJCacheListener = this.f22208b;
            if (tJCacheListener != null) {
                tJCacheListener.onCachingComplete(i11);
            }
        }
    }

    public TapjoyCache(Context context) {
        if (f22197f == null || unit_test_mode) {
            f22197f = this;
            this.f22198a = context;
            this.f22199b = new TapjoyCacheMap(context, -1);
            this.f22200c = new Vector<>();
            this.f22201d = Executors.newFixedThreadPool(5);
            if (Environment.getExternalStorageDirectory() != null) {
                TapjoyUtil.deleteFileOrDirectory(new File(Environment.getExternalStorageDirectory(), "tapjoy"));
                TapjoyUtil.deleteFileOrDirectory(new File(Environment.getExternalStorageDirectory(), "tjcache/tmp/"));
            }
            File file = new File(this.f22198a.getFilesDir() + "/" + CACHE_DIRECTORY_NAME);
            this.f22202e = file;
            if (!file.exists()) {
                if (this.f22202e.mkdirs()) {
                    StringBuilder sbA = w1.a("Created directory at: ");
                    sbA.append(this.f22202e.getPath());
                    TapjoyLog.d("TapjoyCache", sbA.toString());
                } else {
                    TapjoyLog.e("TapjoyCache", "Error initalizing cache");
                    f22197f = null;
                }
            }
            SharedPreferences sharedPreferences = this.f22198a.getSharedPreferences(TapjoyConstants.PREF_TAPJOY_CACHE, 0);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                File file2 = new File(entry.getKey());
                if (file2.exists() && file2.isFile()) {
                    TapjoyCachedAssetData tapjoyCachedAssetDataFromRawJSONString = TapjoyCachedAssetData.fromRawJSONString(entry.getValue().toString());
                    if (tapjoyCachedAssetDataFromRawJSONString != null) {
                        StringBuilder sbA2 = w1.a("Loaded Asset: ");
                        sbA2.append(tapjoyCachedAssetDataFromRawJSONString.getAssetURL());
                        TapjoyLog.d("TapjoyCache", sbA2.toString());
                        String strA = a(tapjoyCachedAssetDataFromRawJSONString.getAssetURL());
                        if (strA == null || "".equals(strA) || strA.length() <= 0) {
                            TapjoyLog.e("TapjoyCache", "Removing asset because deserialization failed.");
                            editorEdit.remove(entry.getKey()).apply();
                        } else if (tapjoyCachedAssetDataFromRawJSONString.getTimeOfDeathInSeconds() < System.currentTimeMillis() / 1000) {
                            StringBuilder sbA3 = w1.a("Asset expired, removing from cache: ");
                            sbA3.append(tapjoyCachedAssetDataFromRawJSONString.getAssetURL());
                            TapjoyLog.d("TapjoyCache", sbA3.toString());
                            if (tapjoyCachedAssetDataFromRawJSONString.getLocalFilePath() != null && tapjoyCachedAssetDataFromRawJSONString.getLocalFilePath().length() > 0) {
                                TapjoyUtil.deleteFileOrDirectory(new File(tapjoyCachedAssetDataFromRawJSONString.getLocalFilePath()));
                            }
                        } else {
                            this.f22199b.put(strA, tapjoyCachedAssetDataFromRawJSONString);
                        }
                    } else {
                        TapjoyLog.e("TapjoyCache", "Removing asset because deserialization failed.");
                        editorEdit.remove(entry.getKey()).apply();
                    }
                } else {
                    StringBuilder sbA4 = w1.a("Removing reference to missing asset: ");
                    sbA4.append(entry.getKey());
                    TapjoyLog.d("TapjoyCache", sbA4.toString());
                    editorEdit.remove(entry.getKey()).apply();
                }
            }
        }
    }

    public static TapjoyCache getInstance() {
        return f22197f;
    }

    public static void setInstance(TapjoyCache tapjoyCache) {
        f22197f = tapjoyCache;
    }

    public void a() {
    }

    public Future<Boolean> cacheAssetFromJSONObject(JSONObject jSONObject) {
        try {
            return cacheAssetFromURL(jSONObject.getString("url"), jSONObject.optString(TapjoyConstants.TJC_PLACEMENT_OFFER_ID), jSONObject.optLong(TapjoyConstants.TJC_TIME_TO_LIVE));
        } catch (JSONException unused) {
            TapjoyLog.e("TapjoyCache", "Required parameters to cache an asset from JSON is not present");
            return null;
        }
    }

    public Future<Boolean> cacheAssetFromURL(String str, String str2, long j10) {
        try {
            URL url = new URL(str);
            if (!this.f22200c.contains(a(str))) {
                return startCachingThread(url, str2, j10);
            }
            TapjoyLog.d("TapjoyCache", "URL is already in the process of being cached: " + str);
            return null;
        } catch (MalformedURLException unused) {
            TapjoyLog.d("TapjoyCache", "Invalid cache assetURL");
            return null;
        }
    }

    public void cacheAssetGroup(JSONArray jSONArray, TJCacheListener tJCacheListener) {
        if (jSONArray != null && jSONArray.length() > 0) {
            new a(jSONArray, tJCacheListener).start();
        } else if (tJCacheListener != null) {
            tJCacheListener.onCachingComplete(1);
        }
    }

    public String cachedAssetsToJSON() {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, TapjoyCachedAssetData> entry : this.f22199b.entrySet()) {
            try {
                jSONObject.put(entry.getKey().toString(), entry.getValue().toRawJSONString());
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        return jSONObject.toString();
    }

    public void clearTapjoyCache() {
        TapjoyLog.d("TapjoyCache", "Cleaning Tapjoy cache!");
        TapjoyUtil.deleteFileOrDirectory(this.f22202e);
        if (this.f22202e.mkdirs()) {
            StringBuilder sbA = w1.a("Created new cache directory at: ");
            sbA.append(this.f22202e.getPath());
            TapjoyLog.d("TapjoyCache", sbA.toString());
        }
        this.f22199b = new TapjoyCacheMap(this.f22198a, -1);
    }

    public TapjoyCacheMap getCachedData() {
        return this.f22199b;
    }

    public TapjoyCachedAssetData getCachedDataForURL(String str) {
        String strA = a(str);
        if (strA != "") {
            return this.f22199b.get(strA);
        }
        return null;
    }

    public String getCachedOfferIDs() {
        ArrayList arrayList = new ArrayList();
        TapjoyCacheMap tapjoyCacheMap = this.f22199b;
        if (tapjoyCacheMap == null) {
            return "";
        }
        Iterator<Map.Entry<String, TapjoyCachedAssetData>> it = tapjoyCacheMap.entrySet().iterator();
        while (it.hasNext()) {
            String offerId = it.next().getValue().getOfferId();
            if (offerId != null && offerId.length() != 0 && !arrayList.contains(offerId)) {
                arrayList.add(offerId);
            }
        }
        return TextUtils.join(",", arrayList);
    }

    public String getPathOfCachedURL(String str) {
        String strA = a(str);
        if (strA != "" && this.f22199b.containsKey(strA)) {
            TapjoyCachedAssetData tapjoyCachedAssetData = this.f22199b.get(strA);
            if (new File(tapjoyCachedAssetData.getLocalFilePath()).exists()) {
                return tapjoyCachedAssetData.getLocalURL();
            }
            getInstance().removeAssetFromCache(str);
        }
        return str;
    }

    public boolean isURLCached(String str) {
        return this.f22199b.get(a(str)) != null;
    }

    public boolean isURLDownloading(String str) {
        String strA;
        return (this.f22200c == null || (strA = a(str)) == "" || !this.f22200c.contains(strA)) ? false : true;
    }

    public void printCacheInformation() {
        TapjoyLog.d("TapjoyCache", "------------- Cache Data -------------");
        TapjoyLog.d("TapjoyCache", "Number of files in cache: " + this.f22199b.size());
        TapjoyLog.d("TapjoyCache", "Cache Size: " + TapjoyUtil.fileOrDirectorySize(this.f22202e));
        TapjoyLog.d("TapjoyCache", "--------------------------------------");
    }

    public boolean removeAssetFromCache(String str) {
        String strA = a(str);
        return (strA == "" || this.f22199b.remove((Object) strA) == null) ? false : true;
    }

    public Future<Boolean> startCachingThread(URL url, String str, long j10) {
        if (url != null) {
            return this.f22201d.submit(new CacheAssetThread(url, str, j10));
        }
        return null;
    }

    public final String a(String str) {
        if (str.startsWith("//")) {
            str = "http:" + str;
        }
        try {
            return new URL(str).getFile();
        } catch (MalformedURLException unused) {
            TapjoyLog.e("TapjoyCache", "Invalid URL " + str);
            return "";
        }
    }
}
