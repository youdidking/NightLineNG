package p۰۶۴t;

import A.k;
import p۰۶۱s.f;

/* JADX INFO: renamed from: t.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۰۵h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۱۰۹۵۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۱۰۹۵۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f۱۰۹۵۳c;

    public C۰۸۰۵h(int i3, int i4, f fVar) {
        this.f۱۰۹۵۱a = i3;
        this.f۱۰۹۵۲b = i4;
        this.f۱۰۹۵۳c = fVar;
        if (i3 < 0) {
            throw new IllegalArgumentException(k.d(i3, "startIndex should be >= 0, but was ").toString());
        }
        if (i4 <= 0) {
            throw new IllegalArgumentException(k.d(i4, "size should be >0, but was ").toString());
        }
    }
}
