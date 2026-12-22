package kotlin.reflect.jvm.internal.impl.metadata;

import ic.e;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.a;
import kotlin.reflect.jvm.internal.impl.protobuf.d;
import kotlin.reflect.jvm.internal.impl.protobuf.f;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.p;

/* JADX INFO: loaded from: classes6.dex */
public final class ProtoBuf$Class extends GeneratedMessageLite.ExtendableMessage<ProtoBuf$Class> implements e {
    public static p PARSER = new a();
    private static final ProtoBuf$Class defaultInstance;
    private int bitField0_;
    private int companionObjectName_;
    private List<ProtoBuf$Constructor> constructor_;
    private int contextReceiverTypeIdMemoizedSerializedSize;
    private List<Integer> contextReceiverTypeId_;
    private List<ProtoBuf$Type> contextReceiverType_;
    private List<ProtoBuf$EnumEntry> enumEntry_;
    private int flags_;
    private int fqName_;
    private List<ProtoBuf$Function> function_;
    private int inlineClassUnderlyingPropertyName_;
    private int inlineClassUnderlyingTypeId_;
    private ProtoBuf$Type inlineClassUnderlyingType_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private int multiFieldValueClassUnderlyingNameMemoizedSerializedSize;
    private List<Integer> multiFieldValueClassUnderlyingName_;
    private int multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize;
    private List<Integer> multiFieldValueClassUnderlyingTypeId_;
    private List<ProtoBuf$Type> multiFieldValueClassUnderlyingType_;
    private int nestedClassNameMemoizedSerializedSize;
    private List<Integer> nestedClassName_;
    private List<ProtoBuf$Property> property_;
    private int sealedSubclassFqNameMemoizedSerializedSize;
    private List<Integer> sealedSubclassFqName_;
    private int supertypeIdMemoizedSerializedSize;
    private List<Integer> supertypeId_;
    private List<ProtoBuf$Type> supertype_;
    private List<ProtoBuf$TypeAlias> typeAlias_;
    private List<ProtoBuf$TypeParameter> typeParameter_;
    private ProtoBuf$TypeTable typeTable_;
    private final d unknownFields;
    private ProtoBuf$VersionRequirementTable versionRequirementTable_;
    private List<Integer> versionRequirement_;

    public enum Kind implements h.a {
        CLASS(0, 0),
        INTERFACE(1, 1),
        ENUM_CLASS(2, 2),
        ENUM_ENTRY(3, 3),
        ANNOTATION_CLASS(4, 4),
        OBJECT(5, 5),
        COMPANION_OBJECT(6, 6);

        private static h.b internalValueMap = new a();
        private final int value;

        public static class a implements h.b {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
            public Kind findValueByNumber(int i10) {
                return Kind.valueOf(i10);
            }
        }

        Kind(int i10, int i11) {
            this.value = i11;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.a
        public final int getNumber() {
            return this.value;
        }

        public static Kind valueOf(int i10) {
            switch (i10) {
                case 0:
                    return CLASS;
                case 1:
                    return INTERFACE;
                case 2:
                    return ENUM_CLASS;
                case 3:
                    return ENUM_ENTRY;
                case 4:
                    return ANNOTATION_CLASS;
                case 5:
                    return OBJECT;
                case 6:
                    return COMPANION_OBJECT;
                default:
                    return null;
            }
        }
    }

    public static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b {
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.b, kotlin.reflect.jvm.internal.impl.protobuf.p
        public ProtoBuf$Class parsePartialFrom(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, f fVar) throws InvalidProtocolBufferException {
            return new ProtoBuf$Class(eVar, fVar);
        }
    }

    public static final class b extends GeneratedMessageLite.c implements e {
        public List A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public ProtoBuf$VersionRequirementTable f31490B;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f31491d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f31492e = 6;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f31493f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f31494g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public List f31495h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public List f31496i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public List f31497j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public List f31498k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public List f31499l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public List f31500m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public List f31501n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public List f31502o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public List f31503p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public List f31504q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public List f31505r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public List f31506s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f31507t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public ProtoBuf$Type f31508u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f31509v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public List f31510w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public List f31511x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public List f31512y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public ProtoBuf$TypeTable f31513z;

        public b() {
            List list = Collections.EMPTY_LIST;
            this.f31495h = list;
            this.f31496i = list;
            this.f31497j = list;
            this.f31498k = list;
            this.f31499l = list;
            this.f31500m = list;
            this.f31501n = list;
            this.f31502o = list;
            this.f31503p = list;
            this.f31504q = list;
            this.f31505r = list;
            this.f31506s = list;
            this.f31508u = ProtoBuf$Type.getDefaultInstance();
            this.f31510w = list;
            this.f31511x = list;
            this.f31512y = list;
            this.f31513z = ProtoBuf$TypeTable.getDefaultInstance();
            this.A = list;
            this.f31490B = ProtoBuf$VersionRequirementTable.getDefaultInstance();
            v();
        }

        public static b e() {
            return new b();
        }

        private void v() {
        }

