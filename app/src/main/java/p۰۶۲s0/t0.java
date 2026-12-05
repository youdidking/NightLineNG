package p۰۶۲s0;

import H.C۰۱۸۱d;
import H.InterfaceC۰۱۸۳e;
import java.util.ArrayList;
import p۰۶۵t0.C۰۸۴۵t;

/* JADX INFO: loaded from: classes.dex */
public final class t0 implements InterfaceC۰۱۸۳e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f۱۰۷۲۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f۱۰۷۳۰b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f۱۰۷۳۱c;

    public t0(Object obj) {
        this.f۱۰۷۲۹a = obj;
        this.f۱۰۷۳۱c = obj;
    }

    @Override // H.InterfaceC۰۱۸۳e
    public final void a(int i3, Object obj) {
        ((E) this.f۱۰۷۳۱c).x(i3, (E) obj);
    }

    @Override // H.InterfaceC۰۱۸۳e
    public final void b(Object obj) {
        this.f۱۰۷۳۰b.add(this.f۱۰۷۳۱c);
        this.f۱۰۷۳۱c = obj;
    }

    @Override // H.InterfaceC۰۱۸۳e
    public final void c() {
        ArrayList arrayList = this.f۱۰۷۳۰b;
        if (!arrayList.isEmpty()) {
            this.f۱۰۷۳۱c = arrayList.remove(arrayList.size() - 1);
        } else {
            C۰۱۸۱d.Y("empty stack");
            throw null;
        }
    }

    @Override // H.InterfaceC۰۱۸۳e
    public final void clear() {
        this.f۱۰۷۳۰b.clear();
        this.f۱۰۷۳۱c = this.f۱۰۷۲۹a;
        ((E) this.f۱۰۷۲۹a).N();
    }

    @Override // H.InterfaceC۰۱۸۳e
    public final /* bridge */ /* synthetic */ void d(int i3, Object obj) {
    }

    @Override // H.InterfaceC۰۱۸۳e
    public final void e() {
        h0 h0Var = ((E) this.f۱۰۷۲۹a).f۱۰۴۸۸p;
        if (h0Var != null) {
            ((C۰۸۴۵t) h0Var).w();
        }
    }

    @Override // H.InterfaceC۰۱۸۳e
    public final void f(int i3, int i4, int i5) {
        ((E) this.f۱۰۷۳۱c).H(i3, i4, i5);
    }

    @Override // H.InterfaceC۰۱۸۳e
    public final Object g() {
        return this.f۱۰۷۳۱c;
    }

    @Override // H.InterfaceC۰۱۸۳e
    public final void h(int i3, int i4) {
        ((E) this.f۱۰۷۳۱c).O(i3, i4);
    }
}
