package p۰۴۲m;

import H.InterfaceC۰۱۸۲d0;
import H.Y0;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۴۵m2.j;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: m.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۱۷f extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۰۹۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۹۱۰۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۶۱۵d f۹۱۰۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Y0 f۹۱۰۲k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Y0 f۹۱۰۳l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۱۷f(Object obj, C۰۶۱۵d r3, InterfaceC۰۱۸۲d0 r4, InterfaceC۰۱۸۲d0 r5, d dVar) {
        super(2, dVar);
        this.f۹۱۰۰i = obj;
        this.f۹۱۰۱j = r3;
        this.f۹۱۰۲k = r4;
        this.f۹۱۰۳l = r5;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new C۰۶۱۷f(this.f۹۱۰۰i, this.f۹۱۰۱j, (InterfaceC۰۱۸۲d0) this.f۹۱۰۲k, (InterfaceC۰۱۸۲d0) this.f۹۱۰۳l, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۶۱۷f) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۰۹۹h;
        C۰۶۱۵d r3 = this.f۹۱۰۱j;
        if (i3 == 0) {
            Y0.d.T(obj);
            if (!j.a(this.f۹۱۰۰i, r3.f۹۰۶۷e.getValue())) {
                P p3 = AbstractC۰۶۱۹h.f۹۱۲۳a;
                InterfaceC۰۶۲۳l r6 = (InterfaceC۰۶۲۳l) this.f۹۱۰۲k.getValue();
                this.f۹۰۹۹h = 1;
                if (C۰۶۱۵d.c(this.f۹۱۰۱j, this.f۹۱۰۰i, r6, null, this, 12) == aVar) {
                    return aVar;
                }
            }
            return n.f۶۷۷۲a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Y0.d.T(obj);
        P p4 = AbstractC۰۶۱۹h.f۹۱۲۳a;
        c cVar = (c) this.f۹۱۰۳l.getValue();
        if (cVar != null) {
            cVar.i(r3.d());
        }
        return n.f۶۷۷۲a;
    }
}
