package p۰۸۷z;

import Q0.f;
import Y1.n;
import android.view.View;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۶۵t0.T;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class d extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۲۲۷۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۱۲۲۷۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ T f۱۲۲۷۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c f۱۲۲۸۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ f f۱۲۲۸۱l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ u f۱۲۲۸۲m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(T t3, f fVar, f fVar2, u uVar, c2.d dVar) {
        super(2, dVar);
        this.f۱۲۲۷۹j = t3;
        this.f۱۲۲۸۰k = fVar;
        this.f۱۲۲۸۱l = fVar2;
        this.f۱۲۲۸۲m = uVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        d dVar2 = new d(this.f۱۲۲۷۹j, (f) this.f۱۲۲۸۰k, this.f۱۲۲۸۱l, this.f۱۲۲۸۲m, dVar);
        dVar2.f۱۲۲۷۸i = obj;
        return dVar2;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((d) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(n.f۶۷۷۲a);
        return a.f۸۰۵۰h;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۲۲۷۷h;
        f fVar = this.f۱۲۲۸۱l;
        try {
            if (i3 != 0) {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(obj);
                throw new B1.c();
            }
            Y0.d.T(obj);
            InterfaceC۰۸۸۲y r11 = (InterfaceC۰۸۸۲y) this.f۱۲۲۷۸i;
            w wVar = x.f۱۲۳۳۲a;
            T t3 = this.f۱۲۲۷۹j;
            View view = t3.f۱۱۱۵۰h;
            wVar.getClass();
            s sVar = new s(view);
            y yVar = new y(t3.f۱۱۱۵۰h, new C۰۹۱۱c(this.f۱۲۲۸۲m), sVar);
            if (p۰۸۳y.d.f۱۲۱۷۱a) {
                AbstractC۰۸۸۳z.r(r11, null, 0, new C۰۹۱۰b(fVar, sVar, null), 3);
            }
            c cVar = this.f۱۲۲۸۰k;
            if (cVar != null) {
                cVar.i(yVar);
            }
            fVar.f۱۲۲۹۰c = yVar;
            this.f۱۲۲۷۷h = 1;
            t3.a(yVar, this);
            return aVar;
        } catch (Throwable th) {
            fVar.f۱۲۲۹۰c = null;
            throw th;
        }
    }
}
