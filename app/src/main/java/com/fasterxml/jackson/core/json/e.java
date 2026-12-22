package com.fasterxml.jackson.core.json;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;

/* JADX INFO: loaded from: classes3.dex */
public class e extends com.fasterxml.jackson.core.f {
    public static final int STATUS_EXPECT_NAME = 5;
    public static final int STATUS_EXPECT_VALUE = 4;
    public static final int STATUS_OK_AFTER_COLON = 2;
    public static final int STATUS_OK_AFTER_COMMA = 1;
    public static final int STATUS_OK_AFTER_SPACE = 3;
    public static final int STATUS_OK_AS_IS = 0;
    protected e _child;
    protected String _currentName;
    protected Object _currentValue;
    protected b _dups;
    protected boolean _gotName;
    protected final e _parent;

    public e(int i10, e eVar, b bVar) {
        this._type = i10;
        this._parent = eVar;
        this._dups = bVar;
        this._index = -1;
    }

    private final void a(b bVar, String str) throws JsonGenerationException {
        if (bVar.isDup(str)) {
            Object source = bVar.getSource();
            throw new JsonGenerationException("Duplicate field '" + str + "'", source instanceof JsonGenerator ? (JsonGenerator) source : null);
        }
    }

    @Deprecated
    public static e createRootContext() {
        return createRootContext(null);
    }

    public e clearAndGetParent() {
        this._currentValue = null;
        return this._parent;
    }

    public e createChildArrayContext() {
        e eVar = this._child;
        if (eVar != null) {
            return eVar.reset(1);
        }
        b bVar = this._dups;
        e eVar2 = new e(1, this, bVar == null ? null : bVar.child());
        this._child = eVar2;
        return eVar2;
    }

    public e createChildObjectContext() {
        e eVar = this._child;
        if (eVar != null) {
            return eVar.reset(2);
        }
        b bVar = this._dups;
        e eVar2 = new e(2, this, bVar == null ? null : bVar.child());
        this._child = eVar2;
        return eVar2;
    }

    @Override // com.fasterxml.jackson.core.f
    public final String getCurrentName() {
        return this._currentName;
    }

    @Override // com.fasterxml.jackson.core.f
    public Object getCurrentValue() {
        return this._currentValue;
    }

    public b getDupDetector() {
        return this._dups;
    }

    @Override // com.fasterxml.jackson.core.f
    public boolean hasCurrentName() {
        return this._currentName != null;
    }

    public e reset(int i10) {
        this._type = i10;
        this._index = -1;
        this._currentName = null;
        this._gotName = false;
        this._currentValue = null;
        b bVar = this._dups;
        if (bVar != null) {
            bVar.reset();
        }
        return this;
    }

    @Override // com.fasterxml.jackson.core.f
    public void setCurrentValue(Object obj) {
        this._currentValue = obj;
    }

    public e withDupDetector(b bVar) {
        this._dups = bVar;
        return this;
    }

    public int writeFieldName(String str) throws JsonProcessingException {
        if (this._type != 2 || this._gotName) {
            return 4;
        }
        this._gotName = true;
        this._currentName = str;
        b bVar = this._dups;
        if (bVar != null) {
            a(bVar, str);
        }
        return this._index < 0 ? 0 : 1;
    }

    public int writeValue() {
        int i10 = this._type;
        if (i10 == 2) {
            if (!this._gotName) {
                return 5;
            }
            this._gotName = false;
            this._index++;
            return 2;
        }
        if (i10 == 1) {
            int i11 = this._index;
            this._index = i11 + 1;
            return i11 < 0 ? 0 : 1;
        }
        int i12 = this._index + 1;
        this._index = i12;
        return i12 == 0 ? 0 : 3;
    }

    public static e createRootContext(b bVar) {
        return new e(0, null, bVar);
    }

    @Override // com.fasterxml.jackson.core.f
    public final e getParent() {
        return this._parent;
    }

    public e createChildArrayContext(Object obj) {
        e eVar = this._child;
        if (eVar == null) {
            b bVar = this._dups;
            e eVar2 = new e(1, this, bVar == null ? null : bVar.child(), obj);
            this._child = eVar2;
            return eVar2;
        }
        return eVar.reset(1, obj);
    }

    public e createChildObjectContext(Object obj) {
        e eVar = this._child;
        if (eVar == null) {
            b bVar = this._dups;
            e eVar2 = new e(2, this, bVar == null ? null : bVar.child(), obj);
            this._child = eVar2;
            return eVar2;
        }
        return eVar.reset(2, obj);
    }

    public e(int i10, e eVar, b bVar, Object obj) {
        this._type = i10;
        this._parent = eVar;
        this._dups = bVar;
        this._index = -1;
        this._currentValue = obj;
    }

    public e reset(int i10, Object obj) {
        this._type = i10;
        this._index = -1;
        this._currentName = null;
        this._gotName = false;
        this._currentValue = obj;
        b bVar = this._dups;
        if (bVar != null) {
            bVar.reset();
        }
        return this;
    }
}