        public ProtoBuf$Class buildPartial() {
            ProtoBuf$Class protoBuf$Class = new ProtoBuf$Class(this);
            int i10 = this.f31491d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            protoBuf$Class.flags_ = this.f31492e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            protoBuf$Class.fqName_ = this.f31493f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            protoBuf$Class.companionObjectName_ = this.f31494g;
            if ((this.f31491d & 8) == 8) {
                this.f31495h = DesugarCollections.unmodifiableList(this.f31495h);
                this.f31491d &= -9;
            }
            protoBuf$Class.typeParameter_ = this.f31495h;
            if ((this.f31491d & 16) == 16) {
                this.f31496i = DesugarCollections.unmodifiableList(this.f31496i);
                this.f31491d &= -17;
            }
            protoBuf$Class.supertype_ = this.f31496i;
            if ((this.f31491d & 32) == 32) {
                this.f31497j = DesugarCollections.unmodifiableList(this.f31497j);
                this.f31491d &= -33;
            }
            protoBuf$Class.supertypeId_ = this.f31497j;
            if ((this.f31491d & 64) == 64) {
                this.f31498k = DesugarCollections.unmodifiableList(this.f31498k);
                this.f31491d &= -65;
            }
            protoBuf$Class.nestedClassName_ = this.f31498k;
            if ((this.f31491d & 128) == 128) {
                this.f31499l = DesugarCollections.unmodifiableList(this.f31499l);
                this.f31491d &= -129;
            }
            protoBuf$Class.contextReceiverType_ = this.f31499l;
            if ((this.f31491d & 256) == 256) {
                this.f31500m = DesugarCollections.unmodifiableList(this.f31500m);
                this.f31491d &= -257;
            }
            protoBuf$Class.contextReceiverTypeId_ = this.f31500m;
            if ((this.f31491d & 512) == 512) {
                this.f31501n = DesugarCollections.unmodifiableList(this.f31501n);
                this.f31491d &= -513;
            }
            protoBuf$Class.constructor_ = this.f31501n;
            if ((this.f31491d & 1024) == 1024) {
                this.f31502o = DesugarCollections.unmodifiableList(this.f31502o);
                this.f31491d &= -1025;
            }
            protoBuf$Class.function_ = this.f31502o;
            if ((this.f31491d & 2048) == 2048) {
                this.f31503p = DesugarCollections.unmodifiableList(this.f31503p);
                this.f31491d &= -2049;
            }
            protoBuf$Class.property_ = this.f31503p;
            if ((this.f31491d & 4096) == 4096) {
                this.f31504q = DesugarCollections.unmodifiableList(this.f31504q);
                this.f31491d &= -4097;
            }
            protoBuf$Class.typeAlias_ = this.f31504q;
            if ((this.f31491d & 8192) == 8192) {
                this.f31505r = DesugarCollections.unmodifiableList(this.f31505r);
                this.f31491d &= -8193;
            }
            protoBuf$Class.enumEntry_ = this.f31505r;
            if ((this.f31491d & 16384) == 16384) {
                this.f31506s = DesugarCollections.unmodifiableList(this.f31506s);
                this.f31491d &= -16385;
            }
            protoBuf$Class.sealedSubclassFqName_ = this.f31506s;
            if ((i10 & 32768) == 32768) {
                i11 |= 8;
            }
            protoBuf$Class.inlineClassUnderlyingPropertyName_ = this.f31507t;
            if ((i10 & 65536) == 65536) {
                i11 |= 16;
            }
            protoBuf$Class.inlineClassUnderlyingType_ = this.f31508u;
            if ((i10 & 131072) == 131072) {
                i11 |= 32;
            }
            protoBuf$Class.inlineClassUnderlyingTypeId_ = this.f31509v;
            if ((this.f31491d & 262144) == 262144) {
                this.f31510w = DesugarCollections.unmodifiableList(this.f31510w);
                this.f31491d &= -262145;
            }
            protoBuf$Class.multiFieldValueClassUnderlyingName_ = this.f31510w;
            if ((this.f31491d & 524288) == 524288) {
                this.f31511x = DesugarCollections.unmodifiableList(this.f31511x);
                this.f31491d &= -524289;
            }
            protoBuf$Class.multiFieldValueClassUnderlyingType_ = this.f31511x;
            if ((this.f31491d & 1048576) == 1048576) {
                this.f31512y = DesugarCollections.unmodifiableList(this.f31512y);
                this.f31491d &= -1048577;
            }
            protoBuf$Class.multiFieldValueClassUnderlyingTypeId_ = this.f31512y;
            if ((i10 & 2097152) == 2097152) {
                i11 |= 64;
            }
            protoBuf$Class.typeTable_ = this.f31513z;
            if ((this.f31491d & androidx.core.view.accessibility.b.TYPE_WINDOWS_CHANGED) == 4194304) {
                this.A = DesugarCollections.unmodifiableList(this.A);
                this.f31491d &= -4194305;
            }
            protoBuf$Class.versionRequirement_ = this.A;
            if ((i10 & 8388608) == 8388608) {
                i11 |= 128;
            }
            protoBuf$Class.versionRequirementTable_ = this.f31490B;
            protoBuf$Class.bitField0_ = i11;
            return protoBuf$Class;
        }

        public final void f() {
            if ((this.f31491d & 512) != 512) {
                this.f31501n = new ArrayList(this.f31501n);
                this.f31491d |= 512;
            }
        }

        public final void g() {
            if ((this.f31491d & 256) != 256) {
                this.f31500m = new ArrayList(this.f31500m);
                this.f31491d |= 256;
            }
        }

        public ProtoBuf$Constructor getConstructor(int i10) {
            return (ProtoBuf$Constructor) this.f31501n.get(i10);
        }

        public int getConstructorCount() {
            return this.f31501n.size();
        }

        public ProtoBuf$Type getContextReceiverType(int i10) {
            return (ProtoBuf$Type) this.f31499l.get(i10);
        }

        public int getContextReceiverTypeCount() {
            return this.f31499l.size();
        }

        public ProtoBuf$EnumEntry getEnumEntry(int i10) {
            return (ProtoBuf$EnumEntry) this.f31505r.get(i10);
        }

        public int getEnumEntryCount() {
            return this.f31505r.size();
        }

        public ProtoBuf$Function getFunction(int i10) {
            return (ProtoBuf$Function) this.f31502o.get(i10);
        }

        public int getFunctionCount() {
            return this.f31502o.size();
        }

        public ProtoBuf$Type getInlineClassUnderlyingType() {
            return this.f31508u;
        }

        public ProtoBuf$Type getMultiFieldValueClassUnderlyingType(int i10) {
            return (ProtoBuf$Type) this.f31511x.get(i10);
        }

        public int getMultiFieldValueClassUnderlyingTypeCount() {
            return this.f31511x.size();
        }

        public ProtoBuf$Property getProperty(int i10) {
            return (ProtoBuf$Property) this.f31503p.get(i10);
        }

        public int getPropertyCount() {
            return this.f31503p.size();
        }

        public ProtoBuf$Type getSupertype(int i10) {
            return (ProtoBuf$Type) this.f31496i.get(i10);
        }

        public int getSupertypeCount() {
            return this.f31496i.size();
        }

        public ProtoBuf$TypeAlias getTypeAlias(int i10) {
            return (ProtoBuf$TypeAlias) this.f31504q.get(i10);
        }

        public int getTypeAliasCount() {
            return this.f31504q.size();
        }

        public ProtoBuf$TypeParameter getTypeParameter(int i10) {
            return (ProtoBuf$TypeParameter) this.f31495h.get(i10);
        }

        public int getTypeParameterCount() {
            return this.f31495h.size();
        }

        public ProtoBuf$TypeTable getTypeTable() {
            return this.f31513z;
        }

        public final void h() {
            if ((this.f31491d & 128) != 128) {
                this.f31499l = new ArrayList(this.f31499l);
                this.f31491d |= 128;
            }
        }

        public boolean hasFqName() {
            return (this.f31491d & 2) == 2;
        }

        public boolean hasInlineClassUnderlyingType() {
            return (this.f31491d & 65536) == 65536;
        }

        public boolean hasTypeTable() {
            return (this.f31491d & 2097152) == 2097152;
        }

