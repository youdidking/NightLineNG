package p۰۷۹x;

import B.Z;
import H0.A;
import H0.B;
import H0.m;
import H0.t;
import Y.r;
import Y1.n;
import p۰۴۱l2.c;
import p۰۴۵m2.k;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: x.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۹۰۱s extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ O f۱۲۰۹۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۲۰۹۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۲۰۹۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ B f۱۲۰۹۵l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ A f۱۲۰۹۶m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ m f۱۲۰۹۷n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ t f۱۲۰۹۸o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Z f۱۲۰۹۹p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۱۲۱۰۰q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ p۰۶۸u.c f۱۲۱۰۱r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۹۰۱s(O o3, boolean z3, boolean z4, B b3, A a3, m mVar, t tVar, Z z5, InterfaceC۰۸۸۲y r9, p۰۶۸u.c cVar) {
        super(1);
        this.f۱۲۰۹۲i = o3;
        this.f۱۲۰۹۳j = z3;
        this.f۱۲۰۹۴k = z4;
        this.f۱۲۰۹۵l = b3;
        this.f۱۲۰۹۶m = a3;
        this.f۱۲۰۹۷n = mVar;
        this.f۱۲۰۹۸o = tVar;
        this.f۱۲۰۹۹p = z5;
        this.f۱۲۱۰۰q = r9;
        this.f۱۲۱۰۱r = cVar;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        n0 n0VarD;
        r rVar = (r) obj;
        O o3 = this.f۱۲۰۹۲i;
        if (o3.b() != rVar.a()) {
            o3.f۱۱۸۲۱f.setValue(Boolean.valueOf(rVar.a()));
            if (o3.b() && this.f۱۲۰۹۳j && !this.f۱۲۰۹۴k) {
                L.j(this.f۱۲۰۹۵l, o3, this.f۱۲۰۹۶m, this.f۱۲۰۹۷n, this.f۱۲۰۹۸o);
            } else {
                L.g(o3);
            }
            if (rVar.a() && (n0VarD = o3.d()) != null) {
                AbstractC۰۸۸۳z.r(this.f۱۲۱۰۰q, null, 0, new r(this.f۱۲۱۰۱r, this.f۱۲۰۹۶m, this.f۱۲۰۹۲i, n0VarD, this.f۱۲۰۹۸o, null), 3);
            }
            if (!rVar.a()) {
                this.f۱۲۰۹۹p.g(null);
            }
        }
        return n.f۶۷۷۲a;
    }
}
