package p۰۳۸l;

import H.Y0;
import N0.h;
import N0.j;
import Y1.n;
import p۰۰۷c0.d;
import p۰۴۱l2.c;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class B extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۸۷۳۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۸۷۳۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f۸۷۳۷k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(long j3, Y0 y3) {
        super(1);
        this.f۸۷۳۵i = 2;
        this.f۸۷۳۷k = j3;
        this.f۸۷۳۶j = y3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        P p3;
        c cVar;
        c cVar2;
        switch (this.f۸۷۳۵i) {
            case 0:
                D d3 = (D) this.f۸۷۳۶j;
                d3.getClass();
                int iOrdinal = ((v) obj).ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            throw new B1.c();
                        }
                        p3 = d3.f۸۷۵۰z.f۸۷۵۵a;
                    }
                    return new j(this.f۸۷۳۷k);
                }
                p3 = d3.f۸۷۴۹y.f۸۷۵۲a;
                p3.getClass();
                return new j(this.f۸۷۳۷k);
            case 1:
                v vVar = (v) obj;
                D d4 = (D) this.f۸۷۳۶j;
                N n3 = d4.f۸۷۴۹y.f۸۷۵۲a.f۸۷۷۰b;
                long j3 = this.f۸۷۳۷k;
                long j4 = 0;
                long j5 = (n3 == null || (cVar2 = n3.f۸۷۶۶a) == null) ? 0L : ((h) cVar2.i(new j(j3))).f۴۶۰۰a;
                N n4 = d4.f۸۷۵۰z.f۸۷۵۵a.f۸۷۷۰b;
                long j6 = (n4 == null || (cVar = n4.f۸۷۶۶a) == null) ? 0L : ((h) cVar.i(new j(j3))).f۴۶۰۰a;
                int iOrdinal2 = vVar.ordinal();
                if (iOrdinal2 == 0) {
                    j4 = j5;
                } else if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        throw new B1.c();
                    }
                    j4 = j6;
                }
                return new h(j4);
            default:
                d.W((d) obj, this.f۸۷۳۷k, 0L, 0L, X.k.r(((Number) ((Y0) this.f۸۷۳۶j).getValue()).floatValue(), 0.0f, 1.0f), 118);
                return n.f۶۷۷۲a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B(D d3, long j3, int i3) {
        super(1);
        this.f۸۷۳۵i = i3;
        this.f۸۷۳۶j = d3;
        this.f۸۷۳۷k = j3;
    }
}
