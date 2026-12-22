package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.cfg.ContextAttributes;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.exc.InvalidTypeIdException;
import com.fasterxml.jackson.databind.ser.impl.FailingSerializer;
import com.fasterxml.jackson.databind.ser.impl.UnknownSerializer;
import com.fasterxml.jackson.databind.ser.std.NullSerializer;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.r;
import java.io.IOException;
import java.text.DateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
public abstract class l extends c {
    protected static final boolean CACHE_UNKNOWN_MAPPINGS = false;
    public static final g DEFAULT_NULL_KEY_SERIALIZER = new FailingSerializer("Null key for a Map not allowed in JSON (use a converting NullKeySerializer?)");
    protected static final g DEFAULT_UNKNOWN_SERIALIZER = new UnknownSerializer();
    protected transient ContextAttributes _attributes;
    protected final SerializationConfig _config;
    protected DateFormat _dateFormat;
    protected g _keySerializer;
    protected final com.fasterxml.jackson.databind.ser.impl.c _knownSerializers;
    protected g _nullKeySerializer;
    protected g _nullValueSerializer;
    protected final Class<?> _serializationView;
    protected final com.fasterxml.jackson.databind.ser.j _serializerCache;
    protected final com.fasterxml.jackson.databind.ser.k _serializerFactory;
    protected final boolean _stdNullValueSerializer;
    protected g _unknownTypeSerializer;

    public l() {
        this._unknownTypeSerializer = DEFAULT_UNKNOWN_SERIALIZER;
        this._nullValueSerializer = NullSerializer.instance;
        this._nullKeySerializer = DEFAULT_NULL_KEY_SERIALIZER;
        this._config = null;
        this._serializerFactory = null;
        this._serializerCache = new com.fasterxml.jackson.databind.ser.j();
        this._knownSerializers = null;
        this._serializationView = null;
        this._attributes = null;
        this._stdNullValueSerializer = true;
    }

    public g _createAndCacheUntypedSerializer(Class<?> cls) throws JsonMappingException {
        g gVar_createUntypedSerializer;
        JavaType javaTypeConstructType = this._config.constructType(cls);
        try {
            gVar_createUntypedSerializer = _createUntypedSerializer(javaTypeConstructType);
        } catch (IllegalArgumentException e10) {
            reportBadDefinition(javaTypeConstructType, com.fasterxml.jackson.databind.util.g.exceptionMessage(e10));
            gVar_createUntypedSerializer = null;
        }
        if (gVar_createUntypedSerializer != null) {
            this._serializerCache.addAndResolveNonTypedSerializer(cls, javaTypeConstructType, gVar_createUntypedSerializer, this);
        }
        return gVar_createUntypedSerializer;
    }

    public g _createUntypedSerializer(JavaType javaType) throws JsonMappingException {
        return this._serializerFactory.createSerializer(this, javaType);
    }

    public final DateFormat _dateFormat() {
        DateFormat dateFormat = this._dateFormat;
        if (dateFormat != null) {
            return dateFormat;
        }
        DateFormat dateFormat2 = (DateFormat) this._config.getDateFormat().clone();
        this._dateFormat = dateFormat2;
        return dateFormat2;
    }