        public final void i() {
            if ((this.f31491d & 8192) != 8192) {
                this.f31505r = new ArrayList(this.f31505r);
                this.f31491d |= 8192;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.c, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.b, kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0448a, kotlin.reflect.jvm.internal.impl.protobuf.n.a, kotlin.reflect.jvm.internal.impl.protobuf.o
        public final boolean isInitialized() {
            if (!hasFqName()) {
                return false;
            }
            for (int i10 = 0; i10 < getTypeParameterCount(); i10++) {
                if (!getTypeParameter(i10).isInitialized()) {
                    return false;
                }
            }
            for (int i11 = 0; i11 < getSupertypeCount(); i11++) {
                if (!getSupertype(i11).isInitialized()) {
                    return false;
                }
            }
            for (int i12 = 0; i12 < getContextReceiverTypeCount(); i12++) {
                if (!getContextReceiverType(i12).isInitialized()) {
                    return false;
                }
            }
            for (int i13 = 0; i13 < getConstructorCount(); i13++) {
                if (!getConstructor(i13).isInitialized()) {
                    return false;
                }
            }
            for (int i14 = 0; i14 < getFunctionCount(); i14++) {
                if (!getFunction(i14).isInitialized()) {
                    return false;
                }
            }
            for (int i15 = 0; i15 < getPropertyCount(); i15++) {
                if (!getProperty(i15).isInitialized()) {
                    return false;
                }
            }
            for (int i16 = 0; i16 < getTypeAliasCount(); i16++) {
                if (!getTypeAlias(i16).isInitialized()) {
                    return false;
                }
            }
            for (int i17 = 0; i17 < getEnumEntryCount(); i17++) {
                if (!getEnumEntry(i17).isInitialized()) {
                    return false;
                }
            }
            if (hasInlineClassUnderlyingType() && !getInlineClassUnderlyingType().isInitialized()) {
                return false;
            }
            for (int i18 = 0; i18 < getMultiFieldValueClassUnderlyingTypeCount(); i18++) {
                if (!getMultiFieldValueClassUnderlyingType(i18).isInitialized()) {
                    return false;
                }
            }
            return (!hasTypeTable() || getTypeTable().isInitialized()) && extensionsAreInitialized();
        }

        public final void j() {
            if ((this.f31491d & 1024) != 1024) {
                this.f31502o = new ArrayList(this.f31502o);
                this.f31491d |= 1024;
            }
        }

        public final void k() {
            if ((this.f31491d & 262144) != 262144) {
                this.f31510w = new ArrayList(this.f31510w);
                this.f31491d |= 262144;
            }
        }

        public final void l() {
            if ((this.f31491d & 1048576) != 1048576) {
                this.f31512y = new ArrayList(this.f31512y);
                this.f31491d |= 1048576;
            }
        }

        public final void m() {
            if ((this.f31491d & 524288) != 524288) {
                this.f31511x = new ArrayList(this.f31511x);
                this.f31491d |= 524288;
            }
        }

        public b mergeInlineClassUnderlyingType(ProtoBuf$Type protoBuf$Type) {
            if ((this.f31491d & 65536) != 65536 || this.f31508u == ProtoBuf$Type.getDefaultInstance()) {
                this.f31508u = protoBuf$Type;
            } else {
                this.f31508u = ProtoBuf$Type.newBuilder(this.f31508u).mergeFrom(protoBuf$Type).buildPartial();
            }
            this.f31491d |= 65536;
            return this;
        }

        public b mergeTypeTable(ProtoBuf$TypeTable protoBuf$TypeTable) {
            if ((this.f31491d & 2097152) != 2097152 || this.f31513z == ProtoBuf$TypeTable.getDefaultInstance()) {
                this.f31513z = protoBuf$TypeTable;
            } else {
                this.f31513z = ProtoBuf$TypeTable.newBuilder(this.f31513z).mergeFrom(protoBuf$TypeTable).buildPartial();
            }
            this.f31491d |= 2097152;
            return this;
        }

        public b mergeVersionRequirementTable(ProtoBuf$VersionRequirementTable protoBuf$VersionRequirementTable) {
            if ((this.f31491d & 8388608) != 8388608 || this.f31490B == ProtoBuf$VersionRequirementTable.getDefaultInstance()) {
                this.f31490B = protoBuf$VersionRequirementTable;
            } else {
                this.f31490B = ProtoBuf$VersionRequirementTable.newBuilder(this.f31490B).mergeFrom(protoBuf$VersionRequirementTable).buildPartial();
            }
            this.f31491d |= 8388608;
            return this;
        }

        public final void n() {
            if ((this.f31491d & 64) != 64) {
                this.f31498k = new ArrayList(this.f31498k);
                this.f31491d |= 64;
            }
        }

        public final void o() {
            if ((this.f31491d & 2048) != 2048) {
                this.f31503p = new ArrayList(this.f31503p);
                this.f31491d |= 2048;
            }
        }

        public final void p() {
            if ((this.f31491d & 16384) != 16384) {
                this.f31506s = new ArrayList(this.f31506s);
                this.f31491d |= 16384;
            }
        }

        public final void q() {
            if ((this.f31491d & 32) != 32) {
                this.f31497j = new ArrayList(this.f31497j);
                this.f31491d |= 32;
            }
        }

        public final void r() {
            if ((this.f31491d & 16) != 16) {
                this.f31496i = new ArrayList(this.f31496i);
                this.f31491d |= 16;
            }
        }

        public final void s() {
            if ((this.f31491d & 4096) != 4096) {
                this.f31504q = new ArrayList(this.f31504q);
                this.f31491d |= 4096;
            }
        }

        public b setCompanionObjectName(int i10) {
            this.f31491d |= 4;
            this.f31494g = i10;
            return this;
        }

        public b setFlags(int i10) {
            this.f31491d |= 1;
            this.f31492e = i10;
            return this;
        }

        public b setFqName(int i10) {
            this.f31491d |= 2;
            this.f31493f = i10;
            return this;
        }

        public b setInlineClassUnderlyingPropertyName(int i10) {
            this.f31491d |= 32768;
            this.f31507t = i10;
            return this;
        }

        public b setInlineClassUnderlyingTypeId(int i10) {
            this.f31491d |= 131072;
            this.f31509v = i10;
            return this;
        }

        public final void t() {
            if ((this.f31491d & 8) != 8) {
                this.f31495h = new ArrayList(this.f31495h);
                this.f31491d |= 8;
            }
        }

        public final void u() {
            if ((this.f31491d & androidx.core.view.accessibility.b.TYPE_WINDOWS_CHANGED) != 4194304) {
                this.A = new ArrayList(this.A);
                this.f31491d |= androidx.core.view.accessibility.b.TYPE_WINDOWS_CHANGED;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.c, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.b, kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0448a, kotlin.reflect.jvm.internal.impl.protobuf.n.a
        public ProtoBuf$Class build() {
            ProtoBuf$Class protoBuf$ClassBuildPartial = buildPartial();
            if (protoBuf$ClassBuildPartial.isInitialized()) {
                return protoBuf$ClassBuildPartial;
            }
            throw a.AbstractC0448a.newUninitializedMessageException(protoBuf$ClassBuildPartial);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.b, kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0448a, kotlin.reflect.jvm.internal.impl.protobuf.n.a, kotlin.reflect.jvm.internal.impl.protobuf.o
        public ProtoBuf$Class getDefaultInstanceForType() {
            return ProtoBuf$Class.getDefaultInstance();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.b
        public b mergeFrom(ProtoBuf$Class protoBuf$Class) {
            if (protoBuf$Class == ProtoBuf$Class.getDefaultInstance()) {
                return this;
            }
            if (protoBuf$Class.hasFlags()) {
                setFlags(protoBuf$Class.getFlags());
            }
            if (protoBuf$Class.hasFqName()) {
                setFqName(protoBuf$Class.getFqName());
            }
            if (protoBuf$Class.hasCompanionObjectName()) {
                setCompanionObjectName(protoBuf$Class.getCompanionObjectName());
            }
            if (!protoBuf$Class.typeParameter_.isEmpty()) {
                if (this.f31495h.isEmpty()) {
                    this.f31495h = protoBuf$Class.typeParameter_;
                    this.f31491d &= -9;
                } else {
                    t();
                    this.f31495h.addAll(protoBuf$Class.typeParameter_);
                }
            }
            if (!protoBuf$Class.supertype_.isEmpty()) {
                if (this.f31496i.isEmpty()) {
                    this.f31496i = protoBuf$Class.supertype_;
                    this.f31491d &= -17;
                } else {
                    r();
                    this.f31496i.addAll(protoBuf$Class.supertype_);
                }
            }
            if (!protoBuf$Class.supertypeId_.isEmpty()) {
                if (this.f31497j.isEmpty()) {
                    this.f31497j = protoBuf$Class.supertypeId_;
                    this.f31491d &= -33;
                } else {
                    q();
                    this.f31497j.addAll(protoBuf$Class.supertypeId_);
                }
            }
            if (!protoBuf$Class.nestedClassName_.isEmpty()) {
                if (this.f31498k.isEmpty()) {
                    this.f31498k = protoBuf$Class.nestedClassName_;
                    this.f31491d &= -65;
                } else {
                    n();
                    this.f31498k.addAll(protoBuf$Class.nestedClassName_);
                }
            }
            if (!protoBuf$Class.contextReceiverType_.isEmpty()) {
                if (this.f31499l.isEmpty()) {
                    this.f31499l = protoBuf$Class.contextReceiverType_;
                    this.f31491d &= -129;
                } else {
                    h();
                    this.f31499l.addAll(protoBuf$Class.contextReceiverType_);
                }
            }
            if (!protoBuf$Class.contextReceiverTypeId_.isEmpty()) {
                if (this.f31500m.isEmpty()) {
                    this.f31500m = protoBuf$Class.contextReceiverTypeId_;
                    this.f31491d &= -257;
                } else {
                    g();
                    this.f31500m.addAll(protoBuf$Class.contextReceiverTypeId_);
                }
            }
            if (!protoBuf$Class.constructor_.isEmpty()) {
                if (this.f31501n.isEmpty()) {
                    this.f31501n = protoBuf$Class.constructor_;
                    this.f31491d &= -513;
                } else {
                    f();
                    this.f31501n.addAll(protoBuf$Class.constructor_);
                }
            }
            if (!protoBuf$Class.function_.isEmpty()) {
                if (this.f31502o.isEmpty()) {
                    this.f31502o = protoBuf$Class.function_;
                    this.f31491d &= -1025;
                } else {
                    j();
                    this.f31502o.addAll(protoBuf$Class.function_);
                }
            }
            if (!protoBuf$Class.property_.isEmpty()) {
                if (this.f31503p.isEmpty()) {
                    this.f31503p = protoBuf$Class.property_;
                    this.f31491d &= -2049;
                } else {
                    o();
                    this.f31503p.addAll(protoBuf$Class.property_);
                }
            }
            if (!protoBuf$Class.typeAlias_.isEmpty()) {
                if (this.f31504q.isEmpty()) {
                    this.f31504q = protoBuf$Class.typeAlias_;
                    this.f31491d &= -4097;
                } else {
                    s();
                    this.f31504q.addAll(protoBuf$Class.typeAlias_);
                }
            }
            if (!protoBuf$Class.enumEntry_.isEmpty()) {
                if (this.f31505r.isEmpty()) {
                    this.f31505r = protoBuf$Class.enumEntry_;
                    this.f31491d &= -8193;
                } else {
                    i();
                    this.f31505r.addAll(protoBuf$Class.enumEntry_);
                }
            }
            if (!protoBuf$Class.sealedSubclassFqName_.isEmpty()) {
                if (this.f31506s.isEmpty()) {
                    this.f31506s = protoBuf$Class.sealedSubclassFqName_;
                    this.f31491d &= -16385;
                } else {
                    p();
                    this.f31506s.addAll(protoBuf$Class.sealedSubclassFqName_);
                }
            }
            if (protoBuf$Class.hasInlineClassUnderlyingPropertyName()) {
                setInlineClassUnderlyingPropertyName(protoBuf$Class.getInlineClassUnderlyingPropertyName());
            }
            if (protoBuf$Class.hasInlineClassUnderlyingType()) {
                mergeInlineClassUnderlyingType(protoBuf$Class.getInlineClassUnderlyingType());
            }
            if (protoBuf$Class.hasInlineClassUnderlyingTypeId()) {
                setInlineClassUnderlyingTypeId(protoBuf$Class.getInlineClassUnderlyingTypeId());
            }
            if (!protoBuf$Class.multiFieldValueClassUnderlyingName_.isEmpty()) {
                if (this.f31510w.isEmpty()) {
                    this.f31510w = protoBuf$Class.multiFieldValueClassUnderlyingName_;
                    this.f31491d &= -262145;
                } else {
                    k();
                    this.f31510w.addAll(protoBuf$Class.multiFieldValueClassUnderlyingName_);
                }
            }
            if (!protoBuf$Class.multiFieldValueClassUnderlyingType_.isEmpty()) {
                if (this.f31511x.isEmpty()) {
                    this.f31511x = protoBuf$Class.multiFieldValueClassUnderlyingType_;
                    this.f31491d &= -524289;
                } else {
                    m();
                    this.f31511x.addAll(protoBuf$Class.multiFieldValueClassUnderlyingType_);
                }
            }
            if (!protoBuf$Class.multiFieldValueClassUnderlyingTypeId_.isEmpty()) {
                if (this.f31512y.isEmpty()) {
                    this.f31512y = protoBuf$Class.multiFieldValueClassUnderlyingTypeId_;
                    this.f31491d &= -1048577;
                } else {
                    l();
                    this.f31512y.addAll(protoBuf$Class.multiFieldValueClassUnderlyingTypeId_);
                }
            }
            if (protoBuf$Class.hasTypeTable()) {
                mergeTypeTable(protoBuf$Class.getTypeTable());
            }
            if (!protoBuf$Class.versionRequirement_.isEmpty()) {
                if (this.A.isEmpty()) {
                    this.A = protoBuf$Class.versionRequirement_;
                    this.f31491d &= -4194305;
                } else {
                    u();
                    this.A.addAll(protoBuf$Class.versionRequirement_);
                }
            }
            if (protoBuf$Class.hasVersionRequirementTable()) {
                mergeVersionRequirementTable(protoBuf$Class.getVersionRequirementTable());
            }
            mergeExtensionFields(protoBuf$Class);
            setUnknownFields(getUnknownFields().concat(protoBuf$Class.unknownFields));
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.c, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.b, kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0448a
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public b mo5010clone() {
            return e().mergeFrom(buildPartial());
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0448a, kotlin.reflect.jvm.internal.impl.protobuf.n.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class.b mergeFrom(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                kotlin.reflect.jvm.internal.impl.protobuf.p r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class.PARSER     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                if (r3 == 0) goto Le
                r2.mergeFrom(r3)
            Le:
                return r2
            Lf:
                r3 = move-exception
                goto L1b
            L11:
                r3 = move-exception
                kotlin.reflect.jvm.internal.impl.protobuf.n r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class) r4     // Catch: java.lang.Throwable -> Lf
                throw r3     // Catch: java.lang.Throwable -> L19
            L19:
                r3 = move-exception
                r0 = r4
            L1b:
                if (r0 == 0) goto L20
                r2.mergeFrom(r0)
            L20:
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class.b.mergeFrom(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class$b");
        }
    }

    static {
        ProtoBuf$Class protoBuf$Class = new ProtoBuf$Class(true);
        defaultInstance = protoBuf$Class;
        protoBuf$Class.initFields();
    }

    public static ProtoBuf$Class getDefaultInstance() {
        return defaultInstance;
    }

    private void initFields() {
        this.flags_ = 6;
        this.fqName_ = 0;
        this.companionObjectName_ = 0;
        List list = Collections.EMPTY_LIST;
        this.typeParameter_ = list;
        this.supertype_ = list;
        this.supertypeId_ = list;
        this.nestedClassName_ = list;
        this.contextReceiverType_ = list;
        this.contextReceiverTypeId_ = list;
        this.constructor_ = list;
        this.function_ = list;
        this.property_ = list;
        this.typeAlias_ = list;
        this.enumEntry_ = list;
        this.sealedSubclassFqName_ = list;
        this.inlineClassUnderlyingPropertyName_ = 0;
        this.inlineClassUnderlyingType_ = ProtoBuf$Type.getDefaultInstance();
        this.inlineClassUnderlyingTypeId_ = 0;
        this.multiFieldValueClassUnderlyingName_ = list;
        this.multiFieldValueClassUnderlyingType_ = list;
        this.multiFieldValueClassUnderlyingTypeId_ = list;
        this.typeTable_ = ProtoBuf$TypeTable.getDefaultInstance();
        this.versionRequirement_ = list;
        this.versionRequirementTable_ = ProtoBuf$VersionRequirementTable.getDefaultInstance();
    }

    public static b newBuilder() {
        return b.e();
    }

    public static ProtoBuf$Class parseFrom(InputStream inputStream, f fVar) throws IOException {
        return (ProtoBuf$Class) PARSER.parseFrom(inputStream, fVar);
    }

    public int getCompanionObjectName() {
        return this.companionObjectName_;
    }

    public ProtoBuf$Constructor getConstructor(int i10) {
        return this.constructor_.get(i10);
    }

    public int getConstructorCount() {
        return this.constructor_.size();
    }

    public List<ProtoBuf$Constructor> getConstructorList() {
        return this.constructor_;
    }

    public ProtoBuf$Type getContextReceiverType(int i10) {
        return this.contextReceiverType_.get(i10);
    }

    public int getContextReceiverTypeCount() {
        return this.contextReceiverType_.size();
    }

    public List<Integer> getContextReceiverTypeIdList() {
        return this.contextReceiverTypeId_;
    }

    public List<ProtoBuf$Type> getContextReceiverTypeList() {
        return this.contextReceiverType_;
    }

    public ProtoBuf$EnumEntry getEnumEntry(int i10) {
        return this.enumEntry_.get(i10);
    }

    public int getEnumEntryCount() {
        return this.enumEntry_.size();
    }

    public List<ProtoBuf$EnumEntry> getEnumEntryList() {
        return this.enumEntry_;
    }

    public int getFlags() {
        return this.flags_;
    }

    public int getFqName() {
        return this.fqName_;
    }

    public ProtoBuf$Function getFunction(int i10) {
        return this.function_.get(i10);
    }

    public int getFunctionCount() {
        return this.function_.size();
    }

    public List<ProtoBuf$Function> getFunctionList() {
        return this.function_;
    }

    public int getInlineClassUnderlyingPropertyName() {
        return this.inlineClassUnderlyingPropertyName_;
    }

    public ProtoBuf$Type getInlineClassUnderlyingType() {
        return this.inlineClassUnderlyingType_;
    }

    public int getInlineClassUnderlyingTypeId() {
        return this.inlineClassUnderlyingTypeId_;
    }

    public int getMultiFieldValueClassUnderlyingNameCount() {
        return this.multiFieldValueClassUnderlyingName_.size();
    }

    public List<Integer> getMultiFieldValueClassUnderlyingNameList() {
        return this.multiFieldValueClassUnderlyingName_;
    }

    public ProtoBuf$Type getMultiFieldValueClassUnderlyingType(int i10) {
        return this.multiFieldValueClassUnderlyingType_.get(i10);
    }

    public int getMultiFieldValueClassUnderlyingTypeCount() {
        return this.multiFieldValueClassUnderlyingType_.size();
    }

    public int getMultiFieldValueClassUnderlyingTypeIdCount() {
        return this.multiFieldValueClassUnderlyingTypeId_.size();
    }

    public List<Integer> getMultiFieldValueClassUnderlyingTypeIdList() {
        return this.multiFieldValueClassUnderlyingTypeId_;
    }

    public List<ProtoBuf$Type> getMultiFieldValueClassUnderlyingTypeList() {
        return this.multiFieldValueClassUnderlyingType_;
    }

    public List<Integer> getNestedClassNameList() {
        return this.nestedClassName_;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.a, kotlin.reflect.jvm.internal.impl.protobuf.n
    public p getParserForType() {
        return PARSER;
    }

    public ProtoBuf$Property getProperty(int i10) {
        return this.property_.get(i10);
    }

    public int getPropertyCount() {
        return this.property_.size();
    }

    public List<ProtoBuf$Property> getPropertyList() {
        return this.property_;
    }

    public List<Integer> getSealedSubclassFqNameList() {
        return this.sealedSubclassFqName_;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.a, kotlin.reflect.jvm.internal.impl.protobuf.n
    public int getSerializedSize() {
        int i10 = this.memoizedSerializedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeInt32Size = (this.bitField0_ & 1) == 1 ? CodedOutputStream.computeInt32Size(1, this.flags_) : 0;
        int iComputeInt32SizeNoTag = 0;
        for (int i11 = 0; i11 < this.supertypeId_.size(); i11++) {
            iComputeInt32SizeNoTag += CodedOutputStream.computeInt32SizeNoTag(this.supertypeId_.get(i11).intValue());
        }
        int iComputeMessageSize = iComputeInt32Size + iComputeInt32SizeNoTag;
        if (!getSupertypeIdList().isEmpty()) {
            iComputeMessageSize = iComputeMessageSize + 1 + CodedOutputStream.computeInt32SizeNoTag(iComputeInt32SizeNoTag);
        }
        this.supertypeIdMemoizedSerializedSize = iComputeInt32SizeNoTag;
        if ((this.bitField0_ & 2) == 2) {
            iComputeMessageSize += CodedOutputStream.computeInt32Size(3, this.fqName_);
        }
        if ((this.bitField0_ & 4) == 4) {
            iComputeMessageSize += CodedOutputStream.computeInt32Size(4, this.companionObjectName_);
        }
        for (int i12 = 0; i12 < this.typeParameter_.size(); i12++) {
            iComputeMessageSize += CodedOutputStream.computeMessageSize(5, this.typeParameter_.get(i12));
        }
        for (int i13 = 0; i13 < this.supertype_.size(); i13++) {
            iComputeMessageSize += CodedOutputStream.computeMessageSize(6, this.supertype_.get(i13));
        }
        int iComputeInt32SizeNoTag2 = 0;
        for (int i14 = 0; i14 < this.nestedClassName_.size(); i14++) {
            iComputeInt32SizeNoTag2 += CodedOutputStream.computeInt32SizeNoTag(this.nestedClassName_.get(i14).intValue());
        }
        int iComputeMessageSize2 = iComputeMessageSize + iComputeInt32SizeNoTag2;
        if (!getNestedClassNameList().isEmpty()) {
            iComputeMessageSize2 = iComputeMessageSize2 + 1 + CodedOutputStream.computeInt32SizeNoTag(iComputeInt32SizeNoTag2);
        }
        this.nestedClassNameMemoizedSerializedSize = iComputeInt32SizeNoTag2;
        for (int i15 = 0; i15 < this.constructor_.size(); i15++) {
            iComputeMessageSize2 += CodedOutputStream.computeMessageSize(8, this.constructor_.get(i15));
        }
        for (int i16 = 0; i16 < this.function_.size(); i16++) {
            iComputeMessageSize2 += CodedOutputStream.computeMessageSize(9, this.function_.get(i16));
        }
        for (int i17 = 0; i17 < this.property_.size(); i17++) {
            iComputeMessageSize2 += CodedOutputStream.computeMessageSize(10, this.property_.get(i17));
        }
        for (int i18 = 0; i18 < this.typeAlias_.size(); i18++) {
            iComputeMessageSize2 += CodedOutputStream.computeMessageSize(11, this.typeAlias_.get(i18));
        }
        for (int i19 = 0; i19 < this.enumEntry_.size(); i19++) {
            iComputeMessageSize2 += CodedOutputStream.computeMessageSize(13, this.enumEntry_.get(i19));
        }
        int iComputeInt32SizeNoTag3 = 0;
        for (int i20 = 0; i20 < this.sealedSubclassFqName_.size(); i20++) {
            iComputeInt32SizeNoTag3 += CodedOutputStream.computeInt32SizeNoTag(this.sealedSubclassFqName_.get(i20).intValue());
        }
        int iComputeMessageSize3 = iComputeMessageSize2 + iComputeInt32SizeNoTag3;
        if (!getSealedSubclassFqNameList().isEmpty()) {
            iComputeMessageSize3 = iComputeMessageSize3 + 2 + CodedOutputStream.computeInt32SizeNoTag(iComputeInt32SizeNoTag3);
        }
        this.sealedSubclassFqNameMemoizedSerializedSize = iComputeInt32SizeNoTag3;
        if ((this.bitField0_ & 8) == 8) {
            iComputeMessageSize3 += CodedOutputStream.computeInt32Size(17, this.inlineClassUnderlyingPropertyName_);
        }
        if ((this.bitField0_ & 16) == 16) {
            iComputeMessageSize3 += CodedOutputStream.computeMessageSize(18, this.inlineClassUnderlyingType_);
        }
        if ((this.bitField0_ & 32) == 32) {
            iComputeMessageSize3 += CodedOutputStream.computeInt32Size(19, this.inlineClassUnderlyingTypeId_);
        }
        for (int i21 = 0; i21 < this.contextReceiverType_.size(); i21++) {
            iComputeMessageSize3 += CodedOutputStream.computeMessageSize(20, this.contextReceiverType_.get(i21));
        }
        int iComputeInt32SizeNoTag4 = 0;
        for (int i22 = 0; i22 < this.contextReceiverTypeId_.size(); i22++) {
            iComputeInt32SizeNoTag4 += CodedOutputStream.computeInt32SizeNoTag(this.contextReceiverTypeId_.get(i22).intValue());
        }
        int iComputeInt32SizeNoTag5 = iComputeMessageSize3 + iComputeInt32SizeNoTag4;
        if (!getContextReceiverTypeIdList().isEmpty()) {
            iComputeInt32SizeNoTag5 = iComputeInt32SizeNoTag5 + 2 + CodedOutputStream.computeInt32SizeNoTag(iComputeInt32SizeNoTag4);
        }
        this.contextReceiverTypeIdMemoizedSerializedSize = iComputeInt32SizeNoTag4;
        int iComputeInt32SizeNoTag6 = 0;
        for (int i23 = 0; i23 < this.multiFieldValueClassUnderlyingName_.size(); i23++) {
            iComputeInt32SizeNoTag6 += CodedOutputStream.computeInt32SizeNoTag(this.multiFieldValueClassUnderlyingName_.get(i23).intValue());
        }
        int iComputeMessageSize4 = iComputeInt32SizeNoTag5 + iComputeInt32SizeNoTag6;
        if (!getMultiFieldValueClassUnderlyingNameList().isEmpty()) {
            iComputeMessageSize4 = iComputeMessageSize4 + 2 + CodedOutputStream.computeInt32SizeNoTag(iComputeInt32SizeNoTag6);
        }
        this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize = iComputeInt32SizeNoTag6;
        for (int i24 = 0; i24 < this.multiFieldValueClassUnderlyingType_.size(); i24++) {
            iComputeMessageSize4 += CodedOutputStream.computeMessageSize(23, this.multiFieldValueClassUnderlyingType_.get(i24));
        }
        int iComputeInt32SizeNoTag7 = 0;
        for (int i25 = 0; i25 < this.multiFieldValueClassUnderlyingTypeId_.size(); i25++) {
            iComputeInt32SizeNoTag7 += CodedOutputStream.computeInt32SizeNoTag(this.multiFieldValueClassUnderlyingTypeId_.get(i25).intValue());
        }
        int iComputeMessageSize5 = iComputeMessageSize4 + iComputeInt32SizeNoTag7;
        if (!getMultiFieldValueClassUnderlyingTypeIdList().isEmpty()) {
            iComputeMessageSize5 = iComputeMessageSize5 + 2 + CodedOutputStream.computeInt32SizeNoTag(iComputeInt32SizeNoTag7);
        }
        this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize = iComputeInt32SizeNoTag7;
        if ((this.bitField0_ & 64) == 64) {
            iComputeMessageSize5 += CodedOutputStream.computeMessageSize(30, this.typeTable_);
        }
        int iComputeInt32SizeNoTag8 = 0;
        for (int i26 = 0; i26 < this.versionRequirement_.size(); i26++) {
            iComputeInt32SizeNoTag8 += CodedOutputStream.computeInt32SizeNoTag(this.versionRequirement_.get(i26).intValue());
        }
        int size = iComputeMessageSize5 + iComputeInt32SizeNoTag8 + (getVersionRequirementList().size() * 2);
        if ((this.bitField0_ & 128) == 128) {
            size += CodedOutputStream.computeMessageSize(32, this.versionRequirementTable_);
        }
        int iExtensionsSerializedSize = size + extensionsSerializedSize() + this.unknownFields.size();
        this.memoizedSerializedSize = iExtensionsSerializedSize;
        return iExtensionsSerializedSize;
    }

    public ProtoBuf$Type getSupertype(int i10) {
        return this.supertype_.get(i10);
    }

    public int getSupertypeCount() {
        return this.supertype_.size();
    }

    public List<Integer> getSupertypeIdList() {
        return this.supertypeId_;
    }

    public List<ProtoBuf$Type> getSupertypeList() {
        return this.supertype_;
    }

    public ProtoBuf$TypeAlias getTypeAlias(int i10) {
        return this.typeAlias_.get(i10);
    }

    public int getTypeAliasCount() {
        return this.typeAlias_.size();
    }

    public List<ProtoBuf$TypeAlias> getTypeAliasList() {
        return this.typeAlias_;
    }

    public ProtoBuf$TypeParameter getTypeParameter(int i10) {
        return this.typeParameter_.get(i10);
    }

    public int getTypeParameterCount() {
        return this.typeParameter_.size();
    }

    public List<ProtoBuf$TypeParameter> getTypeParameterList() {
        return this.typeParameter_;
    }

    public ProtoBuf$TypeTable getTypeTable() {
        return this.typeTable_;
    }

    public List<Integer> getVersionRequirementList() {
        return this.versionRequirement_;
    }

    public ProtoBuf$VersionRequirementTable getVersionRequirementTable() {
        return this.versionRequirementTable_;
    }

    public boolean hasCompanionObjectName() {
        return (this.bitField0_ & 4) == 4;
    }

    public boolean hasFlags() {
        return (this.bitField0_ & 1) == 1;
    }

    public boolean hasFqName() {
        return (this.bitField0_ & 2) == 2;
    }

    public boolean hasInlineClassUnderlyingPropertyName() {
        return (this.bitField0_ & 8) == 8;
    }

    public boolean hasInlineClassUnderlyingType() {
        return (this.bitField0_ & 16) == 16;
    }

    public boolean hasInlineClassUnderlyingTypeId() {
        return (this.bitField0_ & 32) == 32;
    }

    public boolean hasTypeTable() {
        return (this.bitField0_ & 64) == 64;
    }

    public boolean hasVersionRequirementTable() {
        return (this.bitField0_ & 128) == 128;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.a, kotlin.reflect.jvm.internal.impl.protobuf.n, kotlin.reflect.jvm.internal.impl.protobuf.o
    public final boolean isInitialized() {
        byte b10 = this.memoizedIsInitialized;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!hasFqName()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < getTypeParameterCount(); i10++) {
            if (!getTypeParameter(i10).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < getSupertypeCount(); i11++) {
            if (!getSupertype(i11).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < getContextReceiverTypeCount(); i12++) {
            if (!getContextReceiverType(i12).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < getConstructorCount(); i13++) {
            if (!getConstructor(i13).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i14 = 0; i14 < getFunctionCount(); i14++) {
            if (!getFunction(i14).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i15 = 0; i15 < getPropertyCount(); i15++) {
            if (!getProperty(i15).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i16 = 0; i16 < getTypeAliasCount(); i16++) {
            if (!getTypeAlias(i16).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i17 = 0; i17 < getEnumEntryCount(); i17++) {
            if (!getEnumEntry(i17).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        if (hasInlineClassUnderlyingType() && !getInlineClassUnderlyingType().isInitialized()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }
        for (int i18 = 0; i18 < getMultiFieldValueClassUnderlyingTypeCount(); i18++) {
            if (!getMultiFieldValueClassUnderlyingType(i18).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        if (hasTypeTable() && !getTypeTable().isInitialized()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }
        if (extensionsAreInitialized()) {
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }
        this.memoizedIsInitialized = (byte) 0;
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.a, kotlin.reflect.jvm.internal.impl.protobuf.n
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        GeneratedMessageLite.ExtendableMessage<MessageType>.a aVarNewExtensionWriter = newExtensionWriter();
        if ((this.bitField0_ & 1) == 1) {
            codedOutputStream.writeInt32(1, this.flags_);
        }
        if (getSupertypeIdList().size() > 0) {
            codedOutputStream.writeRawVarint32(18);
            codedOutputStream.writeRawVarint32(this.supertypeIdMemoizedSerializedSize);
        }
        for (int i10 = 0; i10 < this.supertypeId_.size(); i10++) {
            codedOutputStream.writeInt32NoTag(this.supertypeId_.get(i10).intValue());
        }
        if ((this.bitField0_ & 2) == 2) {
            codedOutputStream.writeInt32(3, this.fqName_);
        }
        if ((this.bitField0_ & 4) == 4) {
            codedOutputStream.writeInt32(4, this.companionObjectName_);
        }
        for (int i11 = 0; i11 < this.typeParameter_.size(); i11++) {
            codedOutputStream.writeMessage(5, this.typeParameter_.get(i11));
        }
        for (int i12 = 0; i12 < this.supertype_.size(); i12++) {
            codedOutputStream.writeMessage(6, this.supertype_.get(i12));
        }
        if (getNestedClassNameList().size() > 0) {
            codedOutputStream.writeRawVarint32(58);
            codedOutputStream.writeRawVarint32(this.nestedClassNameMemoizedSerializedSize);
        }
        for (int i13 = 0; i13 < this.nestedClassName_.size(); i13++) {
            codedOutputStream.writeInt32NoTag(this.nestedClassName_.get(i13).intValue());
        }
        for (int i14 = 0; i14 < this.constructor_.size(); i14++) {
            codedOutputStream.writeMessage(8, this.constructor_.get(i14));
        }
        for (int i15 = 0; i15 < this.function_.size(); i15++) {
            codedOutputStream.writeMessage(9, this.function_.get(i15));
        }
        for (int i16 = 0; i16 < this.property_.size(); i16++) {
            codedOutputStream.writeMessage(10, this.property_.get(i16));
        }
        for (int i17 = 0; i17 < this.typeAlias_.size(); i17++) {
            codedOutputStream.writeMessage(11, this.typeAlias_.get(i17));
        }
        for (int i18 = 0; i18 < this.enumEntry_.size(); i18++) {
            codedOutputStream.writeMessage(13, this.enumEntry_.get(i18));
        }
        if (getSealedSubclassFqNameList().size() > 0) {
            codedOutputStream.writeRawVarint32(130);
            codedOutputStream.writeRawVarint32(this.sealedSubclassFqNameMemoizedSerializedSize);
        }
        for (int i19 = 0; i19 < this.sealedSubclassFqName_.size(); i19++) {
            codedOutputStream.writeInt32NoTag(this.sealedSubclassFqName_.get(i19).intValue());
        }
        if ((this.bitField0_ & 8) == 8) {
            codedOutputStream.writeInt32(17, this.inlineClassUnderlyingPropertyName_);
        }
        if ((this.bitField0_ & 16) == 16) {
            codedOutputStream.writeMessage(18, this.inlineClassUnderlyingType_);
        }
        if ((this.bitField0_ & 32) == 32) {
            codedOutputStream.writeInt32(19, this.inlineClassUnderlyingTypeId_);
        }
        for (int i20 = 0; i20 < this.contextReceiverType_.size(); i20++) {
            codedOutputStream.writeMessage(20, this.contextReceiverType_.get(i20));
        }
        if (getContextReceiverTypeIdList().size() > 0) {
            codedOutputStream.writeRawVarint32(170);
            codedOutputStream.writeRawVarint32(this.contextReceiverTypeIdMemoizedSerializedSize);
        }
        for (int i21 = 0; i21 < this.contextReceiverTypeId_.size(); i21++) {
            codedOutputStream.writeInt32NoTag(this.contextReceiverTypeId_.get(i21).intValue());
        }
        if (getMultiFieldValueClassUnderlyingNameList().size() > 0) {
            codedOutputStream.writeRawVarint32(178);
            codedOutputStream.writeRawVarint32(this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize);
        }
        for (int i22 = 0; i22 < this.multiFieldValueClassUnderlyingName_.size(); i22++) {
            codedOutputStream.writeInt32NoTag(this.multiFieldValueClassUnderlyingName_.get(i22).intValue());
        }
        for (int i23 = 0; i23 < this.multiFieldValueClassUnderlyingType_.size(); i23++) {
            codedOutputStream.writeMessage(23, this.multiFieldValueClassUnderlyingType_.get(i23));
        }
        if (getMultiFieldValueClassUnderlyingTypeIdList().size() > 0) {
            codedOutputStream.writeRawVarint32(194);
            codedOutputStream.writeRawVarint32(this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize);
        }
        for (int i24 = 0; i24 < this.multiFieldValueClassUnderlyingTypeId_.size(); i24++) {
            codedOutputStream.writeInt32NoTag(this.multiFieldValueClassUnderlyingTypeId_.get(i24).intValue());
        }
        if ((this.bitField0_ & 64) == 64) {
            codedOutputStream.writeMessage(30, this.typeTable_);
        }
        for (int i25 = 0; i25 < this.versionRequirement_.size(); i25++) {
            codedOutputStream.writeInt32(31, this.versionRequirement_.get(i25).intValue());
        }
        if ((this.bitField0_ & 128) == 128) {
            codedOutputStream.writeMessage(32, this.versionRequirementTable_);
        }
        aVarNewExtensionWriter.writeUntil(19000, codedOutputStream);
        codedOutputStream.writeRawBytes(this.unknownFields);
    }

    public static b newBuilder(ProtoBuf$Class protoBuf$Class) {
        return newBuilder().mergeFrom(protoBuf$Class);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.a, kotlin.reflect.jvm.internal.impl.protobuf.n, kotlin.reflect.jvm.internal.impl.protobuf.o
    public ProtoBuf$Class getDefaultInstanceForType() {
        return defaultInstance;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.a, kotlin.reflect.jvm.internal.impl.protobuf.n
    public b newBuilderForType() {
        return newBuilder();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.a, kotlin.reflect.jvm.internal.impl.protobuf.n
    public b toBuilder() {
        return newBuilder(this);
    }

    private ProtoBuf$Class(GeneratedMessageLite.c cVar) {
        super(cVar);
        this.supertypeIdMemoizedSerializedSize = -1;
        this.nestedClassNameMemoizedSerializedSize = -1;
        this.contextReceiverTypeIdMemoizedSerializedSize = -1;
        this.sealedSubclassFqNameMemoizedSerializedSize = -1;
        this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize = -1;
        this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = cVar.getUnknownFields();
    }

    private ProtoBuf$Class(boolean z10) {
        this.supertypeIdMemoizedSerializedSize = -1;
        this.nestedClassNameMemoizedSerializedSize = -1;
        this.contextReceiverTypeIdMemoizedSerializedSize = -1;
        this.sealedSubclassFqNameMemoizedSerializedSize = -1;
        this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize = -1;
        this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = d.EMPTY;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private ProtoBuf$Class(kotlin.reflect.jvm.internal.impl.protobuf.e r22, kotlin.reflect.jvm.internal.impl.protobuf.f r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1760
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class.<init>(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):void");
    }
}
