package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements B1.b {
    @Override // B1.b
    public final List a() {
        return Z1.w.f۶۸۷۷h;
    }

    @Override // B1.b
    public final Object b(Context context) {
        p۰۴۵m2.j.f(context, "context");
        B1.a aVarC = B1.a.c(context);
        p۰۴۵m2.j.e(aVarC, "getInstance(context)");
        if (!aVarC.f۵۷۶b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml".toString());
        }
        if (!AbstractC۰۵۰۴q.f۷۵۱۲a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            p۰۴۵m2.j.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new C۰۵۰۳p());
        }
        B b3 = B.f۷۴۴۶p;
        b3.getClass();
        b3.f۷۴۵۱l = new Handler();
        b3.f۷۴۵۲m.d(EnumC۰۵۰۱n.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        p۰۴۵m2.j.d(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new A(b3));
        return b3;
    }
}
