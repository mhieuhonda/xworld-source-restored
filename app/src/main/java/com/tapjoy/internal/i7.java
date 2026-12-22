package com.tapjoy.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.sensorsdata.analytics.android.sdk.util.TimeUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class i7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f22798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f22799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f22800c;

    public i7(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("fiverocks", 0);
        this.f22798a = sharedPreferences;
        this.f22799b = new j(sharedPreferences, "noMoreToday.date", null);
        this.f22800c = new j(sharedPreferences, "noMoreToday.actionIds", null);
        a();
    }

    public final void a() {
        String strB = this.f22799b.b();
        if (strB == null || new SimpleDateFormat(TimeUtils.YYYY_MM_DD, Locale.getDefault()).format(new Date()).equals(strB)) {
            return;
        }
        this.f22799b.a(null);
        this.f22800c.a(null);
    }
}
