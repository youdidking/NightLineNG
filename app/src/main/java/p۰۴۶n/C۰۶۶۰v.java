package p۰۴۶n;

import Y1.n;
import Z.c;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.f;
import p۰۵۴p.C۰۶۶۶a0;
import p۰۵۵q.l;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: renamed from: n.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۶۰v extends i implements f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۵۱۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ C۰۶۶۶a0 f۹۵۱۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ long f۹۵۱۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C۰۶۶۱w f۹۵۱۹k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۶۰v(C۰۶۶۱w r3, d dVar) {
        super(3, dVar);
        this.f۹۵۱۹k = r3;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        long j3 = ((c) obj2).f۶۷۹۴a;
        C۰۶۶۰v r5 = new C۰۶۶۰v(this.f۹۵۱۹k, (d) obj3);
        r5.f۹۵۱۷i = (C۰۶۶۶a0) obj;
        r5.f۹۵۱۸j = j3;
        return r5.invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objE;
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۵۱۶h;
        n nVar = n.f۶۷۷۲a;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۶۶۶a0 r4 = this.f۹۵۱۷i;
            long j3 = this.f۹۵۱۸j;
            C۰۶۶۱w r8 = this.f۹۵۱۹k;
            if (r8.f۹۵۲۱A) {
                this.f۹۵۱۶h = 1;
                l lVar = r8.f۹۵۳۳w;
                if (lVar == null || (objE = AbstractC۰۸۸۳z.e(new C۰۶۴۳d(r4, j3, lVar, r8, null), this)) != aVar) {
                    objE = nVar;
                }
                if (objE == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return nVar;
    }
}
