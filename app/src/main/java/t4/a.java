package t4;

import android.content.LocusId;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.core.util.i;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LocusId f45906b;

    /* JADX INFO: renamed from: t4.a$a, reason: collision with other inner class name */
    public static class C0665a {
        public static LocusId a(String str) {
            return new LocusId(str);
        }

        public static String b(LocusId locusId) {
            return locusId.getId();
        }
    }

    public a(@NonNull String str) {
        this.f45905a = (String) i.checkStringNotEmpty(str, "id cannot be empty");
        if (Build.VERSION.SDK_INT >= 29) {
            this.f45906b = C0665a.a(str);
        } else {
            this.f45906b = null;
        }
    }

    @NonNull
    public static a toLocusIdCompat(@NonNull LocusId locusId) {
        i.checkNotNull(locusId, "locusId cannot be null");
        return new a((String) i.checkStringNotEmpty(C0665a.b(locusId), "id cannot be empty"));
    }

    public final String a() {
        return this.f45905a.length() + "_chars";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.f45905a;
        return str == null ? aVar.f45905a == null : str.equals(aVar.f45905a);
    }

    @NonNull
    public String getId() {
        return this.f45905a;
    }

    public int hashCode() {
        String str = this.f45905a;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    @NonNull
    public LocusId toLocusId() {
        return this.f45906b;
    }

    @NonNull
    public String toString() {
        return "LocusIdCompat[" + a() + "]";
    }
}
