package p۰۵۸r;

import N0.e;
import Y1.n;
import p۰۴۱l2.c;
import p۰۴۵m2.k;
import p۰۵۶q0.C۰۷۲۹n;
import p۰۵۶q0.O;
import p۰۵۶q0.P;

/* JADX INFO: renamed from: r.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۴۱a extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۷۲۹n f۱۰۱۸۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f۱۰۱۸۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۱۸۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۱۸۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۱۸۸m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ P f۱۰۱۸۹n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۱۹۰o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۷۴۱a(C۰۷۲۹n r3, float f3, int i3, int i4, int i5, P p3, int i6) {
        super(1);
        this.f۱۰۱۸۴i = r3;
        this.f۱۰۱۸۵j = f3;
        this.f۱۰۱۸۶k = i3;
        this.f۱۰۱۸۷l = i4;
        this.f۱۰۱۸۸m = i5;
        this.f۱۰۱۸۹n = p3;
        this.f۱۰۱۹۰o = i6;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        int i3;
        O o3 = (O) obj;
        boolean z3 = this.f۱۰۱۸۴i instanceof C۰۷۲۹n;
        P p3 = this.f۱۰۱۸۹n;
        int i4 = this.f۱۰۱۸۸m;
        int i5 = this.f۱۰۱۸۶k;
        float f3 = this.f۱۰۱۸۵j;
        if (z3) {
            i3 = 0;
        } else {
            i3 = !e.a(f3, Float.NaN) ? i5 : (this.f۱۰۱۸۷l - i4) - p3.f۱۰۰۴۴h;
        }
        if (!z3) {
            i5 = 0;
        } else if (e.a(f3, Float.NaN)) {
            i5 = (this.f۱۰۱۹۰o - i4) - p3.f۱۰۰۴۵i;
        }
        O.f(o3, p3, i3, i5);
        return n.f۶۷۷۲a;
    }
}
