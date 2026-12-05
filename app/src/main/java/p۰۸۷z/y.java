package p۰۸۷z;

import B.Z;
import B0.I;
import H0.A;
import H0.l;
import H0.m;
import H0.n;
import H0.o;
import X.k;
import Y1.d;
import Y1.e;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p۰۴۰l1.i;
import p۰۴۱l2.c;
import p۰۴۲m.q0;
import p۰۶۲s0.M;
import p۰۶۵t0.T0;
import p۰۷۹x.O;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f۱۲۳۳۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f۱۲۳۳۴b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public O f۱۲۳۳۷e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Z f۱۲۳۳۸f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public T0 f۱۲۳۳۹g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d f۱۲۳۴۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Rect f۱۲۳۴۴l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final v f۱۲۳۴۵m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f۱۲۳۳۵c = C۰۹۰۹a.f۱۲۲۷۰k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f۱۲۳۳۶d = C۰۹۰۹a.f۱۲۲۷۱l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public A f۱۲۳۴۰h = new A("", I.f۴۳۶b, 4);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public m f۱۲۳۴۱i = m.f۲۹۸۸g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f۱۲۳۴۲j = new ArrayList();

    public y(View view, C۰۹۱۱c r6, s sVar) {
        this.f۱۲۳۳۳a = view;
        this.f۱۲۳۳۴b = sVar;
        e[] eVarArr = e.f۶۷۶۰h;
        this.f۱۲۳۴۳k = k.D(new M(12, this));
        this.f۱۲۳۴۵m = new v(r6, sVar);
    }

    /* JADX WARN: Code duplicated, block: B:76:0x0106  */
    public final A a(EditorInfo editorInfo) {
        int i3;
        int i4;
        int i5;
        A a3 = this.f۱۲۳۴۰h;
        String str = a3.f۲۹۱۹a.f۴۶۳a;
        m mVar = this.f۱۲۳۴۱i;
        int i6 = mVar.f۲۹۹۳e;
        boolean zA = l.a(i6, 1);
        boolean z3 = mVar.f۲۹۸۹a;
        if (zA) {
            i3 = z3 ? 6 : 0;
        } else if (l.a(i6, 0)) {
            i3 = 1;
        } else if (l.a(i6, 2)) {
            i3 = 2;
        } else if (l.a(i6, 6)) {
            i3 = 5;
        } else if (l.a(i6, 5)) {
            i3 = 7;
        } else if (l.a(i6, 3)) {
            i3 = 3;
        } else if (l.a(i6, 4)) {
            i3 = 4;
        } else {
            if (!l.a(i6, 7)) {
                throw new IllegalStateException("invalid ImeAction".toString());
            }
        }
        editorInfo.imeOptions = i3;
        z.f۱۲۳۴۶a.a(editorInfo, mVar.f۲۹۹۴f);
        int i7 = mVar.f۲۹۹۲d;
        if (o.a(i7, 1)) {
            i4 = 1;
        } else if (o.a(i7, 2)) {
            editorInfo.imeOptions |= Integer.MIN_VALUE;
            i4 = 1;
        } else if (o.a(i7, 3)) {
            i4 = 2;
        } else if (o.a(i7, 4)) {
            i4 = 3;
        } else if (o.a(i7, 5)) {
            i4 = 17;
        } else if (o.a(i7, 6)) {
            i4 = 33;
        } else if (o.a(i7, 7)) {
            i4 = 129;
        } else if (o.a(i7, 8)) {
            i4 = 18;
        } else {
            if (!o.a(i7, 9)) {
                throw new IllegalStateException("Invalid Keyboard Type".toString());
            }
            i4 = 8194;
        }
        editorInfo.inputType = i4;
        if (!z3 && (i4 & 1) == 1) {
            editorInfo.inputType = i4 | 131072;
            if (l.a(mVar.f۲۹۹۳e, 1)) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if ((editorInfo.inputType & 1) == 1) {
            int i8 = mVar.f۲۹۹۰b;
            if (n.a(i8, 1)) {
                i5 = editorInfo.inputType | 4096;
            } else if (n.a(i8, 2)) {
                i5 = editorInfo.inputType | 8192;
            } else if (n.a(i8, 3)) {
                i5 = editorInfo.inputType | 16384;
            } else if (mVar.f۲۹۹۱c) {
                editorInfo.inputType |= 32768;
            }
            editorInfo.inputType = i5;
            if (mVar.f۲۹۹۱c) {
                editorInfo.inputType |= 32768;
            }
        }
        int i9 = I.f۴۳۷c;
        long j3 = a3.f۲۹۲۰b;
        editorInfo.initialSelStart = (int) (j3 >> 32);
        editorInfo.initialSelEnd = (int) (j3 & 4294967295L);
        Y0.d.M(editorInfo, str);
        editorInfo.imeOptions |= 33554432;
        if (!p۰۸۳y.d.f۱۲۱۷۱a || o.a(i7, 7) || o.a(i7, 8)) {
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", false);
        } else {
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", true);
            n.f۱۲۳۰۱a.a(editorInfo);
        }
        w wVar = x.f۱۲۳۳۲a;
        if (i.c()) {
            i.a().g(editorInfo);
        }
        A a4 = new A(this.f۱۲۳۴۰h, new q0(this), this.f۱۲۳۴۱i.f۲۹۹۱c, this.f۱۲۳۳۷e, this.f۱۲۳۳۸f, this.f۱۲۳۳۹g);
        this.f۱۲۳۴۲j.add(new WeakReference(a4));
        return a4;
    }
}
