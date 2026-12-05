package E;

import H.C۰۲۰۷q;
import p۰۵۸r.AbstractC۰۷۵۶p;

/* JADX INFO: renamed from: E.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۷۶f extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f۱۳۸۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f۱۳۸۸j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۰۷۶f(float f3, float f4) {
        super(2);
        this.f۱۳۸۷i = f3;
        this.f۱۳۸۸j = f4;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        C۰۲۰۷q r3 = (C۰۲۰۷q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && r3.F()) {
            r3.U();
        } else {
            AbstractC۰۷۵۶p.a(androidx.compose.foundation.layout.c.j(T.n.f۶۴۶۹b, this.f۱۳۸۷i, this.f۱۳۸۸j), r3, 0);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
