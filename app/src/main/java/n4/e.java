package n4;

import android.os.LocaleList;
import androidx.compose.ui.text.platform.q;
import androidx.compose.ui.text.platform.r;
import java.util.ArrayList;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements j {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LocaleList f33395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f33396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f33397c = q.createSynchronizedObject();

    @Override // n4.j
    @NotNull
    public h getCurrent() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (this.f33397c) {
            h hVar = this.f33396b;
            if (hVar != null && localeList == this.f33395a) {
                return hVar;
            }
            int size = localeList.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(new g(new a(localeList.get(i10))));
            }
            h hVar2 = new h(arrayList);
            this.f33395a = localeList;
            this.f33396b = hVar2;
            return hVar2;
        }
    }

    @Override // n4.j
    @NotNull
    public i parseLanguageTag(@NotNull String str) {
        return new a(Locale.forLanguageTag(str));
    }
}
