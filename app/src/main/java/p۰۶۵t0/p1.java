package p۰۶۵t0;

import H.C۰۲۱۶v;
import H.r;
import androidx.lifecycle.C۰۵۰۸v;
import androidx.lifecycle.EnumC۰۵۰۱n;
import androidx.lifecycle.InterfaceC۰۵۰۶t;
import com.youdidking.nightlineng.R;
import p۰۴۱l2.e;
import p۰۴۶n.G;

/* JADX INFO: loaded from: classes.dex */
public final class p1 implements r, androidx.lifecycle.r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C۰۸۴۵t f۱۱۳۱۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final r f۱۱۳۱۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f۱۱۳۱۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C۰۵۰۸v f۱۱۳۱۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f۱۱۳۱۸l = AbstractC۰۸۲۳h0.f۱۱۲۳۷a;

    public p1(C۰۸۴۵t r3, C۰۲۱۶v r4) {
        this.f۱۱۳۱۴h = r3;
        this.f۱۱۳۱۵i = r4;
    }

    @Override // H.r
    public final void a() {
        if (!this.f۱۱۳۱۶j) {
            this.f۱۱۳۱۶j = true;
            this.f۱۱۳۱۴h.getView().setTag(R.id.wrapped_composition_tag, null);
            C۰۵۰۸v r3 = this.f۱۱۳۱۷k;
            if (r3 != null) {
                r3.f(this);
            }
        }
        this.f۱۱۳۱۵i.a();
    }

    @Override // H.r
    public final void c(e eVar) {
        this.f۱۱۳۱۴h.setOnViewTreeOwnersAvailable(new G(this, 15, eVar));
    }

    @Override // androidx.lifecycle.r
    public final void e(InterfaceC۰۵۰۶t r3, EnumC۰۵۰۱n r4) {
        if (r4 == EnumC۰۵۰۱n.ON_DESTROY) {
            a();
        } else {
            if (r4 != EnumC۰۵۰۱n.ON_CREATE || this.f۱۱۳۱۶j) {
                return;
            }
            c(this.f۱۱۳۱۸l);
        }
    }
}
