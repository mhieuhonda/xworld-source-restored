package com.tapjoy;

import he.f;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;
import xd.m;

/* JADX INFO: loaded from: classes6.dex */
public class TapjoyCachedAssetData implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f22212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f22213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f22214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f22215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f22216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f22217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f22218g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f22219h;

    public TapjoyCachedAssetData(String str, String str2, long j10) {
        this(str, str2, j10, System.currentTimeMillis() / 1000);
    }

    public static TapjoyCachedAssetData fromJSONObject(JSONObject jSONObject) {
        TapjoyCachedAssetData tapjoyCachedAssetData;
        try {
            tapjoyCachedAssetData = new TapjoyCachedAssetData(jSONObject.getString("assetURL"), jSONObject.getString("localFilePath"), jSONObject.getLong(TapjoyConstants.TJC_TIME_TO_LIVE), jSONObject.getLong(TapjoyConstants.TJC_TIMESTAMP));
        } catch (JSONException unused) {
            tapjoyCachedAssetData = null;
        }
        try {
            tapjoyCachedAssetData.setOfferID(jSONObject.optString("offerID"));
            return tapjoyCachedAssetData;
        } catch (JSONException unused2) {
            TapjoyLog.i("TapjoyCachedAssetData", "Can not build TapjoyVideoObject -- not enough data.");
            return tapjoyCachedAssetData;
        }
    }

    public static TapjoyCachedAssetData fromRawJSONString(String str) {
        try {
            return fromJSONObject(new JSONObject(str));
        } catch (JSONException unused) {
            TapjoyLog.i("TapjoyCachedAssetData", "Can not build TapjoyVideoObject -- error reading json string");
            return null;
        }
    }

    public String getAssetURL() {
        return this.f22214c;
    }

    public String getLocalFilePath() {
        return this.f22215d;
    }

    public String getLocalURL() {
        return this.f22216e;
    }

    public String getMimeType() {
        return this.f22218g;
    }

    public String getOfferId() {
        return this.f22219h;
    }

    public long getTimeOfDeathInSeconds() {
        return this.f22217f;
    }

    public long getTimeToLiveInSeconds() {
        return this.f22213b;
    }

    public long getTimestampInSeconds() {
        return this.f22212a;
    }

    public void resetTimeToLive(long j10) {
        this.f22213b = j10;
        this.f22217f = (System.currentTimeMillis() / 1000) + j10;
    }

    public void setAssetURL(String str) {
        this.f22214c = str;
        this.f22218g = TapjoyUtil.determineMimeType(str);
    }

    public void setLocalFilePath(String str) {
        this.f22215d = str;
        this.f22216e = m.SCHEME + str;
    }

    public void setOfferID(String str) {
        this.f22219h = str;
    }

    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TapjoyConstants.TJC_TIMESTAMP, getTimestampInSeconds());
            jSONObject.put(TapjoyConstants.TJC_TIME_TO_LIVE, getTimeToLiveInSeconds());
            jSONObject.put("assetURL", getAssetURL());
            jSONObject.put("localFilePath", getLocalFilePath());
            jSONObject.put("offerID", getOfferId());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public String toRawJSONString() {
        return toJSON().toString();
    }

    public String toString() {
        return "\nURL=" + this.f22216e + f.LINE_SEPARATOR_UNIX + "AssetURL=" + this.f22214c + f.LINE_SEPARATOR_UNIX + "MimeType=" + this.f22218g + f.LINE_SEPARATOR_UNIX + "Timestamp=" + getTimestampInSeconds() + f.LINE_SEPARATOR_UNIX + "TimeOfDeath=" + this.f22217f + f.LINE_SEPARATOR_UNIX + "TimeToLive=" + this.f22213b + f.LINE_SEPARATOR_UNIX;
    }

    public TapjoyCachedAssetData(String str, String str2, long j10, long j11) {
        setAssetURL(str);
        setLocalFilePath(str2);
        this.f22213b = j10;
        this.f22212a = j11;
        this.f22217f = j11 + j10;
    }
}
