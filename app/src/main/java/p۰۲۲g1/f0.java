package p۰۲۲g1;

import X.k;
import c2.g;
import c2.h;
import c2.i;
import p۰۴۱l2.e;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class f0 implements g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f0 f۸۳۹۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final P f۸۴۰۰i;

    public f0(f0 f0Var, P p3) {
        j.f(p3, "instance");
        this.f۸۳۹۹h = f0Var;
        this.f۸۴۰۰i = p3;
    }

    @Override // c2.i
    public final i A(h hVar) {
        return k.F(this, hVar);
    }

    @Override // c2.i
    public final Object G(Object obj, e eVar) {
        return eVar.invoke(obj, this);
    }

    @Override // c2.i
    public final g O(h hVar) {
        return k.y(this, hVar);
    }

    public final void c(InterfaceC۰۵۶۹i r3) {
        j.f(r3, "candidate");
        if (this.f۸۴۰۰i == r3) {
            throw new IllegalStateException("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.".toString());
        }
        f0 f0Var = this.f۸۳۹۹h;
        if (f0Var != null) {
            f0Var.c(r3);
        }
    }

    @Override // c2.g
    public final h getKey() {
        return e0.f۸۳۹۷h;
    }

    @Override // c2.i
    public final i k(i iVar) {
        return k.I(this, iVar);
    }
}
