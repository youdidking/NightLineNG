package p۰۷۳v0;

import B1.c;
import Z.d;
import android.R;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import p۰۴۱l2.a;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۴۵m2.j;
import p۰۶۲s0.M;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f۱۱۶۲۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f۱۱۶۲۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f۱۱۶۲۶c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f۱۱۶۲۷d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f۱۱۶۲۸e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f۱۱۶۲۹f;

    public b(M m3) {
        d dVar = d.f۶۷۹۵e;
        this.f۱۱۶۲۴a = m3;
        this.f۱۱۶۲۵b = dVar;
        this.f۱۱۶۲۶c = null;
        this.f۱۱۶۲۷d = null;
        this.f۱۱۶۲۸e = null;
        this.f۱۱۶۲۹f = null;
    }

    public static void a(int i3, Menu menu) {
        int i4;
        int iC = AbstractC۰۶۲۱j.c(i3);
        int iC2 = AbstractC۰۶۲۱j.c(i3);
        if (iC2 == 0) {
            i4 = R.string.copy;
        } else if (iC2 == 1) {
            i4 = R.string.paste;
        } else if (iC2 == 2) {
            i4 = R.string.cut;
        } else {
            if (iC2 != 3) {
                throw new c();
            }
            i4 = R.string.selectAll;
        }
        menu.add(0, iC, AbstractC۰۶۲۱j.c(i3), i4).setShowAsAction(1);
    }

    public static void b(Menu menu, int i3, a aVar) {
        if (aVar != null && menu.findItem(AbstractC۰۶۲۱j.c(i3)) == null) {
            a(i3, menu);
        } else {
            if (aVar != null || menu.findItem(AbstractC۰۶۲۱j.c(i3)) == null) {
                return;
            }
            menu.removeItem(AbstractC۰۶۲۱j.c(i3));
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000e A[PHI: r4
  0x000e: PHI (r4v5 l2.a) = (r4v2 l2.a), (r4v3 l2.a), (r4v4 l2.a), (r4v6 l2.a) binds: [B:19:0x0026, B:14:0x001e, B:9:0x0016, B:5:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    public final boolean c(ActionMode actionMode, MenuItem menuItem) {
        a aVar;
        j.c(menuItem);
        int itemId = menuItem.getItemId();
        if (itemId == 0) {
            aVar = this.f۱۱۶۲۶c;
            if (aVar != null) {
                aVar.invoke();
            }
        } else if (itemId == 1) {
            aVar = this.f۱۱۶۲۷d;
            if (aVar != null) {
                aVar.invoke();
            }
        } else if (itemId == 2) {
            aVar = this.f۱۱۶۲۸e;
            if (aVar != null) {
                aVar.invoke();
            }
        } else {
            if (itemId != 3) {
                return false;
            }
            aVar = this.f۱۱۶۲۹f;
            if (aVar != null) {
                aVar.invoke();
            }
        }
        if (actionMode != null) {
            actionMode.finish();
        }
        return true;
    }

    public final void d(ActionMode actionMode, Menu menu) {
        if (menu == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null menu".toString());
        }
        if (actionMode == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null mode".toString());
        }
        if (this.f۱۱۶۲۶c != null) {
            a(1, menu);
        }
        if (this.f۱۱۶۲۷d != null) {
            a(2, menu);
        }
        if (this.f۱۱۶۲۸e != null) {
            a(3, menu);
        }
        if (this.f۱۱۶۲۹f != null) {
            a(4, menu);
        }
    }
}
