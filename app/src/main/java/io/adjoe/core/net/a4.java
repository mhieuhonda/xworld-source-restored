package io.adjoe.core.net;

import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f25813a = kotlin.collections.f0.listOf((Object[]) new String[]{"0001-01", "0000-00", "0000-01"});

    public static final String a(Date date) {
        if (date == null) {
            return null;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        String str = simpleDateFormat.format(date);
        Iterator it = f25813a.iterator();
        while (it.hasNext()) {
            if (kotlin.text.e0.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                return null;
            }
        }
        return str;
    }
}
