package p۰۶۲s0;

import T.p;
import Y1.n;
import p۰۴۱l2.a;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۶۲۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ b0 f۱۰۶۲۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p f۱۰۶۳۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C۰۷۷۰e f۱۰۶۳۱l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f۱۰۶۳۲m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C۰۷۸۳s f۱۰۶۳۳n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۰۶۳۴o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۰۶۳۵p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ float f۱۰۶۳۶q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a0(b0 b0Var, p pVar, C۰۷۷۰e r3, long j3, C۰۷۸۳s r6, boolean z3, boolean z4, float f3, int i3) {
        super(0);
        this.f۱۰۶۲۸i = i3;
        this.f۱۰۶۲۹j = b0Var;
        this.f۱۰۶۳۰k = pVar;
        this.f۱۰۶۳۱l = r3;
        this.f۱۰۶۳۲m = j3;
        this.f۱۰۶۳۳n = r6;
        this.f۱۰۶۳۴o = z3;
        this.f۱۰۶۳۵p = z4;
        this.f۱۰۶۳۶q = f3;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۱۰۶۲۸i) {
            case 0:
                p pVarE = AbstractC۰۷۷۲g.e(this.f۱۰۶۳۰k, this.f۱۰۶۳۱l.c());
                boolean z3 = this.f۱۰۶۳۵p;
                b0 b0Var = this.f۱۰۶۲۹j;
                C۰۷۷۰e r6 = this.f۱۰۶۳۱l;
                long j3 = this.f۱۰۶۳۲m;
                C۰۷۸۳s r15 = this.f۱۰۶۳۳n;
                boolean z4 = this.f۱۰۶۳۴o;
                if (pVarE == null) {
                    b0Var.V0(r6, j3, r15, z4, z3);
                } else {
                    b0Var.getClass();
                    float f3 = this.f۱۰۶۳۶q;
                    r15.c(pVarE, f3, z3, new a0(b0Var, pVarE, r6, j3, r15, z4, z3, f3, 0));
                }
                break;
            default:
                this.f۱۰۶۲۹j.h1(AbstractC۰۷۷۲g.e(this.f۱۰۶۳۰k, this.f۱۰۶۳۱l.c()), this.f۱۰۶۳۱l, this.f۱۰۶۳۲m, this.f۱۰۶۳۳n, this.f۱۰۶۳۴o, this.f۱۰۶۳۵p, this.f۱۰۶۳۶q);
                break;
        }
        return n.f۶۷۷۲a;
    }
}
