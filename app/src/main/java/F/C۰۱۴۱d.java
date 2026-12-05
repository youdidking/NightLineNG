package F;

import E.C۰۱۰۳o;
import p۰۴۲m.AbstractC۰۶۱۶e;

/* JADX INFO: renamed from: F.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۴۱d extends p۰۱۵e2.i implements p۰۴۱l2.g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۹۸۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ C۰۱۵۳p f۱۹۸۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ B f۱۹۸۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f۱۹۸۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C۰۱۵۵s f۱۹۸۹l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ float f۱۹۹۰m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۱۴۱d(C۰۱۵۵s r3, float f3, c2.d dVar) {
        super(4, dVar);
        this.f۱۹۸۹l = r3;
        this.f۱۹۹۰m = f3;
    }

    @Override // p۰۴۱l2.g
    public final Object e(Object obj, Object obj2, Object obj3, Object obj4) {
        C۰۱۴۱d r3 = new C۰۱۴۱d(this.f۱۹۸۹l, this.f۱۹۹۰m, (c2.d) obj4);
        r3.f۱۹۸۶i = (C۰۱۵۳p) obj;
        r3.f۱۹۸۷j = (B) obj2;
        r3.f۱۹۸۸k = obj3;
        return r3.invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۱۹۸۵h;
        if (i3 == 0) {
            Y0.d.T(obj);
            C۰۱۵۳p r11 = this.f۱۹۸۶i;
            float fD = this.f۱۹۸۷j.d(this.f۱۹۸۸k);
            if (!Float.isNaN(fD)) {
                p۰۴۵m2.r rVar = new p۰۴۵m2.r();
                C۰۱۵۵s r3 = this.f۱۹۸۹l;
                float fH = Float.isNaN(r3.f۲۰۴۴i.h()) ? 0.0f : r3.f۲۰۴۴i.h();
                rVar.f۹۳۰۹h = fH;
                C۰۱۰۳o r8 = new C۰۱۰۳o(r11, 5, rVar);
                this.f۱۹۸۶i = null;
                this.f۱۹۸۷j = null;
                this.f۱۹۸۵h = 1;
                if (AbstractC۰۶۱۶e.b(fH, fD, this.f۱۹۹۰m, r3.f۲۰۳۸c, r8, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
