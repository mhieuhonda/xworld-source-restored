package io.adjoe.core.net;

import android.content.pm.PackageInfo;
import android.graphics.Point;
import android.os.Build;

/* JADX INFO: loaded from: classes6.dex */
public final class me implements le {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ cf f26336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ double f26337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Point f26338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f26339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f26340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f26341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f26342g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f26343h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ CharSequence f26344i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ PackageInfo f26345j;

    public me(cf cfVar, double d10, Point point, boolean z10, String str, boolean z11, String str2, String str3, CharSequence charSequence, PackageInfo packageInfo) {
        this.f26336a = cfVar;
        this.f26337b = d10;
        this.f26338c = point;
        this.f26339d = z10;
        this.f26340e = str;
        this.f26341f = z11;
        this.f26342g = str2;
        this.f26343h = str3;
        this.f26344i = charSequence;
        this.f26345j = packageInfo;
    }

    public final String a() {
        return Build.CPU_ABI;
    }
}