    public g _findExplicitUntypedSerializer(Class<?> cls) throws JsonMappingException {
        g gVarUntypedValueSerializer = this._knownSerializers.untypedValueSerializer(cls);
        if (gVarUntypedValueSerializer == null && (gVarUntypedValueSerializer = this._serializerCache.untypedValueSerializer(cls)) == null) {
            gVarUntypedValueSerializer = _createAndCacheUntypedSerializer(cls);
        }
        if (isUnknownTypeSerializer(gVarUntypedValueSerializer)) {
            return null;
        }
        return gVarUntypedValueSerializer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g _handleContextualResolvable(g gVar, BeanProperty beanProperty) throws JsonMappingException {
        if (gVar instanceof com.fasterxml.jackson.databind.ser.i) {
            ((com.fasterxml.jackson.databind.ser.i) gVar).resolve(this);
        }
        return handleSecondaryContextualization(gVar, beanProperty);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g _handleResolvable(g gVar) throws JsonMappingException {
        if (gVar instanceof com.fasterxml.jackson.databind.ser.i) {
            ((com.fasterxml.jackson.databind.ser.i) gVar).resolve(this);
        }
        return gVar;
    }

    public void _reportIncompatibleRootType(Object obj, JavaType javaType) throws IOException {
        if (javaType.isPrimitive() && com.fasterxml.jackson.databind.util.g.wrapperType(javaType.getRawClass()).isAssignableFrom(obj.getClass())) {
            return;
        }
        reportBadDefinition(javaType, String.format("Incompatible types: declared root type (%s) vs %s", javaType, com.fasterxml.jackson.databind.util.g.classNameOf(obj)));
    }

    public r bufferForValueConversion(com.fasterxml.jackson.core.g gVar) {
        return new r(gVar, false);
    }

    @Override // com.fasterxml.jackson.databind.c
    public final boolean canOverrideAccessModifiers() {
        return this._config.canOverrideAccessModifiers();
    }

    @Override // com.fasterxml.jackson.databind.c
    public JavaType constructSpecializedType(JavaType javaType, Class<?> cls) throws IllegalArgumentException {
        return javaType.hasRawClass(cls) ? javaType : getConfig().getTypeFactory().constructSpecializedType(javaType, cls, true);
    }

    public void defaultSerializeDateKey(long j10, JsonGenerator jsonGenerator) throws IOException {
        if (isEnabled(SerializationFeature.WRITE_DATE_KEYS_AS_TIMESTAMPS)) {
            jsonGenerator.writeFieldName(String.valueOf(j10));
        } else {
            jsonGenerator.writeFieldName(_dateFormat().format(new Date(j10)));
        }
    }

    public final void defaultSerializeDateValue(long j10, JsonGenerator jsonGenerator) throws IOException {
        if (isEnabled(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)) {
            jsonGenerator.writeNumber(j10);
        } else {
            jsonGenerator.writeString(_dateFormat().format(new Date(j10)));
        }
    }

    public final void defaultSerializeField(String str, Object obj, JsonGenerator jsonGenerator) throws IOException {
        jsonGenerator.writeFieldName(str);
        if (obj != null) {
            findTypedValueSerializer(obj.getClass(), true, (BeanProperty) null).serialize(obj, jsonGenerator, this);
        } else if (this._stdNullValueSerializer) {
            jsonGenerator.writeNull();
        } else {
            this._nullValueSerializer.serialize(null, jsonGenerator, this);
        }
    }

    public final void defaultSerializeNull(JsonGenerator jsonGenerator) throws IOException {
        if (this._stdNullValueSerializer) {
            jsonGenerator.writeNull();
        } else {
            this._nullValueSerializer.serialize(null, jsonGenerator, this);
        }
    }

    public final void defaultSerializeValue(Object obj, JsonGenerator jsonGenerator) throws IOException {
        if (obj != null) {
            findTypedValueSerializer(obj.getClass(), true, (BeanProperty) null).serialize(obj, jsonGenerator, this);
        } else if (this._stdNullValueSerializer) {
            jsonGenerator.writeNull();
        } else {
            this._nullValueSerializer.serialize(null, jsonGenerator, this);
        }
    }

    public g findContentValueSerializer(JavaType javaType, BeanProperty beanProperty) throws JsonMappingException {
        g gVarUntypedValueSerializer = this._knownSerializers.untypedValueSerializer(javaType);
        return (gVarUntypedValueSerializer == null && (gVarUntypedValueSerializer = this._serializerCache.untypedValueSerializer(javaType)) == null && (gVarUntypedValueSerializer = _createAndCacheUntypedSerializer(javaType)) == null) ? getUnknownTypeSerializer(javaType.getRawClass()) : handleSecondaryContextualization(gVarUntypedValueSerializer, beanProperty);
    }

    public g findKeySerializer(JavaType javaType, BeanProperty beanProperty) throws JsonMappingException {
        return _handleContextualResolvable(this._serializerFactory.createKeySerializer(this, javaType, this._keySerializer), beanProperty);
    }

    public g findNullKeySerializer(JavaType javaType, BeanProperty beanProperty) throws JsonMappingException {
        return this._nullKeySerializer;
    }

    public g findNullValueSerializer(BeanProperty beanProperty) throws JsonMappingException {
        return this._nullValueSerializer;
    }

    public abstract com.fasterxml.jackson.databind.ser.impl.e findObjectId(Object obj, ObjectIdGenerator<?> objectIdGenerator);

    public g findPrimaryPropertySerializer(JavaType javaType, BeanProperty beanProperty) throws JsonMappingException {
        g gVarUntypedValueSerializer = this._knownSerializers.untypedValueSerializer(javaType);
        return (gVarUntypedValueSerializer == null && (gVarUntypedValueSerializer = this._serializerCache.untypedValueSerializer(javaType)) == null && (gVarUntypedValueSerializer = _createAndCacheUntypedSerializer(javaType)) == null) ? getUnknownTypeSerializer(javaType.getRawClass()) : handlePrimaryContextualization(gVarUntypedValueSerializer, beanProperty);
    }

    public com.fasterxml.jackson.databind.jsontype.f findTypeSerializer(JavaType javaType) throws JsonMappingException {
        return this._serializerFactory.createTypeSerializer(this._config, javaType);
    }

    public g findTypedValueSerializer(Class<?> cls, boolean z10, BeanProperty beanProperty) throws JsonMappingException {
        g gVarTypedValueSerializer = this._knownSerializers.typedValueSerializer(cls);
        if (gVarTypedValueSerializer != null) {
            return gVarTypedValueSerializer;
        }
        g gVarTypedValueSerializer2 = this._serializerCache.typedValueSerializer(cls);
        if (gVarTypedValueSerializer2 != null) {
            return gVarTypedValueSerializer2;
        }
        g gVarFindValueSerializer = findValueSerializer(cls, beanProperty);
        com.fasterxml.jackson.databind.ser.k kVar = this._serializerFactory;
        SerializationConfig serializationConfig = this._config;
        com.fasterxml.jackson.databind.jsontype.f fVarCreateTypeSerializer = kVar.createTypeSerializer(serializationConfig, serializationConfig.constructType(cls));
        if (fVarCreateTypeSerializer != null) {
            gVarFindValueSerializer = new com.fasterxml.jackson.databind.ser.impl.d(fVarCreateTypeSerializer.forProperty(beanProperty), gVarFindValueSerializer);
        }
        if (z10) {
            this._serializerCache.addTypedSerializer(cls, gVarFindValueSerializer);
        }
        return gVarFindValueSerializer;
    }

    public g findValueSerializer(Class<?> cls, BeanProperty beanProperty) throws JsonMappingException {
        g gVarUntypedValueSerializer = this._knownSerializers.untypedValueSerializer(cls);
        return (gVarUntypedValueSerializer == null && (gVarUntypedValueSerializer = this._serializerCache.untypedValueSerializer(cls)) == null && (gVarUntypedValueSerializer = this._serializerCache.untypedValueSerializer(this._config.constructType(cls))) == null && (gVarUntypedValueSerializer = _createAndCacheUntypedSerializer(cls)) == null) ? getUnknownTypeSerializer(cls) : handleSecondaryContextualization(gVarUntypedValueSerializer, beanProperty);
    }

    @Override // com.fasterxml.jackson.databind.c
    public final Class<?> getActiveView() {
        return this._serializationView;
    }

    @Override // com.fasterxml.jackson.databind.c
    public final AnnotationIntrospector getAnnotationIntrospector() {
        return this._config.getAnnotationIntrospector();
    }

    @Override // com.fasterxml.jackson.databind.c
    public Object getAttribute(Object obj) {
        return this._attributes.getAttribute(obj);
    }

    public g getDefaultNullKeySerializer() {
        return this._nullKeySerializer;
    }

    public g getDefaultNullValueSerializer() {
        return this._nullValueSerializer;
    }

    @Override // com.fasterxml.jackson.databind.c
    public final JsonFormat.Value getDefaultPropertyFormat(Class<?> cls) {
        return this._config.getDefaultPropertyFormat(cls);
    }

    public final JsonInclude.Value getDefaultPropertyInclusion(Class<?> cls) {
        return this._config.getDefaultPropertyInclusion(cls);
    }

    public final com.fasterxml.jackson.databind.ser.f getFilterProvider() {
        return this._config.getFilterProvider();
    }

    public JsonGenerator getGenerator() {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.c
    public Locale getLocale() {
        return this._config.getLocale();
    }

    @Override // com.fasterxml.jackson.databind.c
    public TimeZone getTimeZone() {
        return this._config.getTimeZone();
    }

    @Override // com.fasterxml.jackson.databind.c
    public final TypeFactory getTypeFactory() {
        return this._config.getTypeFactory();
    }

    public g getUnknownTypeSerializer(Class<?> cls) {
        return cls == Object.class ? this._unknownTypeSerializer : new UnknownSerializer(cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g handlePrimaryContextualization(g gVar, BeanProperty beanProperty) throws JsonMappingException {
        return (gVar == 0 || !(gVar instanceof com.fasterxml.jackson.databind.ser.e)) ? gVar : ((com.fasterxml.jackson.databind.ser.e) gVar).createContextual(this, beanProperty);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g handleSecondaryContextualization(g gVar, BeanProperty beanProperty) throws JsonMappingException {
        return (gVar == 0 || !(gVar instanceof com.fasterxml.jackson.databind.ser.e)) ? gVar : ((com.fasterxml.jackson.databind.ser.e) gVar).createContextual(this, beanProperty);
    }

    public final boolean hasSerializationFeatures(int i10) {
        return this._config.hasSerializationFeatures(i10);
    }

    public abstract Object includeFilterInstance(com.fasterxml.jackson.databind.introspect.k kVar, Class<?> cls) throws JsonMappingException;

    public abstract boolean includeFilterSuppressNulls(Object obj) throws JsonMappingException;

    @Override // com.fasterxml.jackson.databind.c
    public JsonMappingException invalidTypeIdException(JavaType javaType, String str, String str2) {
        return InvalidTypeIdException.from(null, _colonConcat(String.format("Could not resolve type id '%s' as a subtype of %s", str, com.fasterxml.jackson.databind.util.g.getTypeDescription(javaType)), str2), javaType, str);
    }

    @Override // com.fasterxml.jackson.databind.c
    public final boolean isEnabled(MapperFeature mapperFeature) {
        return this._config.isEnabled(mapperFeature);
    }

    public boolean isUnknownTypeSerializer(g gVar) {
        if (gVar == this._unknownTypeSerializer || gVar == null) {
            return true;
        }
        return isEnabled(SerializationFeature.FAIL_ON_EMPTY_BEANS) && gVar.getClass() == UnknownSerializer.class;
    }

    @Deprecated
    public JsonMappingException mappingException(String str, Object... objArr) {
        return JsonMappingException.from(getGenerator(), _format(str, objArr));
    }

    @Override // com.fasterxml.jackson.databind.c
    public <T> T reportBadDefinition(JavaType javaType, String str) throws JsonMappingException {
        throw InvalidDefinitionException.from(getGenerator(), str, javaType);
    }

    public <T> T reportBadPropertyDefinition(b bVar, com.fasterxml.jackson.databind.introspect.k kVar, String str, Object... objArr) throws JsonMappingException {
        throw InvalidDefinitionException.from(getGenerator(), String.format("Invalid definition for property %s (of type %s): %s", kVar != null ? _quotedString(kVar.getName()) : "N/A", bVar != null ? com.fasterxml.jackson.databind.util.g.nameOf(bVar.getBeanClass()) : "N/A", _format(str, objArr)), bVar, kVar);
    }

    public <T> T reportBadTypeDefinition(b bVar, String str, Object... objArr) throws JsonMappingException {
        throw InvalidDefinitionException.from(getGenerator(), String.format("Invalid type definition for type %s: %s", bVar != null ? com.fasterxml.jackson.databind.util.g.nameOf(bVar.getBeanClass()) : "N/A", _format(str, objArr)), bVar, (com.fasterxml.jackson.databind.introspect.k) null);
    }

    public void reportMappingProblem(String str, Object... objArr) throws JsonMappingException {
        throw mappingException(str, objArr);
    }

    public abstract g serializerInstance(com.fasterxml.jackson.databind.introspect.a aVar, Object obj) throws JsonMappingException;

    public void setDefaultKeySerializer(g gVar) {
        if (gVar == null) {
            throw new IllegalArgumentException("Cannot pass null JsonSerializer");
        }
        this._keySerializer = gVar;
    }

    public void setNullKeySerializer(g gVar) {
        if (gVar == null) {
            throw new IllegalArgumentException("Cannot pass null JsonSerializer");
        }
        this._nullKeySerializer = gVar;
    }

    public void setNullValueSerializer(g gVar) {
        if (gVar == null) {
            throw new IllegalArgumentException("Cannot pass null JsonSerializer");
        }
        this._nullValueSerializer = gVar;
    }

    public final r bufferForValueConversion() {
        return bufferForValueConversion(null);
    }

    @Override // com.fasterxml.jackson.databind.c
    public final SerializationConfig getConfig() {
        return this._config;
    }

    public final boolean isEnabled(SerializationFeature serializationFeature) {
        return this._config.isEnabled(serializationFeature);
    }

    @Deprecated
    public JsonMappingException mappingException(Throwable th2, String str, Object... objArr) {
        return JsonMappingException.from(getGenerator(), _format(str, objArr), th2);
    }

    public <T> T reportBadDefinition(JavaType javaType, String str, Throwable th2) throws JsonMappingException {
        throw InvalidDefinitionException.from(getGenerator(), str, javaType).withCause(th2);
    }

    public void reportMappingProblem(Throwable th2, String str, Object... objArr) throws JsonMappingException {
        throw JsonMappingException.from(getGenerator(), _format(str, objArr), th2);
    }

    @Override // com.fasterxml.jackson.databind.c
    public l setAttribute(Object obj, Object obj2) {
        this._attributes = this._attributes.withPerCallAttribute(obj, obj2);
        return this;
    }

    public g findKeySerializer(Class<?> cls, BeanProperty beanProperty) throws JsonMappingException {
        return findKeySerializer(this._config.constructType(cls), beanProperty);
    }

    public void defaultSerializeDateKey(Date date, JsonGenerator jsonGenerator) throws IOException {
        if (isEnabled(SerializationFeature.WRITE_DATE_KEYS_AS_TIMESTAMPS)) {
            jsonGenerator.writeFieldName(String.valueOf(date.getTime()));
        } else {
            jsonGenerator.writeFieldName(_dateFormat().format(date));
        }
    }

    public final void defaultSerializeDateValue(Date date, JsonGenerator jsonGenerator) throws IOException {
        if (isEnabled(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)) {
            jsonGenerator.writeNumber(date.getTime());
        } else {
            jsonGenerator.writeString(_dateFormat().format(date));
        }
    }

    public <T> T reportBadDefinition(Class<?> cls, String str, Throwable th2) throws JsonMappingException {
        throw InvalidDefinitionException.from(getGenerator(), str, constructType(cls)).withCause(th2);
    }

    public g _createAndCacheUntypedSerializer(JavaType javaType) throws JsonMappingException {
        g gVar_createUntypedSerializer;
        try {
            gVar_createUntypedSerializer = _createUntypedSerializer(javaType);
        } catch (IllegalArgumentException e10) {
            reportMappingProblem(e10, com.fasterxml.jackson.databind.util.g.exceptionMessage(e10), new Object[0]);
            gVar_createUntypedSerializer = null;
        }
        if (gVar_createUntypedSerializer != null) {
            this._serializerCache.addAndResolveNonTypedSerializer(javaType, gVar_createUntypedSerializer, this);
        }
        return gVar_createUntypedSerializer;
    }

    public g findContentValueSerializer(Class<?> cls, BeanProperty beanProperty) throws JsonMappingException {
        g gVarUntypedValueSerializer = this._knownSerializers.untypedValueSerializer(cls);
        if (gVarUntypedValueSerializer == null && (gVarUntypedValueSerializer = this._serializerCache.untypedValueSerializer(cls)) == null && (gVarUntypedValueSerializer = this._serializerCache.untypedValueSerializer(this._config.constructType(cls))) == null && (gVarUntypedValueSerializer = _createAndCacheUntypedSerializer(cls)) == null) {
            return getUnknownTypeSerializer(cls);
        }
        return handleSecondaryContextualization(gVarUntypedValueSerializer, beanProperty);
    }

    public g findPrimaryPropertySerializer(Class<?> cls, BeanProperty beanProperty) throws JsonMappingException {
        g gVarUntypedValueSerializer = this._knownSerializers.untypedValueSerializer(cls);
        if (gVarUntypedValueSerializer == null && (gVarUntypedValueSerializer = this._serializerCache.untypedValueSerializer(cls)) == null && (gVarUntypedValueSerializer = this._serializerCache.untypedValueSerializer(this._config.constructType(cls))) == null && (gVarUntypedValueSerializer = _createAndCacheUntypedSerializer(cls)) == null) {
            return getUnknownTypeSerializer(cls);
        }
        return handlePrimaryContextualization(gVarUntypedValueSerializer, beanProperty);
    }

    public g findValueSerializer(JavaType javaType, BeanProperty beanProperty) throws JsonMappingException {
        if (javaType == null) {
            reportMappingProblem("Null passed for `valueType` of `findValueSerializer()`", new Object[0]);
        }
        g gVarUntypedValueSerializer = this._knownSerializers.untypedValueSerializer(javaType);
        if (gVarUntypedValueSerializer == null && (gVarUntypedValueSerializer = this._serializerCache.untypedValueSerializer(javaType)) == null && (gVarUntypedValueSerializer = _createAndCacheUntypedSerializer(javaType)) == null) {
            return getUnknownTypeSerializer(javaType.getRawClass());
        }
        return handleSecondaryContextualization(gVarUntypedValueSerializer, beanProperty);
    }

    public g findTypedValueSerializer(JavaType javaType, boolean z10, BeanProperty beanProperty) throws JsonMappingException {
        g gVarTypedValueSerializer = this._knownSerializers.typedValueSerializer(javaType);
        if (gVarTypedValueSerializer != null) {
            return gVarTypedValueSerializer;
        }
        g gVarTypedValueSerializer2 = this._serializerCache.typedValueSerializer(javaType);
        if (gVarTypedValueSerializer2 != null) {
            return gVarTypedValueSerializer2;
        }
        g gVarFindValueSerializer = findValueSerializer(javaType, beanProperty);
        com.fasterxml.jackson.databind.jsontype.f fVarCreateTypeSerializer = this._serializerFactory.createTypeSerializer(this._config, javaType);
        if (fVarCreateTypeSerializer != null) {
            gVarFindValueSerializer = new com.fasterxml.jackson.databind.ser.impl.d(fVarCreateTypeSerializer.forProperty(beanProperty), gVarFindValueSerializer);
        }
        if (z10) {
            this._serializerCache.addTypedSerializer(javaType, gVarFindValueSerializer);
        }
        return gVarFindValueSerializer;
    }

    public l(l lVar, SerializationConfig serializationConfig, com.fasterxml.jackson.databind.ser.k kVar) {
        this._unknownTypeSerializer = DEFAULT_UNKNOWN_SERIALIZER;
        this._nullValueSerializer = NullSerializer.instance;
        g gVar = DEFAULT_NULL_KEY_SERIALIZER;
        this._nullKeySerializer = gVar;
        this._serializerFactory = kVar;
        this._config = serializationConfig;
        com.fasterxml.jackson.databind.ser.j jVar = lVar._serializerCache;
        this._serializerCache = jVar;
        this._unknownTypeSerializer = lVar._unknownTypeSerializer;
        this._keySerializer = lVar._keySerializer;
        g gVar2 = lVar._nullValueSerializer;
        this._nullValueSerializer = gVar2;
        this._nullKeySerializer = lVar._nullKeySerializer;
        this._stdNullValueSerializer = gVar2 == gVar;
        this._serializationView = serializationConfig.getActiveView();
        this._attributes = serializationConfig.getAttributes();
        this._knownSerializers = jVar.getReadOnlyLookupMap();
    }

    public g findValueSerializer(Class<?> cls) throws JsonMappingException {
        g gVarUntypedValueSerializer = this._knownSerializers.untypedValueSerializer(cls);
        return (gVarUntypedValueSerializer == null && (gVarUntypedValueSerializer = this._serializerCache.untypedValueSerializer(cls)) == null && (gVarUntypedValueSerializer = this._serializerCache.untypedValueSerializer(this._config.constructType(cls))) == null && (gVarUntypedValueSerializer = _createAndCacheUntypedSerializer(cls)) == null) ? getUnknownTypeSerializer(cls) : gVarUntypedValueSerializer;
    }

    public g findValueSerializer(JavaType javaType) throws JsonMappingException {
        g gVarUntypedValueSerializer = this._knownSerializers.untypedValueSerializer(javaType);
        return (gVarUntypedValueSerializer == null && (gVarUntypedValueSerializer = this._serializerCache.untypedValueSerializer(javaType)) == null && (gVarUntypedValueSerializer = _createAndCacheUntypedSerializer(javaType)) == null) ? getUnknownTypeSerializer(javaType.getRawClass()) : gVarUntypedValueSerializer;
    }

    public l(l lVar) {
        this._unknownTypeSerializer = DEFAULT_UNKNOWN_SERIALIZER;
        this._nullValueSerializer = NullSerializer.instance;
        this._nullKeySerializer = DEFAULT_NULL_KEY_SERIALIZER;
        this._config = null;
        this._serializationView = null;
        this._serializerFactory = null;
        this._knownSerializers = null;
        this._serializerCache = new com.fasterxml.jackson.databind.ser.j();
        this._unknownTypeSerializer = lVar._unknownTypeSerializer;
        this._keySerializer = lVar._keySerializer;
        this._nullValueSerializer = lVar._nullValueSerializer;
        this._nullKeySerializer = lVar._nullKeySerializer;
        this._stdNullValueSerializer = lVar._stdNullValueSerializer;
    }
}
