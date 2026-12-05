package p۰۵۰o;

import N0.i;
import N0.k;
import Q0.z;
import Y0.d;
import p۰۵۳o2.a;

/* JADX INFO: loaded from: classes.dex */
public final class g implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۹۵۷۰a;

    public g(long j3) {
        this.f۹۵۷۰a = j3;
    }

    @Override // Q0.z
    public final long a(i iVar, long j3, k kVar, long j4) {
        int i3 = iVar.f۴۶۰۲a;
        long j5 = this.f۹۵۷۰a;
        return a.j(d.k(i3 + ((int) (j5 >> 32)), (int) (j4 >> 32), (int) (j3 >> 32), kVar == k.f۴۶۰۷h), d.k(iVar.f۴۶۰۳b + ((int) (j5 & 4294967295L)), (int) (j4 & 4294967295L), (int) (j3 & 4294967295L), true));
    }
}
