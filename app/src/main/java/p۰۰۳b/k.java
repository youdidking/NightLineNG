package p۰۰۳b;

import D.t;
import E1.m;
import I1.N;
import Y1.n;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.M;
import p۰۴۱l2.a;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class k extends p۰۴۵m2.k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۷۶۶۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ l f۷۶۶۹j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(m mVar, int i3) {
        super(0);
        this.f۷۶۶۸i = i3;
        this.f۷۶۶۹j = mVar;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۷۶۶۸i) {
            case 0:
                l lVar = this.f۷۶۶۹j;
                return new M(lVar.getApplication(), lVar, lVar.getIntent() != null ? lVar.getIntent().getExtras() : null);
            case 1:
                this.f۷۶۶۹j.reportFullyDrawn();
                return n.f۶۷۷۲a;
            case 2:
                l lVar2 = this.f۷۶۶۹j;
                return new u(lVar2.f۷۶۷۵m, new k((m) lVar2, 1));
            default:
                m mVar = (m) this.f۷۶۶۹j;
                D d3 = new D(new t(6, mVar));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (j.a(Looper.myLooper(), Looper.getMainLooper())) {
                        mVar.f۶۴۹۲h.a(new C۰۵۲۰f(d3, 0, mVar));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new N(mVar, 5, d3));
                    }
                }
                return d3;
        }
    }
}
