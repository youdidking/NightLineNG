package D;

import B.X;
import B0.C۰۰۳۴f;
import G0.C۰۱۷۲l;
import I1.L;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Trace;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.C۰۵۰۸v;
import androidx.lifecycle.EnumC۰۵۰۱n;
import java.nio.MappedByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p۰۶۵t0.C۰۸۴۵t;
import p۰۶۵t0.N0;
import p۰۶۵t0.O0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۸۰۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۸۰۱i;

    public /* synthetic */ t(int i3, Object obj) {
        this.f۸۰۰h = i3;
        this.f۸۰۱i = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Boolean boolValueOf;
        V.c cVar;
        int i3;
        int[] iArr;
        p۰۳۱j.q qVar;
        int i4;
        int[] iArr2;
        V.c cVar2;
        p۰۳۱j.q qVar2;
        p۰۸۸z0.n nVar = null;
        switch (this.f۸۰۰h) {
            case 0:
                u.setRippleState$lambda$2((u) this.f۸۰۱i);
                return;
            case 1:
                H0.D d3 = (H0.D) this.f۸۰۱i;
                Boolean bool = null;
                d3.f۲۹۴۲n = null;
                J.d dVar = d3.f۲۹۴۱m;
                int i5 = dVar.f۴۰۱۵j;
                if (i5 > 0) {
                    Object[] objArr = dVar.f۴۰۱۳h;
                    boolValueOf = null;
                    int i6 = 0;
                    do {
                        H0.C c3 = (H0.C) objArr[i6];
                        int iOrdinal = c3.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal == 1) {
                                bool = Boolean.FALSE;
                            } else if ((iOrdinal == 2 || iOrdinal == 3) && !p۰۴۵m2.j.a(bool, Boolean.FALSE)) {
                                boolValueOf = Boolean.valueOf(c3 == H0.C.f۲۹۲۶j);
                            }
                            i6++;
                        } else {
                            bool = Boolean.TRUE;
                        }
                        boolValueOf = bool;
                        i6++;
                    } while (i6 < i5);
                } else {
                    boolValueOf = null;
                }
                dVar.h();
                boolean zA = p۰۴۵m2.j.a(bool, Boolean.TRUE);
                C۰۱۷۲l r3 = d3.f۲۹۳۰b;
                if (zA) {
                    ((InputMethodManager) ((Y1.d) r3.f۲۴۴۲c).getValue()).restartInput((View) r3.f۲۴۴۱b);
                }
                if (boolValueOf != null) {
                    if (boolValueOf.booleanValue()) {
                        ((X) ((X) r3.f۲۴۴۳d).f۲۳۱h).r();
                    } else {
                        ((X) ((X) r3.f۲۴۴۳d).f۲۳۱h).i();
                    }
                }
                if (p۰۴۵m2.j.a(bool, Boolean.FALSE)) {
                    ((InputMethodManager) ((Y1.d) r3.f۲۴۴۲c).getValue()).restartInput((View) r3.f۲۴۴۱b);
                    return;
                }
                return;
            case 2:
                Process process = (Process) this.f۸۰۱i;
                try {
                    process.waitFor();
                    break;
                } catch (Throwable th) {
                    Y0.d.s(th);
                }
                if (J1.w.f۴۲۱۳d == process) {
                    J1.w.f۴۲۱۳d = null;
                    try {
                        CountDownLatch countDownLatch = J1.w.f۴۲۱۷h;
                        if (countDownLatch != null) {
                            countDownLatch.await(1L, TimeUnit.SECONDS);
                        }
                        break;
                    } catch (Throwable th2) {
                        Y0.d.s(th2);
                    }
                    J1.w wVar = J1.w.f۴۲۱۰a;
                    List<String> listC = J1.w.c(60);
                    if (!listC.isEmpty()) {
                        for (String str : listC) {
                            p۰۷۱u2.e eVar = J1.w.f۴۲۱۲c;
                            eVar.getClass();
                            p۰۴۵m2.j.f(str, "input");
                            if (eVar.f۱۱۶۱۶h.matcher(str).find()) {
                                J1.w.f۴۲۱۹j = true;
                            }
                        }
                    }
                    L.f۳۵۲۶a.b("AETHER", "Aether core exited on its own; last output:");
                    Iterator it = J1.w.c(5).iterator();
                    while (it.hasNext()) {
                        A.k.q("aether| ", (String) it.next(), L.f۳۵۲۶a, "AETHER");
                    }
                    J1.w.j();
                    p۰۴۱l2.a aVar = J1.w.f۴۲۱۵f;
                    if (aVar != null) {
                        aVar.invoke();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                V.c cVar3 = (V.c) this.f۸۰۱i;
                if (cVar3.h()) {
                    C۰۸۴۵t r7 = cVar3.f۶۵۵۶h;
                    r7.t(true);
                    cVar3.l(r7.getSemanticsOwner().a(), cVar3.f۶۵۷۰v);
                    cVar3.j(r7.getSemanticsOwner().a(), cVar3.f۶۵۷۰v);
                    p۰۳۱j.q qVarD = cVar3.d();
                    int[] iArr3 = qVarD.f۸۶۰۷b;
                    long[] jArr = qVarD.f۸۶۰۶a;
                    int length = jArr.length - 2;
                    p۰۳۱j.q qVar3 = cVar3.f۶۵۶۹u;
                    long j3 = 128;
                    long j4 = 255;
                    int i7 = 8;
                    if (length >= 0) {
                        V.c cVar4 = cVar3;
                        int i8 = 0;
                        while (true) {
                            long j5 = jArr[i8];
                            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i9 = 8 - ((~(i8 - length)) >>> 31);
                                int i10 = 0;
                                while (i10 < i9) {
                                    if ((j5 & j4) < j3) {
                                        int i11 = iArr3[(i8 << 3) + i10];
                                        N0 n3 = (N0) qVar3.f(i11);
                                        O0 o3 = (O0) qVarD.f(i11);
                                        p۰۸۸z0.n nVar2 = o3 != null ? o3.f۱۱۱۴۰a : nVar;
                                        if (nVar2 == null) {
                                            Y0.d.S("no value for specified key");
                                            throw null;
                                        }
                                        int i12 = nVar2.f۱۲۴۰۰g;
                                        p۰۸۸z0.j jVar = nVar2.f۱۲۳۹۷d;
                                        if (n3 == null) {
                                            Iterator it2 = jVar.iterator();
                                            while (it2.hasNext()) {
                                                Object key = ((Map.Entry) it2.next()).getKey();
                                                p۰۸۸z0.t tVar = p۰۸۸z0.q.f۱۲۴۴۲u;
                                                if (p۰۴۵m2.j.a(key, tVar)) {
                                                    Object obj = jVar.f۱۲۳۸۹h.get(tVar);
                                                    if (obj == null) {
                                                        obj = null;
                                                    }
                                                    List list = (List) obj;
                                                    cVar4.k(i12, String.valueOf(list != null ? (C۰۰۳۴f) Z1.n.f0(list) : null));
                                                }
                                            }
                                            cVar2 = cVar4;
                                        } else {
                                            cVar2 = cVar4;
                                            Iterator it3 = jVar.iterator();
                                            while (it3.hasNext()) {
                                                it3 = it3;
                                                p۰۸۸z0.t tVar2 = (p۰۸۸z0.t) ((Map.Entry) it3.next()).getKey();
                                                qVarD = qVarD;
                                                p۰۸۸z0.t tVar3 = p۰۸۸z0.q.f۱۲۴۴۲u;
                                                if (p۰۴۵m2.j.a(tVar2, tVar3)) {
                                                    List list2 = (List) p۰۶۸u.k.e(n3.f۱۱۱۳۶a, tVar3);
                                                    C۰۰۳۴f r4 = list2 != null ? (C۰۰۳۴f) Z1.n.f0(list2) : null;
                                                    Object obj2 = jVar.f۱۲۳۸۹h.get(tVar3);
                                                    if (obj2 == null) {
                                                        obj2 = null;
                                                    }
                                                    List list3 = (List) obj2;
                                                    C۰۰۳۴f r8 = list3 != null ? (C۰۰۳۴f) Z1.n.f0(list3) : null;
                                                    if (!p۰۴۵m2.j.a(r4, r8)) {
                                                        cVar2.k(i12, String.valueOf(r8));
                                                    }
                                                    iArr3 = iArr3;
                                                }
                                            }
                                        }
                                        qVar2 = qVarD;
                                        iArr2 = iArr3;
                                    } else {
                                        iArr2 = iArr3;
                                        cVar2 = cVar4;
                                        qVar2 = qVarD;
                                    }
                                    j5 >>= 8;
                                    i10++;
                                    qVarD = qVar2;
                                    iArr3 = iArr2;
                                    j3 = 128;
                                    j4 = 255;
                                    cVar4 = cVar2;
                                    i7 = 8;
                                    nVar = null;
                                }
                                int i13 = i7;
                                iArr = iArr3;
                                cVar = cVar4;
                                qVar = qVarD;
                                i4 = 1;
                                if (i9 == i13) {
                                }
                            } else {
                                iArr = iArr3;
                                cVar = cVar4;
                                qVar = qVarD;
                                i4 = 1;
                            }
                            if (i8 != length) {
                                i8 += i4;
                                qVarD = qVar;
                                iArr3 = iArr;
                                nVar = null;
                                j3 = 128;
                                j4 = 255;
                                cVar4 = cVar;
                                i7 = 8;
                            }
                        }
                    } else {
                        cVar = cVar3;
                    }
                    qVar3.a();
                    p۰۳۱j.q qVarD2 = cVar.d();
                    int[] iArr4 = qVarD2.f۸۶۰۷b;
                    Object[] objArr2 = qVarD2.f۸۶۰۸c;
                    long[] jArr2 = qVarD2.f۸۶۰۶a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i14 = 0;
                        while (true) {
                            long j6 = jArr2[i14];
                            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i15 = 8 - ((~(i14 - length2)) >>> 31);
                                for (int i16 = 0; i16 < i15; i16++) {
                                    if ((j6 & 255) < 128) {
                                        int i17 = (i14 << 3) + i16;
                                        qVar3.i(iArr4[i17], new N0(((O0) objArr2[i17]).f۱۱۱۴۰a, cVar.d()));
                                    }
                                    j6 >>= 8;
                                }
                                i3 = 1;
                                if (i15 == 8) {
                                }
                            } else {
                                i3 = 1;
                            }
                            if (i14 != length2) {
                                i14 += i3;
                            }
                        }
                    }
                    cVar.f۶۵۷۰v = new N0(r7.getSemanticsOwner().a(), cVar.d());
                    cVar.f۶۵۷۱w = false;
                    return;
                }
                return;
            case 4:
                androidx.lifecycle.B b3 = (androidx.lifecycle.B) this.f۸۰۱i;
                p۰۴۵m2.j.f(b3, "this$0");
                int i18 = b3.f۷۴۴۸i;
                C۰۵۰۸v r5 = b3.f۷۴۵۲m;
                if (i18 == 0) {
                    b3.f۷۴۴۹j = true;
                    r5.d(EnumC۰۵۰۱n.ON_PAUSE);
                }
                if (b3.f۷۴۴۷h == 0 && b3.f۷۴۴۹j) {
                    r5.d(EnumC۰۵۰۱n.ON_STOP);
                    b3.f۷۴۵۰k = true;
                    return;
                }
                return;
            case 5:
                p۰۰۳b.i iVar = (p۰۰۳b.i) this.f۸۰۱i;
                p۰۴۵m2.j.f(iVar, "this$0");
                Runnable runnable = iVar.f۷۶۵۷i;
                if (runnable != null) {
                    runnable.run();
                    iVar.f۷۶۵۷i = null;
                    return;
                }
                return;
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                p۰۰۳b.l lVar = (p۰۰۳b.l) this.f۸۰۱i;
                p۰۴۵m2.j.f(lVar, "this$0");
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e3) {
                    if (!p۰۴۵m2.j.a(e3.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e3;
                    }
                    return;
                } catch (NullPointerException e4) {
                    if (!p۰۴۵m2.j.a(e4.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e4;
                    }
                    return;
                }
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                p۰۰۳b.m.a((p۰۰۳b.m) this.f۸۰۱i);
                return;
            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                View view = (View) this.f۸۰۱i;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case 9:
                p۰۴۰l1.q qVar4 = (p۰۴۰l1.q) this.f۸۰۱i;
                synchronized (qVar4.f۸۹۰۴k) {
                    try {
                        if (qVar4.f۸۹۰۸o == null) {
                            return;
                        }
                        try {
                            Z0.g gVarD = qVar4.d();
                            int i19 = gVarD.f۶۸۲۸e;
                            if (i19 == 2) {
                                synchronized (qVar4.f۸۹۰۴k) {
                                }
                            }
                            if (i19 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i19 + ")");
                            }
                            try {
                                int i20 = Y0.e.f۶۷۵۷a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                V2.d dVar2 = qVar4.f۸۹۰۳j;
                                Context context = qVar4.f۸۹۰۱h;
                                dVar2.getClass();
                                Typeface typefaceU = W0.f.f۶۶۲۹a.U(context, new Z0.g[]{gVarD});
                                MappedByteBuffer mappedByteBufferH0 = p۰۵۳o2.a.h0(qVar4.f۸۹۰۱h, gVarD.f۶۸۲۴a);
                                if (mappedByteBufferH0 == null || typefaceU == null) {
                                    throw new RuntimeException("Unable to open file.");
                                }
                                try {
                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    H2.e eVar2 = new H2.e(typefaceU, Y0.d.I(mappedByteBufferH0));
                                    Trace.endSection();
                                    Trace.endSection();
                                    synchronized (qVar4.f۸۹۰۴k) {
                                        try {
                                            X.d dVar3 = qVar4.f۸۹۰۸o;
                                            if (dVar3 != null) {
                                                dVar3.H(eVar2);
                                            }
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                        break;
                                    }
                                    qVar4.b();
                                    return;
                                } catch (Throwable th4) {
                                    int i21 = Y0.e.f۶۷۵۷a;
                                    Trace.endSection();
                                    throw th4;
                                }
                            } catch (Throwable th5) {
                                int i22 = Y0.e.f۶۷۵۷a;
                                Trace.endSection();
                                throw th5;
                            }
                            break;
                        } catch (Throwable th6) {
                            synchronized (qVar4.f۸۹۰۴k) {
                                try {
                                    X.d dVar4 = qVar4.f۸۹۰۸o;
                                    if (dVar4 != null) {
                                        dVar4.G(th6);
                                    }
                                    qVar4.b();
                                    return;
                                } catch (Throwable th7) {
                                    throw th7;
                                }
                            }
                        }
                    } catch (Throwable th8) {
                        throw th8;
                    }
                }
            case 10:
                C۰۸۴۵t r6 = (C۰۸۴۵t) this.f۸۰۱i;
                r6.f۱۱۴۰۶z0 = false;
                MotionEvent motionEvent = r6.f۱۱۳۹۴t0;
                p۰۴۵m2.j.c(motionEvent);
                if (motionEvent.getActionMasked() != 10) {
                    throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.".toString());
                }
                r6.G(motionEvent);
                return;
            default:
                p۰۶۵t0.E e5 = (p۰۶۵t0.E) this.f۸۰۱i;
                Trace.beginSection("measureAndLayout");
                try {
                    e5.f۱۱۰۴۳d.t(true);
                    Trace.endSection();
                    Trace.beginSection("checkForSemanticsChanges");
                    try {
                        e5.g();
                        Trace.endSection();
                        e5.f۱۱۰۳۹J = false;
                        return;
                    } catch (Throwable th9) {
                        Trace.endSection();
                        throw th9;
                    }
                } catch (Throwable th10) {
                    Trace.endSection();
                    throw th10;
                }
        }
    }
}
