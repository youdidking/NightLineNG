package Q;

import H.J;
import R.r;
import java.util.Map;
import p۰۳۸l.C۰۶۰۷l;
import p۰۶۶t1.o;

/* JADX INFO: loaded from: classes.dex */
public final class g implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۶۱۵۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f۶۱۵۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f۶۱۵۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f۶۱۵۴d;

    public g(r rVar, Object obj, C۰۶۰۷l r4) {
        this.f۶۱۵۱a = 1;
        this.f۶۱۵۳c = rVar;
        this.f۶۱۵۲b = obj;
        this.f۶۱۵۴d = r4;
    }

    @Override // H.J
    public final void a() {
        switch (this.f۶۱۵۱a) {
            case 0:
                h hVar = (h) this.f۶۱۵۴d;
                Map map = hVar.f۶۱۵۶a;
                f fVar = (f) this.f۶۱۵۳c;
                if (fVar.f۶۱۴۹b) {
                    Map mapE = fVar.f۶۱۵۰c.e();
                    boolean zIsEmpty = mapE.isEmpty();
                    Object obj = fVar.f۶۱۴۸a;
                    if (zIsEmpty) {
                        map.remove(obj);
                    } else {
                        map.put(obj, mapE);
                    }
                }
                hVar.f۶۱۵۷b.remove(this.f۶۱۵۲b);
                break;
            case 1:
                r rVar = (r) this.f۶۱۵۳c;
                Object obj2 = this.f۶۱۵۲b;
                rVar.remove(obj2);
                ((C۰۶۰۷l) this.f۶۱۵۴d).f۸۸۰۱d.g(obj2);
                break;
            default:
                s1.k kVarB = ((o) this.f۶۱۵۳c).b();
                s1.h hVar2 = (s1.h) this.f۶۱۵۴d;
                kVarB.b(hVar2);
                ((r) this.f۶۱۵۲b).remove(hVar2);
                break;
        }
    }

    public /* synthetic */ g(Object obj, Object obj2, Object obj3, int i3) {
        this.f۶۱۵۱a = i3;
        this.f۶۱۵۳c = obj;
        this.f۶۱۵۴d = obj2;
        this.f۶۱۵۲b = obj3;
    }
}
