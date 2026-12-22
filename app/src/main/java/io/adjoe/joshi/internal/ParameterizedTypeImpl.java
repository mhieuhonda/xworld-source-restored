package io.adjoe.joshi.internal;

import io.adjoe.joshi.Types;
import io.adjoe.joshi._JoshiKotlinTypesExtensionsKt;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B'\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u0016¢\u0006\u0002\u0010\u000eJ\n\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00068\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u0016"}, d2 = {"Lio/adjoe/joshi/internal/ParameterizedTypeImpl;", "Ljava/lang/reflect/ParameterizedType;", "ownerType", "Ljava/lang/reflect/Type;", "rawType", "typeArguments", "", "(Ljava/lang/reflect/Type;Ljava/lang/reflect/Type;[Ljava/lang/reflect/Type;)V", "[Ljava/lang/reflect/Type;", "equals", "", "other", "", "getActualTypeArguments", "()[Ljava/lang/reflect/Type;", "getOwnerType", "getRawType", "hashCode", "", "toString", "", "Companion", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ParameterizedTypeImpl implements ParameterizedType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final Type ownerType;

    @NotNull
    private final Type rawType;

    @NotNull
    public final Type[] typeArguments;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J6\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\t\"\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lio/adjoe/joshi/internal/ParameterizedTypeImpl$Companion;", "", "()V", "invoke", "Lio/adjoe/joshi/internal/ParameterizedTypeImpl;", "ownerType", "Ljava/lang/reflect/Type;", "rawType", "typeArguments", "", "create", "(Ljava/lang/reflect/Type;Ljava/lang/reflect/Type;[Ljava/lang/reflect/Type;)Lio/adjoe/joshi/internal/ParameterizedTypeImpl;", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Util.kt\nio/adjoe/joshi/internal/ParameterizedTypeImpl$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,647:1\n1#2:648\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ParameterizedTypeImpl create(Type ownerType, @NotNull Type rawType, @NotNull Type... typeArguments) {
            Intrinsics.checkNotNullParameter(rawType, "rawType");
            Intrinsics.checkNotNullParameter(typeArguments, "typeArguments");
            if (rawType instanceof Class) {
                Class<?> enclosingClass = ((Class) rawType).getEnclosingClass();
                if (ownerType != null) {
                    if (enclosingClass == null || !Intrinsics.areEqual(_JoshiKotlinTypesExtensionsKt.getRawType(ownerType), enclosingClass)) {
                        throw new IllegalArgumentException(("unexpected owner type for " + rawType + ": " + ownerType).toString());
                    }
                } else if (enclosingClass != null) {
                    throw new IllegalArgumentException(("unexpected owner type for " + rawType + ": null").toString());
                }
            }
            Type[] typeArr = (Type[]) typeArguments.clone();
            int length = typeArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                Util.checkNotPrimitive(typeArr[i10]);
                typeArr[i10] = Util.canonicalize(typeArr[i10]);
            }
            return new ParameterizedTypeImpl(ownerType != null ? Util.canonicalize(ownerType) : null, Util.canonicalize(rawType), typeArr, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ ParameterizedTypeImpl(Type type, Type type2, Type[] typeArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(type, type2, typeArr);
    }

    @NotNull
    public static final ParameterizedTypeImpl create(Type type, @NotNull Type type2, @NotNull Type... typeArr) {
        return INSTANCE.create(type, type2, typeArr);
    }

    public boolean equals(Object other) {
        return (other instanceof ParameterizedType) && Types.equals(this, (ParameterizedType) other);
    }

    @Override // java.lang.reflect.ParameterizedType
    @NotNull
    public Type[] getActualTypeArguments() {
        return (Type[]) this.typeArguments.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return this.ownerType;
    }

    @Override // java.lang.reflect.ParameterizedType
    @NotNull
    public Type getRawType() {
        return this.rawType;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.typeArguments) ^ this.rawType.hashCode()) ^ Util.getHashCodeOrZero(this.ownerType);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder((this.typeArguments.length + 1) * 30);
        sb2.append(Util.typeToString(this.rawType));
        if (this.typeArguments.length == 0) {
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        sb2.append("<");
        sb2.append(Util.typeToString(this.typeArguments[0]));
        int length = this.typeArguments.length;
        for (int i10 = 1; i10 < length; i10++) {
            sb2.append(", ");
            sb2.append(Util.typeToString(this.typeArguments[i10]));
        }
        sb2.append(">");
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    private ParameterizedTypeImpl(Type type, Type type2, Type[] typeArr) {
        this.ownerType = type;
        this.rawType = type2;
        this.typeArguments = typeArr;
    }
}
