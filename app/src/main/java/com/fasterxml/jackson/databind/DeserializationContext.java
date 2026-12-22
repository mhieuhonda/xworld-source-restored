package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.annotation.b0;
import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.StreamReadCapability;
import com.fasterxml.jackson.databind.cfg.CoercionAction;
import com.fasterxml.jackson.databind.cfg.CoercionInputShape;
import com.fasterxml.jackson.databind.cfg.ContextAttributes;
import com.fasterxml.jackson.databind.deser.DeserializerCache;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.deser.impl.ObjectIdReader;
import com.fasterxml.jackson.databind.deser.impl.TypeWrappedDeserializer;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.fasterxml.jackson.databind.exc.InvalidTypeIdException;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException;
import com.fasterxml.jackson.databind.exc.ValueInstantiationException;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.type.LogicalType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.n;
import com.fasterxml.jackson.databind.util.r;
import java.io.IOException;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DeserializationContext extends c implements Serializable {
    private static final long serialVersionUID = 1;
    protected transient com.fasterxml.jackson.databind.util.b _arrayBuilders;
    protected transient ContextAttributes _attributes;
    protected final DeserializerCache _cache;
    protected final DeserializationConfig _config;
    protected com.fasterxml.jackson.databind.util.k _currentType;
    protected transient DateFormat _dateFormat;
    protected final com.fasterxml.jackson.databind.deser.f _factory;
    protected final int _featureFlags;
    protected final InjectableValues _injectableValues;
    protected transient n _objectBuffer;
    protected transient JsonParser _parser;
    protected final com.fasterxml.jackson.core.util.f _readCapabilities;
    protected final Class<?> _view;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f18025a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f18025a = iArr;
            try {
                iArr[JsonToken.START_OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18025a[JsonToken.END_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18025a[JsonToken.FIELD_NAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18025a[JsonToken.START_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18025a[JsonToken.END_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18025a[JsonToken.VALUE_FALSE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f18025a[JsonToken.VALUE_TRUE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f18025a[JsonToken.VALUE_EMBEDDED_OBJECT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f18025a[JsonToken.VALUE_NUMBER_FLOAT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f18025a[JsonToken.VALUE_NUMBER_INT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f18025a[JsonToken.VALUE_STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f18025a[JsonToken.VALUE_NULL.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f18025a[JsonToken.NOT_AVAILABLE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public DeserializationContext(com.fasterxml.jackson.databind.deser.f fVar) {
        this(fVar, (DeserializerCache) null);
    }

    private com.fasterxml.jackson.databind.node.d _treeAsTokens(e eVar) throws IOException {
        JsonParser jsonParser = this._parser;
        com.fasterxml.jackson.databind.node.d dVar = new com.fasterxml.jackson.databind.node.d(eVar, jsonParser == null ? null : jsonParser.getCodec());
        dVar.nextToken();
        return dVar;
    }

    public DateFormat _getDateFormat() {
        DateFormat dateFormat = this._dateFormat;
        if (dateFormat != null) {
            return dateFormat;
        }
        DateFormat dateFormat2 = (DateFormat) this._config.getDateFormat().clone();
        this._dateFormat = dateFormat2;
        return dateFormat2;
    }

    public boolean _isCompatible(Class<?> cls, Object obj) {
        if (obj == null || cls.isInstance(obj)) {
            return true;
        }
        return cls.isPrimitive() && com.fasterxml.jackson.databind.util.g.wrapperType(cls).isInstance(obj);
    }

    public String _shapeForToken(JsonToken jsonToken) {
        if (jsonToken == null) {
            return "<end of input>";
        }
        switch (a.f18025a[jsonToken.ordinal()]) {
            case 1:
            case 2:
            case 3:
                return "Object value";
            case 4:
            case 5:
                return "Array value";
            case 6:
            case 7:
                return "Boolean value";
            case 8:
                return "Embedded Object";
            case 9:
                return "Floating-point value";
            case 10:
                return "Integer value";
            case 11:
                return "String value";
            case 12:
                return "Null value";
            default:
                return "[Unavailable value]";
        }
    }

    public r bufferAsCopyOfValue(JsonParser jsonParser) throws IOException {
        r rVarBufferForInputBuffering = bufferForInputBuffering(jsonParser);
        rVarBufferForInputBuffering.copyCurrentStructure(jsonParser);
        return rVarBufferForInputBuffering;
    }

    public r bufferForInputBuffering(JsonParser jsonParser) {
        return new r(jsonParser, this);
    }

    @Override // com.fasterxml.jackson.databind.c
    public final boolean canOverrideAccessModifiers() {
        return this._config.canOverrideAccessModifiers();
    }

    public abstract void checkUnresolvedObjectId() throws UnresolvedForwardReference;

    public Calendar constructCalendar(Date date) {
        Calendar calendar = Calendar.getInstance(getTimeZone());
        calendar.setTime(date);
        return calendar;
    }

    @Override // com.fasterxml.jackson.databind.c
    public JavaType constructSpecializedType(JavaType javaType, Class<?> cls) throws IllegalArgumentException {
        return javaType.hasRawClass(cls) ? javaType : getConfig().getTypeFactory().constructSpecializedType(javaType, cls, false);
    }

    public final JavaType constructType(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        return this._config.constructType(cls);
    }

    public abstract d deserializerInstance(com.fasterxml.jackson.databind.introspect.a aVar, Object obj) throws JsonMappingException;

    @Deprecated
    public JsonMappingException endOfInputException(Class<?> cls) {
        return MismatchedInputException.from(this._parser, cls, "Unexpected end-of-input when trying to deserialize a " + cls.getName());
    }

    public String extractScalarFromObject(JsonParser jsonParser, d dVar, Class<?> cls) throws IOException {
        return (String) handleUnexpectedToken(cls, jsonParser);
    }

    public Class<?> findClass(String str) throws ClassNotFoundException {
        return getTypeFactory().findClass(str);
    }

    public CoercionAction findCoercionAction(LogicalType logicalType, Class<?> cls, CoercionInputShape coercionInputShape) {
        return this._config.findCoercionAction(logicalType, cls, coercionInputShape);
    }

    public CoercionAction findCoercionFromBlankString(LogicalType logicalType, Class<?> cls, CoercionAction coercionAction) {
        return this._config.findCoercionFromBlankString(logicalType, cls, coercionAction);
    }

    public final d findContextualValueDeserializer(JavaType javaType, BeanProperty beanProperty) throws JsonMappingException {
        d dVarFindValueDeserializer = this._cache.findValueDeserializer(this, this._factory, javaType);
        return dVarFindValueDeserializer != null ? handleSecondaryContextualization(dVarFindValueDeserializer, beanProperty, javaType) : dVarFindValueDeserializer;
    }

    public final Object findInjectableValue(Object obj, BeanProperty beanProperty, Object obj2) throws JsonMappingException {
        InjectableValues injectableValues = this._injectableValues;
        return injectableValues == null ? reportBadDefinition(com.fasterxml.jackson.databind.util.g.classOf(obj), String.format("No 'injectableValues' configured, cannot inject value with id [%s]", obj)) : injectableValues.findInjectableValue(obj, this, beanProperty, obj2);
    }

    public final h findKeyDeserializer(JavaType javaType, BeanProperty beanProperty) throws JsonMappingException {
        try {
            return this._cache.findKeyDeserializer(this, this._factory, javaType);
        } catch (IllegalArgumentException e10) {
            reportBadDefinition(javaType, com.fasterxml.jackson.databind.util.g.exceptionMessage(e10));
            return null;
        }
    }

    public final d findNonContextualValueDeserializer(JavaType javaType) throws JsonMappingException {
        return this._cache.findValueDeserializer(this, this._factory, javaType);
    }

    public abstract com.fasterxml.jackson.databind.deser.impl.h findObjectId(Object obj, ObjectIdGenerator<?> objectIdGenerator, b0 b0Var);

    public final d findRootValueDeserializer(JavaType javaType) throws JsonMappingException {
        d dVarFindValueDeserializer = this._cache.findValueDeserializer(this, this._factory, javaType);
        if (dVarFindValueDeserializer == null) {
            return null;
        }
        d dVarHandleSecondaryContextualization = handleSecondaryContextualization(dVarFindValueDeserializer, null, javaType);
        com.fasterxml.jackson.databind.jsontype.b bVarFindTypeDeserializer = this._factory.findTypeDeserializer(this._config, javaType);
        return bVarFindTypeDeserializer != null ? new TypeWrappedDeserializer(bVarFindTypeDeserializer.forProperty(null), dVarHandleSecondaryContextualization) : dVarHandleSecondaryContextualization;
    }

    @Override // com.fasterxml.jackson.databind.c
    public final Class<?> getActiveView() {
        return this._view;
    }

    @Override // com.fasterxml.jackson.databind.c
    public final AnnotationIntrospector getAnnotationIntrospector() {
        return this._config.getAnnotationIntrospector();
    }

    public final com.fasterxml.jackson.databind.util.b getArrayBuilders() {
        if (this._arrayBuilders == null) {
            this._arrayBuilders = new com.fasterxml.jackson.databind.util.b();
        }
        return this._arrayBuilders;
    }

    @Override // com.fasterxml.jackson.databind.c
    public Object getAttribute(Object obj) {
        return this._attributes.getAttribute(obj);
    }

    public final Base64Variant getBase64Variant() {
        return this._config.getBase64Variant();
    }

    public JavaType getContextualType() {
        com.fasterxml.jackson.databind.util.k kVar = this._currentType;
        if (kVar == null) {
            return null;
        }
        return (JavaType) kVar.value();
    }

    @Deprecated
    public DateFormat getDateFormat() {
        return _getDateFormat();
    }

    @Override // com.fasterxml.jackson.databind.c
    public final JsonFormat.Value getDefaultPropertyFormat(Class<?> cls) {
        return this._config.getDefaultPropertyFormat(cls);
    }

    public final int getDeserializationFeatures() {
        return this._featureFlags;
    }

    public com.fasterxml.jackson.databind.deser.f getFactory() {
        return this._factory;
    }

    @Override // com.fasterxml.jackson.databind.c
    public Locale getLocale() {
        return this._config.getLocale();
    }

    public final JsonNodeFactory getNodeFactory() {
        return this._config.getNodeFactory();
    }

    public final JsonParser getParser() {
        return this._parser;
    }

    @Override // com.fasterxml.jackson.databind.c
    public TimeZone getTimeZone() {
        return this._config.getTimeZone();
    }

    @Override // com.fasterxml.jackson.databind.c
    public final TypeFactory getTypeFactory() {
        return this._config.getTypeFactory();
    }

    public void handleBadMerge(d dVar) throws JsonMappingException {
        if (isEnabled(MapperFeature.IGNORE_MERGE_FOR_UNMERGEABLE)) {
            return;
        }
        JavaType javaTypeConstructType = constructType(dVar.handledType());
        throw InvalidDefinitionException.from(getParser(), String.format("Invalid configuration: values of type %s cannot be merged", com.fasterxml.jackson.databind.util.g.getTypeDescription(javaTypeConstructType)), javaTypeConstructType);
    }

    public Object handleInstantiationProblem(Class<?> cls, Object obj, Throwable th2) throws IOException {
        for (com.fasterxml.jackson.databind.util.k problemHandlers = this._config.getProblemHandlers(); problemHandlers != null; problemHandlers = problemHandlers.next()) {
            Object objHandleInstantiationProblem = ((com.fasterxml.jackson.databind.deser.e) problemHandlers.value()).handleInstantiationProblem(this, cls, obj, th2);
            if (objHandleInstantiationProblem != com.fasterxml.jackson.databind.deser.e.NOT_HANDLED) {
                if (_isCompatible(cls, objHandleInstantiationProblem)) {
                    return objHandleInstantiationProblem;
                }
                reportBadDefinition(constructType(cls), String.format("DeserializationProblemHandler.handleInstantiationProblem() for type %s returned value of type %s", com.fasterxml.jackson.databind.util.g.getClassDescription(cls), com.fasterxml.jackson.databind.util.g.classNameOf(objHandleInstantiationProblem)));
            }
        }
        com.fasterxml.jackson.databind.util.g.throwIfIOE(th2);
        if (!isEnabled(DeserializationFeature.WRAP_EXCEPTIONS)) {
            com.fasterxml.jackson.databind.util.g.throwIfRTE(th2);
        }
        throw instantiationException(cls, th2);
    }

    public Object handleMissingInstantiator(Class<?> cls, ValueInstantiator valueInstantiator, JsonParser jsonParser, String str, Object... objArr) throws IOException {
        if (jsonParser == null) {
            jsonParser = getParser();
        }
        JsonParser jsonParser2 = jsonParser;
        String str_format = _format(str, objArr);
        com.fasterxml.jackson.databind.util.k problemHandlers = this._config.getProblemHandlers();
        while (problemHandlers != null) {
            Class<?> cls2 = cls;
            ValueInstantiator valueInstantiator2 = valueInstantiator;
            Object objHandleMissingInstantiator = ((com.fasterxml.jackson.databind.deser.e) problemHandlers.value()).handleMissingInstantiator(this, cls2, valueInstantiator2, jsonParser2, str_format);
            if (objHandleMissingInstantiator != com.fasterxml.jackson.databind.deser.e.NOT_HANDLED) {
                if (_isCompatible(cls2, objHandleMissingInstantiator)) {
                    return objHandleMissingInstantiator;
                }
                reportBadDefinition(constructType(cls2), String.format("DeserializationProblemHandler.handleMissingInstantiator() for type %s returned value of type %s", com.fasterxml.jackson.databind.util.g.getClassDescription(cls2), com.fasterxml.jackson.databind.util.g.getClassDescription(objHandleMissingInstantiator)));
            }
            problemHandlers = problemHandlers.next();
            cls = cls2;
            valueInstantiator = valueInstantiator2;
        }
        Class<?> cls3 = cls;
        ValueInstantiator valueInstantiator3 = valueInstantiator;
        return valueInstantiator3 == null ? reportBadDefinition(cls3, String.format("Cannot construct instance of %s: %s", com.fasterxml.jackson.databind.util.g.nameOf(cls3), str_format)) : !valueInstantiator3.canInstantiate() ? reportBadDefinition(cls3, String.format("Cannot construct instance of %s (no Creators, like default constructor, exist): %s", com.fasterxml.jackson.databind.util.g.nameOf(cls3), str_format)) : reportInputMismatch(cls3, String.format("Cannot construct instance of %s (although at least one Creator exists): %s", com.fasterxml.jackson.databind.util.g.nameOf(cls3), str_format), new Object[0]);
    }

    public JavaType handleMissingTypeId(JavaType javaType, com.fasterxml.jackson.databind.jsontype.c cVar, String str) throws IOException {
        for (com.fasterxml.jackson.databind.util.k problemHandlers = this._config.getProblemHandlers(); problemHandlers != null; problemHandlers = problemHandlers.next()) {
            JavaType javaTypeHandleMissingTypeId = ((com.fasterxml.jackson.databind.deser.e) problemHandlers.value()).handleMissingTypeId(this, javaType, cVar, str);
            if (javaTypeHandleMissingTypeId != null) {
                if (javaTypeHandleMissingTypeId.hasRawClass(Void.class)) {
                    return null;
                }
                if (javaTypeHandleMissingTypeId.isTypeOrSubTypeOf(javaType.getRawClass())) {
                    return javaTypeHandleMissingTypeId;
                }
                throw invalidTypeIdException(javaType, null, "problem handler tried to resolve into non-subtype: " + com.fasterxml.jackson.databind.util.g.getTypeDescription(javaTypeHandleMissingTypeId));
            }
        }
        throw missingTypeIdException(javaType, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d handlePrimaryContextualization(d dVar, BeanProperty beanProperty, JavaType javaType) throws JsonMappingException {
        if (!(dVar instanceof com.fasterxml.jackson.databind.deser.c)) {
            return dVar;
        }
        this._currentType = new com.fasterxml.jackson.databind.util.k(javaType, this._currentType);
        try {
            return ((com.fasterxml.jackson.databind.deser.c) dVar).createContextual(this, beanProperty);
        } finally {
            this._currentType = this._currentType.next();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d handleSecondaryContextualization(d dVar, BeanProperty beanProperty, JavaType javaType) throws JsonMappingException {
        if (!(dVar instanceof com.fasterxml.jackson.databind.deser.c)) {
            return dVar;
        }
        this._currentType = new com.fasterxml.jackson.databind.util.k(javaType, this._currentType);
        try {
            return ((com.fasterxml.jackson.databind.deser.c) dVar).createContextual(this, beanProperty);
        } finally {
            this._currentType = this._currentType.next();
        }
    }

    public Object handleUnexpectedToken(Class<?> cls, JsonParser jsonParser) throws IOException {
        return handleUnexpectedToken(constructType(cls), jsonParser.currentToken(), jsonParser, (String) null, new Object[0]);
    }

    public boolean handleUnknownProperty(JsonParser jsonParser, d dVar, Object obj, String str) throws IOException {
        com.fasterxml.jackson.databind.util.k problemHandlers = this._config.getProblemHandlers();
        while (problemHandlers != null) {
            JsonParser jsonParser2 = jsonParser;
            d dVar2 = dVar;
            Object obj2 = obj;
            String str2 = str;
            if (((com.fasterxml.jackson.databind.deser.e) problemHandlers.value()).handleUnknownProperty(this, jsonParser2, dVar2, obj2, str2)) {
                return true;
            }
            problemHandlers = problemHandlers.next();
            jsonParser = jsonParser2;
            dVar = dVar2;
            obj = obj2;
            str = str2;
        }
        JsonParser jsonParser3 = jsonParser;
        d dVar3 = dVar;
        Object obj3 = obj;
        String str3 = str;
        if (isEnabled(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)) {
            throw UnrecognizedPropertyException.from(this._parser, obj3, str3, dVar3 == null ? null : dVar3.getKnownPropertyNames());
        }
        jsonParser3.skipChildren();
        return true;
    }

    public JavaType handleUnknownTypeId(JavaType javaType, String str, com.fasterxml.jackson.databind.jsontype.c cVar, String str2) throws IOException {
        com.fasterxml.jackson.databind.util.k problemHandlers = this._config.getProblemHandlers();
        while (problemHandlers != null) {
            JavaType javaType2 = javaType;
            String str3 = str;
            com.fasterxml.jackson.databind.jsontype.c cVar2 = cVar;
            String str4 = str2;
            JavaType javaTypeHandleUnknownTypeId = ((com.fasterxml.jackson.databind.deser.e) problemHandlers.value()).handleUnknownTypeId(this, javaType2, str3, cVar2, str4);
            if (javaTypeHandleUnknownTypeId != null) {
                if (javaTypeHandleUnknownTypeId.hasRawClass(Void.class)) {
                    return null;
                }
                if (javaTypeHandleUnknownTypeId.isTypeOrSubTypeOf(javaType2.getRawClass())) {
                    return javaTypeHandleUnknownTypeId;
                }
                throw invalidTypeIdException(javaType2, str3, "problem handler tried to resolve into non-subtype: " + com.fasterxml.jackson.databind.util.g.getTypeDescription(javaTypeHandleUnknownTypeId));
            }
            problemHandlers = problemHandlers.next();
            javaType = javaType2;
            str = str3;
            cVar = cVar2;
            str2 = str4;
        }
        JavaType javaType3 = javaType;
        String str5 = str;
        String str6 = str2;
        if (isEnabled(DeserializationFeature.FAIL_ON_INVALID_SUBTYPE)) {
            throw invalidTypeIdException(javaType3, str5, str6);
        }
        return null;
    }

    public Object handleWeirdKey(Class<?> cls, String str, String str2, Object... objArr) throws IOException {
        String str_format = _format(str2, objArr);
        for (com.fasterxml.jackson.databind.util.k problemHandlers = this._config.getProblemHandlers(); problemHandlers != null; problemHandlers = problemHandlers.next()) {
            Object objHandleWeirdKey = ((com.fasterxml.jackson.databind.deser.e) problemHandlers.value()).handleWeirdKey(this, cls, str, str_format);
            if (objHandleWeirdKey != com.fasterxml.jackson.databind.deser.e.NOT_HANDLED) {
                if (objHandleWeirdKey == null || cls.isInstance(objHandleWeirdKey)) {
                    return objHandleWeirdKey;
                }
                throw weirdStringException(str, cls, String.format("DeserializationProblemHandler.handleWeirdStringValue() for type %s returned value of type %s", com.fasterxml.jackson.databind.util.g.getClassDescription(cls), com.fasterxml.jackson.databind.util.g.getClassDescription(objHandleWeirdKey)));
            }
        }
        throw weirdKeyException(cls, str, str_format);
    }

    public Object handleWeirdNativeValue(JavaType javaType, Object obj, JsonParser jsonParser) throws IOException {
        Class<?> rawClass = javaType.getRawClass();
        for (com.fasterxml.jackson.databind.util.k problemHandlers = this._config.getProblemHandlers(); problemHandlers != null; problemHandlers = problemHandlers.next()) {
            Object objHandleWeirdNativeValue = ((com.fasterxml.jackson.databind.deser.e) problemHandlers.value()).handleWeirdNativeValue(this, javaType, obj, jsonParser);
            if (objHandleWeirdNativeValue != com.fasterxml.jackson.databind.deser.e.NOT_HANDLED) {
                if (objHandleWeirdNativeValue == null || rawClass.isInstance(objHandleWeirdNativeValue)) {
                    return objHandleWeirdNativeValue;
                }
                throw JsonMappingException.from(jsonParser, _format("DeserializationProblemHandler.handleWeirdNativeValue() for type %s returned value of type %s", com.fasterxml.jackson.databind.util.g.getClassDescription(javaType), com.fasterxml.jackson.databind.util.g.getClassDescription(objHandleWeirdNativeValue)));
            }
        }
        throw weirdNativeValueException(obj, rawClass);
    }

    public Object handleWeirdNumberValue(Class<?> cls, Number number, String str, Object... objArr) throws IOException {
        String str_format = _format(str, objArr);
        for (com.fasterxml.jackson.databind.util.k problemHandlers = this._config.getProblemHandlers(); problemHandlers != null; problemHandlers = problemHandlers.next()) {
            Object objHandleWeirdNumberValue = ((com.fasterxml.jackson.databind.deser.e) problemHandlers.value()).handleWeirdNumberValue(this, cls, number, str_format);
            if (objHandleWeirdNumberValue != com.fasterxml.jackson.databind.deser.e.NOT_HANDLED) {
                if (_isCompatible(cls, objHandleWeirdNumberValue)) {
                    return objHandleWeirdNumberValue;
                }
                throw weirdNumberException(number, cls, _format("DeserializationProblemHandler.handleWeirdNumberValue() for type %s returned value of type %s", com.fasterxml.jackson.databind.util.g.getClassDescription(cls), com.fasterxml.jackson.databind.util.g.getClassDescription(objHandleWeirdNumberValue)));
            }
        }
        throw weirdNumberException(number, cls, str_format);
    }

    public Object handleWeirdStringValue(Class<?> cls, String str, String str2, Object... objArr) throws IOException {
        String str_format = _format(str2, objArr);
        for (com.fasterxml.jackson.databind.util.k problemHandlers = this._config.getProblemHandlers(); problemHandlers != null; problemHandlers = problemHandlers.next()) {
            Object objHandleWeirdStringValue = ((com.fasterxml.jackson.databind.deser.e) problemHandlers.value()).handleWeirdStringValue(this, cls, str, str_format);
            if (objHandleWeirdStringValue != com.fasterxml.jackson.databind.deser.e.NOT_HANDLED) {
                if (_isCompatible(cls, objHandleWeirdStringValue)) {
                    return objHandleWeirdStringValue;
                }
                throw weirdStringException(str, cls, String.format("DeserializationProblemHandler.handleWeirdStringValue() for type %s returned value of type %s", com.fasterxml.jackson.databind.util.g.getClassDescription(cls), com.fasterxml.jackson.databind.util.g.getClassDescription(objHandleWeirdStringValue)));
            }
        }
        throw weirdStringException(str, cls, str_format);
    }

    public final boolean hasDeserializationFeatures(int i10) {
        return (this._featureFlags & i10) == i10;
    }

    public final boolean hasSomeOfFeatures(int i10) {
        return (i10 & this._featureFlags) != 0;
    }

    public boolean hasValueDeserializerFor(JavaType javaType, AtomicReference<Throwable> atomicReference) {
        try {
            return this._cache.hasValueDeserializerFor(this, this._factory, javaType);
        } catch (DatabindException e10) {
            if (atomicReference == null) {
                return false;
            }
            atomicReference.set(e10);
            return false;
        } catch (RuntimeException e11) {
            if (atomicReference == null) {
                throw e11;
            }
            atomicReference.set(e11);
            return false;
        }
    }

    public JsonMappingException instantiationException(Class<?> cls, Throwable th2) {
        String strExceptionMessage;
        if (th2 == null) {
            strExceptionMessage = "N/A";
        } else {
            strExceptionMessage = com.fasterxml.jackson.databind.util.g.exceptionMessage(th2);
            if (strExceptionMessage == null) {
                strExceptionMessage = com.fasterxml.jackson.databind.util.g.nameOf(th2.getClass());
            }
        }
        return ValueInstantiationException.from(this._parser, String.format("Cannot construct instance of %s, problem: %s", com.fasterxml.jackson.databind.util.g.nameOf(cls), strExceptionMessage), constructType(cls), th2);
    }

    @Override // com.fasterxml.jackson.databind.c
    public JsonMappingException invalidTypeIdException(JavaType javaType, String str, String str2) {
        return InvalidTypeIdException.from(this._parser, _colonConcat(String.format("Could not resolve type id '%s' as a subtype of %s", str, com.fasterxml.jackson.databind.util.g.getTypeDescription(javaType)), str2), javaType, str);
    }

    @Override // com.fasterxml.jackson.databind.c
    public final boolean isEnabled(MapperFeature mapperFeature) {
        return this._config.isEnabled(mapperFeature);
    }

    public abstract h keyDeserializerInstance(com.fasterxml.jackson.databind.introspect.a aVar, Object obj) throws JsonMappingException;

    public final n leaseObjectBuffer() {
        n nVar = this._objectBuffer;
        if (nVar == null) {
            return new n();
        }
        this._objectBuffer = null;
        return nVar;
    }

    @Deprecated
    public JsonMappingException mappingException(String str) {
        return JsonMappingException.from(getParser(), str);
    }

    public JsonMappingException missingTypeIdException(JavaType javaType, String str) {
        return InvalidTypeIdException.from(this._parser, _colonConcat(String.format("Could not resolve subtype of %s", javaType), str), javaType, null);
    }

    public Date parseDate(String str) throws IllegalArgumentException {
        try {
            return _getDateFormat().parse(str);
        } catch (ParseException e10) {
            throw new IllegalArgumentException(String.format("Failed to parse Date value '%s': %s", str, com.fasterxml.jackson.databind.util.g.exceptionMessage(e10)));
        }
    }

    public <T> T readPropertyValue(JsonParser jsonParser, BeanProperty beanProperty, Class<T> cls) throws IOException {
        return (T) readPropertyValue(jsonParser, beanProperty, getTypeFactory().constructType(cls));
    }

    public e readTree(JsonParser jsonParser) throws IOException {
        JsonToken jsonTokenCurrentToken = jsonParser.currentToken();
        return (jsonTokenCurrentToken == null && (jsonTokenCurrentToken = jsonParser.nextToken()) == null) ? getNodeFactory().missingNode() : jsonTokenCurrentToken == JsonToken.VALUE_NULL ? getNodeFactory().nullNode() : (e) findRootValueDeserializer(this._config.constructType(e.class)).deserialize(jsonParser, this);
    }

    public <T> T readTreeAsValue(e eVar, Class<T> cls) throws IOException {
        if (eVar == null) {
            return null;
        }
        com.fasterxml.jackson.databind.node.d dVar_treeAsTokens = _treeAsTokens(eVar);
        try {
            T t10 = (T) readValue(dVar_treeAsTokens, cls);
            if (dVar_treeAsTokens != null) {
                dVar_treeAsTokens.close();
            }
            return t10;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                if (dVar_treeAsTokens != null) {
                    try {
                        dVar_treeAsTokens.close();
                    } catch (Throwable th4) {
                        th2.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        }
    }

    public <T> T readValue(JsonParser jsonParser, Class<T> cls) throws IOException {
        return (T) readValue(jsonParser, getTypeFactory().constructType(cls));
    }

    public <T> T reportBadCoercion(d dVar, Class<?> cls, Object obj, String str, Object... objArr) throws JsonMappingException {
        throw InvalidFormatException.from(getParser(), _format(str, objArr), obj, cls);
    }

    @Override // com.fasterxml.jackson.databind.c
    public <T> T reportBadDefinition(JavaType javaType, String str) throws JsonMappingException {
        throw InvalidDefinitionException.from(this._parser, str, javaType);
    }

    @Deprecated
    public <T> T reportBadMerge(d dVar) throws JsonMappingException {
        handleBadMerge(dVar);
        return null;
    }

    public <T> T reportBadPropertyDefinition(b bVar, com.fasterxml.jackson.databind.introspect.k kVar, String str, Object... objArr) throws JsonMappingException {
        throw InvalidDefinitionException.from(this._parser, String.format("Invalid definition for property %s (of type %s): %s", com.fasterxml.jackson.databind.util.g.nameOf(kVar), com.fasterxml.jackson.databind.util.g.nameOf(bVar.getBeanClass()), _format(str, objArr)), bVar, kVar);
    }

    public <T> T reportBadTypeDefinition(b bVar, String str, Object... objArr) throws JsonMappingException {
        throw InvalidDefinitionException.from(this._parser, String.format("Invalid type definition for type %s: %s", com.fasterxml.jackson.databind.util.g.nameOf(bVar.getBeanClass()), _format(str, objArr)), bVar, (com.fasterxml.jackson.databind.introspect.k) null);
    }

    public <T> T reportInputMismatch(d dVar, String str, Object... objArr) throws JsonMappingException {
        throw MismatchedInputException.from(getParser(), dVar.handledType(), _format(str, objArr));
    }

    @Deprecated
    public void reportMappingException(String str, Object... objArr) throws JsonMappingException {
        throw JsonMappingException.from(getParser(), _format(str, objArr));
    }

    @Deprecated
    public void reportMissingContent(String str, Object... objArr) throws JsonMappingException {
        throw MismatchedInputException.from(getParser(), (JavaType) null, "No content to map due to end-of-input");
    }

    public <T> T reportPropertyInputMismatch(Class<?> cls, String str, String str2, Object... objArr) throws JsonMappingException {
        MismatchedInputException mismatchedInputExceptionFrom = MismatchedInputException.from(getParser(), cls, _format(str2, objArr));
        if (str == null) {
            throw mismatchedInputExceptionFrom;
        }
        mismatchedInputExceptionFrom.prependPath(cls, str);
        throw mismatchedInputExceptionFrom;
    }

    public <T> T reportTrailingTokens(Class<?> cls, JsonParser jsonParser, JsonToken jsonToken) throws JsonMappingException {
        throw MismatchedInputException.from(jsonParser, cls, String.format("Trailing token (of type %s) found after value (bound as %s): not allowed as per `DeserializationFeature.FAIL_ON_TRAILING_TOKENS`", jsonToken, com.fasterxml.jackson.databind.util.g.nameOf(cls)));
    }

    @Deprecated
    public void reportUnknownProperty(Object obj, String str, d dVar) throws JsonMappingException {
        if (isEnabled(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)) {
            throw UnrecognizedPropertyException.from(this._parser, obj, str, dVar == null ? null : dVar.getKnownPropertyNames());
        }
    }

    public <T> T reportUnresolvedObjectId(ObjectIdReader objectIdReader, Object obj) throws JsonMappingException {
        return (T) reportInputMismatch(objectIdReader.idProperty, String.format("No Object Id found for an instance of %s, to assign to property '%s'", com.fasterxml.jackson.databind.util.g.classNameOf(obj), objectIdReader.propertyName), new Object[0]);
    }

    public void reportWrongTokenException(d dVar, JsonToken jsonToken, String str, Object... objArr) throws JsonMappingException {
        throw wrongTokenException(getParser(), dVar.handledType(), jsonToken, _format(str, objArr));
    }

    public final void returnObjectBuffer(n nVar) {
        if (this._objectBuffer == null || nVar.initialCapacity() >= this._objectBuffer.initialCapacity()) {
            this._objectBuffer = nVar;
        }
    }

    @Deprecated
    public JsonMappingException unknownTypeException(JavaType javaType, String str, String str2) {
        return MismatchedInputException.from(this._parser, javaType, _colonConcat(String.format("Could not resolve type id '%s' into a subtype of %s", str, com.fasterxml.jackson.databind.util.g.getTypeDescription(javaType)), str2));
    }

    public JsonMappingException weirdKeyException(Class<?> cls, String str, String str2) {
        return InvalidFormatException.from(this._parser, String.format("Cannot deserialize Map key of type %s from String %s: %s", com.fasterxml.jackson.databind.util.g.nameOf(cls), _quotedString(str), str2), str, cls);
    }

    public JsonMappingException weirdNativeValueException(Object obj, Class<?> cls) {
        return InvalidFormatException.from(this._parser, String.format("Cannot deserialize value of type %s from native value (`JsonToken.VALUE_EMBEDDED_OBJECT`) of type %s: incompatible types", com.fasterxml.jackson.databind.util.g.nameOf(cls), com.fasterxml.jackson.databind.util.g.classNameOf(obj)), obj, cls);
    }

    public JsonMappingException weirdNumberException(Number number, Class<?> cls, String str) {
        return InvalidFormatException.from(this._parser, String.format("Cannot deserialize value of type %s from number %s: %s", com.fasterxml.jackson.databind.util.g.nameOf(cls), String.valueOf(number), str), number, cls);
    }

    public JsonMappingException weirdStringException(String str, Class<?> cls, String str2) {
        return InvalidFormatException.from(this._parser, String.format("Cannot deserialize value of type %s from String %s: %s", com.fasterxml.jackson.databind.util.g.nameOf(cls), _quotedString(str), str2), str, cls);
    }

    public JsonMappingException wrongTokenException(JsonParser jsonParser, JavaType javaType, JsonToken jsonToken, String str) {
        return MismatchedInputException.from(jsonParser, javaType, _colonConcat(String.format("Unexpected token (%s), expected %s", jsonParser.currentToken(), jsonToken), str));
    }

    public DeserializationContext(com.fasterxml.jackson.databind.deser.f fVar, DeserializerCache deserializerCache) {
        if (fVar == null) {
            throw new NullPointerException("Cannot pass null DeserializerFactory");
        }
        this._factory = fVar;
        this._cache = deserializerCache == null ? new DeserializerCache() : deserializerCache;
        this._featureFlags = 0;
        this._readCapabilities = null;
        this._config = null;
        this._injectableValues = null;
        this._view = null;
        this._attributes = null;
    }

    public final r bufferForInputBuffering() {
        return bufferForInputBuffering(getParser());
    }

    @Override // com.fasterxml.jackson.databind.c
    public DeserializationConfig getConfig() {
        return this._config;
    }

    public Object handleUnexpectedToken(Class<?> cls, JsonToken jsonToken, JsonParser jsonParser, String str, Object... objArr) throws IOException {
        return handleUnexpectedToken(constructType(cls), jsonToken, jsonParser, str, objArr);
    }

    public final boolean isEnabled(DeserializationFeature deserializationFeature) {
        return (deserializationFeature.getMask() & this._featureFlags) != 0;
    }

    @Deprecated
    public JsonMappingException mappingException(String str, Object... objArr) {
        return JsonMappingException.from(getParser(), _format(str, objArr));
    }

    public <T> T readPropertyValue(JsonParser jsonParser, BeanProperty beanProperty, JavaType javaType) throws IOException {
        d dVarFindContextualValueDeserializer = findContextualValueDeserializer(javaType, beanProperty);
        return dVarFindContextualValueDeserializer == null ? (T) reportBadDefinition(javaType, String.format("Could not find JsonDeserializer for type %s (via property %s)", com.fasterxml.jackson.databind.util.g.getTypeDescription(javaType), com.fasterxml.jackson.databind.util.g.nameOf(beanProperty))) : (T) dVarFindContextualValueDeserializer.deserialize(jsonParser, this);
    }

    public <T> T readValue(JsonParser jsonParser, JavaType javaType) throws IOException {
        d dVarFindRootValueDeserializer = findRootValueDeserializer(javaType);
        if (dVarFindRootValueDeserializer != null) {
            return (T) dVarFindRootValueDeserializer.deserialize(jsonParser, this);
        }
        return (T) reportBadDefinition(javaType, "Could not find JsonDeserializer for type " + com.fasterxml.jackson.databind.util.g.getTypeDescription(javaType));
    }

    @Override // com.fasterxml.jackson.databind.c
    public DeserializationContext setAttribute(Object obj, Object obj2) {
        this._attributes = this._attributes.withPerCallAttribute(obj, obj2);
        return this;
    }

    public Object handleUnexpectedToken(JavaType javaType, JsonParser jsonParser) throws IOException {
        return handleUnexpectedToken(javaType, jsonParser.currentToken(), jsonParser, (String) null, new Object[0]);
    }

    public final boolean isEnabled(StreamReadCapability streamReadCapability) {
        return this._readCapabilities.isEnabled(streamReadCapability);
    }

    @Deprecated
    public JsonMappingException mappingException(Class<?> cls) {
        return mappingException(cls, this._parser.currentToken());
    }

    public <T> T reportInputMismatch(Class<?> cls, String str, Object... objArr) throws JsonMappingException {
        throw MismatchedInputException.from(getParser(), cls, _format(str, objArr));
    }

    public void reportWrongTokenException(JavaType javaType, JsonToken jsonToken, String str, Object... objArr) throws JsonMappingException {
        throw wrongTokenException(getParser(), javaType, jsonToken, _format(str, objArr));
    }

    public Object handleUnexpectedToken(JavaType javaType, JsonToken jsonToken, JsonParser jsonParser, String str, Object... objArr) throws IOException {
        String str_format = _format(str, objArr);
        com.fasterxml.jackson.databind.util.k problemHandlers = this._config.getProblemHandlers();
        while (problemHandlers != null) {
            JavaType javaType2 = javaType;
            JsonToken jsonToken2 = jsonToken;
            JsonParser jsonParser2 = jsonParser;
            Object objHandleUnexpectedToken = ((com.fasterxml.jackson.databind.deser.e) problemHandlers.value()).handleUnexpectedToken(this, javaType2, jsonToken2, jsonParser2, str_format);
            if (objHandleUnexpectedToken != com.fasterxml.jackson.databind.deser.e.NOT_HANDLED) {
                if (_isCompatible(javaType2.getRawClass(), objHandleUnexpectedToken)) {
                    return objHandleUnexpectedToken;
                }
                reportBadDefinition(javaType2, String.format("DeserializationProblemHandler.handleUnexpectedToken() for type %s returned value of type %s", com.fasterxml.jackson.databind.util.g.getTypeDescription(javaType2), com.fasterxml.jackson.databind.util.g.classNameOf(objHandleUnexpectedToken)));
            }
            problemHandlers = problemHandlers.next();
            javaType = javaType2;
            jsonToken = jsonToken2;
            jsonParser = jsonParser2;
        }
        JavaType javaType3 = javaType;
        JsonToken jsonToken3 = jsonToken;
        JsonParser jsonParser3 = jsonParser;
        if (str_format == null) {
            String typeDescription = com.fasterxml.jackson.databind.util.g.getTypeDescription(javaType3);
            if (jsonToken3 == null) {
                str_format = String.format("Unexpected end-of-input when trying read value of type %s", typeDescription);
            } else {
                str_format = String.format("Cannot deserialize value of type %s from %s (token `JsonToken.%s`)", typeDescription, _shapeForToken(jsonToken3), jsonToken3);
            }
        }
        if (jsonToken3 != null && jsonToken3.isScalarValue()) {
            jsonParser3.getText();
        }
        reportInputMismatch(javaType3, str_format, new Object[0]);
        return null;
    }

    @Deprecated
    public JsonMappingException mappingException(Class<?> cls, JsonToken jsonToken) {
        return JsonMappingException.from(this._parser, String.format("Cannot deserialize instance of %s out of %s token", com.fasterxml.jackson.databind.util.g.nameOf(cls), jsonToken));
    }

    public <T> T reportInputMismatch(JavaType javaType, String str, Object... objArr) throws JsonMappingException {
        throw MismatchedInputException.from(getParser(), javaType, _format(str, objArr));
    }

    public <T> T reportPropertyInputMismatch(JavaType javaType, String str, String str2, Object... objArr) throws JsonMappingException {
        return (T) reportPropertyInputMismatch(javaType.getRawClass(), str, str2, objArr);
    }

    public void reportWrongTokenException(Class<?> cls, JsonToken jsonToken, String str, Object... objArr) throws JsonMappingException {
        throw wrongTokenException(getParser(), cls, jsonToken, _format(str, objArr));
    }

    public JsonMappingException wrongTokenException(JsonParser jsonParser, Class<?> cls, JsonToken jsonToken, String str) {
        return MismatchedInputException.from(jsonParser, cls, _colonConcat(String.format("Unexpected token (%s), expected %s", jsonParser.currentToken(), jsonToken), str));
    }

    public <T> T readTreeAsValue(e eVar, JavaType javaType) throws IOException {
        if (eVar == null) {
            return null;
        }
        com.fasterxml.jackson.databind.node.d dVar_treeAsTokens = _treeAsTokens(eVar);
        try {
            T t10 = (T) readValue(dVar_treeAsTokens, javaType);
            if (dVar_treeAsTokens != null) {
                dVar_treeAsTokens.close();
            }
            return t10;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                if (dVar_treeAsTokens != null) {
                    try {
                        dVar_treeAsTokens.close();
                    } catch (Throwable th4) {
                        th2.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        }
    }

    public JsonMappingException instantiationException(Class<?> cls, String str) {
        return ValueInstantiationException.from(this._parser, String.format("Cannot construct instance of %s: %s", com.fasterxml.jackson.databind.util.g.nameOf(cls), str), constructType(cls));
    }

    public <T> T reportInputMismatch(BeanProperty beanProperty, String str, Object... objArr) throws JsonMappingException {
        AnnotatedMember member;
        MismatchedInputException mismatchedInputExceptionFrom = MismatchedInputException.from(getParser(), beanProperty == null ? null : beanProperty.getType(), _format(str, objArr));
        if (beanProperty != null && (member = beanProperty.getMember()) != null) {
            mismatchedInputExceptionFrom.prependPath(member.getDeclaringClass(), beanProperty.getName());
            throw mismatchedInputExceptionFrom;
        }
        throw mismatchedInputExceptionFrom;
    }

    @Deprecated
    public void reportWrongTokenException(JsonParser jsonParser, JsonToken jsonToken, String str, Object... objArr) throws JsonMappingException {
        throw wrongTokenException(jsonParser, jsonToken, _format(str, objArr));
    }

    @Deprecated
    public JsonMappingException wrongTokenException(JsonParser jsonParser, JsonToken jsonToken, String str) {
        return wrongTokenException(jsonParser, (JavaType) null, jsonToken, str);
    }

    public DeserializationContext(DeserializationContext deserializationContext, com.fasterxml.jackson.databind.deser.f fVar) {
        this._cache = deserializationContext._cache;
        this._factory = fVar;
        this._config = deserializationContext._config;
        this._featureFlags = deserializationContext._featureFlags;
        this._readCapabilities = deserializationContext._readCapabilities;
        this._view = deserializationContext._view;
        this._parser = deserializationContext._parser;
        this._injectableValues = deserializationContext._injectableValues;
        this._attributes = deserializationContext._attributes;
    }

    public DeserializationContext(DeserializationContext deserializationContext, DeserializationConfig deserializationConfig, JsonParser jsonParser, InjectableValues injectableValues) {
        this._cache = deserializationContext._cache;
        this._factory = deserializationContext._factory;
        this._readCapabilities = jsonParser == null ? null : jsonParser.getReadCapabilities();
        this._config = deserializationConfig;
        this._featureFlags = deserializationConfig.getDeserializationFeatures();
        this._view = deserializationConfig.getActiveView();
        this._parser = jsonParser;
        this._injectableValues = injectableValues;
        this._attributes = deserializationConfig.getAttributes();
    }

    public DeserializationContext(DeserializationContext deserializationContext, DeserializationConfig deserializationConfig) {
        this._cache = deserializationContext._cache;
        this._factory = deserializationContext._factory;
        this._readCapabilities = null;
        this._config = deserializationConfig;
        this._featureFlags = deserializationConfig.getDeserializationFeatures();
        this._view = null;
        this._parser = null;
        this._injectableValues = null;
        this._attributes = null;
    }

    public DeserializationContext(DeserializationContext deserializationContext) {
        this._cache = new DeserializerCache();
        this._factory = deserializationContext._factory;
        this._config = deserializationContext._config;
        this._featureFlags = deserializationContext._featureFlags;
        this._readCapabilities = deserializationContext._readCapabilities;
        this._view = deserializationContext._view;
        this._injectableValues = null;
    }
}
