package androidx.work;

import android.net.Uri;
import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f15780a = new HashSet();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f15781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f15782b;

        public a(Uri uri, boolean z10) {
            this.f15781a = uri;
            this.f15782b = z10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f15782b == aVar.f15782b && this.f15781a.equals(aVar.f15781a)) {
                    return true;
                }
            }
            return false;
        }

        @NonNull
        public Uri getUri() {
            return this.f15781a;
        }

        public int hashCode() {
            return (this.f15781a.hashCode() * 31) + (this.f15782b ? 1 : 0);
        }

        public boolean shouldTriggerForDescendants() {
            return this.f15782b;
        }
    }

    public void add(@NonNull Uri uri, boolean z10) {
        this.f15780a.add(new a(uri, z10));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return this.f15780a.equals(((c) obj).f15780a);
    }

    @NonNull
    public Set<a> getTriggers() {
        return this.f15780a;
    }

    public int hashCode() {
        return this.f15780a.hashCode();
    }

    public int size() {
        return this.f15780a.size();
    }
}
