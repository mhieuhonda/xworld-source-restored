package r6;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class i {
    public final int systemId;

    @NonNull
    public final String workSpecId;

    public i(@NonNull String str, int i10) {
        this.workSpecId = str;
        this.systemId = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (this.systemId != iVar.systemId) {
            return false;
        }
        return this.workSpecId.equals(iVar.workSpecId);
    }

    public int hashCode() {
        return (this.workSpecId.hashCode() * 31) + this.systemId;
    }
}
