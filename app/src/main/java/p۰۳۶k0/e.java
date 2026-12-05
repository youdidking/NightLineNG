package p۰۳۶k0;

import T.p;
import android.view.KeyEvent;
import p۰۴۱l2.c;

/* JADX INFO: loaded from: classes.dex */
public final class e extends p implements d {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public c f۸۷۱۶u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public c f۸۷۱۷v;

    @Override // p۰۳۶k0.d
    public final boolean p(KeyEvent keyEvent) {
        c cVar = this.f۸۷۱۷v;
        if (cVar != null) {
            return ((Boolean) cVar.i(new b(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // p۰۳۶k0.d
    public final boolean t(KeyEvent keyEvent) {
        c cVar = this.f۸۷۱۶u;
        if (cVar != null) {
            return ((Boolean) cVar.i(new b(keyEvent))).booleanValue();
        }
        return false;
    }
}
