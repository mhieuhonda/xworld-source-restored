package org.bouncycastle.jce.provider;

import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public class c {
    public static final int UNDETERMINED = 12;
    public static final int UNREVOKED = 11;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35492a = 11;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Date f35493b = null;

    public int getCertStatus() {
        return this.f35492a;
    }

    public Date getRevocationDate() {
        return this.f35493b;
    }

    public void setCertStatus(int i10) {
        this.f35492a = i10;
    }

    public void setRevocationDate(Date date) {
        this.f35493b = date;
    }
}
