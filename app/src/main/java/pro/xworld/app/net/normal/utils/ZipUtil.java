package pro.xworld.app.net.normal.utils;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.zip.GZIPInputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0010\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005¨\u0006\t"}, d2 = {"Lpro/xworld/app/net/normal/utils/ZipUtil;", "", "<init>", "()V", "gzip", "", "input", "unGzip", "data", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nZipUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZipUtil.kt\npro/xworld/app/net/normal/utils/ZipUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,60:1\n1#2:61\n*E\n"})
public final class ZipUtil {

    @NotNull
    public static final ZipUtil INSTANCE = new ZipUtil();

    private ZipUtil() {
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0026: MOVE (r1 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:39), block:B:12:0x0026 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] gzip(@org.jetbrains.annotations.NotNull byte[] r5) throws java.lang.Throwable {
        /*
            r4 = this;
            java.lang.String r0 = "ZipUtil"
            java.lang.String r1 = "input"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            r1 = 0
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L20 java.lang.Exception -> L22
            r2.<init>()     // Catch: java.lang.Throwable -> L20 java.lang.Exception -> L22
            java.util.zip.GZIPOutputStream r3 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L20 java.lang.Exception -> L22
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L20 java.lang.Exception -> L22
            r3.write(r5)     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L28
            r3.flush()     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L28
            r3.close()     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L28
            byte[] r5 = r2.toByteArray()     // Catch: java.lang.Throwable -> L20 java.lang.Exception -> L22
            return r5
        L20:
            r5 = move-exception
            goto L45
        L22:
            r5 = move-exception
            r3 = r1
            goto L29
        L25:
            r5 = move-exception
            r1 = r3
            goto L45
        L28:
            r5 = move-exception
        L29:
            java.lang.String r5 = r5.getMessage()     // Catch: java.lang.Throwable -> L25
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: java.lang.Throwable -> L25
            android.util.Log.e(r0, r5)     // Catch: java.lang.Throwable -> L25
            if (r3 == 0) goto L44
            r3.close()     // Catch: java.lang.Exception -> L39
            goto L44
        L39:
            r5 = move-exception
            java.lang.String r5 = r5.getMessage()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            android.util.Log.e(r0, r5)
        L44:
            return r1
        L45:
            if (r1 == 0) goto L56
            r1.close()     // Catch: java.lang.Exception -> L4b
            goto L56
        L4b:
            r1 = move-exception
            java.lang.String r1 = r1.getMessage()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            android.util.Log.e(r0, r1)
        L56:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: pro.xworld.app.net.normal.utils.ZipUtil.gzip(byte[]):byte[]");
    }

    @NotNull
    public final byte[] unGzip(byte[] data) {
        ByteArrayInputStream byteArrayInputStream;
        GZIPInputStream gZIPInputStream;
        byte[] bArr;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayInputStream = new ByteArrayInputStream(data);
            gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            bArr = new byte[gZIPInputStream.available()];
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        while (true) {
            int i10 = gZIPInputStream.read(bArr);
            if (i10 < 0) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i10);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            return byteArray;
        }
        byteArrayInputStream.close();
        gZIPInputStream.close();
        byteArrayOutputStream.close();
        byte[] byteArray2 = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray2, "toByteArray(...)");
        return byteArray2;
    }
}
