package org.web3j.abi;

import androidx.appcompat.app.d0;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static b f37252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ServiceLoader f37253b = ServiceLoader.load(nm.a.class);

    public static b a() {
        Iterator it = f37253b.iterator();
        try {
            if (!it.hasNext()) {
                return b();
            }
            d0.a(it.next());
            throw null;
        } catch (Exception unused) {
            return b();
        }
    }

    public static b b() {
        if (f37252a == null) {
            f37252a = new a();
        }
        return f37252a;
    }

    public static List<org.web3j.abi.datatypes.s> decode(String str, List<TypeReference> list) {
        return a().decodeFunctionResult(str, list);
    }

    public static <T extends org.web3j.abi.datatypes.s> org.web3j.abi.datatypes.s decodeIndexedValue(String str, TypeReference typeReference) {
        return a().decodeEventParameter(str, typeReference);
    }

    public abstract <T extends org.web3j.abi.datatypes.s> org.web3j.abi.datatypes.s decodeEventParameter(String str, TypeReference typeReference);

    public abstract List<org.web3j.abi.datatypes.s> decodeFunctionResult(String str, List<TypeReference> list);
}
