package p8;

import com.reown.foundation.network.model.RelayDTO;
import fa.d;
import fa.i;
import fa.m;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import t8.a;
import t8.b;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class a {
    public static final /* synthetic */ a.d toRelay(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        if (dVar instanceof d.b) {
            return new a.d.b(((d.b) dVar).getValue());
        }
        if (dVar instanceof d.a) {
            return new a.d.C0678a(((d.a) dVar).getValue());
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final /* synthetic */ a.b toRelayEvent(m.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        if (aVar instanceof m.a.d) {
            return new a.b.d(((m.a.d) aVar).getWebSocket());
        }
        if (aVar instanceof m.a.e) {
            return new a.b.e(toRelay(((m.a.e) aVar).getMessage()));
        }
        if (aVar instanceof m.a.b) {
            return new a.b.C0677b(toRelay(((m.a.b) aVar).getShutdownReason()));
        }
        if (aVar instanceof m.a.C0372a) {
            return new a.b.C0676a(toRelay(((m.a.C0372a) aVar).getShutdownReason()));
        }
        if (aVar instanceof m.a.c) {
            return new a.b.c(((m.a.c) aVar).getThrowable());
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final /* synthetic */ a.e toRelay(i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        return new a.e(iVar.getCode(), iVar.getReason());
    }

    public static final /* synthetic */ a.AbstractC0666a.e.C0672a.C0673a.C0674a toRelay(RelayDTO.Subscription.Request.Params.SubscriptionData subscriptionData) {
        Intrinsics.checkNotNullParameter(subscriptionData, "<this>");
        return new a.AbstractC0666a.e.C0672a.C0673a.C0674a(subscriptionData.getTopic().getValue(), subscriptionData.getMessage(), subscriptionData.getPublishedAt(), subscriptionData.getAttestation(), subscriptionData.getTag());
    }

    public static final /* synthetic */ a.AbstractC0666a.e.C0672a.C0673a toRelay(RelayDTO.Subscription.Request.Params params) {
        Intrinsics.checkNotNullParameter(params, "<this>");
        return new a.AbstractC0666a.e.C0672a.C0673a(params.getSubscriptionId().getId(), toRelay(params.getSubscriptionData()));
    }

    public static final /* synthetic */ a.AbstractC0666a.e.C0672a toRelay(RelayDTO.Subscription.Request request) {
        Intrinsics.checkNotNullParameter(request, "<this>");
        return new a.AbstractC0666a.e.C0672a(request.getId(), request.getJsonrpc(), request.getMethod(), toRelay(request.getParams()));
    }

    public static final /* synthetic */ a.AbstractC0666a.c.C0670a toRelay(RelayDTO.Publish.Result.Acknowledgement acknowledgement) {
        Intrinsics.checkNotNullParameter(acknowledgement, "<this>");
        return new a.AbstractC0666a.c.C0670a(acknowledgement.getId(), acknowledgement.getJsonrpc(), acknowledgement.getResult());
    }

    public static final /* synthetic */ a.AbstractC0666a.d.C0671a toRelay(RelayDTO.Subscribe.Result.Acknowledgement acknowledgement) {
        Intrinsics.checkNotNullParameter(acknowledgement, "<this>");
        return new a.AbstractC0666a.d.C0671a(acknowledgement.getId(), acknowledgement.getJsonrpc(), acknowledgement.getResult().getId());
    }

    public static final /* synthetic */ b toRelay(RelayDTO.BatchSubscribe.Result.Acknowledgement acknowledgement) {
        Intrinsics.checkNotNullParameter(acknowledgement, "<this>");
        return new b(acknowledgement.getId(), acknowledgement.getJsonrpc(), acknowledgement.getResult());
    }

    public static final /* synthetic */ a.AbstractC0666a.f.C0675a toRelay(RelayDTO.Unsubscribe.Result.Acknowledgement acknowledgement) {
        Intrinsics.checkNotNullParameter(acknowledgement, "<this>");
        return new a.AbstractC0666a.f.C0675a(acknowledgement.getId(), acknowledgement.getJsonrpc(), acknowledgement.getResult());
    }

    public static final /* synthetic */ a.AbstractC0666a.b.C0669a toRelay(RelayDTO.ProposeSession.Result.Acknowledgement acknowledgement) {
        Intrinsics.checkNotNullParameter(acknowledgement, "<this>");
        return new a.AbstractC0666a.b.C0669a(acknowledgement.getId(), acknowledgement.getJsonrpc(), acknowledgement.getResult());
    }

    public static final /* synthetic */ a.AbstractC0666a.AbstractC0667a.C0668a toRelay(RelayDTO.ApproveSession.Result.Acknowledgement acknowledgement) {
        Intrinsics.checkNotNullParameter(acknowledgement, "<this>");
        return new a.AbstractC0666a.AbstractC0667a.C0668a(acknowledgement.getId(), acknowledgement.getJsonrpc(), acknowledgement.getResult());
    }
}
