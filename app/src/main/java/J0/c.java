package J0;

import G0.C۰۱۷۲l;
import G0.M;
import G0.N;
import G0.p;
import G0.q;
import G0.v;
import G0.w;
import G0.z;
import H.C۰۲۰۷q;
import Y1.n;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteQuery;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class c extends p۰۴۵m2.k implements p۰۴۱l2.g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۴۰۲۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۴۰۲۹j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i3, Object obj) {
        super(4);
        this.f۴۰۲۸i = i3;
        this.f۴۰۲۹j = obj;
    }

    @Override // p۰۴۱l2.g
    public final Object e(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.f۴۰۲۸i) {
            case 0:
                int i3 = ((v) obj3).f۲۴۶۰a;
                int i4 = ((w) obj4).f۲۴۶۱a;
                d dVar = (d) this.f۴۰۲۹j;
                N nB = ((q) dVar.f۴۰۳۴e).b((p) obj, (z) obj2, i3, i4);
                if (nB instanceof M) {
                    Object obj5 = ((M) nB).f۲۳۹۸h;
                    p۰۴۵m2.j.d(obj5, "null cannot be cast to non-null type android.graphics.Typeface");
                    return (Typeface) obj5;
                }
                C۰۱۷۲l r4 = new C۰۱۷۲l(nB, dVar.f۴۰۳۹j);
                dVar.f۴۰۳۹j = r4;
                Object obj6 = r4.f۲۴۴۳d;
                p۰۴۵m2.j.d(obj6, "null cannot be cast to non-null type android.graphics.Typeface");
                return (Typeface) obj6;
            case 1:
                p۰۶۱s.c cVar = (p۰۶۱s.c) obj;
                ((Number) obj2).intValue();
                C۰۲۰۷q r5 = (C۰۲۰۷q) obj3;
                int iIntValue = ((Number) obj4).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= r5.g(cVar) ? 4 : 2;
                }
                if ((iIntValue & 131) == 130 && r5.F()) {
                    r5.U();
                } else {
                    ((p۰۴۱l2.f) this.f۴۰۲۹j).f(cVar, r5, Integer.valueOf(iIntValue & 14));
                }
                return n.f۶۷۷۲a;
            default:
                SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
                p۰۴۵m2.j.c(sQLiteQuery);
                ((p۰۸۵y1.d) this.f۴۰۲۹j).z(new p۰۸۹z1.h(sQLiteQuery));
                return new SQLiteCursor((SQLiteCursorDriver) obj2, (String) obj3, sQLiteQuery);
        }
    }
}
