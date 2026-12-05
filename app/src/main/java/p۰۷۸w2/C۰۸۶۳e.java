package p۰۷۸w2;

import Y1.n;
import java.util.concurrent.Future;
import p۰۴۱l2.c;

/* JADX INFO: renamed from: w2.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۶۳e implements l0, c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۷۱۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f۱۱۷۱۵i;

    public /* synthetic */ C۰۸۶۳e(int i3, Object obj) {
        this.f۱۱۷۱۴h = i3;
        this.f۱۱۷۱۵i = obj;
    }

    public final void a(Throwable th) {
        switch (this.f۱۱۷۱۴h) {
            case 0:
                if (th != null) {
                    ((Future) this.f۱۱۷۱۵i).cancel(false);
                }
                break;
            case 1:
                ((H) this.f۱۱۷۱۵i).b();
                break;
            default:
                ((c) this.f۱۱۷۱۵i).i(th);
                break;
        }
    }

    @Override // p۰۴۱l2.c
    public final /* bridge */ /* synthetic */ Object i(Object obj) {
        switch (this.f۱۱۷۱۴h) {
            case 0:
                a((Throwable) obj);
                break;
            case 1:
                a((Throwable) obj);
                break;
            default:
                a((Throwable) obj);
                break;
        }
        return n.f۶۷۷۲a;
    }

    public final String toString() {
        switch (this.f۱۱۷۱۴h) {
            case 0:
                return "CancelFutureOnCancel[" + ((Future) this.f۱۱۷۱۵i) + ']';
            case 1:
                return "DisposeOnCancel[" + ((H) this.f۱۱۷۱۵i) + ']';
            default:
                return "InvokeOnCancel[" + ((c) this.f۱۱۷۱۵i).getClass().getSimpleName() + '@' + AbstractC۰۸۸۳z.j(this) + ']';
        }
    }
}
