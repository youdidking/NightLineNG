package p۰۶۵t0;

import Y1.n;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import p۰۸۶y2.b;
import p۰۸۶y2.f;

/* JADX INFO: loaded from: classes.dex */
public final class k1 extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f۱۱۲۸۴a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(b bVar, Handler handler) {
        super(handler);
        this.f۱۱۲۸۴a = bVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z3, Uri uri) {
        this.f۱۱۲۸۴a.j(n.f۶۷۷۲a);
    }
}
