package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.databind.e;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends f {
    protected String _currentName;
    protected Object _currentValue;
    protected final c _parent;

    public static final class a extends c {
        protected Iterator<e> _contents;
        protected e _currentElement;

        public a(e eVar, c cVar) {
            super(1, cVar);
            this._contents = eVar.elements();
        }

        @Override // com.fasterxml.jackson.databind.node.c
        public e currentNode() {
            return this._currentElement;
        }

        @Override // com.fasterxml.jackson.databind.node.c, com.fasterxml.jackson.core.f
        public /* bridge */ /* synthetic */ f getParent() {
            return super.getParent();
        }

        @Override // com.fasterxml.jackson.databind.node.c
        public JsonToken nextToken() {
            if (!this._contents.hasNext()) {
                this._currentElement = null;
                return JsonToken.END_ARRAY;
            }
            this._index++;
            e next = this._contents.next();
            this._currentElement = next;
            return next.asToken();
        }

        @Override // com.fasterxml.jackson.databind.node.c
        public c startArray() {
            return new a(this._currentElement, this);
        }

        @Override // com.fasterxml.jackson.databind.node.c
        public c startObject() {
            return new b(this._currentElement, this);
        }
    }

    public static final class b extends c {
        protected Iterator<Map.Entry<String, e>> _contents;
        protected Map.Entry<String, e> _current;
        protected boolean _needEntry;

        public b(e eVar, c cVar) {
            super(2, cVar);
            this._contents = ((ObjectNode) eVar).fields();
            this._needEntry = true;
        }

        @Override // com.fasterxml.jackson.databind.node.c
        public e currentNode() {
            Map.Entry<String, e> entry = this._current;
            if (entry == null) {
                return null;
            }
            return entry.getValue();
        }

        @Override // com.fasterxml.jackson.databind.node.c, com.fasterxml.jackson.core.f
        public /* bridge */ /* synthetic */ f getParent() {
            return super.getParent();
        }

        @Override // com.fasterxml.jackson.databind.node.c
        public JsonToken nextToken() {
            if (!this._needEntry) {
                this._needEntry = true;
                return this._current.getValue().asToken();
            }
            if (!this._contents.hasNext()) {
                this._currentName = null;
                this._current = null;
                return JsonToken.END_OBJECT;
            }
            this._index++;
            this._needEntry = false;
            Map.Entry<String, e> next = this._contents.next();
            this._current = next;
            this._currentName = next != null ? next.getKey() : null;
            return JsonToken.FIELD_NAME;
        }

        @Override // com.fasterxml.jackson.databind.node.c
        public c startArray() {
            return new a(currentNode(), this);
        }

        @Override // com.fasterxml.jackson.databind.node.c
        public c startObject() {
            return new b(currentNode(), this);
        }
    }

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.node.c$c, reason: collision with other inner class name */
    public static final class C0263c extends c {
        protected boolean _done;
        protected e _node;

        public C0263c(e eVar, c cVar) {
            super(0, cVar);
            this._done = false;
            this._node = eVar;
        }

        @Override // com.fasterxml.jackson.databind.node.c
        public e currentNode() {
            if (this._done) {
                return this._node;
            }
            return null;
        }

        @Override // com.fasterxml.jackson.databind.node.c, com.fasterxml.jackson.core.f
        public /* bridge */ /* synthetic */ f getParent() {
            return super.getParent();
        }

        @Override // com.fasterxml.jackson.databind.node.c
        public JsonToken nextToken() {
            if (this._done) {
                this._node = null;
                return null;
            }
            this._index++;
            this._done = true;
            return this._node.asToken();
        }

        @Override // com.fasterxml.jackson.databind.node.c
        public void overrideCurrentName(String str) {
        }

        @Override // com.fasterxml.jackson.databind.node.c
        public c startArray() {
            return new a(this._node, this);
        }

        @Override // com.fasterxml.jackson.databind.node.c
        public c startObject() {
            return new b(this._node, this);
        }
    }

    public c(int i10, c cVar) {
        this._type = i10;
        this._index = -1;
        this._parent = cVar;
    }

    public abstract e currentNode();

    @Override // com.fasterxml.jackson.core.f
    public final String getCurrentName() {
        return this._currentName;
    }

    @Override // com.fasterxml.jackson.core.f
    public Object getCurrentValue() {
        return this._currentValue;
    }

    public final c iterateChildren() {
        e eVarCurrentNode = currentNode();
        if (eVarCurrentNode == null) {
            throw new IllegalStateException("No current node");
        }
        if (eVarCurrentNode.isArray()) {
            return new a(eVarCurrentNode, this);
        }
        if (eVarCurrentNode.isObject()) {
            return new b(eVarCurrentNode, this);
        }
        throw new IllegalStateException("Current node of type " + eVarCurrentNode.getClass().getName());
    }

    public abstract JsonToken nextToken();

    public void overrideCurrentName(String str) {
        this._currentName = str;
    }

    @Override // com.fasterxml.jackson.core.f
    public void setCurrentValue(Object obj) {
        this._currentValue = obj;
    }

    public abstract c startArray();

    public abstract c startObject();

    @Override // com.fasterxml.jackson.core.f
    public final c getParent() {
        return this._parent;
    }
}
