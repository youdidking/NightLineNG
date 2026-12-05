package p۰۴۰l1;

import G0.C۰۱۷۲l;
import X.d;
import X.k;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class e extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f۸۸۷۱a;

    public e(f fVar) {
        this.f۸۸۷۱a = fVar;
    }

    @Override // X.d
    public final void G(Throwable th) {
        this.f۸۸۷۱a.f۸۸۷۲a.e(th);
    }

    @Override // X.d
    public final void H(H2.e eVar) {
        f fVar = this.f۸۸۷۱a;
        fVar.f۸۸۷۴c = eVar;
        H2.e eVar2 = fVar.f۸۸۷۴c;
        i iVar = fVar.f۸۸۷۲a;
        fVar.f۸۸۷۳b = new C۰۱۷۲l(eVar2, iVar.f۸۸۸۳g, iVar.f۸۸۸۵i, Build.VERSION.SDK_INT >= 34 ? m.a() : k.z());
        fVar.f۸۸۷۲a.f();
    }
}
