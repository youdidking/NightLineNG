package p۰۶۱s;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import Y1.n;
import p۰۴۱l2.e;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class h extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i f۱۰۳۳۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۳۳۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۱۰۳۳۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۳۳۷l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, int i3, Object obj, int i4) {
        super(2);
        this.f۱۰۳۳۴i = iVar;
        this.f۱۰۳۳۵j = i3;
        this.f۱۰۳۳۶k = obj;
        this.f۱۰۳۳۷l = i4;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iZ = C۰۱۸۱d.Z(this.f۱۰۳۳۷l | 1);
        int i3 = this.f۱۰۳۳۵j;
        Object obj3 = this.f۱۰۳۳۶k;
        this.f۱۰۳۳۴i.a(i3, obj3, (C۰۲۰۷q) obj, iZ);
        return n.f۶۷۷۲a;
    }
}
