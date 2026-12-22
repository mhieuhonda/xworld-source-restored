package ao;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements b {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ao.a f15960a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c getInstance() {
            return new c(null);
        }

        public a() {
        }

        public static /* synthetic */ void getInstance$annotations() {
        }
    }

    public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public static final c getInstance() {
        return Companion.getInstance();
    }

    public final void a() {
        ao.a aVar = this.f15960a;
        if (aVar != null) {
            aVar.reset();
        }
    }

    @Override // ao.b
    public void finish() {
        ao.a aVar = this.f15960a;
        if (aVar != null) {
            aVar.hide();
        }
    }

    @NotNull
    public final c injectIndicator(ao.a aVar) {
        this.f15960a = aVar;
        return this;
    }

    @Override // ao.b
    public ao.a offerIndicator() {
        return this.f15960a;
    }

    @Override // ao.b
    public void progress(int i10) {
        if (i10 == 0) {
            a();
            return;
        }
        if (1 <= i10 && i10 < 11) {
            showIndicator();
        } else if (11 <= i10 && i10 < 95) {
            setProgress(i10);
        } else {
            setProgress(i10);
            finish();
        }
    }

    @Override // ao.b
    public void setProgress(int i10) {
        ao.a aVar = this.f15960a;
        if (aVar != null) {
            aVar.setProgress(i10);
        }
    }

    @Override // ao.b
    public void showIndicator() {
        ao.a aVar = this.f15960a;
        if (aVar != null) {
            aVar.show();
        }
    }

    public c() {
    }
}
