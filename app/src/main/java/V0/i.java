package V0;

import android.graphics.Matrix;
import android.view.View;
import java.util.ArrayList;
import p۰۰۱a0.E;
import p۰۰۱a0.K;
import p۰۶۵t0.InterfaceC۰۸۱۵d0;
import p۰۶۵t0.M;

/* JADX INFO: loaded from: classes.dex */
public final class i implements InterfaceC۰۸۱۵d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f۶۵۹۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f۶۵۹۴b;

    public i(int i3, int i4) {
        this.f۶۵۹۴b = new int[]{i3, i4};
        this.f۶۵۹۳a = new float[]{0.0f, 1.0f};
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۱۵d0
    public void a(View view, float[] fArr) {
        E.d(fArr);
        b(view, fArr);
    }

    public void b(View view, float[] fArr) {
        Object parent = view.getParent();
        boolean z3 = parent instanceof View;
        float[] fArr2 = this.f۶۵۹۳a;
        if (z3) {
            b((View) parent, fArr);
            float f3 = -view.getScrollX();
            float f4 = -view.getScrollY();
            E.d(fArr2);
            E.h(fArr2, f3, f4, 0.0f);
            M.y(fArr, fArr2);
            float left = view.getLeft();
            float top = view.getTop();
            E.d(fArr2);
            E.h(fArr2, left, top, 0.0f);
        } else {
            int[] iArr = this.f۶۵۹۴b;
            view.getLocationInWindow(iArr);
            float f5 = -view.getScrollX();
            float f6 = -view.getScrollY();
            E.d(fArr2);
            E.h(fArr2, f5, f6, 0.0f);
            M.y(fArr, fArr2);
            float f7 = iArr[0];
            float f8 = iArr[1];
            E.d(fArr2);
            E.h(fArr2, f7, f8, 0.0f);
        }
        M.y(fArr, fArr2);
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        K.x(matrix, fArr2);
        M.y(fArr, fArr2);
    }

    public i(int i3, int i4, int i5) {
        this.f۶۵۹۴b = new int[]{i3, i4, i5};
        this.f۶۵۹۳a = new float[]{0.0f, 0.5f, 1.0f};
    }

    public i(ArrayList arrayList, ArrayList arrayList2) {
        int size = arrayList.size();
        this.f۶۵۹۴b = new int[size];
        this.f۶۵۹۳a = new float[size];
        for (int i3 = 0; i3 < size; i3++) {
            this.f۶۵۹۴b[i3] = ((Integer) arrayList.get(i3)).intValue();
            this.f۶۵۹۳a[i3] = ((Float) arrayList2.get(i3)).floatValue();
        }
    }

    public i(float[] fArr) {
        this.f۶۵۹۳a = fArr;
        this.f۶۵۹۴b = new int[2];
    }
}
