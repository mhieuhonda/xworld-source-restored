package androidx.datastore.core;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class q {

    public static final class a extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Function2 f13200a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final CompletableDeferred f13201b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final w f13202c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final CoroutineContext f13203d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull Function2<Object, ? super kotlin.coroutines.e<Object>, ? extends Object> transform, @NotNull CompletableDeferred<Object> ack, w wVar, @NotNull CoroutineContext callerContext) {
            super(null);
            Intrinsics.checkNotNullParameter(transform, "transform");
            Intrinsics.checkNotNullParameter(ack, "ack");
            Intrinsics.checkNotNullParameter(callerContext, "callerContext");
            this.f13200a = transform;
            this.f13201b = ack;
            this.f13202c = wVar;
            this.f13203d = callerContext;
        }

        @NotNull
        public final CompletableDeferred<Object> getAck() {
            return this.f13201b;
        }

        @NotNull
        public final CoroutineContext getCallerContext() {
            return this.f13203d;
        }

        @Override // androidx.datastore.core.q
        public w getLastState() {
            return this.f13202c;
        }

        @NotNull
        public final Function2<Object, kotlin.coroutines.e<Object>, Object> getTransform() {
            return this.f13200a;
        }
    }

    public /* synthetic */ q(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract w getLastState();

    public q() {
    }
}
