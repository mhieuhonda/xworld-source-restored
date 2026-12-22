package com.fasterxml.jackson.core.json;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.io.ContentReference;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends com.fasterxml.jackson.core.f {
    protected d _child;
    protected int _columnNr;
    protected String _currentName;
    protected Object _currentValue;
    protected b _dups;
    protected int _lineNr;
    protected final d _parent;

    public d(d dVar, b bVar, int i10, int i11, int i12) {
        this._parent = dVar;
        this._dups = bVar;
        this._type = i10;
        this._lineNr = i11;
        this._columnNr = i12;
        this._index = -1;
    }

    public static d createRootContext(int i10, int i11, b bVar) {
        return new d(null, bVar, 0, i10, i11);
    }

    public final void a(b bVar, String str) throws JsonParseException {
        if (bVar.isDup(str)) {
            Object source = bVar.getSource();
            throw new JsonParseException(source instanceof JsonParser ? (JsonParser) source : null, "Duplicate field '" + str + "'");
        }
    }

    public d clearAndGetParent() {
        this._currentValue = null;
        return this._parent;
    }

    public d createChildArrayContext(int i10, int i11) {
        d dVar = this._child;
        if (dVar != null) {
            dVar.reset(1, i10, i11);
            return dVar;
        }
        b bVar = this._dups;
        d dVar2 = new d(this, bVar == null ? null : bVar.child(), 1, i10, i11);
        this._child = dVar2;
        return dVar2;
    }

    public d createChildObjectContext(int i10, int i11) {
        d dVar = this._child;
        if (dVar != null) {
            dVar.reset(2, i10, i11);
            return dVar;
        }
        b bVar = this._dups;
        d dVar2 = new d(this, bVar == null ? null : bVar.child(), 2, i10, i11);
        this._child = dVar2;
        return dVar2;
    }

    public boolean expectComma() {
        int i10 = this._index + 1;
        this._index = i10;
        return this._type != 0 && i10 > 0;
    }

    @Override // com.fasterxml.jackson.core.f
    public String getCurrentName() {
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
    @Deprecated
    public JsonLocation getStartLocation(Object obj) {
        return startLocation(ContentReference.rawReference(obj));
    }

    @Override // com.fasterxml.jackson.core.f
    public boolean hasCurrentName() {
        return this._currentName != null;
    }

    public void reset(int i10, int i11, int i12) {
        this._type = i10;
        this._index = -1;
        this._lineNr = i11;
        this._columnNr = i12;
        this._currentName = null;
        this._currentValue = null;
        b bVar = this._dups;
        if (bVar != null) {
            bVar.reset();
        }
    }

    public void setCurrentName(String str) throws JsonProcessingException {
        this._currentName = str;
        b bVar = this._dups;
        if (bVar != null) {
            a(bVar, str);
        }
    }

    @Override // com.fasterxml.jackson.core.f
    public void setCurrentValue(Object obj) {
        this._currentValue = obj;
    }

    @Override // com.fasterxml.jackson.core.f
    public JsonLocation startLocation(ContentReference contentReference) {
        return new JsonLocation(contentReference, -1L, this._lineNr, this._columnNr);
    }

    public d withDupDetector(b bVar) {
        this._dups = bVar;
        return this;
    }

    public static d createRootContext(b bVar) {
        return new d(null, bVar, 0, 1, 0);
    }

    @Override // com.fasterxml.jackson.core.f
    public d getParent() {
        return this._parent;
    }
}
