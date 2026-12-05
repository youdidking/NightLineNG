package p۰۶۵t0;

import V.c;
import android.view.View;
import android.view.translation.ViewTranslationCallback;
import p۰۳۱j.q;
import p۰۴۱l2.a;
import p۰۴۵m2.j;
import p۰۶۸u.k;
import p۰۸۸z0.i;

/* JADX INFO: loaded from: classes.dex */
public final class H implements ViewTranslationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H f۱۱۰۷۶a = new H();

    /* JADX WARN: Code duplicated, block: B:23:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0078 A[LOOP:0: B:5:0x001d->B:24:0x0078, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x007b A[EDGE_INSN: B:27:0x007b->B:25:0x007b BREAK  A[LOOP:0: B:5:0x001d->B:24:0x0078], SYNTHETIC] */
    public final boolean onClearTranslation(View view) {
        a aVar;
        j.d(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        c contentCaptureManager$ui_release = ((C۰۸۴۵t) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.f۶۵۶۲n = 1;
        q qVarD = contentCaptureManager$ui_release.d();
        Object[] objArr = qVarD.f۸۶۰۸c;
        long[] jArr = qVarD.f۸۶۰۶a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j3 = jArr[i3];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j3) < 128) {
                            p۰۸۸z0.j jVar = ((O0) objArr[(i3 << 3) + i5]).f۱۱۱۴۰a.f۱۲۳۹۷d;
                            if (k.e(jVar, p۰۸۸z0.q.f۱۲۴۴۴w) != null) {
                                Object obj = jVar.f۱۲۳۸۹h.get(i.f۱۲۳۷۴l);
                                if (obj == null) {
                                    obj = null;
                                }
                                p۰۸۸z0.a aVar2 = (p۰۸۸z0.a) obj;
                                if (aVar2 != null && (aVar = (a) aVar2.f۱۲۳۴۸b) != null) {
                                }
                            }
                        }
                        j3 >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    }
                    if (i3 != length) {
                        break;
                    }
                    i3++;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0080 A[LOOP:0: B:5:0x001d->B:24:0x0080, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0083 A[EDGE_INSN: B:27:0x0083->B:25:0x0083 BREAK  A[LOOP:0: B:5:0x001d->B:24:0x0080], SYNTHETIC] */
    public final boolean onHideTranslation(View view) {
        p۰۴۱l2.c cVar;
        j.d(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        c contentCaptureManager$ui_release = ((C۰۸۴۵t) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.f۶۵۶۲n = 1;
        q qVarD = contentCaptureManager$ui_release.d();
        Object[] objArr = qVarD.f۸۶۰۸c;
        long[] jArr = qVarD.f۸۶۰۶a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j3 = jArr[i3];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j3) < 128) {
                            p۰۸۸z0.j jVar = ((O0) objArr[(i3 << 3) + i5]).f۱۱۱۴۰a.f۱۲۳۹۷d;
                            if (j.a(k.e(jVar, p۰۸۸z0.q.f۱۲۴۴۴w), Boolean.TRUE)) {
                                Object obj = jVar.f۱۲۳۸۹h.get(i.f۱۲۳۷۳k);
                                if (obj == null) {
                                    obj = null;
                                }
                                p۰۸۸z0.a aVar = (p۰۸۸z0.a) obj;
                                if (aVar != null && (cVar = (p۰۴۱l2.c) aVar.f۱۲۳۴۸b) != null) {
                                }
                            }
                        }
                        j3 >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    }
                    if (i3 != length) {
                        break;
                    }
                    i3++;
                }
            }
        }
        return true;
    }

    public final boolean onShowTranslation(View view) {
        p۰۴۱l2.c cVar;
        j.d(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        c contentCaptureManager$ui_release = ((C۰۸۴۵t) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.f۶۵۶۲n = 2;
        q qVarD = contentCaptureManager$ui_release.d();
        Object[] objArr = qVarD.f۸۶۰۸c;
        long[] jArr = qVarD.f۸۶۰۶a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i3 = 0;
        while (true) {
            long j3 = jArr[i3];
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j3) < 128) {
                        p۰۸۸z0.j jVar = ((O0) objArr[(i3 << 3) + i5]).f۱۱۱۴۰a.f۱۲۳۹۷d;
                        if (j.a(k.e(jVar, p۰۸۸z0.q.f۱۲۴۴۴w), Boolean.FALSE)) {
                            Object obj = jVar.f۱۲۳۸۹h.get(i.f۱۲۳۷۳k);
                            if (obj == null) {
                                obj = null;
                            }
                            p۰۸۸z0.a aVar = (p۰۸۸z0.a) obj;
                            if (aVar != null && (cVar = (p۰۴۱l2.c) aVar.f۱۲۳۴۸b) != null) {
                            }
                        }
                    }
                    j3 >>= 8;
                }
                if (i4 != 8) {
                    return true;
                }
            }
            if (i3 == length) {
                return true;
            }
            i3++;
        }
    }
}
