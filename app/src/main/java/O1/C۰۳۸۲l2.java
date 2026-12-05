package O1;

import H.InterfaceC۰۱۸۲d0;
import android.content.Context;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: O1.l2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۸۲l2 extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۵۶۳۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ H.Y0 f۵۶۳۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Context f۵۶۳۴j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۳۸۲l2(B2.e eVar, InterfaceC۰۱۸۲d0 r3, Context context, c2.d dVar) {
        super(2, dVar);
        this.f۵۶۳۲h = eVar;
        this.f۵۶۳۳i = r3;
        this.f۵۶۳۴j = context;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        return new C۰۳۸۲l2((B2.e) this.f۵۶۳۲h, (InterfaceC۰۱۸۲d0) this.f۵۶۳۳i, this.f۵۶۳۴j, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        C۰۳۸۲l2 r3 = (C۰۳۸۲l2) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2);
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        r3.invokeSuspend(nVar);
        return nVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        if (((H1.o) this.f۵۶۳۳i.getValue()).f۳۲۲۷h == 1) {
            AbstractC۰۸۸۳z.r(this.f۵۶۳۲h, null, 0, new C۰۳۷۸k2(this.f۵۶۳۴j, null), 3);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
