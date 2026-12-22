package androidx.compose.ui.text;

import androidx.compose.ui.text.font.l;
import androidx.compose.ui.text.font.m;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements l.b {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Map f10363b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.compose.ui.text.platform.r f10364c = androidx.compose.ui.text.platform.q.createSynchronizedObject();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m.b f10365a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final l.b from(@NotNull m.b bVar) {
            synchronized (getLock()) {
                a aVar = d.Companion;
                l.b bVar2 = aVar.getCache().get(bVar);
                if (bVar2 != null) {
                    return bVar2;
                }
                d dVar = new d(bVar, null);
                aVar.getCache().put(bVar, dVar);
                return dVar;
            }
        }

        @NotNull
        public final Map<m.b, l.b> getCache() {
            return d.f10363b;
        }

        @NotNull
        public final androidx.compose.ui.text.platform.r getLock() {
            return d.f10364c;
        }

        public final void setCache(@NotNull Map<m.b, l.b> map) {
            d.f10363b = map;
        }

        public a() {
        }
    }

    public /* synthetic */ d(m.b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar);
    }

    @Override // androidx.compose.ui.text.font.l.b
    @NotNull
    public Object load(@NotNull androidx.compose.ui.text.font.l lVar) {
        return androidx.compose.ui.text.font.n.a(this.f10365a, androidx.compose.ui.text.font.s.toFontFamily(lVar), lVar.getWeight(), lVar.mo3393getStyle_LCdwA(), 0, 8, null).getValue();
    }

    public d(m.b bVar) {
        this.f10365a = bVar;
    }
}
