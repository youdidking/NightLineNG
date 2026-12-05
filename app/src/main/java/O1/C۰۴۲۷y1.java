package O1;

import H.InterfaceC۰۱۸۲d0;
import java.util.List;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: O1.y1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۲۷y1 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f۶۰۷۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۶۰۷۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۶۰۷۸j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۴۲۷y1(List list, InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, c2.d dVar) {
        super(2, dVar);
        this.f۶۰۷۶h = list;
        this.f۶۰۷۷i = r3;
        this.f۶۰۷۸j = r4;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۴۲۷y1(this.f۶۰۷۶h, this.f۶۰۷۷i, this.f۶۰۷۸j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        C۰۴۲۷y1 r3 = (C۰۴۲۷y1) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2);
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        r3.invokeSuspend(nVar);
        return nVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        if (((String) this.f۶۰۷۷i.getValue()) == null) {
            this.f۶۰۷۸j.setValue(this.f۶۰۷۶h);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
