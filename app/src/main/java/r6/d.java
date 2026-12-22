package r6;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    @NonNull
    public String mKey;
    public Long mValue;

    public d(@NonNull String str, boolean z10) {
        this(str, z10 ? 1L : 0L);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (!this.mKey.equals(dVar.mKey)) {
            return false;
        }
        Long l10 = this.mValue;
        Long l11 = dVar.mValue;
        return l10 != null ? l10.equals(l11) : l11 == null;
    }

    public int hashCode() {
        int iHashCode = this.mKey.hashCode() * 31;
        Long l10 = this.mValue;
        return iHashCode + (l10 != null ? l10.hashCode() : 0);
    }

    public d(@NonNull String str, long j10) {
        this.mKey = str;
        this.mValue = Long.valueOf(j10);
    }
}
