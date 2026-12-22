package org.komputing.khash.keccak.extensions;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lorg/komputing/khash/keccak/extensions/ArrayIndexOutOfBoundsException;", "", FirebaseAnalytics.Param.INDEX, "", "(I)V", "keccak"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ArrayIndexOutOfBoundsException extends Throwable {
    public ArrayIndexOutOfBoundsException(int i10) {
        super(Intrinsics.stringPlus("Array index out of range: ", Integer.valueOf(i10)));
    }
}
