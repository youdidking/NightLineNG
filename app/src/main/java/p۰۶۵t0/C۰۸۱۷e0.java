package p۰۶۵t0;

import android.graphics.Matrix;
import android.view.View;
import p۰۰۱a0.K;

/* JADX INFO: renamed from: t0.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۱۷e0 implements InterfaceC۰۸۱۵d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f۱۱۲۲۳a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f۱۱۲۲۴b = new int[2];

    @Override // p۰۶۵t0.InterfaceC۰۸۱۵d0
    public void a(View view, float[] fArr) {
        Matrix matrix = this.f۱۱۲۲۳a;
        matrix.reset();
        view.transformMatrixToGlobal(matrix);
        while (true) {
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                int[] iArr = this.f۱۱۲۲۴b;
                view.getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                view.getLocationInWindow(iArr);
                matrix.postTranslate(iArr[0] - i3, iArr[1] - i4);
                K.x(matrix, fArr);
                return;
            }
            view = (View) parent;
        }
    }
}
