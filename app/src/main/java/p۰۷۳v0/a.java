package p۰۷۳v0;

import Z.d;
import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ActionMode.Callback2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f۱۱۶۲۳a;

    public a(b bVar) {
        this.f۱۱۶۲۳a = bVar;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        return this.f۱۱۶۲۳a.c(actionMode, menuItem);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        this.f۱۱۶۲۳a.d(actionMode, menu);
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        p۰۴۱l2.a aVar = this.f۱۱۶۲۳a.f۱۱۶۲۴a;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.view.ActionMode.Callback2
    public final void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
        d dVar = this.f۱۱۶۲۳a.f۱۱۶۲۵b;
        if (rect != null) {
            rect.set((int) dVar.f۶۷۹۶a, (int) dVar.f۶۷۹۷b, (int) dVar.f۶۷۹۸c, (int) dVar.f۶۷۹۹d);
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        b bVar = this.f۱۱۶۲۳a;
        bVar.getClass();
        if (actionMode == null || menu == null) {
            return false;
        }
        b.b(menu, 1, bVar.f۱۱۶۲۶c);
        b.b(menu, 2, bVar.f۱۱۶۲۷d);
        b.b(menu, 3, bVar.f۱۱۶۲۸e);
        b.b(menu, 4, bVar.f۱۱۶۲۹f);
        return true;
    }
}
