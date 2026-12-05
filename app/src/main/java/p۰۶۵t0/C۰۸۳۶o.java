package p۰۶۵t0;

import Y.b;
import Y.d;
import Y.s;
import p۰۴۱l2.c;
import p۰۴۵m2.k;

/* JADX INFO: renamed from: t0.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۳۶o extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۳۰۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ b f۱۱۳۰۱j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۸۳۶o(b bVar, int i3) {
        super(1);
        this.f۱۱۳۰۰i = i3;
        this.f۱۱۳۰۱j = bVar;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        s sVar = (s) obj;
        switch (this.f۱۱۳۰۰i) {
            case 0:
                Boolean boolC = d.C(sVar, this.f۱۱۳۰۱j.f۶۷۱۱a);
                return Boolean.valueOf(boolC != null ? boolC.booleanValue() : true);
            default:
                Boolean boolC2 = d.C(sVar, this.f۱۱۳۰۱j.f۶۷۱۱a);
                return Boolean.valueOf(boolC2 != null ? boolC2.booleanValue() : true);
        }
    }
}
