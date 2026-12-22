package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.e;
import com.fasterxml.jackson.databind.jsontype.f;
import com.fasterxml.jackson.databind.l;
import com.fasterxml.jackson.databind.util.p;
import j$.util.Map;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ObjectNode extends ContainerNode<ObjectNode> implements Serializable {
    private static final long serialVersionUID = 1;
    protected final Map<String, e> _children;

    public ObjectNode(JsonNodeFactory jsonNodeFactory) {
        super(jsonNodeFactory);
        this._children = new LinkedHashMap();
    }

    @Override // com.fasterxml.jackson.databind.e
    public e _at(com.fasterxml.jackson.core.e eVar) {
        return get(eVar.getMatchingProperty());
    }

    public boolean _childrenEqual(ObjectNode objectNode) {
        return this._children.equals(objectNode._children);
    }

    public ObjectNode _put(String str, e eVar) {
        this._children.put(str, eVar);
        return this;
    }

    @Override // com.fasterxml.jackson.databind.node.ContainerNode, com.fasterxml.jackson.databind.node.BaseJsonNode, com.fasterxml.jackson.databind.e, com.fasterxml.jackson.core.l
    public JsonToken asToken() {
        return JsonToken.START_OBJECT;
    }

    @Override // com.fasterxml.jackson.databind.e
    public Iterator<e> elements() {
        return this._children.values().iterator();
    }

    @Override // com.fasterxml.jackson.databind.e
    public boolean equals(Comparator<e> comparator, e eVar) {
        if (!(eVar instanceof ObjectNode)) {
            return false;
        }
        Map<String, e> map = this._children;
        Map<String, e> map2 = ((ObjectNode) eVar)._children;
        if (map2.size() != map.size()) {
            return false;
        }
        for (Map.Entry<String, e> entry : map.entrySet()) {
            e eVar2 = map2.get(entry.getKey());
            if (eVar2 == null || !entry.getValue().equals(comparator, eVar2)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.fasterxml.jackson.databind.e, com.fasterxml.jackson.core.l
    public Iterator<String> fieldNames() {
        return this._children.keySet().iterator();
    }

    @Override // com.fasterxml.jackson.databind.e
    public Iterator<Map.Entry<String, e>> fields() {
        return this._children.entrySet().iterator();
    }

    @Override // com.fasterxml.jackson.databind.e
    public List<e> findParents(String str, List<e> list) {
        for (Map.Entry<String, e> entry : this._children.entrySet()) {
            if (str.equals(entry.getKey())) {
                if (list == null) {
                    list = new ArrayList<>();
                }
                list.add(this);
            } else {
                list = entry.getValue().findParents(str, list);
            }
        }
        return list;
    }

    @Override // com.fasterxml.jackson.databind.e
    public e findValue(String str) {
        for (Map.Entry<String, e> entry : this._children.entrySet()) {
            if (str.equals(entry.getKey())) {
                return entry.getValue();
            }
            e eVarFindValue = entry.getValue().findValue(str);
            if (eVarFindValue != null) {
                return eVarFindValue;
            }
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.e
    public List<e> findValues(String str, List<e> list) {
        for (Map.Entry<String, e> entry : this._children.entrySet()) {
            if (str.equals(entry.getKey())) {
                if (list == null) {
                    list = new ArrayList<>();
                }
                list.add(entry.getValue());
            } else {
                list = entry.getValue().findValues(str, list);
            }
        }
        return list;
    }

    @Override // com.fasterxml.jackson.databind.e
    public List<String> findValuesAsText(String str, List<String> list) {
        for (Map.Entry<String, e> entry : this._children.entrySet()) {
            if (str.equals(entry.getKey())) {
                if (list == null) {
                    list = new ArrayList<>();
                }
                list.add(entry.getValue().asText());
            } else {
                list = entry.getValue().findValuesAsText(str, list);
            }
        }
        return list;
    }

    @Override // com.fasterxml.jackson.databind.node.ContainerNode, com.fasterxml.jackson.databind.e, com.fasterxml.jackson.core.l
    public e get(int i10) {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.e
    public JsonNodeType getNodeType() {
        return JsonNodeType.OBJECT;
    }

    @Override // com.fasterxml.jackson.databind.node.BaseJsonNode
    public int hashCode() {
        return this._children.hashCode();
    }

    @Override // com.fasterxml.jackson.databind.f.a
    public boolean isEmpty(l lVar) {
        return this._children.isEmpty();
    }

    @Override // com.fasterxml.jackson.databind.e, com.fasterxml.jackson.core.l
    public final boolean isObject() {
        return true;
    }

    @Deprecated
    public e put(String str, e eVar) {
        if (eVar == null) {
            eVar = nullNode();
        }
        return this._children.put(str, eVar);
    }

    @Deprecated
    public e putAll(Map<String, ? extends e> map) {
        return setAll(map);
    }

    public ArrayNode putArray(String str) {
        ArrayNode arrayNode = arrayNode();
        _put(str, arrayNode);
        return arrayNode;
    }

    public e putIfAbsent(String str, e eVar) {
        if (eVar == null) {
            eVar = nullNode();
        }
        return (e) Map.EL.putIfAbsent(this._children, str, eVar);
    }

    public ObjectNode putNull(String str) {
        this._children.put(str, nullNode());
        return this;
    }

    public ObjectNode putObject(String str) {
        ObjectNode objectNode = objectNode();
        _put(str, objectNode);
        return objectNode;
    }

    public ObjectNode putPOJO(String str, Object obj) {
        return _put(str, pojoNode(obj));
    }

    public ObjectNode putRawValue(String str, p pVar) {
        return _put(str, rawValueNode(pVar));
    }

    public e remove(String str) {
        return this._children.remove(str);
    }

    public e replace(String str, e eVar) {
        if (eVar == null) {
            eVar = nullNode();
        }
        return this._children.put(str, eVar);
    }

    @Override // com.fasterxml.jackson.databind.node.BaseJsonNode, com.fasterxml.jackson.databind.e
    public e required(String str) {
        e eVar = this._children.get(str);
        return eVar != null ? eVar : (e) _reportRequiredViolation("No value for property '%s' of `ObjectNode`", str);
    }

    public ObjectNode retain(Collection<String> collection) {
        this._children.keySet().retainAll(collection);
        return this;
    }

    @Override // com.fasterxml.jackson.databind.node.BaseJsonNode, com.fasterxml.jackson.databind.e, com.fasterxml.jackson.databind.f.a, com.fasterxml.jackson.databind.f
    public void serialize(JsonGenerator jsonGenerator, l lVar) throws IOException {
        boolean z10 = (lVar == null || lVar.isEnabled(SerializationFeature.WRITE_EMPTY_JSON_ARRAYS)) ? false : true;
        jsonGenerator.writeStartObject(this);
        for (Map.Entry<String, e> entry : this._children.entrySet()) {
            BaseJsonNode baseJsonNode = (BaseJsonNode) entry.getValue();
            if (!z10 || !baseJsonNode.isArray() || !baseJsonNode.isEmpty(lVar)) {
                jsonGenerator.writeFieldName(entry.getKey());
                baseJsonNode.serialize(jsonGenerator, lVar);
            }
        }
        jsonGenerator.writeEndObject();
    }

    @Override // com.fasterxml.jackson.databind.node.BaseJsonNode, com.fasterxml.jackson.databind.e, com.fasterxml.jackson.databind.f.a, com.fasterxml.jackson.databind.f
    public void serializeWithType(JsonGenerator jsonGenerator, l lVar, f fVar) throws IOException {
        boolean z10 = (lVar == null || lVar.isEnabled(SerializationFeature.WRITE_EMPTY_JSON_ARRAYS)) ? false : true;
        WritableTypeId writableTypeIdWriteTypePrefix = fVar.writeTypePrefix(jsonGenerator, fVar.typeId(this, JsonToken.START_OBJECT));
        for (Map.Entry<String, e> entry : this._children.entrySet()) {
            BaseJsonNode baseJsonNode = (BaseJsonNode) entry.getValue();
            if (!z10 || !baseJsonNode.isArray() || !baseJsonNode.isEmpty(lVar)) {
                jsonGenerator.writeFieldName(entry.getKey());
                baseJsonNode.serialize(jsonGenerator, lVar);
            }
        }
        fVar.writeTypeSuffix(jsonGenerator, writableTypeIdWriteTypePrefix);
    }

    public <T extends e> T set(String str, e eVar) {
        if (eVar == null) {
            eVar = nullNode();
        }
        this._children.put(str, eVar);
        return this;
    }

    public <T extends e> T setAll(java.util.Map<String, ? extends e> map) {
        for (Map.Entry<String, ? extends e> entry : map.entrySet()) {
            e value = entry.getValue();
            if (value == null) {
                value = nullNode();
            }
            this._children.put(entry.getKey(), value);
        }
        return this;
    }

    @Override // com.fasterxml.jackson.databind.node.ContainerNode, com.fasterxml.jackson.databind.e, com.fasterxml.jackson.core.l
    public int size() {
        return this._children.size();
    }

    public <T extends e> T without(String str) {
        this._children.remove(str);
        return this;
    }

    @Override // com.fasterxml.jackson.databind.e
    public ObjectNode deepCopy() {
        ObjectNode objectNode = new ObjectNode(this._nodeFactory);
        for (Map.Entry<String, e> entry : this._children.entrySet()) {
            objectNode._children.put(entry.getKey(), entry.getValue().deepCopy());
        }
        return objectNode;
    }

    @Override // com.fasterxml.jackson.databind.e
    public ObjectNode findParent(String str) {
        for (Map.Entry<String, e> entry : this._children.entrySet()) {
            if (str.equals(entry.getKey())) {
                return this;
            }
            e eVarFindParent = entry.getValue().findParent(str);
            if (eVarFindParent != null) {
                return (ObjectNode) eVarFindParent;
            }
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.e
    public boolean isEmpty() {
        return this._children.isEmpty();
    }

    @Deprecated
    public e putAll(ObjectNode objectNode) {
        return setAll(objectNode);
    }

    public ObjectNode remove(Collection<String> collection) {
        this._children.keySet().removeAll(collection);
        return this;
    }

    @Override // com.fasterxml.jackson.databind.node.ContainerNode
    public ObjectNode removeAll() {
        this._children.clear();
        return this;
    }

    public ObjectNode retain(String... strArr) {
        return retain(Arrays.asList(strArr));
    }

    @Override // com.fasterxml.jackson.databind.e
    public ObjectNode with(String str) {
        e eVar = this._children.get(str);
        if (eVar == null) {
            ObjectNode objectNode = objectNode();
            this._children.put(str, objectNode);
            return objectNode;
        }
        if (eVar instanceof ObjectNode) {
            return (ObjectNode) eVar;
        }
        throw new UnsupportedOperationException("Property '" + str + "' has value that is not of type ObjectNode (but " + eVar.getClass().getName() + ")");
    }

    @Override // com.fasterxml.jackson.databind.e
    public ArrayNode withArray(String str) {
        e eVar = this._children.get(str);
        if (eVar == null) {
            ArrayNode arrayNode = arrayNode();
            this._children.put(str, arrayNode);
            return arrayNode;
        }
        if (eVar instanceof ArrayNode) {
            return (ArrayNode) eVar;
        }
        throw new UnsupportedOperationException("Property '" + str + "' has value that is not of type ArrayNode (but " + eVar.getClass().getName() + ")");
    }

    public <T extends e> T without(Collection<String> collection) {
        this._children.keySet().removeAll(collection);
        return this;
    }

    public ObjectNode(JsonNodeFactory jsonNodeFactory, java.util.Map<String, e> map) {
        super(jsonNodeFactory);
        this._children = map;
    }

    @Override // com.fasterxml.jackson.databind.e, com.fasterxml.jackson.core.l
    public e path(int i10) {
        return MissingNode.getInstance();
    }

    public ObjectNode put(String str, short s10) {
        return _put(str, numberNode(s10));
    }

    @Override // com.fasterxml.jackson.databind.node.ContainerNode, com.fasterxml.jackson.databind.e, com.fasterxml.jackson.core.l
    public e get(String str) {
        return this._children.get(str);
    }

    @Override // com.fasterxml.jackson.databind.e, com.fasterxml.jackson.core.l
    public e path(String str) {
        e eVar = this._children.get(str);
        return eVar != null ? eVar : MissingNode.getInstance();
    }

    public ObjectNode put(String str, Short sh2) {
        e eVarNumberNode;
        if (sh2 == null) {
            eVarNumberNode = nullNode();
        } else {
            eVarNumberNode = numberNode(sh2.shortValue());
        }
        return _put(str, eVarNumberNode);
    }

    public <T extends e> T setAll(ObjectNode objectNode) {
        this._children.putAll(objectNode._children);
        return this;
    }

    public ObjectNode put(String str, int i10) {
        return _put(str, numberNode(i10));
    }

    public ObjectNode put(String str, Integer num) {
        e eVarNumberNode;
        if (num == null) {
            eVarNumberNode = nullNode();
        } else {
            eVarNumberNode = numberNode(num.intValue());
        }
        return _put(str, eVarNumberNode);
    }

    @Override // com.fasterxml.jackson.databind.e
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof ObjectNode)) {
            return _childrenEqual((ObjectNode) obj);
        }
        return false;
    }

    public ObjectNode put(String str, long j10) {
        return _put(str, numberNode(j10));
    }

    public ObjectNode put(String str, Long l10) {
        e eVarNumberNode;
        if (l10 == null) {
            eVarNumberNode = nullNode();
        } else {
            eVarNumberNode = numberNode(l10.longValue());
        }
        return _put(str, eVarNumberNode);
    }

    public ObjectNode put(String str, float f10) {
        return _put(str, numberNode(f10));
    }

    public ObjectNode put(String str, Float f10) {
        e eVarNumberNode;
        if (f10 == null) {
            eVarNumberNode = nullNode();
        } else {
            eVarNumberNode = numberNode(f10.floatValue());
        }
        return _put(str, eVarNumberNode);
    }

    public ObjectNode put(String str, double d10) {
        return _put(str, numberNode(d10));
    }

    public ObjectNode put(String str, Double d10) {
        e eVarNumberNode;
        if (d10 == null) {
            eVarNumberNode = nullNode();
        } else {
            eVarNumberNode = numberNode(d10.doubleValue());
        }
        return _put(str, eVarNumberNode);
    }

    public ObjectNode put(String str, BigDecimal bigDecimal) {
        ValueNode valueNodeNumberNode;
        if (bigDecimal == null) {
            valueNodeNumberNode = nullNode();
        } else {
            valueNodeNumberNode = numberNode(bigDecimal);
        }
        return _put(str, valueNodeNumberNode);
    }

    public ObjectNode put(String str, BigInteger bigInteger) {
        ValueNode valueNodeNumberNode;
        if (bigInteger == null) {
            valueNodeNumberNode = nullNode();
        } else {
            valueNodeNumberNode = numberNode(bigInteger);
        }
        return _put(str, valueNodeNumberNode);
    }

    public ObjectNode put(String str, String str2) {
        e eVarTextNode;
        if (str2 == null) {
            eVarTextNode = nullNode();
        } else {
            eVarTextNode = textNode(str2);
        }
        return _put(str, eVarTextNode);
    }

    public ObjectNode put(String str, boolean z10) {
        return _put(str, booleanNode(z10));
    }

    public ObjectNode put(String str, Boolean bool) {
        e eVarBooleanNode;
        if (bool == null) {
            eVarBooleanNode = nullNode();
        } else {
            eVarBooleanNode = booleanNode(bool.booleanValue());
        }
        return _put(str, eVarBooleanNode);
    }

    public ObjectNode put(String str, byte[] bArr) {
        e eVarBinaryNode;
        if (bArr == null) {
            eVarBinaryNode = nullNode();
        } else {
            eVarBinaryNode = binaryNode(bArr);
        }
        return _put(str, eVarBinaryNode);
    }
}
