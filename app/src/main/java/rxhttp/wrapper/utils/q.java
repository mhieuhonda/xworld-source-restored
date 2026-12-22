package rxhttp.wrapper.utils;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.TypesJVMKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import rxhttp.wrapper.entity.ParameterizedTypeImpl;

/* JADX INFO: loaded from: classes8.dex */
public abstract class q {

    public static final class a implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Call f45383a;

        public a(Call call) {
            this.f45383a = call;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th2) {
            this.f45383a.cancel();
        }
    }

    public static final class b implements Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ CancellableContinuation f45384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ rxhttp.wrapper.parse.b f45385b;

        public b(CancellableContinuation cancellableContinuation, rxhttp.wrapper.parse.b bVar) {
            this.f45384a = cancellableContinuation;
            this.f45385b = bVar;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e10) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(e10, "e");
            CancellableContinuation cancellableContinuation = this.f45384a;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4919constructorimpl(kotlin.l.createFailure(e10)));
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            try {
                CancellableContinuation cancellableContinuation = this.f45384a;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4919constructorimpl(this.f45385b.onParse(response)));
            } catch (Throwable th2) {
                CancellableContinuation cancellableContinuation2 = this.f45384a;
                Result.Companion companion2 = Result.INSTANCE;
                cancellableContinuation2.resumeWith(Result.m4919constructorimpl(kotlin.l.createFailure(th2)));
            }
        }
    }

    public static final <T> Object await(@NotNull Call call, @NotNull rxhttp.wrapper.parse.b bVar, @NotNull kotlin.coroutines.e<? super T> eVar) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(eVar), 1);
        cancellableContinuationImpl.initCancellability();
        cancellableContinuationImpl.invokeOnCancellation(new a(call));
        call.enqueue(new b(cancellableContinuationImpl, bVar));
        Object result = cancellableContinuationImpl.getResult();
        if (result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            pb.f.probeCoroutineSuspended(eVar);
        }
        return result;
    }

    public static final void close(@NotNull Closeable... closeables) {
        Intrinsics.checkNotNullParameter(closeables, "closeables");
        for (Closeable closeable : closeables) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException unused) {
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0089 A[RETURN] */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.reflect.Type getWrapType(@org.jetbrains.annotations.NotNull java.lang.reflect.Type r2) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            boolean r0 = r2 instanceof java.lang.Class
            if (r0 == 0) goto L8c
            r0 = r2
            java.lang.Class r0 = (java.lang.Class) r0
            boolean r1 = r0.isPrimitive()
            if (r1 != 0) goto L14
            goto L8c
        L14:
            java.lang.String r0 = r0.getName()
            int r1 = r0.hashCode()
            switch(r1) {
                case -1325958191: goto L81;
                case 104431: goto L75;
                case 3039496: goto L69;
                case 3052374: goto L5d;
                case 3327612: goto L51;
                case 3625364: goto L45;
                case 64711720: goto L39;
                case 97526364: goto L2d;
                case 109413500: goto L21;
                default: goto L1f;
            }
        L1f:
            goto L89
        L21:
            java.lang.String r1 = "short"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L2a
            goto L89
        L2a:
            java.lang.Class<java.lang.Short> r2 = java.lang.Short.class
            return r2
        L2d:
            java.lang.String r1 = "float"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L36
            goto L89
        L36:
            java.lang.Class<java.lang.Float> r2 = java.lang.Float.class
            return r2
        L39:
            java.lang.String r1 = "boolean"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L42
            goto L89
        L42:
            java.lang.Class<java.lang.Boolean> r2 = java.lang.Boolean.class
            return r2
        L45:
            java.lang.String r1 = "void"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4e
            goto L89
        L4e:
            java.lang.Class<java.lang.Void> r2 = java.lang.Void.class
            return r2
        L51:
            java.lang.String r1 = "long"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L5a
            goto L89
        L5a:
            java.lang.Class<java.lang.Long> r2 = java.lang.Long.class
            return r2
        L5d:
            java.lang.String r1 = "char"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L66
            goto L89
        L66:
            java.lang.Class<java.lang.Character> r2 = java.lang.Character.class
            return r2
        L69:
            java.lang.String r1 = "byte"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L72
            goto L89
        L72:
            java.lang.Class<java.lang.Byte> r2 = java.lang.Byte.class
            return r2
        L75:
            java.lang.String r1 = "int"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L7e
            goto L89
        L7e:
            java.lang.Class<java.lang.Integer> r2 = java.lang.Integer.class
            return r2
        L81:
            java.lang.String r1 = "double"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L8a
        L89:
            return r2
        L8a:
            java.lang.Class<java.lang.Double> r2 = java.lang.Double.class
        L8c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: rxhttp.wrapper.utils.q.getWrapType(java.lang.reflect.Type):java.lang.reflect.Type");
    }

    public static final boolean isPartialContent(@NotNull Response response) {
        Intrinsics.checkNotNullParameter(response, "<this>");
        return fo.d.isPartialContent(response);
    }

    public static final /* synthetic */ <T> Type javaTypeOf() {
        Intrinsics.reifiedOperationMarker(6, o5.a.GPS_DIRECTION_TRUE);
        return TypesJVMKt.getJavaType(null);
    }

    @NotNull
    public static final ParameterizedType parameterizedBy(@NotNull kotlin.reflect.d dVar, @NotNull Type... typeArguments) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(typeArguments, "typeArguments");
        ParameterizedType parameterized = ParameterizedTypeImpl.getParameterized(tb.a.getJavaClass(dVar), (Type[]) Arrays.copyOf(typeArguments, typeArguments.length));
        Intrinsics.checkNotNullExpressionValue(parameterized, "getParameterized(...)");
        return parameterized;
    }

    public static final void writeTo(@NotNull InputStream inputStream, @NotNull OutputStream outStream, Function1<? super Integer, Unit> function1) throws IOException {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        Intrinsics.checkNotNullParameter(outStream, "outStream");
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                int i10 = inputStream.read(bArr, 0, 8192);
                if (i10 == -1) {
                    close(inputStream, outStream);
                    return;
                } else {
                    outStream.write(bArr, 0, i10);
                    if (function1 != null) {
                        function1.invoke(Integer.valueOf(i10));
                    }
                }
            }
        } catch (Throwable th2) {
            close(inputStream, outStream);
            throw th2;
        }
    }

    public static /* synthetic */ void writeTo$default(InputStream inputStream, OutputStream outputStream, Function1 function1, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            function1 = null;
        }
        writeTo(inputStream, outputStream, function1);
    }
}
