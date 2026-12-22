package kotlinx.coroutines.reactive;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import ub.n;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class PublisherCoroutine$onSend$2 extends FunctionReferenceImpl implements n {
    public static final PublisherCoroutine$onSend$2 INSTANCE = new PublisherCoroutine$onSend$2();

    public PublisherCoroutine$onSend$2() {
        super(3, PublisherCoroutine.class, "processResultSelectSend", "processResultSelectSend(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }

    @Override // ub.n
    public final Object invoke(PublisherCoroutine<?> publisherCoroutine, Object obj, Object obj2) {
        return publisherCoroutine.processResultSelectSend(obj, obj2);
    }
}
