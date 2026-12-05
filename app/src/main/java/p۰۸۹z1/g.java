package p۰۸۹z1;

import B.C۰۰۱۵l;
import Y1.k;
import Y1.m;
import android.content.Context;
import p۰۴۵m2.j;
import p۰۶۲s0.M;
import p۰۸۵y1.a;
import p۰۸۵y1.b;

/* JADX INFO: loaded from: classes.dex */
public final class g implements b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f۱۲۴۷۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f۱۲۴۷۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C۰۰۱۵l f۱۲۴۷۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final k f۱۲۴۷۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f۱۲۴۷۴l;

    public g(Context context, String str, C۰۰۱۵l r4) {
        j.f(context, "context");
        j.f(r4, "callback");
        this.f۱۲۴۷۰h = context;
        this.f۱۲۴۷۱i = str;
        this.f۱۲۴۷۲j = r4;
        this.f۱۲۴۷۳k = X.k.E(new M(13, this));
    }

    public final a a() {
        return ((f) this.f۱۲۴۷۳k.getValue()).a(true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f۱۲۴۷۳k.f۶۷۶۶i != m.f۶۷۷۱a) {
            ((f) this.f۱۲۴۷۳k.getValue()).close();
        }
    }
}
