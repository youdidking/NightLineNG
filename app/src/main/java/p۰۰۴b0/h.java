package p۰۰۴b0;

import p۰۳۱j.AbstractC۰۵۹۴i;
import p۰۳۱j.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f۷۷۴۷a;

    static {
        q qVar = d.f۷۷۲۱c;
        int i3 = qVar.f۷۷۱۸c;
        e eVar = new e(qVar, qVar, 1);
        l lVar = d.f۷۷۳۸t;
        int i4 = lVar.f۷۷۱۸c << 6;
        int i5 = qVar.f۷۷۱۸c;
        int i6 = i4 | i5;
        g gVar = new g(qVar, lVar, 0);
        int i7 = (i5 << 6) | lVar.f۷۷۱۸c;
        g gVar2 = new g(lVar, qVar, 0);
        q qVar2 = AbstractC۰۵۹۴i.f۸۵۸۳a;
        q qVar3 = new q();
        qVar3.i(i3 | (i3 << 6), eVar);
        qVar3.i(i6, gVar);
        qVar3.i(i7, gVar2);
        f۷۷۴۷a = qVar3;
    }
}
