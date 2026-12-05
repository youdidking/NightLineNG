package p۰۳۱j;

import Z1.C;

/* JADX INFO: loaded from: classes.dex */
public final class J extends C {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۸۵۶۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ I f۸۵۶۳i;

    public J(I i3) {
        this.f۸۵۶۳i = i3;
    }

    @Override // Z1.C
    public final int a() {
        int i3 = this.f۸۵۶۲h;
        this.f۸۵۶۲h = i3 + 1;
        return this.f۸۵۶۳i.d(i3);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f۸۵۶۲h < this.f۸۵۶۳i.f();
    }
}
