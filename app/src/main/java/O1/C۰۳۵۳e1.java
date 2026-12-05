package O1;

import H.InterfaceC۰۱۸۲d0;
import java.util.List;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: O1.e1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۵۳e1 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۵۴۱۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f۵۴۱۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ L1.f f۵۴۱۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۴۱۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۴۱۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۴۱۸m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۴۱۹n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۴۲۰o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۴۲۱p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۳۵۳e1(String str, L1.f fVar, InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, InterfaceC۰۱۸۲d0 r5, InterfaceC۰۱۸۲d0 r6, InterfaceC۰۱۸۲d0 r7, InterfaceC۰۱۸۲d0 r8, c2.d dVar) {
        super(2, dVar);
        this.f۵۴۱۴i = str;
        this.f۵۴۱۵j = fVar;
        this.f۵۴۱۶k = r3;
        this.f۵۴۱۷l = r4;
        this.f۵۴۱۸m = r5;
        this.f۵۴۱۹n = r6;
        this.f۵۴۲۰o = r7;
        this.f۵۴۲۱p = r8;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۳۵۳e1(this.f۵۴۱۴i, this.f۵۴۱۵j, this.f۵۴۱۶k, this.f۵۴۱۷l, this.f۵۴۱۸m, this.f۵۴۱۹n, this.f۵۴۲۰o, this.f۵۴۲۱p, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۳۵۳e1) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۵۴۱۳h;
        if (i3 == 0) {
            Y0.d.T(obj);
            D2.c cVar = p۰۷۸w2.F.f۱۱۶۷۷b;
            C۰۳۴۹d1 r3 = new C۰۳۴۹d1(this.f۵۴۱۴i, this.f۵۴۱۵j, this.f۵۴۱۶k, this.f۵۴۱۷l, null);
            this.f۵۴۱۳h = 1;
            obj = AbstractC۰۸۸۳z.z(cVar, r3, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        Object obj2 = ((Y1.j) obj).f۶۷۶۴h;
        List list = AbstractC۰۳۵۷f1.f۵۴۳۵a;
        this.f۵۴۱۸m.setValue(Boolean.FALSE);
        Throwable thA = Y1.j.a(obj2);
        if (thA == null) {
            L1.e eVar = (L1.e) obj2;
            this.f۵۴۱۹n.setValue(eVar);
            this.f۵۴۱۷l.setValue(100);
            I1.L.f۳۵۲۶a.b("INSTALL", "Panel installed (panel " + eVar.f۴۴۲۱e + ", " + (eVar.f۴۴۲۴h ? "verified" : "not yet answering") + ")");
            this.f۵۴۲۰o.setValue(Boolean.TRUE);
        } else {
            String message = thA.getMessage();
            if (message == null) {
                message = "Install failed";
            }
            this.f۵۴۲۱p.setValue(message);
            I1.L.f۳۵۲۶a.b("INSTALL", "Panel install failed: ".concat(message));
        }
        return Y1.n.f۶۷۷۲a;
    }
}
