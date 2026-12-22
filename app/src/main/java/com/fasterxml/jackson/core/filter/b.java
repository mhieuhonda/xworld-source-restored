package com.fasterxml.jackson.core.filter;

import com.fasterxml.jackson.core.e;

/* JADX INFO: loaded from: classes3.dex */
public class b extends TokenFilter {
    protected final e _pathToMatch;

    public b(String str) {
        this(e.compile(str));
    }

    @Override // com.fasterxml.jackson.core.filter.TokenFilter
    public boolean _includeScalar() {
        return this._pathToMatch.matches();
    }

    @Override // com.fasterxml.jackson.core.filter.TokenFilter
    public TokenFilter filterStartArray() {
        return this;
    }

    @Override // com.fasterxml.jackson.core.filter.TokenFilter
    public TokenFilter filterStartObject() {
        return this;
    }

    @Override // com.fasterxml.jackson.core.filter.TokenFilter
    public TokenFilter includeElement(int i10) {
        e eVarMatchElement = this._pathToMatch.matchElement(i10);
        if (eVarMatchElement == null) {
            return null;
        }
        return eVarMatchElement.matches() ? TokenFilter.INCLUDE_ALL : new b(eVarMatchElement);
    }

    @Override // com.fasterxml.jackson.core.filter.TokenFilter
    public TokenFilter includeProperty(String str) {
        e eVarMatchProperty = this._pathToMatch.matchProperty(str);
        if (eVarMatchProperty == null) {
            return null;
        }
        return eVarMatchProperty.matches() ? TokenFilter.INCLUDE_ALL : new b(eVarMatchProperty);
    }

    @Override // com.fasterxml.jackson.core.filter.TokenFilter
    public String toString() {
        return "[JsonPointerFilter at: " + this._pathToMatch + "]";
    }

    public b(e eVar) {
        this._pathToMatch = eVar;
    }
}
