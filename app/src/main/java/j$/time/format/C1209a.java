package j$.time.format;

import j$.time.chrono.Chronology;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: j$.time.format.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1209a extends z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f28805d;

    public C1209a(y yVar) {
        this.f28805d = yVar;
    }

    @Override // j$.time.format.z
    public final String b(Chronology chronology, j$.time.temporal.p pVar, long j10, TextStyle textStyle, Locale locale) {
        return this.f28805d.a(j10, textStyle);
    }

    @Override // j$.time.format.z
    public final String c(j$.time.temporal.p pVar, long j10, TextStyle textStyle, Locale locale) {
        return this.f28805d.a(j10, textStyle);
    }

    @Override // j$.time.format.z
    public final Iterator d(Chronology chronology, j$.time.temporal.p pVar, TextStyle textStyle, Locale locale) {
        List list = (List) ((HashMap) this.f28805d.f28869b).get(textStyle);
        if (list != null) {
            return list.iterator();
        }
        return null;
    }

    @Override // j$.time.format.z
    public final Iterator e(j$.time.temporal.p pVar, TextStyle textStyle, Locale locale) {
        List list = (List) ((HashMap) this.f28805d.f28869b).get(textStyle);
        if (list != null) {
            return list.iterator();
        }
        return null;
    }
}
