package p۰۶۰r2;

import Z1.C;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class c extends C {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۱۰۳۰۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۱۰۳۰۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f۱۰۳۰۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۱۰۳۰۷k;

    public c(int i3, int i4, int i5) {
        this.f۱۰۳۰۴h = i5;
        this.f۱۰۳۰۵i = i4;
        boolean z3 = false;
        if (i5 <= 0 ? i3 >= i4 : i3 <= i4) {
            z3 = true;
        }
        this.f۱۰۳۰۶j = z3;
        this.f۱۰۳۰۷k = z3 ? i3 : i4;
    }

    @Override // Z1.C
    public final int a() {
        int i3 = this.f۱۰۳۰۷k;
        if (i3 != this.f۱۰۳۰۵i) {
            this.f۱۰۳۰۷k = this.f۱۰۳۰۴h + i3;
        } else {
            if (!this.f۱۰۳۰۶j) {
                throw new NoSuchElementException();
            }
            this.f۱۰۳۰۶j = false;
        }
        return i3;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f۱۰۳۰۶j;
    }
}
