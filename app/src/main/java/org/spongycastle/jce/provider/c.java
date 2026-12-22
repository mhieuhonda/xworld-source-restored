package org.spongycastle.jce.provider;

import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public class c {
    public static final int UNDETERMINED = 12;
    public static final int UNREVOKED = 11;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36939a = 11;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Date f36940b = null;

    public int getCertStatus() {
        return this.f36939a;
    }

    public Date getRevocationDate() {
        return this.f36940b;
    }

    public void setCertStatus(int i10) {
        this.f36939a = i10;
    }

    public void setRevocationDate(Date date) {
        this.f36940b = date;
    }
}
