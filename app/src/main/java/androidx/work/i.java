package androidx.work;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i {

    public class a extends i {
        @Override // androidx.work.i
        public h createInputMerger(@NonNull String str) {
            return null;
        }
    }

    @NonNull
    public static i getDefaultInputMergerFactory() {
        return new a();
    }

    public abstract h createInputMerger(@NonNull String str);

    public final h createInputMergerWithDefaultFallback(@NonNull String str) {
        h hVarCreateInputMerger = createInputMerger(str);
        return hVarCreateInputMerger == null ? h.fromClassName(str) : hVarCreateInputMerger;
    }
}
