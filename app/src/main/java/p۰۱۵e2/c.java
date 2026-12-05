package p۰۱۵e2;

import B2.AbstractC۰۰۴۱a;
import B2.h;
import c2.d;
import c2.e;
import c2.f;
import c2.g;
import c2.i;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p۰۴۵m2.j;
import p۰۷۸w2.AbstractC۰۸۷۸u;
import p۰۷۸w2.C۰۸۶۵g;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends a {
    private final i _context;
    private transient d intercepted;

    public c(d dVar) {
        this(dVar, dVar != null ? dVar.getContext() : null);
    }

    @Override // c2.d
    public i getContext() {
        i iVar = this._context;
        j.c(iVar);
        return iVar;
    }

    public final d intercepted() {
        d hVar = this.intercepted;
        if (hVar == null) {
            f fVar = (f) getContext().O(e.f۷۹۱۶h);
            hVar = fVar != null ? new h((AbstractC۰۸۷۸u) fVar, this) : this;
            this.intercepted = hVar;
        }
        return hVar;
    }

    @Override // p۰۱۵e2.a
    public void releaseIntercepted() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        d dVar = this.intercepted;
        if (dVar != null && dVar != this) {
            g gVarO = getContext().O(e.f۷۹۱۶h);
            j.c(gVarO);
            h hVar = (h) dVar;
            do {
                atomicReferenceFieldUpdater = h.f۶۰۱o;
            } while (atomicReferenceFieldUpdater.get(hVar) == AbstractC۰۰۴۱a.f۵۹۱d);
            Object obj = atomicReferenceFieldUpdater.get(hVar);
            C۰۸۶۵g r3 = obj instanceof C۰۸۶۵g ? (C۰۸۶۵g) obj : null;
            if (r3 != null) {
                r3.m();
            }
        }
        this.intercepted = b.f۸۰۷۵h;
    }

    public c(d dVar, i iVar) {
        super(dVar);
        this._context = iVar;
    }
}
