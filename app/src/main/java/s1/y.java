package s1;

import android.os.Bundle;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@E("navigation")
public class y extends F {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G f۱۰۸۶۸c;

    public y(G g3) {
        p۰۴۵m2.j.f(g3, "navigatorProvider");
        this.f۱۰۸۶۸c = g3;
    }

    @Override // s1.F
    public final void d(List list, C c3) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h hVar = (h) it.next();
            u uVar = hVar.f۱۰۷۸۶i;
            p۰۴۵m2.j.d(uVar, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            w wVar = (w) uVar;
            Bundle bundleG = hVar.g();
            int i3 = wVar.f۱۰۸۵۶r;
            String str = wVar.f۱۰۸۵۸t;
            if (i3 == 0 && str == null) {
                StringBuilder sb = new StringBuilder("no start destination defined via app:startDestination for ");
                int i4 = wVar.f۱۰۸۴۹n;
                sb.append(i4 != 0 ? String.valueOf(i4) : "the root navigation");
                throw new IllegalStateException(sb.toString().toString());
            }
            u uVarL = str != null ? wVar.l(str, false) : wVar.k(i3, false);
            if (uVarL == null) {
                if (wVar.f۱۰۸۵۷s == null) {
                    String strValueOf = wVar.f۱۰۸۵۸t;
                    if (strValueOf == null) {
                        strValueOf = String.valueOf(wVar.f۱۰۸۵۶r);
                    }
                    wVar.f۱۰۸۵۷s = strValueOf;
                }
                String str2 = wVar.f۱۰۸۵۷s;
                p۰۴۵m2.j.c(str2);
                throw new IllegalArgumentException(A.k.g("navigation destination ", str2, " is not a direct child of this NavGraph"));
            }
            F fB = this.f۱۰۸۶۸c.b(uVarL.f۱۰۸۴۳h);
            k kVarB = b();
            Bundle bundleC = uVarL.c(bundleG);
            z zVar = kVarB.f۱۰۸۱۰h;
            fB.d(X.d.F(V2.d.a(zVar.f۱۰۸۷۲a, uVarL, bundleC, zVar.g(), zVar.f۱۰۸۸۷p)), c3);
        }
    }

    @Override // s1.F
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public w a() {
        return new w(this);
    }
}
