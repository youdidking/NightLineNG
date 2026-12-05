package B2;

import B.X;
import android.animation.ValueAnimator;
import android.graphics.Typeface;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import p۰۰۵b1.E;
import p۰۷۸w2.AbstractC۰۸۷۸u;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۶۴f;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۶۰۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f۶۰۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f۶۰۸j;

    public i(j jVar, Runnable runnable) {
        this.f۶۰۶h = 0;
        this.f۶۰۸j = jVar;
        this.f۶۰۷i = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, InvocationTargetException {
        switch (this.f۶۰۶h) {
            case 0:
                int i3 = 0;
                while (true) {
                    try {
                        ((Runnable) this.f۶۰۷i).run();
                    } catch (Throwable th) {
                        AbstractC۰۸۸۳z.m(c2.j.f۷۹۱۸h, th);
                    }
                    j jVar = (j) this.f۶۰۸j;
                    Runnable runnableU = jVar.U();
                    if (runnableU == null) {
                        break;
                    } else {
                        this.f۶۰۷i = runnableU;
                        i3++;
                        if (i3 >= 16) {
                            AbstractC۰۸۷۸u r3 = jVar.f۶۱۰j;
                            if (r3.T()) {
                                r3.R(jVar, this);
                                break;
                            }
                        }
                    }
                    break;
                }
                break;
            case 1:
                p۰۸۷z.s sVar = (p۰۸۷z.s) ((X) this.f۶۰۷i).f۲۳۱h;
                if (sVar != null) {
                    ((InterfaceC۰۸۶۴f) sVar.f۱۲۳۰۵i).resumeWith((Typeface) this.f۶۰۸j);
                }
                break;
            case 2:
                ((Z0.c) this.f۶۰۷i).a(this.f۶۰۸j);
                break;
            case 3:
                p۰۰۵b1.A.g((View) this.f۶۰۷i);
                ((ValueAnimator) this.f۶۰۸j).start();
                break;
            case 4:
                ((InterfaceC۰۸۶۴f) this.f۶۰۸j).n((AbstractC۰۸۷۸u) this.f۶۰۷i);
                break;
            default:
                ((InterfaceC۰۸۶۴f) this.f۶۰۷i).n((p۰۸۲x2.d) this.f۶۰۸j);
                break;
        }
    }

    public i(View view, E e3, p۰۸۷z.s sVar, ValueAnimator valueAnimator) {
        this.f۶۰۶h = 3;
        this.f۶۰۷i = view;
        this.f۶۰۸j = valueAnimator;
    }

    public /* synthetic */ i(Object obj, int i3, Object obj2) {
        this.f۶۰۶h = i3;
        this.f۶۰۷i = obj;
        this.f۶۰۸j = obj2;
    }
}
