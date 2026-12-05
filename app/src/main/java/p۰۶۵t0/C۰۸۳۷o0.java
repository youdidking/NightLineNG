package p۰۶۵t0;

import Y.h;
import Y.o;
import Y1.n;
import p۰۴۱l2.a;
import p۰۴۵m2.j;
import p۰۴۵m2.k;
import p۰۷۹x.O;
import p۰۸۱x1.e;

/* JADX INFO: renamed from: t0.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۳۷o0 extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۳۰۲i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۱۳۰۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۱۱۳۰۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۱۱۳۰۵l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۸۳۷o0(O o3, o oVar, boolean z3) {
        super(0);
        this.f۱۱۳۰۴k = o3;
        this.f۱۱۳۰۵l = oVar;
        this.f۱۱۳۰۳j = z3;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        P0 p0;
        switch (this.f۱۱۳۰۲i) {
            case 0:
                if (this.f۱۱۳۰۳j) {
                    e eVar = (e) this.f۱۱۳۰۴k;
                    eVar.getClass();
                    String str = (String) this.f۱۱۳۰۵l;
                    j.f(str, "key");
                    eVar.f۱۲۱۴۴a.c(str);
                }
                return n.f۶۷۷۲a;
            default:
                boolean z3 = !this.f۱۱۳۰۳j;
                O o3 = (O) this.f۱۱۳۰۴k;
                if (!o3.b()) {
                    ((o) this.f۱۱۳۰۵l).a(h.f۶۷۲۵m);
                } else if (z3 && (p0 = o3.f۱۱۸۱۸c) != null) {
                    ((C۰۸۳۱l0) p0).b();
                }
                return Boolean.TRUE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۸۳۷o0(boolean z3, e eVar, String str) {
        super(0);
        this.f۱۱۳۰۳j = z3;
        this.f۱۱۳۰۴k = eVar;
        this.f۱۱۳۰۵l = str;
    }
}
