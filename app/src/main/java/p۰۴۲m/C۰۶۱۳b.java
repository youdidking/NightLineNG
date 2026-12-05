package p۰۴۲m;

import M.m;
import Y1.n;
import c2.d;
import java.util.concurrent.CancellationException;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.c;
import p۰۴۵m2.q;

/* JADX INFO: renamed from: m.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۱۳b extends i implements c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C۰۶۲۴m f۹۰۵۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public q f۹۰۵۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۹۰۵۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C۰۶۱۵d f۹۰۵۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۹۰۵۵l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۶۲۰i f۹۰۵۶m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f۹۰۵۷n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ c f۹۰۵۸o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۱۳b(C۰۶۱۵d r3, Object obj, Y y3, long j3, c cVar, d dVar) {
        super(1, dVar);
        this.f۹۰۵۴k = r3;
        this.f۹۰۵۵l = obj;
        this.f۹۰۵۶m = y3;
        this.f۹۰۵۷n = j3;
        this.f۹۰۵۸o = cVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(d dVar) {
        return new C۰۶۱۳b(this.f۹۰۵۴k, this.f۹۰۵۵l, (Y) this.f۹۰۵۶m, this.f۹۰۵۷n, this.f۹۰۵۸o, dVar);
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        return ((C۰۶۱۳b) create((d) obj)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        q qVar;
        C۰۶۲۴m r3;
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۰۵۳j;
        int i4 = 1;
        C۰۶۱۵d r15 = this.f۹۰۵۴k;
        try {
            if (i3 == 0) {
                Y0.d.T(obj);
                r15.f۹۰۶۵c.f۹۱۴۵j = (r) r15.f۹۰۶۳a.f۹۱۴۹a.i(this.f۹۰۵۵l);
                r15.f۹۰۶۷e.setValue(this.f۹۰۵۶m.e());
                r15.f۹۰۶۶d.setValue(Boolean.TRUE);
                C۰۶۲۴m r4 = r15.f۹۰۶۵c;
                C۰۶۲۴m r6 = new C۰۶۲۴m(r4.f۹۱۴۳h, r4.f۹۱۴۴i.getValue(), AbstractC۰۶۱۶e.e(r4.f۹۱۴۵j), r4.f۹۱۴۶k, Long.MIN_VALUE, r4.f۹۱۴۸m);
                q qVar2 = new q();
                InterfaceC۰۶۲۰i r5 = this.f۹۰۵۶m;
                long j3 = this.f۹۰۵۷n;
                C۰۶۱۲a r16 = new C۰۶۱۲a(r15, r6, this.f۹۰۵۸o, qVar2, 0);
                this.f۹۰۵۱h = r6;
                this.f۹۰۵۲i = qVar2;
                this.f۹۰۵۳j = 1;
                if (AbstractC۰۶۱۶e.c(r6, r5, j3, r16, this) == aVar) {
                    return aVar;
                }
                qVar = qVar2;
                r3 = r6;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                qVar = this.f۹۰۵۲i;
                r3 = this.f۹۰۵۱h;
                Y0.d.T(obj);
            }
            if (!qVar.f۹۳۰۸h) {
                i4 = 2;
            }
            C۰۶۱۵d.b(r15);
            return new m(i4, 3, r3);
        } catch (CancellationException e3) {
            C۰۶۱۵d.b(r15);
            throw e3;
        }
    }
}
