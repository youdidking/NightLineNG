package s1;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class r extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۸۲۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Bundle f۱۰۸۲۲j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(Bundle bundle, int i3) {
        super(1);
        this.f۱۰۸۲۱i = i3;
        this.f۱۰۸۲۲j = bundle;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        String str = (String) obj;
        switch (this.f۱۰۸۲۱i) {
            case 0:
                p۰۴۵m2.j.f(str, "argName");
                break;
            default:
                p۰۴۵m2.j.f(str, "key");
                break;
        }
        return Boolean.valueOf(!this.f۱۰۸۲۲j.containsKey(str));
    }
}
