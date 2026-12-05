package p۰۵۸r;

import Y1.n;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۴۵m2.k;
import p۰۵۶q0.J;
import p۰۵۶q0.O;
import p۰۵۶q0.P;

/* JADX INFO: renamed from: r.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۵۹t extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ P[] f۱۰۲۶۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۷۶۰u f۱۰۲۷۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۲۷۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ J f۱۰۲۷۲l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int[] f۱۰۲۷۳m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۷۵۹t(P[] pArr, C۰۷۶۰u r3, int i3, J j3, int[] iArr) {
        super(1);
        this.f۱۰۲۶۹i = pArr;
        this.f۱۰۲۷۰j = r3;
        this.f۱۰۲۷۱k = i3;
        this.f۱۰۲۷۲l = j3;
        this.f۱۰۲۷۳m = iArr;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        O o3 = (O) obj;
        P[] pArr = this.f۱۰۲۶۹i;
        int length = pArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            P p3 = pArr[i3];
            int i5 = i4 + 1;
            j.c(p3);
            Object objQ = p3.q();
            Q q3 = objQ instanceof Q ? (Q) objQ : null;
            N0.k layoutDirection = this.f۱۰۲۷۲l.getLayoutDirection();
            C۰۷۶۰u r10 = this.f۱۰۲۷۰j;
            r10.getClass();
            C۰۷۶۳x r9 = q3 != null ? q3.f۱۰۱۶۸c : null;
            int i6 = this.f۱۰۲۷۱k;
            O.d(o3, p3, r9 != null ? r9.a(i6 - p3.f۱۰۰۴۴h, layoutDirection) : r10.f۱۰۲۷۵b.a(0, i6 - p3.f۱۰۰۴۴h, layoutDirection), this.f۱۰۲۷۳m[i4]);
            i3++;
            i4 = i5;
        }
        return n.f۶۷۷۲a;
    }
}
