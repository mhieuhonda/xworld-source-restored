package com.tapjoy;

import android.text.TextUtils;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public class TJPlacementData implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f22109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f22110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f22111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f22112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f22113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f22114g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f22115h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f22116i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f22117j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f22118k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f22119l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f22120m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f22121n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f22122o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f22123p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f22124q;

    public TJPlacementData(String str, String str2) {
        setKey(str);
        updateUrl(str2);
        setPlacementType(TapjoyConstants.TJC_APP_PLACEMENT);
    }

    public String getAuctionMediationURL() {
        return this.f22112e;
    }

    public String getBaseURL() {
        return this.f22110c;
    }

    public String getCallbackID() {
        return this.f22121n;
    }

    public String getContentViewId() {
        return this.f22122o;
    }

    public String getHttpResponse() {
        return this.f22113f;
    }

    public int getHttpStatusCode() {
        return this.f22114g;
    }

    public String getKey() {
        return this.f22108a;
    }

    public String getMediationURL() {
        return this.f22111d;
    }

    public String getPlacementName() {
        return this.f22115h;
    }

    public String getPlacementType() {
        return this.f22116i;
    }

    public String getRedirectURL() {
        return this.f22119l;
    }

    public String getUrl() {
        return this.f22109b;
    }

    public int getViewType() {
        return this.f22117j;
    }

    public boolean hasProgressSpinner() {
        return this.f22118k;
    }

    public boolean isPreloadDisabled() {
        return this.f22123p;
    }

    public boolean isPrerenderingRequested() {
        return this.f22120m;
    }

    public void resetPlacementRequestData() {
        setHttpResponse(null);
        setHttpStatusCode(0);
        setRedirectURL(null);
        setHasProgressSpinner(false);
        setPrerenderingRequested(false);
        setPreloadDisabled(false);
        setContentViewId(null);
        setHandleDismissOnPause(false);
    }

    public void setAuctionMediationURL(String str) {
        this.f22112e = str;
    }

    public void setBaseURL(String str) {
        this.f22110c = str;
    }

    public void setContentViewId(String str) {
        this.f22122o = str;
    }

    public void setHandleDismissOnPause(boolean z10) {
        this.f22124q = z10;
    }

    public void setHasProgressSpinner(boolean z10) {
        this.f22118k = z10;
    }

    public void setHttpResponse(String str) {
        this.f22113f = str;
    }

    public void setHttpStatusCode(int i10) {
        this.f22114g = i10;
    }

    public void setKey(String str) {
        this.f22108a = str;
    }

    public void setMediationURL(String str) {
        this.f22111d = str;
    }

    public void setPlacementName(String str) {
        this.f22115h = str;
    }

    public void setPlacementType(String str) {
        this.f22116i = str;
    }

    public void setPreloadDisabled(boolean z10) {
        this.f22123p = z10;
    }

    public void setPrerenderingRequested(boolean z10) {
        this.f22120m = z10;
    }

    public void setRedirectURL(String str) {
        this.f22119l = str;
    }

    public void setViewType(int i10) {
        this.f22117j = i10;
    }

    public boolean shouldHandleDismissOnPause() {
        return this.f22124q;
    }

    public void updateUrl(String str) {
        this.f22109b = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setBaseURL(str.substring(0, str.indexOf(47, str.indexOf("//") + 3)));
    }

    public TJPlacementData(String str, String str2, String str3) {
        setBaseURL(str);
        setHttpResponse(str2);
        this.f22121n = str3;
        setPlacementType(TapjoyConstants.TJC_APP_PLACEMENT);
    }
}
