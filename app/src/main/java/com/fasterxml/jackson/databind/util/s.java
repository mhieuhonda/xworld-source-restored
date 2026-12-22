package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.io.ContentReference;

/* JADX INFO: loaded from: classes4.dex */
public class s extends com.fasterxml.jackson.core.f {
    protected String _currentName;
    protected Object _currentValue;
    protected final com.fasterxml.jackson.core.f _parent;
    protected final JsonLocation _startLocation;

    public s(com.fasterxml.jackson.core.f fVar, ContentReference contentReference) {
        super(fVar);
        this._parent = fVar.getParent();
        this._currentName = fVar.getCurrentName();
        this._currentValue = fVar.getCurrentValue();
        if (fVar instanceof com.fasterxml.jackson.core.json.d) {
            this._startLocation = ((com.fasterxml.jackson.core.json.d) fVar).startLocation(contentReference);
        } else {
            this._startLocation = JsonLocation.NA;
        }
    }

    public static s createRootContext(com.fasterxml.jackson.core.f fVar) {
        return fVar == null ? new s() : new s(fVar, ContentReference.unknown());
    }

    public s createChildArrayContext() {
        this._index++;
        return new s(this, 1, -1);
    }

    public s createChildObjectContext() {
        this._index++;
        return new s(this, 2, -1);
    }

    @Override // com.fasterxml.jackson.core.f
    public String getCurrentName() {
        return this._currentName;
    }

    @Override // com.fasterxml.jackson.core.f
    public Object getCurrentValue() {
        return this._currentValue;
    }

    @Override // com.fasterxml.jackson.core.f
    public com.fasterxml.jackson.core.f getParent() {
        return this._parent;
    }

    @Override // com.fasterxml.jackson.core.f
    public boolean hasCurrentName() {
        return this._currentName != null;
    }

    public s parentOrCopy() {
        com.fasterxml.jackson.core.f fVar = this._parent;
        return fVar instanceof s ? (s) fVar : fVar == null ? new s() : new s(fVar, this._startLocation);
    }

    public void setCurrentName(String str) throws JsonProcessingException {
        this._currentName = str;
    }

    @Override // com.fasterxml.jackson.core.f
    public void setCurrentValue(Object obj) {
        this._currentValue = obj;
    }

    public void updateForValue() {
        this._index++;
    }

    @Deprecated
    public s(com.fasterxml.jackson.core.f fVar, Object obj) {
        this(fVar, obj instanceof ContentReference ? (ContentReference) obj : ContentReference.rawReference(obj));
    }

    public s(com.fasterxml.jackson.core.f fVar, JsonLocation jsonLocation) {
        super(fVar);
        this._parent = fVar.getParent();
        this._currentName = fVar.getCurrentName();
        this._currentValue = fVar.getCurrentValue();
        this._startLocation = jsonLocation;
    }

    public s() {
        super(0, -1);
        this._parent = null;
        this._startLocation = JsonLocation.NA;
    }

    public s(s sVar, int i10, int i11) {
        super(i10, i11);
        this._parent = sVar;
        this._startLocation = sVar._startLocation;
    }
}
