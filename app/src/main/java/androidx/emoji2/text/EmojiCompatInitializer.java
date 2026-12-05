package androidx.emoji2.text;

import B1.a;
import B1.b;
import G0.C۰۱۶۲b;
import android.content.Context;
import androidx.lifecycle.C۰۵۰۸v;
import androidx.lifecycle.InterfaceC۰۵۰۶t;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import p۰۴۰l1.i;
import p۰۴۰l1.j;
import p۰۴۰l1.r;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements b {
    @Override // B1.b
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // B1.b
    public final /* bridge */ /* synthetic */ Object b(Context context) {
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object objB;
        r rVar = new r(new C۰۱۶۲b(context, 3));
        rVar.f۸۹۱۱b = 1;
        if (i.f۸۸۷۶k == null) {
            synchronized (i.f۸۸۷۵j) {
                try {
                    if (i.f۸۸۷۶k == null) {
                        i.f۸۸۷۶k = new i(rVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        a aVarC = a.c(context);
        aVarC.getClass();
        synchronized (a.f۵۷۴e) {
            try {
                objB = aVarC.f۵۷۵a.get(ProcessLifecycleInitializer.class);
                if (objB == null) {
                    objB = aVarC.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C۰۵۰۸v r4 = ((InterfaceC۰۵۰۶t) objB).e();
        r4.a(new j(this, r4));
    }
}
