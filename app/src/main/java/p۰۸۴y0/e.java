package p۰۸۴y0;

import Y1.n;
import Z.c;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۶۸u.k;
import p۰۸۸z0.h;
import p۰۸۸z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class e extends i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f۱۲۱۹۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۱۲۱۹۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ float f۱۲۱۹۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ f f۱۲۱۹۵k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, d dVar) {
        super(2, dVar);
        this.f۱۲۱۹۵k = fVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        e eVar = new e(this.f۱۲۱۹۵k, dVar);
        eVar.f۱۲۱۹۴j = ((Number) obj).floatValue();
        return eVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create(Float.valueOf(((Number) obj).floatValue()), (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean z3;
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۲۱۹۳i;
        if (i3 == 0) {
            Y0.d.T(obj);
            float f3 = this.f۱۲۱۹۴j;
            f fVar = this.f۱۲۱۹۵k;
            p۰۴۱l2.e eVar = (p۰۴۱l2.e) k.e(fVar.f۱۲۱۹۶a.f۱۲۳۹۷d, p۰۸۸z0.i.f۱۲۳۶۷e);
            if (eVar == null) {
                Y0.d.S("Required value was null.");
                throw null;
            }
            boolean z4 = ((h) fVar.f۱۲۱۹۶a.f۱۲۳۹۷d.b(q.f۱۲۴۳۷p)).f۱۲۳۶۱c;
            if (z4) {
                f3 = -f3;
            }
            c cVar = new c(X.d.g(0.0f, f3));
            this.f۱۲۱۹۲h = z4;
            this.f۱۲۱۹۳i = 1;
            obj = eVar.invoke(cVar, this);
            if (obj == aVar) {
                return aVar;
            }
            z3 = z4;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z3 = this.f۱۲۱۹۲h;
            Y0.d.T(obj);
        }
        float fE = c.e(((c) obj).f۶۷۹۴a);
        if (z3) {
            fE = -fE;
        }
        return new Float(fE);
    }
}
