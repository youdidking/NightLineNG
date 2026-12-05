package s1;

import B.X;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.C۰۵۰۸v;
import androidx.lifecycle.EnumC۰۵۰۲o;
import androidx.lifecycle.M;

/* JADX INFO: renamed from: s1.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۹۷g extends p۰۴۵m2.k implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۷۸۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ h f۱۰۷۸۴j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۷۹۷g(h hVar, int i3) {
        super(0);
        this.f۱۰۷۸۳i = i3;
        this.f۱۰۷۸۴j = hVar;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۱۰۷۸۳i) {
            case 0:
                h hVar = this.f۱۰۷۸۴j;
                Context context = hVar.f۱۰۷۸۵h;
                Context applicationContext = context != null ? context.getApplicationContext() : null;
                return new M(applicationContext instanceof Application ? (Application) applicationContext : null, hVar, hVar.g());
            default:
                h hVar2 = this.f۱۰۷۸۴j;
                if (!hVar2.f۱۰۷۹۴q) {
                    throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).".toString());
                }
                C۰۵۰۸v r3 = hVar2.f۱۰۷۹۲o;
                if (r3.f۷۵۱۷c == EnumC۰۵۰۲o.f۷۵۰۶h) {
                    throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.".toString());
                }
                C۰۷۹۵e r4 = new C۰۷۹۵e();
                r4.f۱۰۷۷۹a = (p۰۸۱x1.e) hVar2.f۱۰۷۹۳p.f۲۱۷d;
                r4.f۱۰۷۸۰b = r3;
                r4.f۱۰۷۸۱c = null;
                return ((C۰۷۹۶f) new X(hVar2, r4).f(p۰۴۵m2.v.a(C۰۷۹۶f.class))).f۱۰۷۸۲b;
        }
    }
}
