package androidx.room;

import android.os.IInterface;
import android.os.RemoteCallbackList;

/* JADX INFO: loaded from: classes.dex */
public final class r extends RemoteCallbackList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MultiInstanceInvalidationService f۷۶۰۳a;

    public r(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f۷۶۰۳a = multiInstanceInvalidationService;
    }

    @Override // android.os.RemoteCallbackList
    public final void onCallbackDied(IInterface iInterface, Object obj) {
        p۰۴۵m2.j.f((l) iInterface, "callback");
        p۰۴۵m2.j.f(obj, "cookie");
        this.f۷۶۰۳a.f۷۵۴۳i.remove((Integer) obj);
    }
}
