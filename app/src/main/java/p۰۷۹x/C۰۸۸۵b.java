package p۰۷۹x;

import B.E;
import B.F;
import Y1.n;
import Z.f;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import p۰۰۱a0.C۰۴۵۰g;
import p۰۰۱a0.C۰۴۵۶m;
import p۰۰۱a0.C۰۴۵۷n;
import p۰۰۱a0.K;
import p۰۴۱l2.c;
import p۰۴۵m2.k;
import p۰۵۳o2.a;
import p۰۵۴p.c1;
import p۰۸۸z0.j;

/* JADX INFO: renamed from: x.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۸۵b extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۸۹۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f۱۱۸۹۹j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۸۸۵b(int i3, long j3) {
        super(1);
        this.f۱۱۸۹۸i = i3;
        this.f۱۱۸۹۹j = j3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۱۱۸۹۸i) {
            case 0:
                X.c cVar = (X.c) obj;
                float fD = f.d(cVar.f۶۶۶۲h.f()) / 2.0f;
                C۰۴۵۰g r3 = a.M(cVar, fD);
                int i3 = Build.VERSION.SDK_INT;
                long j3 = this.f۱۱۸۹۹j;
                return cVar.a(new c1(fD, r3, new C۰۴۵۶m(j3, 5, i3 >= 29 ? C۰۴۵۷n.f۶۹۷۰a.a(j3, 5) : new PorterDuffColorFilter(K.C(j3), K.F(5)))));
            default:
                ((j) obj).c(F.f۱۷۹c, new E(D.f۱۱۷۸۳h, this.f۱۱۸۹۹j, 2, true));
                return n.f۶۷۷۲a;
        }
    }
}
