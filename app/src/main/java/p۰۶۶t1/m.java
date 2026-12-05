package p۰۶۶t1;

import R.r;
import java.util.List;
import p۰۴۱l2.c;
import p۰۴۲m.I;
import p۰۴۵m2.k;
import s1.h;

/* JADX INFO: loaded from: classes.dex */
public final class m extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h f۱۱۴۷۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۱۴۷۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ List f۱۱۴۷۸k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(r rVar, h hVar, boolean z3) {
        super(1);
        this.f۱۱۴۷۶i = hVar;
        this.f۱۱۴۷۷j = z3;
        this.f۱۱۴۷۸k = rVar;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        r rVar = (r) this.f۱۱۴۷۸k;
        boolean z3 = this.f۱۱۴۷۷j;
        h hVar = this.f۱۱۴۷۶i;
        l lVar = new l(rVar, hVar, z3);
        hVar.f۱۰۷۹۲o.a(lVar);
        return new I(hVar, 9, lVar);
    }
}
