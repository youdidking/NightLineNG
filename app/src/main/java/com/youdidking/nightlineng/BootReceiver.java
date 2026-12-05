package com.youdidking.nightlineng;

import E1.b;
import H1.m;
import X.k;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p۰۴۵m2.j;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.C۰۸۷۹v;
import p۰۷۸w2.F;

/* JADX INFO: loaded from: classes.dex */
public final class BootReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        j.f(context, "context");
        j.f(intent, "intent");
        if (j.a(intent.getAction(), "android.intent.action.BOOT_COMPLETED") && m.a().f۳۲۲۰d0) {
            AbstractC۰۸۸۳z.r(AbstractC۰۸۸۳z.a(k.I(AbstractC۰۸۸۳z.b(), F.f۱۱۶۷۷b).k(new E1.a(C۰۸۷۹v.f۱۱۷۶۱h, 0))), null, 0, new b(context, goAsync(), null), 3);
        }
    }
}
