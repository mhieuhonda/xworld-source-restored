package org.web3j.abi;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public abstract class TypeReference implements Comparable {
    protected static Pattern ARRAY_SUFFIX = Pattern.compile("\\[(\\d*)]");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f37244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f37245b;

    public class a extends TypeReference {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Class f37250c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z10, Class cls) {
            super(z10);
            this.f37250c = cls;
        }

        @Override // org.web3j.abi.TypeReference, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return super.compareTo((TypeReference) obj);
        }

        @Override // org.web3j.abi.TypeReference
        public Type getType() {
            return this.f37250c;
        }
    }

    public static abstract class b extends TypeReference {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f37251c;

        public b(int i10) {
            this.f37251c = i10;
        }

        @Override // org.web3j.abi.TypeReference, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return super.compareTo((TypeReference) obj);
        }

        public int getSize() {
            return this.f37251c;
        }
    }

    public TypeReference() {
        this(false);
    }

    public static <T extends org.web3j.abi.datatypes.s> TypeReference create(Class<T> cls) {
        return create(cls, false);
    }

    public static Class<? extends org.web3j.abi.datatypes.s> getAtomicTypeClass(String str, boolean z10) throws ClassNotFoundException {
        if (ARRAY_SUFFIX.matcher(str).find()) {
            throw new ClassNotFoundException("getAtomicTypeClass does not work with array types. See makeTypeReference()");
        }
        return org.web3j.abi.datatypes.a.getType(str, z10);
    }

    public static TypeReference makeTypeReference(String str) throws ClassNotFoundException {
        return makeTypeReference(str, false, false);
    }

    public TypeReference a() {
        return null;
    }

    @Override // java.lang.Comparable
    public int compareTo(TypeReference typeReference) {
        return 0;
    }

    public Class<org.web3j.abi.datatypes.s> getClassType() throws ClassNotFoundException {
        Type type = getType();
        if (getType() instanceof ParameterizedType) {
            return (Class) ((ParameterizedType) type).getRawType();
        }
        try {
            return Class.forName(type.getTypeName());
        } catch (NoSuchMethodError unused) {
            return Class.forName(((Class) type).getName());
        }
    }

    public Type getType() {
        return this.f37244a;
    }

    public boolean isIndexed() {
        return this.f37245b;
    }

    public TypeReference(boolean z10) {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof Class) {
            throw new RuntimeException("Missing type parameter.");
        }
        this.f37244a = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
        this.f37245b = z10;
    }

    public static <T extends org.web3j.abi.datatypes.s> TypeReference create(Class<T> cls, boolean z10) {
        return new a(z10, cls);
    }

    public static TypeReference makeTypeReference(String str, final boolean z10, boolean z11) throws ClassNotFoundException {
        final Class cls;
        Matcher matcher = ARRAY_SUFFIX.matcher(str);
        if (!matcher.find()) {
            return create(getAtomicTypeClass(str, z11), z10);
        }
        int iStart = matcher.start();
        final TypeReference typeReferenceCreate = create(getAtomicTypeClass(str.substring(0, iStart), z11), z10);
        int length = str.length();
        while (iStart < length) {
            String strGroup = matcher.group(1);
            if (strGroup == null || strGroup.equals("")) {
                typeReferenceCreate = new TypeReference(z10) { // from class: org.web3j.abi.TypeReference.2
                    @Override // org.web3j.abi.TypeReference
                    public TypeReference a() {
                        return typeReferenceCreate;
                    }

                    @Override // org.web3j.abi.TypeReference, java.lang.Comparable
                    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
                        return super.compareTo((TypeReference) obj);
                    }

                    @Override // org.web3j.abi.TypeReference
                    public Type getType() {
                        return new ParameterizedType() { // from class: org.web3j.abi.TypeReference.2.1
                            @Override // java.lang.reflect.ParameterizedType
                            public Type[] getActualTypeArguments() {
                                return new Type[]{typeReferenceCreate.getType()};
                            }

                            @Override // java.lang.reflect.ParameterizedType
                            public Type getOwnerType() {
                                return Class.class;
                            }

                            @Override // java.lang.reflect.ParameterizedType
                            public Type getRawType() {
                                return org.web3j.abi.datatypes.g.class;
                            }
                        };
                    }
                };
            } else {
                int i10 = Integer.parseInt(strGroup);
                if (i10 <= 32) {
                    cls = Class.forName("org.web3j.abi.datatypes.generated.StaticArray" + strGroup);
                } else {
                    cls = org.web3j.abi.datatypes.o.class;
                }
                typeReferenceCreate = new b(i10) { // from class: org.web3j.abi.TypeReference.3
                    @Override // org.web3j.abi.TypeReference
                    public TypeReference a() {
                        return typeReferenceCreate;
                    }

                    @Override // org.web3j.abi.TypeReference
                    public Type getType() {
                        return new ParameterizedType() { // from class: org.web3j.abi.TypeReference.3.1
                            @Override // java.lang.reflect.ParameterizedType
                            public Type[] getActualTypeArguments() {
                                return new Type[]{typeReferenceCreate.getType()};
                            }

                            @Override // java.lang.reflect.ParameterizedType
                            public Type getOwnerType() {
                                return Class.class;
                            }

                            @Override // java.lang.reflect.ParameterizedType
                            public Type getRawType() {
                                return cls;
                            }
                        };
                    }

                    @Override // org.web3j.abi.TypeReference
                    public boolean isIndexed() {
                        return z10;
                    }
                };
            }
            iStart = matcher.end();
            matcher = ARRAY_SUFFIX.matcher(str);
            if (!matcher.find(iStart) && iStart != length) {
                throw new ClassNotFoundException("Unable to make TypeReference from " + str);
            }
        }
        return typeReferenceCreate;
    }
}
