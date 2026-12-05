package B;

import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import p۰۰۱a0.C۰۴۵۰g;
import p۰۰۱a0.C۰۴۵۶m;
import p۰۰۱a0.C۰۴۵۷n;

/* JADX INFO: renamed from: B.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۱۲i extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f۳۱۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۳۱۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f۳۱۲k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۰۱۲i(long j3, p۰۴۱l2.a aVar, boolean z3) {
        super(1);
        this.f۳۱۰i = j3;
        this.f۳۱۱j = aVar;
        this.f۳۱۲k = z3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        X.c cVar = (X.c) obj;
        C۰۴۵۰g r3 = p۰۵۳o2.a.M(cVar, Z.f.d(cVar.f۶۶۶۲h.f()) / 2.0f);
        int i3 = Build.VERSION.SDK_INT;
        long j3 = this.f۳۱۰i;
        return cVar.a(new C۰۰۱۱h(this.f۳۱۱j, this.f۳۱۲k, r3, new C۰۴۵۶m(j3, 5, i3 >= 29 ? C۰۴۵۷n.f۶۹۷۰a.a(j3, 5) : new PorterDuffColorFilter(p۰۰۱a0.K.C(j3), p۰۰۱a0.K.F(5)))));
    }
}
