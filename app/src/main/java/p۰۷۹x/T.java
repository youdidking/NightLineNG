package p۰۷۹x;

import Y1.n;
import p۰۴۱l2.a;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class T extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۸۵۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ X f۱۱۸۵۱j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ T(X x3, int i3) {
        super(0);
        this.f۱۱۸۵۰i = i3;
        this.f۱۱۸۵۱j = x3;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۱۱۸۵۰i) {
            case 0:
                this.f۱۱۸۵۱j.a();
                break;
            default:
                this.f۱۱۸۵۱j.onCancel();
                break;
        }
        return n.f۶۷۷۲a;
    }
}
