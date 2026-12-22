package com.fasterxml.jackson.core.filter;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.f;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class c extends f {
    protected c _child;
    protected String _currentName;
    protected TokenFilter _filter;
    protected boolean _needToHandleName;
    protected final c _parent;
    protected boolean _startHandled;

    public c(int i10, c cVar, TokenFilter tokenFilter, boolean z10) {
        this._type = i10;
        this._parent = cVar;
        this._filter = tokenFilter;
        this._index = -1;
        this._startHandled = z10;
        this._needToHandleName = false;
    }

    public static c createRootContext(TokenFilter tokenFilter) {
        return new c(0, null, tokenFilter, true);
    }

    public final void a(JsonGenerator jsonGenerator) throws IOException {
        TokenFilter tokenFilter = this._filter;
        if (tokenFilter == null || tokenFilter == TokenFilter.INCLUDE_ALL) {
            return;
        }
        c cVar = this._parent;
        if (cVar != null) {
            cVar.a(jsonGenerator);
        }
        if (this._startHandled) {
            if (this._needToHandleName) {
                this._needToHandleName = false;
                jsonGenerator.writeFieldName(this._currentName);
                return;
            }
            return;
        }
        this._startHandled = true;
        int i10 = this._type;
        if (i10 != 2) {
            if (i10 == 1) {
                jsonGenerator.writeStartArray();
            }
        } else {
            jsonGenerator.writeStartObject();
            if (this._needToHandleName) {
                this._needToHandleName = false;
                jsonGenerator.writeFieldName(this._currentName);
            }
        }
    }

    public void appendDesc(StringBuilder sb2) {
        c cVar = this._parent;
        if (cVar != null) {
            cVar.appendDesc(sb2);
        }
        int i10 = this._type;
        if (i10 != 2) {
            if (i10 != 1) {
                sb2.append("/");
                return;
            }
            sb2.append(kotlinx.serialization.json.internal.b.BEGIN_LIST);
            sb2.append(getCurrentIndex());
            sb2.append(kotlinx.serialization.json.internal.b.END_LIST);
            return;
        }
        sb2.append(kotlinx.serialization.json.internal.b.BEGIN_OBJ);
        if (this._currentName != null) {
            sb2.append('\"');
            sb2.append(this._currentName);
            sb2.append('\"');
        } else {
            sb2.append('?');
        }
        sb2.append(kotlinx.serialization.json.internal.b.END_OBJ);
    }

    public TokenFilter checkValue(TokenFilter tokenFilter) {
        int i10 = this._type;
        if (i10 == 2) {
            return tokenFilter;
        }
        int i11 = this._index + 1;
        this._index = i11;
        return i10 == 1 ? tokenFilter.includeElement(i11) : tokenFilter.includeRootValue(i11);
    }

    public c closeArray(JsonGenerator jsonGenerator) throws IOException {
        if (this._startHandled) {
            jsonGenerator.writeEndArray();
        }
        TokenFilter tokenFilter = this._filter;
        if (tokenFilter != null && tokenFilter != TokenFilter.INCLUDE_ALL) {
            tokenFilter.filterFinishArray();
        }
        return this._parent;
    }

    public c closeObject(JsonGenerator jsonGenerator) throws IOException {
        if (this._startHandled) {
            jsonGenerator.writeEndObject();
        }
        TokenFilter tokenFilter = this._filter;
        if (tokenFilter != null && tokenFilter != TokenFilter.INCLUDE_ALL) {
            tokenFilter.filterFinishObject();
        }
        return this._parent;
    }

    public c createChildArrayContext(TokenFilter tokenFilter, boolean z10) {
        c cVar = this._child;
        if (cVar != null) {
            return cVar.reset(1, tokenFilter, z10);
        }
        c cVar2 = new c(1, this, tokenFilter, z10);
        this._child = cVar2;
        return cVar2;
    }

    public c createChildObjectContext(TokenFilter tokenFilter, boolean z10) {
        c cVar = this._child;
        if (cVar != null) {
            return cVar.reset(2, tokenFilter, z10);
        }
        c cVar2 = new c(2, this, tokenFilter, z10);
        this._child = cVar2;
        return cVar2;
    }

    public void ensureFieldNameWritten(JsonGenerator jsonGenerator) throws IOException {
        if (this._needToHandleName) {
            this._needToHandleName = false;
            jsonGenerator.writeFieldName(this._currentName);
        }
    }

    public c findChildOf(c cVar) {
        c cVar2 = this._parent;
        if (cVar2 == cVar) {
            return this;
        }
        while (cVar2 != null) {
            c cVar3 = cVar2._parent;
            if (cVar3 == cVar) {
                return cVar2;
            }
            cVar2 = cVar3;
        }
        return null;
    }

    @Override // com.fasterxml.jackson.core.f
    public final String getCurrentName() {
        return this._currentName;
    }

    @Override // com.fasterxml.jackson.core.f
    public Object getCurrentValue() {
        return null;
    }

    public TokenFilter getFilter() {
        return this._filter;
    }

    @Override // com.fasterxml.jackson.core.f
    public boolean hasCurrentName() {
        return this._currentName != null;
    }

    public boolean isStartHandled() {
        return this._startHandled;
    }

    public JsonToken nextTokenToRead() {
        if (!this._startHandled) {
            this._startHandled = true;
            return this._type == 2 ? JsonToken.START_OBJECT : JsonToken.START_ARRAY;
        }
        if (!this._needToHandleName || this._type != 2) {
            return null;
        }
        this._needToHandleName = false;
        return JsonToken.FIELD_NAME;
    }

    public c reset(int i10, TokenFilter tokenFilter, boolean z10) {
        this._type = i10;
        this._filter = tokenFilter;
        this._index = -1;
        this._currentName = null;
        this._startHandled = z10;
        this._needToHandleName = false;
        return this;
    }

    @Override // com.fasterxml.jackson.core.f
    public void setCurrentValue(Object obj) {
    }

    public TokenFilter setFieldName(String str) throws JsonProcessingException {
        this._currentName = str;
        this._needToHandleName = true;
        return this._filter;
    }

    public void skipParentChecks() {
        this._filter = null;
        for (c cVar = this._parent; cVar != null; cVar = cVar._parent) {
            this._parent._filter = null;
        }
    }

    @Override // com.fasterxml.jackson.core.f
    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        appendDesc(sb2);
        return sb2.toString();
    }

    public void writePath(JsonGenerator jsonGenerator) throws IOException {
        TokenFilter tokenFilter = this._filter;
        if (tokenFilter == null || tokenFilter == TokenFilter.INCLUDE_ALL) {
            return;
        }
        c cVar = this._parent;
        if (cVar != null) {
            cVar.a(jsonGenerator);
        }
        if (this._startHandled) {
            if (this._needToHandleName) {
                jsonGenerator.writeFieldName(this._currentName);
                return;
            }
            return;
        }
        this._startHandled = true;
        int i10 = this._type;
        if (i10 == 2) {
            jsonGenerator.writeStartObject();
            jsonGenerator.writeFieldName(this._currentName);
        } else if (i10 == 1) {
            jsonGenerator.writeStartArray();
        }
    }

    @Override // com.fasterxml.jackson.core.f
    public final c getParent() {
        return this._parent;
    }
}
