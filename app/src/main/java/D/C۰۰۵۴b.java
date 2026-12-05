package D;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.LinkedHashMap;
import p۰۰۱a0.AbstractC۰۴۴۷d;
import p۰۶۲s0.AbstractC۰۷۷۲g;

/* JADX INFO: renamed from: D.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۵۴b extends y implements s {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public r f۷۴۸E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public u f۷۴۹F;

    @Override // T.p
    public final void B0() {
        r rVar = this.f۷۴۸E;
        if (rVar != null) {
            Y();
            p۰۸۷z.s sVar = rVar.f۷۹۸k;
            u uVar = (u) ((LinkedHashMap) sVar.f۱۲۳۰۵i).get(this);
            if (uVar != null) {
                uVar.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) sVar.f۱۲۳۰۵i;
                u uVar2 = (u) linkedHashMap.get(this);
                if (uVar2 != null) {
                }
                linkedHashMap.remove(this);
                rVar.f۷۹۷j.add(uVar);
            }
        }
    }

    @Override // D.y
    public final void I0(p۰۵۵q.n nVar, long j3, float f3) {
        r rVarA = this.f۷۴۸E;
        if (rVarA == null) {
            rVarA = C.a(C.b((View) AbstractC۰۷۷۲g.i(this, AndroidCompositionLocals_androidKt.f۷۲۵۱f)));
            this.f۷۴۸E = rVarA;
            p۰۴۵m2.j.c(rVarA);
        }
        u uVarA = rVarA.a(this);
        uVarA.b(nVar, this.f۸۱۹v, j3, p۰۵۳o2.a.r0(f3), this.f۸۲۱x.a(), ((C۰۰۶۰h) this.f۸۲۲y.invoke()).f۷۶۶d, new A.h(3, this));
        this.f۷۴۹F = uVarA;
        AbstractC۰۷۷۲g.m(this);
    }

    @Override // D.y
    public final void J0(p۰۰۷c0.d dVar) {
        p۰۰۱a0.r rVarH = dVar.a0().h();
        u uVar = this.f۷۴۹F;
        if (uVar != null) {
            uVar.e(this.f۸۱۶B, this.f۸۲۱x.a(), ((C۰۰۶۰h) this.f۸۲۲y.invoke()).f۷۶۶d);
            uVar.draw(AbstractC۰۴۴۷d.a(rVarH));
        }
    }

    @Override // D.y
    public final void L0(p۰۵۵q.n nVar) {
        u uVar = this.f۷۴۹F;
        if (uVar != null) {
            uVar.d();
        }
    }

    @Override // D.s
    public final void Y() {
        this.f۷۴۹F = null;
        AbstractC۰۷۷۲g.m(this);
    }
}
