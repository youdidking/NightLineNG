package p۰۰۱a0;

import android.os.Build;
import android.view.ViewGroup;
import com.youdidking.nightlineng.R;
import p۰۰۹d0.d;
import p۰۰۹d0.e;
import p۰۰۹d0.g;
import p۰۰۹d0.i;
import p۰۱۳e0.a;
import p۰۱۳e0.b;

/* JADX INFO: renamed from: a0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۴۹f implements B {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f۶۹۵۲d = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f۶۹۵۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f۶۹۵۴b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f۶۹۵۵c;

    public C۰۴۴۹f(ViewGroup viewGroup) {
        this.f۶۹۵۳a = viewGroup;
    }

    @Override // p۰۰۱a0.B
    public final void a(p۰۰۹d0.b bVar) {
        synchronized (this.f۶۹۵۴b) {
            if (!bVar.f۷۹۵۳q) {
                bVar.f۷۹۵۳q = true;
                bVar.b();
            }
        }
    }

    @Override // p۰۰۱a0.B
    public final p۰۰۹d0.b b() {
        d iVar;
        p۰۰۹d0.b bVar;
        synchronized (this.f۶۹۵۴b) {
            try {
                ViewGroup viewGroup = this.f۶۹۵۳a;
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 29) {
                    AbstractC۰۴۴۸e.a(viewGroup);
                }
                if (i3 >= 29) {
                    iVar = new g();
                } else if (f۶۹۵۲d) {
                    try {
                        iVar = new e(this.f۶۹۵۳a, new C۰۴۶۱s(), new p۰۰۷c0.b());
                    } catch (Throwable unused) {
                        f۶۹۵۲d = false;
                        iVar = new i(c(this.f۶۹۵۳a));
                    }
                } else {
                    iVar = new i(c(this.f۶۹۵۳a));
                }
                bVar = new p۰۰۹d0.b(iVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    public final a c(ViewGroup viewGroup) {
        b bVar = this.f۶۹۵۵c;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(viewGroup.getContext());
        bVar2.setClipChildren(false);
        bVar2.setClipToPadding(false);
        bVar2.setTag(R.id.hide_graphics_layer_in_inspector_tag, Boolean.TRUE);
        viewGroup.addView(bVar2);
        this.f۶۹۵۵c = bVar2;
        return bVar2;
    }
}
