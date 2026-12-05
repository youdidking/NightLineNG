package c;

import B.Z;
import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import Y1.n;
import p۰۴۵m2.k;
import p۰۷۹x.L;
import s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class b extends k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۷۸۶۹i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۷۸۷۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f۷۸۷۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۷۸۷۲l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Z z3, boolean z4, int i3) {
        super(2);
        this.f۷۸۷۲l = z3;
        this.f۷۸۷۰j = z4;
        this.f۷۸۷۱k = i3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        int i3 = this.f۷۸۶۹i;
        C۰۲۰۷q r3 = (C۰۲۰۷q) obj;
        ((Number) obj2).intValue();
        switch (i3) {
            case 0:
                int i4 = this.f۷۸۷۱k | 1;
                Y0.d.a(this.f۷۸۷۰j, (m) ((p۰۴۱l2.a) this.f۷۸۷۲l), r3, i4);
                break;
            default:
                L.f((Z) this.f۷۸۷۲l, this.f۷۸۷۰j, r3, C۰۱۸۱d.Z(this.f۷۸۷۱k | 1));
                break;
        }
        return n.f۶۷۷۲a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(boolean z3, m mVar, int i3) {
        super(2);
        this.f۷۸۷۰j = z3;
        this.f۷۸۷۲l = mVar;
        this.f۷۸۷۱k = i3;
    }
}
