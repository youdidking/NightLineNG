package p۰۶۵t0;

import android.R;
import c1.c;
import c1.h;
import p۰۶۸u.k;
import p۰۸۸z0.a;
import p۰۸۸z0.i;
import p۰۸۸z0.j;
import p۰۸۸z0.n;
import p۰۸۸z0.t;

/* JADX INFO: renamed from: t0.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۸۵۵y {
    public static final void a(h hVar, n nVar) {
        if (M.l(nVar)) {
            t tVar = i.f۱۲۳۶۳a;
            t tVar2 = i.f۱۲۳۸۵w;
            j jVar = nVar.f۱۲۳۹۷d;
            a aVar = (a) k.e(jVar, tVar2);
            if (aVar != null) {
                hVar.a(new c(aVar.f۱۲۳۴۷a, R.id.accessibilityActionPageUp));
            }
            a aVar2 = (a) k.e(jVar, i.f۱۲۳۸۷y);
            if (aVar2 != null) {
                hVar.a(new c(aVar2.f۱۲۳۴۷a, R.id.accessibilityActionPageDown));
            }
            a aVar3 = (a) k.e(jVar, i.f۱۲۳۸۶x);
            if (aVar3 != null) {
                hVar.a(new c(aVar3.f۱۲۳۴۷a, R.id.accessibilityActionPageLeft));
            }
            a aVar4 = (a) k.e(jVar, i.f۱۲۳۸۸z);
            if (aVar4 != null) {
                hVar.a(new c(aVar4.f۱۲۳۴۷a, R.id.accessibilityActionPageRight));
            }
        }
    }
}
