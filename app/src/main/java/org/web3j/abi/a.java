package org.web3j.abi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.web3j.abi.TypeReference;

/* JADX INFO: loaded from: classes7.dex */
public class a extends b {
    public static List c(String str, List list) {
        org.web3j.abi.datatypes.s sVarN;
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        int size = 0;
        while (it.hasNext()) {
            TypeReference typeReference = (TypeReference) it.next();
            try {
                int dataOffset = getDataOffset(str, size, typeReference);
                Class<org.web3j.abi.datatypes.s> classType = typeReference.getClassType();
                if (org.web3j.abi.datatypes.i.class.isAssignableFrom(classType)) {
                    sVarN = r.x(str, dataOffset, typeReference);
                } else if (org.web3j.abi.datatypes.g.class.isAssignableFrom(classType)) {
                    sVarN = r.u(str, dataOffset, typeReference);
                } else {
                    if (typeReference instanceof TypeReference.b) {
                        int size2 = ((TypeReference.b) typeReference).getSize();
                        sVarN = r.B(str, dataOffset, typeReference, size2);
                        size += size2 * 64;
                    } else if (org.web3j.abi.datatypes.p.class.isAssignableFrom(classType)) {
                        sVarN = r.decodeStaticStruct(str, dataOffset, typeReference);
                        size += a0.staticStructNestedPublicFieldsFlatList(classType).size() * 64;
                    } else if (org.web3j.abi.datatypes.o.class.isAssignableFrom(classType)) {
                        int i10 = Integer.parseInt(classType.getSimpleName().substring(org.web3j.abi.datatypes.o.class.getSimpleName().length()));
                        org.web3j.abi.datatypes.s sVarB = r.B(str, dataOffset, typeReference, i10);
                        size = org.web3j.abi.datatypes.i.class.isAssignableFrom(a0.f(typeReference)) ? size + 64 : org.web3j.abi.datatypes.p.class.isAssignableFrom(a0.f(typeReference)) ? size + (a0.staticStructNestedPublicFieldsFlatList(a0.f(typeReference)).size() * i10 * 64) : size + (i10 * 64);
                        sVarN = sVarB;
                    } else {
                        sVarN = r.n(str, dataOffset, classType);
                    }
                    arrayList.add(sVarN);
                }
                size += 64;
                arrayList.add(sVarN);
            } catch (ClassNotFoundException e10) {
                throw new UnsupportedOperationException("Invalid class reference provided", e10);
            }
        }
        return arrayList;
    }

    public static boolean d(TypeReference typeReference, int i10) {
        try {
            if (org.web3j.abi.datatypes.o.class.isAssignableFrom(typeReference.getClassType())) {
                if (org.web3j.abi.datatypes.i.class.isAssignableFrom(a0.f(typeReference))) {
                    return true;
                }
                if (r.N(a0.f(typeReference))) {
                    return true;
                }
            }
        } catch (ClassCastException unused) {
        }
        return false;
    }

    public static <T extends org.web3j.abi.datatypes.s> int getDataOffset(String str, int i10, TypeReference typeReference) throws ClassNotFoundException {
        Class<org.web3j.abi.datatypes.s> classType = typeReference.getClassType();
        return (org.web3j.abi.datatypes.h.class.isAssignableFrom(classType) || org.web3j.abi.datatypes.v.class.isAssignableFrom(classType) || org.web3j.abi.datatypes.g.class.isAssignableFrom(classType) || d(typeReference, i10)) ? r.D(str, i10) << 1 : i10;
    }

    @Override // org.web3j.abi.b
    public <T extends org.web3j.abi.datatypes.s> org.web3j.abi.datatypes.s decodeEventParameter(String str, TypeReference typeReference) {
        String strCleanHexPrefix = um.j.cleanHexPrefix(str);
        try {
            Class<org.web3j.abi.datatypes.s> classType = typeReference.getClassType();
            if (org.web3j.abi.datatypes.e.class.isAssignableFrom(classType)) {
                return r.t(strCleanHexPrefix, Class.forName(classType.getName()));
            }
            if (!org.web3j.abi.datatypes.c.class.isAssignableFrom(classType) && !org.web3j.abi.datatypes.f.class.isAssignableFrom(classType) && !org.web3j.abi.datatypes.v.class.isAssignableFrom(classType)) {
                return r.o(strCleanHexPrefix, classType);
            }
            return r.t(strCleanHexPrefix, lm.y.class);
        } catch (ClassNotFoundException e10) {
            throw new UnsupportedOperationException("Invalid class reference provided", e10);
        }
    }

    @Override // org.web3j.abi.b
    public List<org.web3j.abi.datatypes.s> decodeFunctionResult(String str, List<TypeReference> list) {
        String strCleanHexPrefix = um.j.cleanHexPrefix(str);
        return um.k.isEmpty(strCleanHexPrefix) ? Collections.EMPTY_LIST : c(strCleanHexPrefix, list);
    }
}
