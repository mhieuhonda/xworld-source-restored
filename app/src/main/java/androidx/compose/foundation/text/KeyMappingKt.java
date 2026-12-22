package androidx.compose.foundation.text;

import android.view.KeyEvent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class KeyMappingKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f6004a = new b(commonKeyMapping(new PropertyReference1Impl() { // from class: androidx.compose.foundation.text.KeyMappingKt$defaultKeyMapping$1
        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.jvm.internal.PropertyReference1, kotlin.reflect.o
        public Object get(Object obj) {
            return Boolean.valueOf(d4.d.m4689isCtrlPressedZmokQxo(((d4.b) obj).m4674unboximpl()));
        }
    }));

    public static final class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f6005a;

        public a(Function1 function1) {
            this.f6005a = function1;
        }

        @Override // androidx.compose.foundation.text.f
        /* JADX INFO: renamed from: map-ZmokQxo, reason: not valid java name */
        public KeyCommand mo838mapZmokQxo(@NotNull KeyEvent keyEvent) {
            if (((Boolean) this.f6005a.invoke(d4.b.m4668boximpl(keyEvent))).booleanValue() && d4.d.m4691isShiftPressedZmokQxo(keyEvent)) {
                if (d4.a.m4377equalsimpl0(d4.d.m4685getKeyZmokQxo(keyEvent), l.INSTANCE.m900getZEK5gGoQ())) {
                    return KeyCommand.REDO;
                }
                return null;
            }
            if (((Boolean) this.f6005a.invoke(d4.b.m4668boximpl(keyEvent))).booleanValue()) {
                long jM4685getKeyZmokQxo = d4.d.m4685getKeyZmokQxo(keyEvent);
                l lVar = l.INSTANCE;
                if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo, lVar.m880getCEK5gGoQ()) ? true : d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo, lVar.m890getInsertEK5gGoQ())) {
                    return KeyCommand.COPY;
                }
                if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo, lVar.m897getVEK5gGoQ())) {
                    return KeyCommand.PASTE;
                }
                if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo, lVar.m898getXEK5gGoQ())) {
                    return KeyCommand.CUT;
                }
                if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo, lVar.m877getAEK5gGoQ())) {
                    return KeyCommand.SELECT_ALL;
                }
                if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo, lVar.m899getYEK5gGoQ())) {
                    return KeyCommand.REDO;
                }
                if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo, lVar.m900getZEK5gGoQ())) {
                    return KeyCommand.UNDO;
                }
                return null;
            }
            if (d4.d.m4689isCtrlPressedZmokQxo(keyEvent)) {
                return null;
            }
            if (d4.d.m4691isShiftPressedZmokQxo(keyEvent)) {
                long jM4685getKeyZmokQxo2 = d4.d.m4685getKeyZmokQxo(keyEvent);
                l lVar2 = l.INSTANCE;
                if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo2, lVar2.m885getDirectionLeftEK5gGoQ())) {
                    return KeyCommand.SELECT_LEFT_CHAR;
                }
                if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo2, lVar2.m886getDirectionRightEK5gGoQ())) {
                    return KeyCommand.SELECT_RIGHT_CHAR;
                }
                if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo2, lVar2.m887getDirectionUpEK5gGoQ())) {
                    return KeyCommand.SELECT_UP;
                }
                if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo2, lVar2.m884getDirectionDownEK5gGoQ())) {
                    return KeyCommand.SELECT_DOWN;
                }
                if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo2, lVar2.m894getPageUpEK5gGoQ())) {
                    return KeyCommand.SELECT_PAGE_UP;
                }
                if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo2, lVar2.m893getPageDownEK5gGoQ())) {
                    return KeyCommand.SELECT_PAGE_DOWN;
                }
                if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo2, lVar2.m892getMoveHomeEK5gGoQ())) {
                    return KeyCommand.SELECT_LINE_START;
                }
                if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo2, lVar2.m891getMoveEndEK5gGoQ())) {
                    return KeyCommand.SELECT_LINE_END;
                }
                if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo2, lVar2.m890getInsertEK5gGoQ())) {
                    return KeyCommand.PASTE;
                }
                return null;
            }
            long jM4685getKeyZmokQxo3 = d4.d.m4685getKeyZmokQxo(keyEvent);
            l lVar3 = l.INSTANCE;
            if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo3, lVar3.m885getDirectionLeftEK5gGoQ())) {
                return KeyCommand.LEFT_CHAR;
            }
            if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo3, lVar3.m886getDirectionRightEK5gGoQ())) {
                return KeyCommand.RIGHT_CHAR;
            }
            if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo3, lVar3.m887getDirectionUpEK5gGoQ())) {
                return KeyCommand.UP;
            }
            if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo3, lVar3.m884getDirectionDownEK5gGoQ())) {
                return KeyCommand.DOWN;
            }
            if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo3, lVar3.m894getPageUpEK5gGoQ())) {
                return KeyCommand.PAGE_UP;
            }
            if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo3, lVar3.m893getPageDownEK5gGoQ())) {
                return KeyCommand.PAGE_DOWN;
            }
            if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo3, lVar3.m892getMoveHomeEK5gGoQ())) {
                return KeyCommand.LINE_START;
            }
            if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo3, lVar3.m891getMoveEndEK5gGoQ())) {
                return KeyCommand.LINE_END;
            }
            if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo3, lVar3.m888getEnterEK5gGoQ())) {
                return KeyCommand.NEW_LINE;
            }
            if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo3, lVar3.m879getBackspaceEK5gGoQ())) {
                return KeyCommand.DELETE_PREV_CHAR;
            }
            if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo3, lVar3.m883getDeleteEK5gGoQ())) {
                return KeyCommand.DELETE_NEXT_CHAR;
            }
            if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo3, lVar3.m895getPasteEK5gGoQ())) {
                return KeyCommand.PASTE;
            }
            if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo3, lVar3.m882getCutEK5gGoQ())) {
                return KeyCommand.CUT;
            }
            if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo3, lVar3.m881getCopyEK5gGoQ())) {
                return KeyCommand.COPY;
            }
            if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo3, lVar3.m896getTabEK5gGoQ())) {
                return KeyCommand.TAB;
            }
            return null;
        }
    }

    public static final class b implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f6006a;

        public b(f fVar) {
            this.f6006a = fVar;
        }

        @Override // androidx.compose.foundation.text.f
        /* JADX INFO: renamed from: map-ZmokQxo */
        public KeyCommand mo838mapZmokQxo(@NotNull KeyEvent keyEvent) {
            KeyCommand keyCommand = null;
            if (d4.d.m4691isShiftPressedZmokQxo(keyEvent) && d4.d.m4689isCtrlPressedZmokQxo(keyEvent)) {
                long jM4685getKeyZmokQxo = d4.d.m4685getKeyZmokQxo(keyEvent);
                l lVar = l.INSTANCE;
                if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo, lVar.m885getDirectionLeftEK5gGoQ())) {
                    keyCommand = KeyCommand.SELECT_LEFT_WORD;
                } else if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo, lVar.m886getDirectionRightEK5gGoQ())) {
                    keyCommand = KeyCommand.SELECT_RIGHT_WORD;
                } else if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo, lVar.m887getDirectionUpEK5gGoQ())) {
                    keyCommand = KeyCommand.SELECT_PREV_PARAGRAPH;
                } else if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo, lVar.m884getDirectionDownEK5gGoQ())) {
                    keyCommand = KeyCommand.SELECT_NEXT_PARAGRAPH;
                }
            } else if (d4.d.m4689isCtrlPressedZmokQxo(keyEvent)) {
                long jM4685getKeyZmokQxo2 = d4.d.m4685getKeyZmokQxo(keyEvent);
                l lVar2 = l.INSTANCE;
                if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo2, lVar2.m885getDirectionLeftEK5gGoQ())) {
                    keyCommand = KeyCommand.LEFT_WORD;
                } else if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo2, lVar2.m886getDirectionRightEK5gGoQ())) {
                    keyCommand = KeyCommand.RIGHT_WORD;
                } else if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo2, lVar2.m887getDirectionUpEK5gGoQ())) {
                    keyCommand = KeyCommand.PREV_PARAGRAPH;
                } else if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo2, lVar2.m884getDirectionDownEK5gGoQ())) {
                    keyCommand = KeyCommand.NEXT_PARAGRAPH;
                } else if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo2, lVar2.m889getHEK5gGoQ())) {
                    keyCommand = KeyCommand.DELETE_PREV_CHAR;
                } else if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo2, lVar2.m883getDeleteEK5gGoQ())) {
                    keyCommand = KeyCommand.DELETE_NEXT_WORD;
                } else if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo2, lVar2.m879getBackspaceEK5gGoQ())) {
                    keyCommand = KeyCommand.DELETE_PREV_WORD;
                } else if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo2, lVar2.m878getBackslashEK5gGoQ())) {
                    keyCommand = KeyCommand.DESELECT;
                }
            } else if (d4.d.m4691isShiftPressedZmokQxo(keyEvent)) {
                long jM4685getKeyZmokQxo3 = d4.d.m4685getKeyZmokQxo(keyEvent);
                l lVar3 = l.INSTANCE;
                if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo3, lVar3.m892getMoveHomeEK5gGoQ())) {
                    keyCommand = KeyCommand.SELECT_LINE_LEFT;
                } else if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo3, lVar3.m891getMoveEndEK5gGoQ())) {
                    keyCommand = KeyCommand.SELECT_LINE_RIGHT;
                }
            } else if (d4.d.m4688isAltPressedZmokQxo(keyEvent)) {
                long jM4685getKeyZmokQxo4 = d4.d.m4685getKeyZmokQxo(keyEvent);
                l lVar4 = l.INSTANCE;
                if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo4, lVar4.m879getBackspaceEK5gGoQ())) {
                    keyCommand = KeyCommand.DELETE_FROM_LINE_START;
                } else if (d4.a.m4377equalsimpl0(jM4685getKeyZmokQxo4, lVar4.m883getDeleteEK5gGoQ())) {
                    keyCommand = KeyCommand.DELETE_TO_LINE_END;
                }
            }
            return keyCommand == null ? this.f6006a.mo838mapZmokQxo(keyEvent) : keyCommand;
        }
    }

    @NotNull
    public static final f commonKeyMapping(@NotNull Function1<? super d4.b, Boolean> function1) {
        return new a(function1);
    }

    @NotNull
    public static final f getDefaultKeyMapping() {
        return f6004a;
    }
}
