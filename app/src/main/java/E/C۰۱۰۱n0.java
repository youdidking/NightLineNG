package E;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: renamed from: E.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۰۱n0 extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۱۵۸۳a;

    public /* synthetic */ C۰۱۰۱n0(int i3) {
        this.f۱۵۸۳a = i3;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Outline outline2;
        switch (this.f۱۵۸۳a) {
            case 0:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                break;
            case 1:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                break;
            case 2:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                break;
            case 3:
                if ((view instanceof p۰۰۹d0.n) && (outline2 = ((p۰۰۹d0.n) view).f۸۰۴۲l) != null) {
                    outline.set(outline2);
                    break;
                }
                break;
            default:
                p۰۴۵m2.j.d(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
                Outline outlineB = ((p۰۶۵t0.V0) view).f۱۱۱۶۷l.b();
                p۰۴۵m2.j.c(outlineB);
                outline.set(outlineB);
                break;
        }
    }
}
