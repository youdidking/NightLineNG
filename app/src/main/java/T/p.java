package T;

import p۰۴۶n.E;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.InterfaceC۰۷۷۸m;
import p۰۶۲s0.b0;
import p۰۶۲s0.e0;
import p۰۶۵t0.C۰۸۴۵t;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.C۰۸۷۹v;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۷۸w2.X;
import p۰۷۸w2.a0;

/* JADX INFO: loaded from: classes.dex */
public abstract class p implements InterfaceC۰۷۷۸m {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public B2.e f۶۴۷۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۶۴۷۲j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p f۶۴۷۴l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p f۶۴۷۵m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public e0 f۶۴۷۶n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public b0 f۶۴۷۷o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f۶۴۷۸p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f۶۴۷۹q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f۶۴۸۰r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f۶۴۸۱s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f۶۴۸۲t;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p f۶۴۷۰h = this;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۶۴۷۳k = -1;

    public void D0() {
        if (this.f۶۴۸۲t) {
            C0();
        } else {
            Y0.d.R("reset() called on an unattached node");
            throw null;
        }
    }

    public void E0() {
        if (!this.f۶۴۸۲t) {
            Y0.d.R("Must run markAsAttached() prior to runAttachLifecycle");
            throw null;
        }
        if (!this.f۶۴۸۰r) {
            Y0.d.R("Must run runAttachLifecycle() only once after markAsAttached()");
            throw null;
        }
        this.f۶۴۸۰r = false;
        A0();
        this.f۶۴۸۱s = true;
    }

    public void F0() {
        if (!this.f۶۴۸۲t) {
            Y0.d.R("node detached multiple times");
            throw null;
        }
        if (!(this.f۶۴۷۷o != null)) {
            Y0.d.R("detach invoked on a node without a coordinator");
            throw null;
        }
        if (!this.f۶۴۸۱s) {
            Y0.d.R("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
            throw null;
        }
        this.f۶۴۸۱s = false;
        B0();
    }

    public void G0(p pVar) {
        this.f۶۴۷۰h = pVar;
    }

    public void H0(b0 b0Var) {
        this.f۶۴۷۷o = b0Var;
    }

    public final InterfaceC۰۸۸۲y w0() {
        B2.e eVar = this.f۶۴۷۱i;
        if (eVar != null) {
            return eVar;
        }
        B2.e eVarA = AbstractC۰۸۸۳z.a(((C۰۸۴۵t) AbstractC۰۷۷۲g.u(this)).getCoroutineContext().k(new a0((X) ((C۰۸۴۵t) AbstractC۰۷۷۲g.u(this)).getCoroutineContext().O(C۰۸۷۹v.f۱۱۷۶۲i))));
        this.f۶۴۷۱i = eVarA;
        return eVarA;
    }

    public boolean x0() {
        return !(this instanceof E);
    }

    public void y0() {
        if (!(!this.f۶۴۸۲t)) {
            Y0.d.R("node attached multiple times");
            throw null;
        }
        if (!(this.f۶۴۷۷o != null)) {
            Y0.d.R("attach invoked on a node without a coordinator");
            throw null;
        }
        this.f۶۴۸۲t = true;
        this.f۶۴۸۰r = true;
    }

    public void z0() {
        if (!this.f۶۴۸۲t) {
            Y0.d.R("Cannot detach a node that is not attached");
            throw null;
        }
        if (!(!this.f۶۴۸۰r)) {
            Y0.d.R("Must run runAttachLifecycle() before markAsDetached()");
            throw null;
        }
        if (!(!this.f۶۴۸۱s)) {
            Y0.d.R("Must run runDetachLifecycle() before markAsDetached()");
            throw null;
        }
        this.f۶۴۸۲t = false;
        B2.e eVar = this.f۶۴۷۱i;
        if (eVar != null) {
            AbstractC۰۸۸۳z.c(eVar, new A2.p("The Modifier.Node was detached", 2));
            this.f۶۴۷۱i = null;
        }
    }

    public void A0() {
    }

    public void B0() {
    }

    public void C0() {
    }
}
