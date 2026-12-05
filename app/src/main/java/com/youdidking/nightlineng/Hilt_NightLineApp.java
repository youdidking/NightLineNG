package com.youdidking.nightlineng;

import B.X;
import E1.w;
import U1.f;
import W1.b;
import android.app.Application;

/* JADX INFO: loaded from: classes.dex */
public abstract class Hilt_NightLineApp extends Application implements b {
    private boolean injected = false;
    private final f componentManager = new f(new X(this));

    /* JADX INFO: renamed from: componentManager, reason: merged with bridge method [inline-methods] */
    public final f m۳componentManager() {
        return this.componentManager;
    }

    @Override // W1.b
    public final Object generatedComponent() {
        return m۳componentManager().generatedComponent();
    }

    public void hiltInternalInject() {
        if (this.injected) {
            return;
        }
        this.injected = true;
        ((w) generatedComponent()).getClass();
    }

    @Override // android.app.Application
    public void onCreate() {
        hiltInternalInject();
        super.onCreate();
    }
}
