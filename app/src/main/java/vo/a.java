package vo;

import okhttp3.Call;
import okhttp3.EventListener;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements EventListener.Factory {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public String f47221Suddo = "LoggingEventListener";

    @Override // okhttp3.EventListener.Factory
    public final EventListener create(Call call) {
        c cVar = new c((e) call.request().tag(e.class), (EventListener) call.request().tag(EventListener.class));
        cVar.f47224Suddo.f47222Suddo = this.f47221Suddo;
        return cVar;
    }
}
