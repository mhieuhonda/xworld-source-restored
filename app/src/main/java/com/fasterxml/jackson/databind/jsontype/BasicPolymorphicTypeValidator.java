package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class BasicPolymorphicTypeValidator extends PolymorphicTypeValidator.Base implements Serializable {
    private static final long serialVersionUID = 1;
    protected final c[] _baseTypeMatchers;
    protected final Set<Class<?>> _invalidBaseTypes;
    protected final c[] _subClassMatchers;
    protected final b[] _subTypeNameMatchers;

    public static class a {
        protected List<c> _baseTypeMatchers;
        protected Set<Class<?>> _invalidBaseTypes;
        protected List<c> _subTypeClassMatchers;
        protected List<b> _subTypeNameMatchers;

        /* JADX INFO: renamed from: com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator$a$a, reason: collision with other inner class name */
        public class C0262a extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Class f18148a;

            public C0262a(Class cls) {
                this.f18148a = cls;
            }

            @Override // com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator.c
            public boolean match(MapperConfig<?> mapperConfig, Class<?> cls) {
                return this.f18148a.isAssignableFrom(cls);
            }
        }

        public class b extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Pattern f18150a;

            public b(Pattern pattern) {
                this.f18150a = pattern;
            }

            @Override // com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator.c
            public boolean match(MapperConfig<?> mapperConfig, Class<?> cls) {
                return this.f18150a.matcher(cls.getName()).matches();
            }
        }

        public class c extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f18152a;

            public c(String str) {
                this.f18152a = str;
            }

            @Override // com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator.c
            public boolean match(MapperConfig<?> mapperConfig, Class<?> cls) {
                return cls.getName().startsWith(this.f18152a);
            }
        }

        public class d extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Class f18154a;

            public d(Class cls) {
                this.f18154a = cls;
            }

            @Override // com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator.c
            public boolean match(MapperConfig<?> mapperConfig, Class<?> cls) {
                return this.f18154a.isAssignableFrom(cls);
            }
        }

        public class e extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Pattern f18156a;

            public e(Pattern pattern) {
                this.f18156a = pattern;
            }

            @Override // com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator.b
            public boolean match(MapperConfig<?> mapperConfig, String str) {
                return this.f18156a.matcher(str).matches();
            }
        }

        public class f extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f18158a;

            public f(String str) {
                this.f18158a = str;
            }

            @Override // com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator.b
            public boolean match(MapperConfig<?> mapperConfig, String str) {
                return str.startsWith(this.f18158a);
            }
        }

        public class g extends c {
            public g() {
            }

            @Override // com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator.c
            public boolean match(MapperConfig<?> mapperConfig, Class<?> cls) {
                return cls.isArray();
            }
        }

        public a _appendBaseMatcher(c cVar) {
            if (this._baseTypeMatchers == null) {
                this._baseTypeMatchers = new ArrayList();
            }
            this._baseTypeMatchers.add(cVar);
            return this;
        }

        public a _appendSubClassMatcher(c cVar) {
            if (this._subTypeClassMatchers == null) {
                this._subTypeClassMatchers = new ArrayList();
            }
            this._subTypeClassMatchers.add(cVar);
            return this;
        }

        public a _appendSubNameMatcher(b bVar) {
            if (this._subTypeNameMatchers == null) {
                this._subTypeNameMatchers = new ArrayList();
            }
            this._subTypeNameMatchers.add(bVar);
            return this;
        }

        public a allowIfBaseType(Class<?> cls) {
            return _appendBaseMatcher(new C0262a(cls));
        }

        public a allowIfSubType(Class<?> cls) {
            return _appendSubClassMatcher(new d(cls));
        }

        public a allowIfSubTypeIsArray() {
            return _appendSubClassMatcher(new g());
        }

        public BasicPolymorphicTypeValidator build() {
            Set<Class<?>> set = this._invalidBaseTypes;
            List<c> list = this._baseTypeMatchers;
            c[] cVarArr = list == null ? null : (c[]) list.toArray(new c[0]);
            List<b> list2 = this._subTypeNameMatchers;
            b[] bVarArr = list2 == null ? null : (b[]) list2.toArray(new b[0]);
            List<c> list3 = this._subTypeClassMatchers;
            return new BasicPolymorphicTypeValidator(set, cVarArr, bVarArr, list3 != null ? (c[]) list3.toArray(new c[0]) : null);
        }

        public a denyForExactBaseType(Class<?> cls) {
            if (this._invalidBaseTypes == null) {
                this._invalidBaseTypes = new HashSet();
            }
            this._invalidBaseTypes.add(cls);
            return this;
        }

        public a allowIfBaseType(Pattern pattern) {
            return _appendBaseMatcher(new b(pattern));
        }

        public a allowIfSubType(Pattern pattern) {
            return _appendSubNameMatcher(new e(pattern));
        }

        public a allowIfBaseType(String str) {
            return _appendBaseMatcher(new c(str));
        }

        public a allowIfSubType(String str) {
            return _appendSubNameMatcher(new f(str));
        }

        public a allowIfBaseType(c cVar) {
            return _appendBaseMatcher(cVar);
        }

        public a allowIfSubType(c cVar) {
            return _appendSubClassMatcher(cVar);
        }
    }

    public static abstract class b {
        public abstract boolean match(MapperConfig<?> mapperConfig, String str);
    }

    public static abstract class c {
        public abstract boolean match(MapperConfig<?> mapperConfig, Class<?> cls);
    }

    public BasicPolymorphicTypeValidator(Set<Class<?>> set, c[] cVarArr, b[] bVarArr, c[] cVarArr2) {
        this._invalidBaseTypes = set;
        this._baseTypeMatchers = cVarArr;
        this._subTypeNameMatchers = bVarArr;
        this._subClassMatchers = cVarArr2;
    }

    public static a builder() {
        return new a();
    }

    @Override // com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator.Base, com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator
    public PolymorphicTypeValidator.Validity validateBaseType(MapperConfig<?> mapperConfig, JavaType javaType) {
        Class<?> rawClass = javaType.getRawClass();
        Set<Class<?>> set = this._invalidBaseTypes;
        if (set != null && set.contains(rawClass)) {
            return PolymorphicTypeValidator.Validity.DENIED;
        }
        c[] cVarArr = this._baseTypeMatchers;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                if (cVar.match(mapperConfig, rawClass)) {
                    return PolymorphicTypeValidator.Validity.ALLOWED;
                }
            }
        }
        return PolymorphicTypeValidator.Validity.INDETERMINATE;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator.Base, com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator
    public PolymorphicTypeValidator.Validity validateSubClassName(MapperConfig<?> mapperConfig, JavaType javaType, String str) throws JsonMappingException {
        b[] bVarArr = this._subTypeNameMatchers;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                if (bVar.match(mapperConfig, str)) {
                    return PolymorphicTypeValidator.Validity.ALLOWED;
                }
            }
        }
        return PolymorphicTypeValidator.Validity.INDETERMINATE;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator.Base, com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator
    public PolymorphicTypeValidator.Validity validateSubType(MapperConfig<?> mapperConfig, JavaType javaType, JavaType javaType2) throws JsonMappingException {
        if (this._subClassMatchers != null) {
            Class<?> rawClass = javaType2.getRawClass();
            for (c cVar : this._subClassMatchers) {
                if (cVar.match(mapperConfig, rawClass)) {
                    return PolymorphicTypeValidator.Validity.ALLOWED;
                }
            }
        }
        return PolymorphicTypeValidator.Validity.INDETERMINATE;
    }
}
