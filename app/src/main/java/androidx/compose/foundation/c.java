package androidx.compose.foundation;

import T.n;
import T.p;
import T.q;
import p۰۴۶n.E;
import p۰۵۵q.l;
import p۰۶۲s0.U;
import p۰۶۵t0.M;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    static {
        int i3 = M.f۱۱۱۰۰e;
        new U() { // from class: androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1
            public final boolean equals(Object obj) {
                return this == obj;
            }

            public final int hashCode() {
                return System.identityHashCode(this);
            }

            @Override // p۰۶۲s0.U
            public final p l() {
                return new E();
            }

            @Override // p۰۶۲s0.U
            public final /* bridge */ /* synthetic */ void m(p pVar) {
            }
        };
    }

    public static final q a(q qVar, boolean z3, l lVar) {
        return qVar.j(z3 ? new FocusableElement(lVar) : n.f۶۴۶۹b);
    }
}
