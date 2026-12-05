package E1;

import B.X;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.Q;
import com.youdidking.nightlineng.MainActivity;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends p۰۰۳b.l implements W1.b {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public X f۱۸۵۳B;
    public volatile U1.b C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final Object f۱۸۵۴D = new Object();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f۱۸۵۵E = false;

    public m() {
        l lVar = new l((MainActivity) this);
        p۰۰۸d.a aVar = this.f۷۶۷۱i;
        aVar.getClass();
        Context context = aVar.f۷۹۳۳b;
        if (context != null) {
            lVar.a(context);
        }
        aVar.f۷۹۳۲a.add(lVar);
    }

    @Override // androidx.lifecycle.InterfaceC۰۴۹۷j
    public final Q f() {
        Q q3 = (Q) this.f۷۶۸۷y.getValue();
        ((e) ((T1.a) p۰۰۰a.a.W(this, T1.a.class))).getClass();
        Map mapEmptyMap = Collections.emptyMap();
        j jVar = new j();
        q3.getClass();
        return new T1.e(mapEmptyMap, q3, jVar);
    }

    @Override // W1.b
    public final Object generatedComponent() {
        return j().generatedComponent();
    }

    public final U1.b j() {
        if (this.C == null) {
            synchronized (this.f۱۸۵۴D) {
                try {
                    if (this.C == null) {
                        this.C = new U1.b((Activity) this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.C;
    }

    @Override // p۰۰۳b.l, T0.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getApplication() instanceof W1.b) {
            U1.b bVar = (U1.b) j().f۶۵۲۹k;
            X x3 = ((U1.d) new X((p۰۰۳b.l) bVar.f۶۵۲۸j, new T1.c(1, (p۰۰۳b.l) bVar.f۶۵۲۹k)).f(p۰۴۵m2.v.a(U1.d.class))).f۶۵۳۲c;
            this.f۱۸۵۳B = x3;
            if (((p1.b) x3.f۲۳۱h) == null) {
                x3.f۲۳۱h = a();
            }
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        X x3 = this.f۱۸۵۳B;
        if (x3 != null) {
            x3.f۲۳۱h = null;
        }
    }
}
