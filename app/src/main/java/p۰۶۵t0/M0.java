package p۰۶۵t0;

import java.util.List;
import p۰۶۲s0.i0;
import p۰۸۸z0.h;

/* JADX INFO: loaded from: classes.dex */
public final class M0 implements i0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۱۱۱۰۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f۱۱۱۰۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Float f۱۱۱۰۳j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Float f۱۱۱۰۴k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public h f۱۱۱۰۵l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public h f۱۱۱۰۶m = null;

    public M0(int i3, List list) {
        this.f۱۱۱۰۱h = i3;
        this.f۱۱۱۰۲i = list;
    }

    @Override // p۰۶۲s0.i0
    public final boolean R() {
        return this.f۱۱۱۰۲i.contains(this);
    }
}
