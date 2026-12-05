package s1;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: renamed from: s1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@E("activity")
public class C۰۷۹۳c extends F {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Activity f۱۰۷۷۸c;

    public C۰۷۹۳c(Context context) {
        p۰۴۵m2.j.f(context, "context");
        for (Object obj : p۰۶۷t2.h.n(context, C۰۷۹۲b.f۱۰۷۷۱j)) {
            if (((Context) obj) instanceof Activity) {
                this.f۱۰۷۷۸c = (Activity) obj;
            }
        }
        obj = null;
        this.f۱۰۷۷۸c = (Activity) obj;
    }

    @Override // s1.F
    public final u a() {
        return new C۰۷۹۱a(this);
    }

    @Override // s1.F
    public final u c(u uVar) {
        throw new IllegalStateException(("Destination " + ((C۰۷۹۱a) uVar).f۱۰۸۴۹n + " does not have an Intent set.").toString());
    }

    @Override // s1.F
    public final boolean f() {
        Activity activity = this.f۱۰۷۷۸c;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }
}
