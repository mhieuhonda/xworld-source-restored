package androidx.transition;

import android.view.View;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class u {
    public View view;
    public final Map<String, Object> values = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f15411a = new ArrayList();

    @Deprecated
    public u() {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.view == uVar.view && this.values.equals(uVar.values);
    }

    public int hashCode() {
        return (this.view.hashCode() * 31) + this.values.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.view + he.f.LINE_SEPARATOR_UNIX) + "    values:";
        for (String str2 : this.values.keySet()) {
            str = str + "    " + str2 + ": " + this.values.get(str2) + he.f.LINE_SEPARATOR_UNIX;
        }
        return str;
    }

    public u(@NonNull View view) {
        this.view = view;
    }
}
