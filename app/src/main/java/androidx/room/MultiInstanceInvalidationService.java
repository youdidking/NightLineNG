package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class MultiInstanceInvalidationService extends Service {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۷۵۴۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashMap f۷۵۴۳i = new LinkedHashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r f۷۵۴۴j = new r(this);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q f۷۵۴۵k = new q(this);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        p۰۴۵m2.j.f(intent, "intent");
        return this.f۷۵۴۵k;
    }
}
