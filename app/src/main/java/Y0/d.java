package Y0;

import B.C۰۰۰۴a;
import B.C۰۰۲۶x;
import B.X;
import B2.q;
import E.f2;
import G0.C۰۱۷۲l;
import H.A;
import H.AbstractC۰۲۰۹r0;
import H.C۰۱۸۱d;
import H.C۰۱۹۲i0;
import H.C۰۱۹۸l0;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۱s0;
import H.C۰۲۱۵u0;
import H.H;
import H.InterfaceC۰۱۸۲d0;
import H.Y0;
import O1.C۰۳۶۶h2;
import R.s;
import T.g;
import Y1.i;
import Z1.l;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.EditorInfo;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC۰۴۹۷j;
import androidx.lifecycle.InterfaceC۰۵۰۶t;
import androidx.lifecycle.Q;
import androidx.lifecycle.U;
import androidx.lifecycle.V;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import p۰۰۳b.F;
import p۰۰۵b1.AbstractC۰۵۴۴w;
import p۰۳۱j.I;
import p۰۳۸l.O;
import p۰۴۲m.C۰۶۳۳w;
import p۰۴۲m.g0;
import p۰۴۲m.k0;
import p۰۴۳m0.C۰۶۳۹c;
import p۰۴۵m2.j;
import p۰۵۴p.C۰۶۸۹m;
import p۰۵۸r.AbstractC۰۷۵۲l;
import p۰۵۸r.C۰۷۴۶f;
import p۰۵۸r.InterfaceC۰۷۵۰j;
import p۰۵۸r.M;
import p۰۵۸r.N;
import p۰۶۱s.v;
import p۰۶۱s.y;
import p۰۶۲s0.C۰۷۶۶a;
import p۰۶۵t0.AbstractC۰۸۲۷j0;
import p۰۶۶t1.p;
import p۰۶۶t1.r;
import p۰۶۷t2.f;
import p۰۶۷t2.h;
import p۰۷۸w2.AbstractC۰۸۵۹a;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.C۰۸۶۵g;
import p۰۷۸w2.h0;
import p۰۷۸w2.n0;
import s1.B;
import s1.C;
import s1.C۰۷۹۲b;
import s1.D;
import s1.E;
import s1.G;
import s1.k;
import s1.m;
import s1.n;
import s1.o;
import s1.t;
import s1.u;
import s1.w;
import s1.x;
import s1.z;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static String B(Context context, int i3) {
        String strValueOf;
        j.f(context, "context");
        if (i3 <= 16777215) {
            return String.valueOf(i3);
        }
        try {
            strValueOf = context.getResources().getResourceName(i3);
        } catch (Resources.NotFoundException unused) {
            strValueOf = String.valueOf(i3);
        }
        j.e(strValueOf, "try {\n                co….toString()\n            }");
        return strValueOf;
    }

    public static f C(u uVar) {
        j.f(uVar, "<this>");
        return h.n(uVar, C۰۷۹۲b.f۱۰۷۷۵n);
    }

    public static final Class D(p۰۴۵m2.d dVar) {
        Class clsA = dVar.a();
        j.d(clsA, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return clsA;
    }

    public static final Class E(p۰۶۳s2.b bVar) {
        j.f(bVar, "<this>");
        Class clsA = ((p۰۴۵m2.c) bVar).a();
        if (!clsA.isPrimitive()) {
            return clsA;
        }
        String name = clsA.getName();
        switch (name.hashCode()) {
            case -1325958191:
                return !name.equals("double") ? clsA : Double.class;
            case 104431:
                return !name.equals("int") ? clsA : Integer.class;
            case 3039496:
                return !name.equals("byte") ? clsA : Byte.class;
            case 3052374:
                return !name.equals("char") ? clsA : Character.class;
            case 3327612:
                return !name.equals("long") ? clsA : Long.class;
            case 3625364:
                return !name.equals("void") ? clsA : Void.class;
            case 64711720:
                return !name.equals("boolean") ? clsA : Boolean.class;
            case 97526364:
                return !name.equals("float") ? clsA : Float.class;
            case 109413500:
                return !name.equals("short") ? clsA : Short.class;
            default:
                return clsA;
        }
    }

    public static String F(Class cls) {
        LinkedHashMap linkedHashMap = G.f۱۰۷۶۹b;
        String strValue = (String) linkedHashMap.get(cls);
        if (strValue == null) {
            E e3 = (E) cls.getAnnotation(E.class);
            strValue = e3 != null ? e3.value() : null;
            if (strValue == null || strValue.length() <= 0) {
                throw new IllegalArgumentException("No @Navigator.Name annotation found for ".concat(cls.getSimpleName()).toString());
            }
            linkedHashMap.put(cls, strValue);
        }
        j.c(strValue);
        return strValue;
    }

    public static final boolean G(Z.e eVar) {
        float fB = Z.a.b(eVar.f۶۸۰۴e);
        long j3 = eVar.f۶۸۰۴e;
        if (fB == Z.a.c(j3)) {
            float fB2 = Z.a.b(j3);
            long j4 = eVar.f۶۸۰۵f;
            if (fB2 == Z.a.b(j4) && Z.a.b(j3) == Z.a.c(j4)) {
                float fB3 = Z.a.b(j3);
                long j5 = eVar.f۶۸۰۶g;
                if (fB3 == Z.a.b(j5) && Z.a.b(j3) == Z.a.c(j5)) {
                    float fB4 = Z.a.b(j3);
                    long j6 = eVar.f۶۸۰۷h;
                    if (fB4 == Z.a.b(j6) && Z.a.b(j3) == Z.a.c(j6)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final void H(float[] fArr, float[] fArr2, int i3, float[] fArr3) {
        if (i3 == 0) {
            Q("At least one point must be provided");
            throw null;
        }
        int i4 = 2 >= i3 ? i3 - 1 : 2;
        int i5 = i4 + 1;
        float[][] fArr4 = new float[i5][];
        for (int i6 = 0; i6 < i5; i6++) {
            fArr4[i6] = new float[i3];
        }
        for (int i7 = 0; i7 < i3; i7++) {
            fArr4[0][i7] = 1.0f;
            for (int i8 = 1; i8 < i5; i8++) {
                fArr4[i8][i7] = fArr4[i8 - 1][i7] * fArr[i7];
            }
        }
        float[][] fArr5 = new float[i5][];
        for (int i9 = 0; i9 < i5; i9++) {
            fArr5[i9] = new float[i3];
        }
        float[][] fArr6 = new float[i5][];
        for (int i10 = 0; i10 < i5; i10++) {
            fArr6[i10] = new float[i5];
        }
        int i11 = 0;
        while (i11 < i5) {
            float[] fArr7 = fArr5[i11];
            float[] fArr8 = fArr4[i11];
            j.f(fArr8, "<this>");
            j.f(fArr7, "destination");
            System.arraycopy(fArr8, 0, fArr7, 0, i3);
            for (int i12 = 0; i12 < i11; i12++) {
                float[] fArr9 = fArr5[i12];
                float fU = u(fArr7, fArr9);
                for (int i13 = 0; i13 < i3; i13++) {
                    fArr7[i13] = fArr7[i13] - (fArr9[i13] * fU);
                }
            }
            float fSqrt = (float) Math.sqrt(u(fArr7, fArr7));
            if (fSqrt < 1.0E-6f) {
                fSqrt = 1.0E-6f;
            }
            float f3 = 1.0f / fSqrt;
            for (int i14 = 0; i14 < i3; i14++) {
                fArr7[i14] = fArr7[i14] * f3;
            }
            float[] fArr10 = fArr6[i11];
            int i15 = 0;
            while (i15 < i5) {
                fArr10[i15] = i15 < i11 ? 0.0f : u(fArr7, fArr4[i15]);
                i15++;
            }
            i11++;
        }
        for (int i16 = i4; -1 < i16; i16--) {
            float fU2 = u(fArr5[i16], fArr2);
            float[] fArr11 = fArr6[i16];
            int i17 = i16 + 1;
            if (i17 <= i4) {
                int i18 = i4;
                while (true) {
                    fU2 -= fArr11[i18] * fArr3[i18];
                    if (i18 != i17) {
                        i18--;
                    }
                }
            }
            fArr3[i16] = fU2 / fArr11[i16];
        }
    }

    public static p۰۴۴m1.b I(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j3;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i3 = byteBufferDuplicate.getShort() & 65535;
        if (i3 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i4 = 0;
        while (true) {
            if (i4 >= i3) {
                j3 = -1;
                break;
            }
            int i5 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j3 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i5) {
                break;
            }
            i4++;
        }
        if (j3 != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j3 - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j4 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            for (int i6 = 0; i6 < j4; i6++) {
                int i7 = byteBufferDuplicate.getInt();
                long j5 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i7 || 1701669481 == i7) {
                    byteBufferDuplicate.position((int) (j5 + j3));
                    p۰۴۴m1.b bVar = new p۰۴۴m1.b(2);
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    bVar.f۷۰۰۴k = byteBufferDuplicate;
                    bVar.f۷۰۰۱h = iPosition;
                    int i8 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    bVar.f۷۰۰۲i = i8;
                    bVar.f۷۰۰۳j = ((ByteBuffer) bVar.f۷۰۰۴k).getShort(i8);
                    return bVar;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    public static final byte[] J(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        p(inputStream, byteArrayOutputStream, 8192);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        j.e(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public static final String K(Reader reader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        while (true) {
            int i3 = reader.read(cArr);
            if (i3 < 0) {
                String string = stringWriter.toString();
                j.e(string, "toString(...)");
                return string;
            }
            stringWriter.write(cArr, 0, i3);
        }
    }

    public static void L(Window window, boolean z3) {
        if (Build.VERSION.SDK_INT >= 30) {
            AbstractC۰۵۴۴w.a(window, z3);
            return;
        }
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z3 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
    }

    public static void M(EditorInfo editorInfo, CharSequence charSequence) {
        int i3;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            p۰۱۴e1.a.a(editorInfo, charSequence);
            return;
        }
        charSequence.getClass();
        if (i4 >= 30) {
            p۰۱۴e1.a.a(editorInfo, charSequence);
            return;
        }
        int i5 = editorInfo.initialSelStart;
        int i6 = editorInfo.initialSelEnd;
        int i7 = i5 > i6 ? i6 : i5;
        if (i5 <= i6) {
            i5 = i6;
        }
        int length = charSequence.length();
        if (i7 < 0 || i5 > length || (i3 = editorInfo.inputType & 4095) == 129 || i3 == 225 || i3 == 18) {
            O(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            O(editorInfo, charSequence, i7, i5);
            return;
        }
        int i8 = i5 - i7;
        int i9 = i8 > 1024 ? 0 : i8;
        int i10 = 2048 - i9;
        int iMin = Math.min(charSequence.length() - i5, i10 - Math.min(i7, (int) (((double) i10) * 0.8d)));
        int iMin2 = Math.min(i7, i10 - iMin);
        int i11 = i7 - iMin2;
        if (Character.isLowSurrogate(charSequence.charAt(i11))) {
            i11++;
            iMin2--;
        }
        if (Character.isHighSurrogate(charSequence.charAt((i5 + iMin) - 1))) {
            iMin--;
        }
        int i12 = iMin2 + i9;
        O(editorInfo, i9 != i8 ? TextUtils.concat(charSequence.subSequence(i11, i11 + iMin2), charSequence.subSequence(i5, iMin + i5)) : charSequence.subSequence(i11, i12 + iMin + i11), iMin2, i12);
    }

    public static Set N(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        j.e(setSingleton, "singleton(...)");
        return setSingleton;
    }

    public static void O(EditorInfo editorInfo, CharSequence charSequence, int i3, int i4) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i3);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i4);
    }

    public static final void Q(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void R(String str) {
        throw new IllegalStateException(str);
    }

    public static final void S(String str) {
        throw new IllegalStateException(str);
    }

    public static final void T(Object obj) throws Throwable {
        if (obj instanceof i) {
            throw ((i) obj).f۶۷۶۳h;
        }
    }

    public static final String U(float f3) {
        if (Float.isNaN(f3)) {
            return "NaN";
        }
        if (Float.isInfinite(f3)) {
            return f3 < 0.0f ? "-Infinity" : "Infinity";
        }
        int iMax = Math.max(1, 0);
        float fPow = (float) Math.pow(10.0f, iMax);
        float f4 = f3 * fPow;
        int i3 = (int) f4;
        if (f4 - i3 >= 0.5f) {
            i3++;
        }
        float f5 = i3 / fPow;
        return iMax > 0 ? String.valueOf(f5) : String.valueOf((int) f5);
    }

    public static final void a(boolean z3, m mVar, C۰۲۰۷q r10, int i3) {
        int i4;
        int i5 = 6;
        r10.b0(-361453782);
        if ((i3 & 6) == 0) {
            i4 = (r10.h(z3) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= r10.g(mVar) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && r10.F()) {
            r10.U();
        } else {
            InterfaceC۰۱۸۲d0 r3 = C۰۱۸۱d.R(mVar, r10);
            r10.a0(-971159753);
            Object objP = r10.P();
            Object obj = C۰۱۹۹m.f۲۷۷۱a;
            if (objP == obj) {
                objP = new c.c(r3, z3);
                r10.j0(objP);
            }
            c.c cVar = (c.c) objP;
            r10.r(false);
            r10.a0(-971159481);
            boolean zG = r10.g(cVar) | r10.h(z3);
            Object objP2 = r10.P();
            if (zG || objP2 == obj) {
                objP2 = new c.a(cVar, z3);
                r10.j0(objP2);
            }
            r10.r(false);
            C۰۱۸۱d.g((p۰۴۱l2.a) objP2, r10);
            A a3 = c.f.f۷۸۷۶a;
            r10.a0(-2068013981);
            F f3 = (F) r10.l(c.f.f۷۸۷۶a);
            r10.a0(1680121597);
            if (f3 == null) {
                View view = (View) r10.l(AndroidCompositionLocals_androidKt.f۷۲۵۱f);
                j.f(view, "<this>");
                f3 = (F) h.m(h.o(h.n(view, p۰۰۳b.G.f۷۶۳۸k), p۰۰۳b.G.f۷۶۳۹l));
            }
            r10.r(false);
            if (f3 == null) {
                Object baseContext = (Context) r10.l(AndroidCompositionLocals_androidKt.f۷۲۴۷b);
                while (true) {
                    if (!(baseContext instanceof ContextWrapper)) {
                        baseContext = null;
                        break;
                    } else if (baseContext instanceof F) {
                        break;
                    } else {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    }
                }
                f3 = (F) baseContext;
            }
            r10.r(false);
            if (f3 == null) {
                throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner".toString());
            }
            Object objB = f3.b();
            Object obj2 = (InterfaceC۰۵۰۶t) r10.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            r10.a0(-971159120);
            boolean zG2 = r10.g(objB) | r10.g(obj2) | r10.g(cVar);
            Object objP3 = r10.P();
            if (zG2 || objP3 == obj) {
                objP3 = new q(objB, obj2, cVar, i5);
                r10.j0(objP3);
            }
            r10.r(false);
            C۰۱۸۱d.c(obj2, objB, (p۰۴۱l2.c) objP3, r10);
        }
        C۰۲۱۵u0 r11 = r10.v();
        if (r11 != null) {
            r11.f۲۸۶۳d = new c.b(z3, mVar, i3);
        }
    }

    public static final void b(T.q qVar, v vVar, M m3, boolean z3, InterfaceC۰۷۵۰j r29, T.c cVar, C۰۶۸۹m r31, boolean z4, p۰۴۱l2.c cVar2, C۰۲۰۷q r34, int i3, int i4) {
        int i5;
        v vVar2;
        v vVarA;
        boolean z5;
        v vVar3;
        int i6;
        boolean z6;
        InterfaceC۰۷۵۰j r19;
        M m4;
        T.c cVar3;
        C۰۶۸۹m r21;
        v vVar4;
        M m5;
        boolean z7;
        InterfaceC۰۷۵۰j r5;
        T.c cVar4;
        C۰۶۸۹m r7;
        boolean z8;
        r34.b0(-740714857);
        if ((i3 & 6) == 0) {
            i5 = (r34.g(qVar) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            if ((i4 & 2) == 0) {
                vVar2 = vVar;
                int i7 = r34.g(vVar2) ? 32 : 16;
                i5 |= i7;
            } else {
                vVar2 = vVar;
            }
            i5 |= i7;
        } else {
            vVar2 = vVar;
        }
        int i8 = i5 | 3456;
        if ((i3 & 24576) == 0) {
            i8 = i5 | 11648;
        }
        int i9 = 196608 | i8;
        if ((1572864 & i3) == 0) {
            i9 = 720896 | i8;
        }
        int i10 = i9 | 12582912;
        if ((100663296 & i3) == 0) {
            i10 |= r34.i(cVar2) ? 67108864 : 33554432;
        }
        if ((38347923 & i10) == 38347922 && r34.F()) {
            r34.U();
            z7 = z3;
            r5 = r29;
            cVar4 = cVar;
            r7 = r31;
            z8 = z4;
            vVar4 = vVar2;
            m5 = m3;
        } else {
            r34.W();
            if ((i3 & 1) == 0 || r34.D()) {
                if ((i4 & 2) != 0) {
                    vVarA = y.a(r34);
                    i10 &= -113;
                } else {
                    vVarA = vVar2;
                }
                float f3 = 0;
                N n3 = new N(f3, f3, f3, f3);
                C۰۷۴۶f r4 = AbstractC۰۷۵۲l.f۱۰۲۴۵b;
                g gVar = T.b.f۶۴۵۳t;
                float f4 = O.f۸۷۶۸a;
                N0.b bVar = (N0.b) r34.l(AbstractC۰۸۲۷j0.f۱۱۲۵۹f);
                boolean zD = r34.d(bVar.b());
                Object objP = r34.P();
                Object obj = C۰۱۹۹m.f۲۷۷۱a;
                if (zD || objP == obj) {
                    objP = new C۰۶۳۳w(new X(bVar));
                    r34.j0(objP);
                }
                C۰۶۳۳w r10 = (C۰۶۳۳w) objP;
                boolean zG = r34.g(r10);
                Object objP2 = r34.P();
                if (zG || objP2 == obj) {
                    objP2 = new C۰۶۸۹m(r10);
                    r34.j0(objP2);
                }
                z5 = true;
                vVar3 = vVarA;
                i6 = i10 & (-3727361);
                z6 = false;
                r19 = r4;
                m4 = n3;
                cVar3 = gVar;
                r21 = (C۰۶۸۹m) objP2;
            } else {
                r34.U();
                if ((i4 & 2) != 0) {
                    i10 &= -113;
                }
                i6 = i10 & (-3727361);
                m4 = m3;
                z6 = z3;
                r19 = r29;
                cVar3 = cVar;
                r21 = r31;
                z5 = z4;
                vVar3 = vVar2;
            }
            r34.s();
            X.d.d(qVar, vVar3, m4, z6, r21, z5, 0, cVar3, r19, null, null, cVar2, r34, (i6 & 14) | 24576 | (i6 & 112) | (i6 & 896) | (i6 & 7168) | ((i6 >> 3) & 3670016) | ((i6 << 9) & 234881024), (i6 >> 18) & 896);
            vVar4 = vVar3;
            m5 = m4;
            z7 = z6;
            r5 = r19;
            cVar4 = cVar3;
            r7 = r21;
            z8 = z5;
        }
        C۰۲۱۵u0 r12 = r34.v();
        if (r12 != null) {
            r12.f۲۸۶۳d = new p۰۶۱s.b(qVar, vVar4, m5, z7, r5, cVar4, r7, z8, cVar2, i3, i4);
        }
    }

    public static final void c(Object obj, int i3, p۰۶۴t.v vVar, P.a aVar, C۰۲۰۷q r21, int i4) {
        int i5;
        r21.b0(-2079116560);
        if ((i4 & 6) == 0) {
            i5 = (r21.i(obj) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= r21.e(i3) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= r21.i(vVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= r21.i(aVar) ? 2048 : 1024;
        }
        if ((i5 & 1171) == 1170 && r21.F()) {
            r21.U();
        } else {
            boolean zG = r21.g(obj) | r21.g(vVar);
            Object objP = r21.P();
            Object obj2 = C۰۱۹۹m.f۲۷۷۱a;
            if (zG || objP == obj2) {
                objP = new p۰۶۴t.u(obj, vVar);
                r21.j0(objP);
            }
            p۰۶۴t.u uVar = (p۰۶۴t.u) objP;
            C۰۱۹۲i0 r7 = uVar.f۱۰۹۸۴c;
            C۰۱۹۸l0 r10 = uVar.f۱۰۹۸۶e;
            C۰۱۹۸l0 r11 = uVar.f۱۰۹۸۷f;
            r7.i(i3);
            AbstractC۰۲۰۹r0 r8 = p۰۵۶q0.N.f۱۰۰۴۲a;
            p۰۶۴t.u uVar2 = (p۰۶۴t.u) r21.l(r8);
            R.g gVarC = s.c();
            p۰۴۱l2.c cVarF = gVarC != null ? gVarC.f() : null;
            R.g gVarD = s.d(gVarC);
            try {
                if (uVar2 != ((p۰۶۴t.u) r11.getValue())) {
                    r11.setValue(uVar2);
                    if (uVar.f۱۰۹۸۵d.h() > 0) {
                        p۰۶۴t.u uVar3 = (p۰۶۴t.u) r10.getValue();
                        if (uVar3 != null) {
                            uVar3.c();
                        }
                        if (uVar2 != null) {
                            uVar2.b();
                        } else {
                            uVar2 = null;
                        }
                        r10.setValue(uVar2);
                    }
                }
                s.f(gVarC, gVarD, cVarF);
                boolean zG2 = r21.g(uVar);
                Object objP2 = r21.P();
                if (zG2 || objP2 == obj2) {
                    objP2 = new C۰۷۶۶a(5, uVar);
                    r21.j0(objP2);
                }
                C۰۱۸۱d.d(uVar, (p۰۴۱l2.c) objP2, r21);
                C۰۱۸۱d.a(r8.a(uVar), aVar, r21, ((i5 >> 6) & 112) | 8);
            } catch (Throwable th) {
                s.f(gVarC, gVarD, cVarF);
                throw th;
            }
        }
        C۰۲۱۵u0 r3 = r21.v();
        if (r3 != null) {
            r3.f۲۸۶۳d = new Q0.b(obj, i3, vVar, aVar, i4);
        }
    }

    public static final void d(s1.h hVar, Q.c cVar, P.a aVar, C۰۲۰۷q r10, int i3) {
        r10.b0(-1579360880);
        C۰۱۸۱d.b(new C۰۲۱۱s0[]{q1.b.f۱۰۱۲۴a.a(hVar), AndroidCompositionLocals_androidKt.getLocalLifecycleOwner().a(hVar), AndroidCompositionLocals_androidKt.f۷۲۵۰e.a(hVar)}, P.b.b(r10, -52928304, new p(cVar, aVar, i3, 0)), r10, 56);
        C۰۲۱۵u0 r11 = r10.v();
        if (r11 == null) {
            return;
        }
        r11.f۲۸۶۳d = new C۰۰۰۴a(hVar, cVar, aVar, i3, 10);
    }

    public static final void e(z zVar, T.q qVar, T.d dVar, String str, p۰۴۱l2.c cVar, p۰۴۱l2.c cVar2, p۰۴۱l2.c cVar3, p۰۴۱l2.c cVar4, p۰۴۱l2.c cVar5, C۰۲۰۷q r29, int i3) {
        Object obj;
        r29.b0(410432995);
        T.i iVar = T.b.f۶۴۴۵l;
        r29.a0(1618982084);
        boolean zG = r29.g(null) | r29.g("home") | r29.g(cVar5);
        Object objP = r29.P();
        if (zG || objP == C۰۱۹۹m.f۲۷۷۱a) {
            x xVar = new x(zVar.f۱۰۸۹۳v, null);
            cVar5.i(xVar);
            w wVar = (w) xVar.a();
            ArrayList<u> arrayList = xVar.f۱۰۸۶۷i;
            j.f(arrayList, "nodes");
            for (u uVar : arrayList) {
                if (uVar != null) {
                    int i4 = uVar.f۱۰۸۴۹n;
                    String str2 = uVar.f۱۰۸۵۰o;
                    if (i4 == 0 && str2 == null) {
                        throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.".toString());
                    }
                    String str3 = wVar.f۱۰۸۵۰o;
                    if (str3 != null && !(!j.a(str2, str3))) {
                        throw new IllegalArgumentException(("Destination " + uVar + " cannot have the same route as graph " + wVar).toString());
                    }
                    if (i4 == wVar.f۱۰۸۴۹n) {
                        throw new IllegalArgumentException(("Destination " + uVar + " cannot have the same id as graph " + wVar).toString());
                    }
                    I i5 = wVar.f۱۰۸۵۵q;
                    u uVar2 = (u) i5.c(i4);
                    if (uVar2 == uVar) {
                        continue;
                    } else {
                        if (uVar.f۱۰۸۴۴i != null) {
                            throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.".toString());
                        }
                        if (uVar2 != null) {
                            uVar2.f۱۰۸۴۴i = null;
                        }
                        uVar.f۱۰۸۴۴i = wVar;
                        i5.e(uVar.f۱۰۸۴۹n, uVar);
                    }
                }
            }
            String str4 = xVar.f۱۰۸۶۶h;
            if (str4 == null) {
                if (xVar.f۱۰۸۶۱c == null) {
                    throw new IllegalStateException("You must set a start destination id");
                }
                throw new IllegalStateException("You must set a start destination route");
            }
            if (!(!str4.equals(wVar.f۱۰۸۵۰o))) {
                throw new IllegalArgumentException(("Start destination " + str4 + " cannot use the same route as the graph " + wVar).toString());
            }
            if (!(!p۰۷۱u2.g.H(str4))) {
                throw new IllegalArgumentException("Cannot have an empty start destination route".toString());
            }
            wVar.f۱۰۸۵۶r = "android-app://androidx.navigation/".concat(str4).hashCode();
            wVar.f۱۰۸۵۸t = str4;
            r29.j0(wVar);
            obj = wVar;
        } else {
            obj = objP;
        }
        r29.r(false);
        int i6 = i3 >> 3;
        f(zVar, (w) obj, qVar, iVar, cVar, cVar2, cVar3, cVar4, r29, (i3 & 896) | 72 | (i3 & 7168) | (57344 & i6) | (458752 & i6) | (3670016 & i6) | (i6 & 29360128));
        C۰۲۱۵u0 r11 = r29.v();
        if (r11 == null) {
            return;
        }
        r11.f۲۸۶۳d = new p۰۶۶t1.u(zVar, qVar, iVar, null, cVar, cVar2, cVar3, cVar4, cVar5, i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r33v0, types: [java.lang.Object, s1.z] */
    /* JADX WARN: Type inference failed for: r8v46 */
    /* JADX WARN: Type inference failed for: r8v47, types: [int] */
    /* JADX WARN: Type inference failed for: r8v49 */
    public static final void f(z zVar, w wVar, T.q qVar, T.d dVar, p۰۴۱l2.c cVar, p۰۴۱l2.c cVar2, p۰۴۱l2.c cVar3, p۰۴۱l2.c cVar4, C۰۲۰۷q r41, int i3) {
        InterfaceC۰۵۰۶t r19;
        p۰۶۶t1.i iVar;
        C۰۲۰۷q r3;
        boolean z3;
        boolean z4;
        Object obj;
        Activity activity;
        Intent intent;
        int[] intArray;
        int[] iArr;
        ArrayList arrayList;
        String strB;
        boolean z5;
        boolean z6;
        u uVarK;
        ?? r8;
        boolean z7;
        Bundle bundle;
        u uVarK2;
        w wVar2;
        ArrayList<String> stringArrayList;
        r41.b0(-1818191915);
        InterfaceC۰۵۰۶t r11 = (InterfaceC۰۵۰۶t) r41.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
        V vA = q1.b.a(r41);
        if (vA == null) {
            throw new IllegalStateException("NavHost requires a ViewModelStoreOwner to be provided via LocalViewModelStoreOwner".toString());
        }
        U uD = vA.d();
        zVar.getClass();
        o oVar = zVar.f۱۰۸۸۷p;
        p1.a aVar = p1.a.f۹۹۹۲b;
        n nVar = o.f۱۰۸۱۵c;
        boolean zA = j.a(oVar, (o) new X(uD, nVar, aVar).f(p۰۴۵m2.v.a(o.class)));
        l<s1.h> lVar = zVar.f۱۰۸۷۸g;
        if (!zA) {
            if (!lVar.isEmpty()) {
                throw new IllegalStateException("ViewModelStore should be set before setGraph call".toString());
            }
            zVar.f۱۰۸۸۷p = (o) new X(uD, nVar, aVar).f(p۰۴۵m2.v.a(o.class));
        }
        j.f(wVar, "graph");
        boolean zA2 = j.a(zVar.f۱۰۸۷۴c, wVar);
        G g3 = zVar.f۱۰۸۹۳v;
        if (zA2) {
            g3 = g3;
            r19 = r11;
            iVar = null;
            I i4 = wVar.f۱۰۸۵۵q;
            int iF = i4.f();
            for (int i5 = 0; i5 < iF; i5++) {
                u uVar = (u) i4.g(i5);
                w wVar3 = zVar.f۱۰۸۷۴c;
                j.c(wVar3);
                int iD = wVar3.f۱۰۸۵۵q.d(i5);
                w wVar4 = zVar.f۱۰۸۷۴c;
                j.c(wVar4);
                I i6 = wVar4.f۱۰۸۵۵q;
                if (i6.f۸۵۵۸h) {
                    p۰۳۱j.m.a(i6);
                }
                int iA = p۰۳۵k.a.a(i6.f۸۵۵۹i, i6.f۸۵۶۱k, iD);
                if (iA >= 0) {
                    Object[] objArr = i6.f۸۵۶۰j;
                    Object obj2 = objArr[iA];
                    objArr[iA] = uVar;
                }
            }
            for (s1.h hVar : lVar) {
                int i7 = u.f۱۰۸۴۲p;
                Z1.E e3 = new Z1.E(h.p(C(hVar.f۱۰۷۸۶i)));
                u uVarK3 = zVar.f۱۰۸۷۴c;
                j.c(uVarK3);
                Iterator it = e3.iterator();
                while (true) {
                    ListIterator listIterator = (ListIterator) ((R.z) it).f۶۳۶۹i;
                    if (listIterator.hasPrevious()) {
                        u uVar2 = (u) listIterator.previous();
                        if (!j.a(uVar2, zVar.f۱۰۸۷۴c) || !j.a(uVarK3, wVar)) {
                            if (uVarK3 instanceof w) {
                                uVarK3 = ((w) uVarK3).k(uVar2.f۱۰۸۴۹n, true);
                                j.c(uVarK3);
                            }
                        }
                    }
                }
                j.f(uVarK3, "<set-?>");
                hVar.f۱۰۷۸۶i = uVarK3;
            }
        } else {
            w wVar5 = zVar.f۱۰۸۷۴c;
            LinkedHashMap linkedHashMap = zVar.f۱۰۸۹۴w;
            if (wVar5 != null) {
                Iterator it2 = new ArrayList(zVar.f۱۰۸۸۴m.keySet()).iterator();
                while (it2.hasNext()) {
                    Integer num = (Integer) it2.next();
                    j.e(num, "id");
                    int iIntValue = num.intValue();
                    Iterator it3 = linkedHashMap.values().iterator();
                    while (it3.hasNext()) {
                        ((k) it3.next()).f۱۰۸۰۶d = true;
                        it3 = it3;
                        it2 = it2;
                    }
                    Iterator it4 = it2;
                    D d3 = new D();
                    d3.f۱۰۷۶۴c = true;
                    boolean z8 = d3.f۱۰۷۶۳b;
                    B b3 = d3.f۱۰۷۶۲a;
                    b3.getClass();
                    boolean z9 = d3.f۱۰۷۶۴c;
                    b3.getClass();
                    int i8 = d3.f۱۰۷۶۵d;
                    boolean z10 = d3.f۱۰۷۶۶e;
                    b3.getClass();
                    b3.getClass();
                    b3.getClass();
                    b3.getClass();
                    InterfaceC۰۵۰۶t r110 = r11;
                    boolean zP = zVar.p(iIntValue, null, new C(z8, z9, i8, false, z10, b3.f۱۰۷۴۹a, b3.f۱۰۷۵۰b, b3.f۱۰۷۵۱c, b3.f۱۰۷۵۲d));
                    Iterator it5 = linkedHashMap.values().iterator();
                    while (it5.hasNext()) {
                        ((k) it5.next()).f۱۰۸۰۶d = false;
                    }
                    if (zP) {
                        zVar.l(iIntValue, true, false);
                    }
                    r11 = r110;
                    it2 = it4;
                }
                r19 = r11;
                zVar.l(wVar5.f۱۰۸۴۹n, true, false);
            } else {
                r19 = r11;
            }
            zVar.f۱۰۸۷۴c = wVar;
            Bundle bundle2 = zVar.f۱۰۸۷۵d;
            if (bundle2 != null && (stringArrayList = bundle2.getStringArrayList("android-support-nav:controller:navigatorState:names")) != null) {
                for (String str : stringArrayList) {
                    j.e(str, "name");
                    g3.b(str);
                    bundle2.getBundle(str);
                }
            }
            Parcelable[] parcelableArr = zVar.f۱۰۸۷۶e;
            Context context = zVar.f۱۰۸۷۲a;
            if (parcelableArr != null) {
                for (Parcelable parcelable : parcelableArr) {
                    j.d(parcelable, "null cannot be cast to non-null type androidx.navigation.NavBackStackEntryState");
                    s1.i iVar2 = (s1.i) parcelable;
                    int i9 = iVar2.f۱۰۷۹۸i;
                    u uVarD = zVar.d(i9);
                    if (uVarD == null) {
                        int i10 = u.f۱۰۸۴۲p;
                        String strB2 = B(context, i9);
                        StringBuilder sb = new StringBuilder("Restoring the Navigation back stack failed: destination ");
                        sb.append(strB2);
                        sb.append(" cannot be found from the current destination ");
                        s1.h hVar2 = (s1.h) lVar.m();
                        sb.append(hVar2 != null ? hVar2.f۱۰۷۸۶i : null);
                        throw new IllegalStateException(sb.toString());
                    }
                    s1.h hVarA = iVar2.a(context, uVarD, zVar.g(), zVar.f۱۰۸۸۷p);
                    s1.F fB = g3.b(uVarD.f۱۰۸۴۳h);
                    Object obj3 = linkedHashMap.get(fB);
                    Object obj4 = obj3;
                    if (obj3 == null) {
                        k kVar = new k(zVar, fB);
                        linkedHashMap.put(fB, kVar);
                        obj4 = kVar;
                    }
                    lVar.i(hVarA);
                    ((k) obj4).a(hVarA);
                    w wVar6 = hVarA.f۱۰۷۸۶i.f۱۰۸۴۴i;
                    if (wVar6 != null) {
                        zVar.h(hVarA, zVar.e(wVar6.f۱۰۸۴۹n));
                    }
                }
                zVar.s();
                zVar.f۱۰۸۷۶e = null;
            }
            Collection collectionValues = Z1.D.V(g3.f۱۰۷۷۰a).values();
            ArrayList<s1.F> arrayList2 = new ArrayList();
            for (Object obj5 : collectionValues) {
                if (!((s1.F) obj5).f۱۰۷۶۸b) {
                    arrayList2.add(obj5);
                }
            }
            for (s1.F f3 : arrayList2) {
                Object kVar2 = linkedHashMap.get(f3);
                if (kVar2 == null) {
                    kVar2 = new k(zVar, f3);
                    linkedHashMap.put(f3, kVar2);
                }
                f3.getClass();
                f3.f۱۰۷۶۷a = (k) kVar2;
                f3.f۱۰۷۶۸b = true;
            }
            if (zVar.f۱۰۸۷۴c == null || !lVar.isEmpty()) {
                g3 = g3;
                iVar = null;
                zVar.b();
            } else {
                if (zVar.f۱۰۸۷۷f || (activity = zVar.f۱۰۸۷۳b) == null || (intent = activity.getIntent()) == null) {
                    g3 = g3;
                } else {
                    Bundle extras = intent.getExtras();
                    if (extras != null) {
                        try {
                            intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
                        } catch (Exception e4) {
                            Log.e("NavController", "handleDeepLink() could not extract deepLink from " + intent, e4);
                            intArray = null;
                        }
                    } else {
                        intArray = null;
                    }
                    ArrayList parcelableArrayList = extras != null ? extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs") : null;
                    Bundle bundle3 = new Bundle();
                    Bundle bundle4 = extras != null ? extras.getBundle("android-support-nav:controller:deepLinkExtras") : null;
                    if (bundle4 != null) {
                        bundle3.putAll(bundle4);
                    }
                    if (intArray == null || intArray.length == 0) {
                        w wVar7 = zVar.f۱۰۸۷۴c;
                        j.c(wVar7);
                        t tVarG = wVar7.g(new C۰۱۷۲l(intent.getData(), intent.getAction(), intent.getType(), 15));
                        if (tVarG != null) {
                            u uVar3 = tVarG.f۱۰۸۳۷h;
                            uVar3.getClass();
                            l lVar2 = new l();
                            u uVar4 = uVar3;
                            while (true) {
                                w wVar8 = uVar4.f۱۰۸۴۴i;
                                if (wVar8 != null) {
                                    g3 = g3;
                                    if (wVar8.f۱۰۸۵۶r != uVar4.f۱۰۸۴۹n) {
                                    }
                                    if (!j.a(wVar8, null) || wVar8 == null) {
                                        break;
                                    }
                                    uVar4 = wVar8;
                                    g3 = g3;
                                } else {
                                    g3 = g3;
                                }
                                lVar2.g(uVar4);
                                if (!j.a(wVar8, null)) {
                                    break;
                                }
                                uVar4 = wVar8;
                                g3 = g3;
                            }
                            List listZ0 = Z1.n.z0(lVar2);
                            ArrayList arrayList3 = new ArrayList(Z1.p.W(listZ0));
                            Iterator it6 = listZ0.iterator();
                            while (it6.hasNext()) {
                                arrayList3.add(Integer.valueOf(((u) it6.next()).f۱۰۸۴۹n));
                            }
                            int[] iArrY0 = Z1.n.y0(arrayList3);
                            Bundle bundleC = uVar3.c(tVarG.f۱۰۸۳۸i);
                            if (bundleC != null) {
                                bundle3.putAll(bundleC);
                            }
                            iArr = iArrY0;
                            arrayList = null;
                        }
                        if (iArr == null && iArr.length != 0) {
                            w wVar9 = zVar.f۱۰۸۷۴c;
                            int length = iArr.length;
                            int i11 = 0;
                            while (true) {
                                if (i11 >= length) {
                                    strB = null;
                                    break;
                                }
                                int i12 = iArr[i11];
                                if (i11 == 0) {
                                    w wVar10 = zVar.f۱۰۸۷۴c;
                                    j.c(wVar10);
                                    uVarK2 = wVar10.f۱۰۸۴۹n == i12 ? zVar.f۱۰۸۷۴c : null;
                                } else {
                                    j.c(wVar9);
                                    uVarK2 = wVar9.k(i12, true);
                                }
                                if (uVarK2 == null) {
                                    int i13 = u.f۱۰۸۴۲p;
                                    strB = B(context, i12);
                                    break;
                                }
                                w wVar11 = wVar9;
                                if (i11 == iArr.length - 1 || !(uVarK2 instanceof w)) {
                                    wVar2 = wVar11;
                                } else {
                                    while (true) {
                                        wVar2 = (w) uVarK2;
                                        j.c(wVar2);
                                        if (wVar2.k(wVar2.f۱۰۸۵۶r, true) instanceof w) {
                                            uVarK2 = wVar2.k(wVar2.f۱۰۸۵۶r, true);
                                        }
                                    }
                                }
                                i11++;
                                wVar9 = wVar2;
                            }
                            if (strB != null) {
                                Log.i("NavController", "Could not find destination " + strB + " in the navigation graph, ignoring the deep link from " + intent);
                            } else {
                                bundle3.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
                                int length2 = iArr.length;
                                Bundle[] bundleArr = new Bundle[length2];
                                for (int i14 = 0; i14 < length2; i14++) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putAll(bundle3);
                                    if (arrayList != null && (bundle = (Bundle) arrayList.get(i14)) != null) {
                                        bundle5.putAll(bundle);
                                    }
                                    bundleArr[i14] = bundle5;
                                }
                                int flags = intent.getFlags();
                                int i15 = 268435456 & flags;
                                if (i15 == 0 || (flags & 32768) != 0) {
                                    if (i15 != 0) {
                                        if (lVar.isEmpty()) {
                                            z7 = true;
                                        } else {
                                            w wVar12 = zVar.f۱۰۸۷۴c;
                                            j.c(wVar12);
                                            z7 = true;
                                            zVar.l(wVar12.f۱۰۸۴۹n, true, false);
                                        }
                                        int i16 = 0;
                                        while (i16 < iArr.length) {
                                            int i17 = iArr[i16];
                                            int i18 = i16 + 1;
                                            Bundle bundle6 = bundleArr[i16];
                                            u uVarD2 = zVar.d(i17);
                                            if (uVarD2 == null) {
                                                int i19 = u.f۱۰۸۴۲p;
                                                String strB3 = B(context, i17);
                                                StringBuilder sb2 = new StringBuilder("Deep Linking failed: destination ");
                                                sb2.append(strB3);
                                                sb2.append(" cannot be found from the current destination ");
                                                s1.h hVar3 = (s1.h) lVar.m();
                                                sb2.append(hVar3 != null ? hVar3.f۱۰۷۸۶i : null);
                                                throw new IllegalStateException(sb2.toString());
                                            }
                                            zVar.i(uVarD2, bundle6, X.k.H(new p۰۴۶n.G(uVarD2, 7, zVar)));
                                            i16 = i18;
                                            z7 = true;
                                        }
                                        z5 = z7;
                                    } else {
                                        w wVar13 = zVar.f۱۰۸۷۴c;
                                        int length3 = iArr.length;
                                        int i20 = 0;
                                        while (i20 < length3) {
                                            int i21 = iArr[i20];
                                            Bundle bundle7 = bundleArr[i20];
                                            if (i20 == 0) {
                                                uVarK = zVar.f۱۰۸۷۴c;
                                                z6 = true;
                                            } else {
                                                j.c(wVar13);
                                                z6 = true;
                                                uVarK = wVar13.k(i21, true);
                                            }
                                            if (uVarK == null) {
                                                int i22 = u.f۱۰۸۴۲p;
                                                throw new IllegalStateException("Deep Linking failed: destination " + B(context, i21) + " cannot be found in graph " + wVar13);
                                            }
                                            if (i20 != iArr.length - (z6 ? 1 : 0)) {
                                                if (uVarK instanceof w) {
                                                    w wVar14 = (w) uVarK;
                                                    while (true) {
                                                        j.c(wVar14);
                                                        if (!(wVar14.k(wVar14.f۱۰۸۵۶r, z6) instanceof w)) {
                                                            break;
                                                        }
                                                        wVar14 = (w) wVar14.k(wVar14.f۱۰۸۵۶r, z6);
                                                        z6 = true;
                                                    }
                                                    r8 = z6;
                                                    wVar13 = wVar14;
                                                }
                                                i20 += r8;
                                            } else {
                                                w wVar15 = zVar.f۱۰۸۷۴c;
                                                j.c(wVar15);
                                                zVar.i(uVarK, bundle7, new C(false, false, wVar15.f۱۰۸۴۹n, true, false, 0, 0, -1, -1));
                                            }
                                            r8 = 1;
                                            i20 += r8;
                                        }
                                        z5 = true;
                                    }
                                    zVar.f۱۰۸۷۷f = z5;
                                } else {
                                    intent.addFlags(32768);
                                    ArrayList arrayList4 = new ArrayList();
                                    ComponentName component = intent.getComponent();
                                    if (component == null) {
                                        component = intent.resolveActivity(context.getPackageManager());
                                    }
                                    if (component != null) {
                                        int size = arrayList4.size();
                                        while (true) {
                                            try {
                                                Intent intentE0 = p۰۳۶k0.c.e0(context, component);
                                                if (intentE0 == null) {
                                                    break;
                                                }
                                                arrayList4.add(size, intentE0);
                                                component = intentE0.getComponent();
                                            } catch (PackageManager.NameNotFoundException e5) {
                                                Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                                                throw new IllegalArgumentException(e5);
                                            }
                                        }
                                    }
                                    arrayList4.add(intent);
                                    if (arrayList4.isEmpty()) {
                                        throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
                                    }
                                    Intent[] intentArr = (Intent[]) arrayList4.toArray(new Intent[0]);
                                    intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
                                    context.startActivities(intentArr, null);
                                    activity.finish();
                                    activity.overridePendingTransition(0, 0);
                                }
                                iVar = null;
                            }
                        }
                    }
                    iArr = intArray;
                    arrayList = parcelableArrayList;
                    if (iArr == null) {
                    }
                }
                w wVar16 = zVar.f۱۰۸۷۴c;
                j.c(wVar16);
                iVar = null;
                zVar.i(wVar16, null, null);
            }
        }
        G g4 = g3;
        s1.F fB2 = g4.b("composable");
        p۰۶۶t1.i iVar3 = fB2 instanceof p۰۶۶t1.i ? (p۰۶۶t1.i) fB2 : iVar;
        if (iVar3 == null) {
            C۰۲۱۵u0 r4 = r41.v();
            if (r4 == null) {
                return;
            }
            r4.f۲۸۶۳d = new p۰۶۶t1.t(zVar, wVar, qVar, dVar, cVar, cVar2, cVar3, cVar4, i3, 1);
            return;
        }
        a(((List) C۰۱۸۱d.w(iVar3.b().f۱۰۸۰۷e, r41, 8).getValue()).size() > 1, new m(zVar, 1), r41, 0);
        InterfaceC۰۵۰۶t r7 = r19;
        C۰۱۸۱d.d(r7, new p۰۴۶n.G(zVar, 16, r7), r41);
        Q.h hVarN0 = p۰۵۳o2.a.n0(r41);
        int i23 = 8;
        InterfaceC۰۱۸۲d0 r5 = C۰۱۸۱d.w(zVar.f۱۰۸۸۱j, r41, 8);
        r41.a0(-492369756);
        Object objP = r41.P();
        H.X x3 = C۰۱۹۹m.f۲۷۷۱a;
        Object obj6 = objP;
        if (objP == x3) {
            H hF = C۰۱۸۱d.F(new B.H(r5, i23));
            r41.j0(hF);
            obj6 = hF;
        }
        r41.r(false);
        Y0 y3 = (Y0) obj6;
        s1.h hVar4 = (s1.h) Z1.n.m0((List) y3.getValue());
        r41.a0(-492369756);
        Object objP2 = r41.P();
        Object obj7 = objP2;
        if (objP2 == x3) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            r41.j0(linkedHashMap2);
            obj7 = linkedHashMap2;
        }
        r41.r(false);
        Map map = (Map) obj7;
        r41.a0(1822177954);
        if (hVar4 != null) {
            r41.a0(1618982084);
            boolean zG = r41.g(iVar3) | r41.g(cVar3) | r41.g(cVar);
            Object objP3 = r41.P();
            if (zG || objP3 == x3) {
                z4 = false;
                p۰۶۶t1.v vVar = new p۰۶۶t1.v(iVar3, cVar3, cVar, false ? 1 : 0);
                r41.j0(vVar);
                obj = vVar;
            } else {
                z4 = false;
                obj = objP3;
            }
            r41.r(z4);
            p۰۴۱l2.c cVar5 = (p۰۴۱l2.c) obj;
            r41.a0(1618982084);
            boolean zG2 = r41.g(iVar3) | r41.g(cVar4) | r41.g(cVar2);
            Object objP4 = r41.P();
            Object obj8 = objP4;
            if (zG2 || objP4 == x3) {
                p۰۶۶t1.v vVar2 = new p۰۶۶t1.v(iVar3, cVar4, cVar2, 1);
                r41.j0(vVar2);
                obj8 = vVar2;
            }
            r41.r(false);
            g0 g0VarC = k0.c(hVar4, "entry", r41, 56);
            r3 = r41;
            X.d.a(g0VarC, qVar, new Q0.f(map, iVar3, cVar5, (p۰۴۱l2.c) obj8, y3, 2), dVar, r.f۱۱۴۸۶i, P.b.b(r41, -1440061047, new C۰۳۶۶h2(hVarN0, 1, y3)), r41, ((i3 >> 3) & 112) | 221184 | (i3 & 7168));
            C۰۱۸۱d.f(g0VarC.c(), g0VarC.f۹۱۱۵d.getValue(), new p۰۶۶t1.s(g0VarC, map, y3, iVar3, null), r3);
            Boolean bool = Boolean.TRUE;
            r3.a0(511388516);
            boolean zG3 = r3.g(y3) | r3.g(iVar3);
            Object objP5 = r41.P();
            if (zG3 || objP5 == x3) {
                objP5 = new p۰۴۶n.G(y3, 17, iVar3);
                r3.j0(objP5);
            }
            z3 = false;
            r3.r(false);
            C۰۱۸۱d.d(bool, (p۰۴۱l2.c) objP5, r3);
        } else {
            r3 = r41;
            z3 = false;
        }
        r3.r(z3);
        s1.F fB3 = g4.b("dialog");
        p۰۶۶t1.o oVar2 = fB3 instanceof p۰۶۶t1.o ? (p۰۶۶t1.o) fB3 : null;
        if (oVar2 == null) {
            C۰۲۱۵u0 r6 = r41.v();
            if (r6 == null) {
                return;
            }
            r6.f۲۸۶۳d = new p۰۶۶t1.t(zVar, wVar, qVar, dVar, cVar, cVar2, cVar3, cVar4, i3, 2);
            return;
        }
        X.k.c(oVar2, r3, 0);
        C۰۲۱۵u0 r9 = r41.v();
        if (r9 == null) {
            return;
        }
        r9.f۲۸۶۳d = new p۰۶۶t1.t(zVar, wVar, qVar, dVar, cVar, cVar2, cVar3, cVar4, i3, 0);
    }

    public static final void g(Q.c cVar, P.a aVar, C۰۲۰۷q r8, int i3) {
        X x3;
        r8.b0(1211832233);
        r8.a0(1729797275);
        V vA = q1.b.a(r8);
        if (vA == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        boolean z3 = vA instanceof InterfaceC۰۴۹۷j;
        p1.b bVarA = z3 ? ((InterfaceC۰۴۹۷j) vA).a() : p1.a.f۹۹۹۲b;
        r8.a0(-1566358618);
        p۰۴۵m2.d dVarA = p۰۴۵m2.v.a(p۰۶۶t1.a.class);
        j.f(bVarA, "extras");
        if (z3) {
            U uD = vA.d();
            Q qF = ((InterfaceC۰۴۹۷j) vA).f();
            j.f(qF, "factory");
            x3 = new X(uD, qF, bVarA);
        } else {
            Q qF2 = z3 ? ((InterfaceC۰۴۹۷j) vA).f() : r1.a.f۱۰۲۹۳a;
            p1.b bVarA2 = z3 ? ((InterfaceC۰۴۹۷j) vA).a() : p1.a.f۹۹۹۲b;
            j.f(qF2, "factory");
            j.f(bVarA2, "extras");
            x3 = new X(vA.d(), qF2, bVarA2);
        }
        androidx.lifecycle.O oF = x3.f(dVarA);
        r8.r(false);
        r8.r(false);
        p۰۶۶t1.a aVar2 = (p۰۶۶t1.a) oF;
        aVar2.f۱۱۴۵۴d = new WeakReference(cVar);
        cVar.a(aVar2.f۱۱۴۵۳c, aVar, r8, (i3 & 112) | 520);
        C۰۲۱۵u0 r9 = r8.v();
        if (r9 == null) {
            return;
        }
        r9.f۲۸۶۳d = new p(cVar, aVar, i3, 1);
    }

    public static final void h(p۰۶۱s.i iVar, Object obj, int i3, Object obj2, C۰۲۰۷q r11, int i4) {
        int i5;
        r11.b0(1439843069);
        if ((i4 & 6) == 0) {
            i5 = (r11.g(iVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= r11.g(obj) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= r11.e(i3) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= r11.g(obj2) ? 2048 : 1024;
        }
        if ((i5 & 1171) == 1170 && r11.F()) {
            r11.U();
        } else {
            ((Q.c) obj).a(obj2, P.b.c(980966366, new f2(i3, obj2, iVar), r11), r11, 48);
        }
        C۰۲۱۵u0 r12 = r11.v();
        if (r12 != null) {
            r12.f۲۸۶۳d = new Q0.b(iVar, obj, i3, obj2, i4);
        }
    }

    public static final void i(I1.Q q3, p۰۴۳m0.r rVar) {
        boolean zA = p۰۴۳m0.p.a(rVar);
        p۰۴۰l1.p pVar = (p۰۴۰l1.p) q3.f۳۵۷۳c;
        p۰۴۰l1.p pVar2 = (p۰۴۰l1.p) q3.f۳۵۷۲b;
        if (zA) {
            p۰۴۷n0.a[] aVarArr = (p۰۴۷n0.a[]) pVar2.f۸۸۹۷e;
            Z1.m.f0(aVarArr, 0, aVarArr.length);
            pVar2.f۸۸۹۶d = 0;
            p۰۴۷n0.a[] aVarArr2 = (p۰۴۷n0.a[]) pVar.f۸۸۹۷e;
            Z1.m.f0(aVarArr2, 0, aVarArr2.length);
            pVar.f۸۸۹۶d = 0;
            q3.f۳۵۷۱a = 0L;
        }
        boolean zC = p۰۴۳m0.p.c(rVar);
        long j3 = rVar.f۹۲۵۲b;
        if (!zC) {
            List list = rVar.f۹۲۶۱k;
            if (list == null) {
                list = Z1.w.f۶۸۷۷h;
            }
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                C۰۶۳۹c r12 = (C۰۶۳۹c) list.get(i3);
                long j4 = r12.f۹۲۱۶a;
                long j5 = r12.f۹۲۱۸c;
                pVar2.a(Z.c.d(j5), j4);
                pVar.a(Z.c.e(j5), j4);
            }
            long j6 = rVar.f۹۲۶۲l;
            pVar2.a(Z.c.d(j6), j3);
            pVar.a(Z.c.e(j6), j3);
        }
        if (p۰۴۳m0.p.c(rVar) && j3 - q3.f۳۵۷۱a > 40) {
            p۰۴۷n0.a[] aVarArr3 = (p۰۴۷n0.a[]) pVar2.f۸۸۹۷e;
            Z1.m.f0(aVarArr3, 0, aVarArr3.length);
            pVar2.f۸۸۹۶d = 0;
            p۰۴۷n0.a[] aVarArr4 = (p۰۴۷n0.a[]) pVar.f۸۸۹۷e;
            Z1.m.f0(aVarArr4, 0, aVarArr4.length);
            pVar.f۸۸۹۶d = 0;
            q3.f۳۵۷۱a = 0L;
        }
        q3.f۳۵۷۱a = j3;
    }

    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0014, code lost:
    
        if (r6 == false) goto L۱۵;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int k(int r3, int r4, int r5, boolean r6) {
        /*
            r0 = 0
            if (r4 < r5) goto L9
            if (r6 == 0) goto L6
            goto L28
        L6:
            int r0 = r5 - r4
            goto L28
        L9:
            r1 = r6 ^ 1
            if (r1 == 0) goto L10
            if (r4 > r3) goto L1a
            goto L14
        L10:
            int r2 = r5 - r4
            if (r2 <= r3) goto L1a
        L14:
            if (r6 == 0) goto L17
            goto L18
        L17:
            int r3 = r3 - r4
        L18:
            r0 = r3
            goto L28
        L1a:
            if (r6 == 0) goto L1f
            if (r4 > r3) goto L26
            goto L23
        L1f:
            int r6 = r5 - r4
            if (r6 <= r3) goto L26
        L23:
            if (r1 == 0) goto L17
            goto L18
        L26:
            if (r1 == 0) goto L6
        L28:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y0.d.k(int, int, int, boolean):int");
    }

    public static p۰۰۲a2.h l(p۰۰۲a2.h hVar) {
        p۰۰۲a2.f fVar = hVar.f۷۰۲۲h;
        fVar.b();
        return fVar.f۷۰۱۴p > 0 ? hVar : p۰۰۲a2.h.f۷۰۲۱i;
    }

    public static final void m(long j3, p۰۵۴p.X x3) {
        if (x3 == p۰۵۴p.X.f۹۷۹۵h) {
            if (N0.a.g(j3) == Integer.MAX_VALUE) {
                throw new IllegalStateException("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.".toString());
            }
        } else if (N0.a.h(j3) == Integer.MAX_VALUE) {
            throw new IllegalStateException("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.".toString());
        }
    }

    public static final void o(int i3, int i4) {
        if (i3 <= i4) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i3 + ") is greater than size (" + i4 + ").");
    }

    public static final long p(InputStream inputStream, OutputStream outputStream, int i3) throws IOException {
        byte[] bArr = new byte[i3];
        int i4 = inputStream.read(bArr);
        long j3 = 0;
        while (i4 >= 0) {
            outputStream.write(bArr, 0, i4);
            j3 += (long) i4;
            i4 = inputStream.read(bArr);
        }
        return j3;
    }

    public static p۰۴۰l1.r q(Context context) {
        ProviderInfo providerInfo;
        B0.p pVar;
        ApplicationInfo applicationInfo;
        V2.d cVar = Build.VERSION.SDK_INT >= 28 ? new p۰۴۰l1.c(18) : new V2.d(18);
        PackageManager packageManager = context.getPackageManager();
        X.d.n(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            pVar = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrD = cVar.d(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrD) {
                    arrayList.add(signature.toByteArray());
                }
                pVar = new B0.p(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e3) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e3);
                pVar = null;
            }
        }
        if (pVar == null) {
            return null;
        }
        return new p۰۴۰l1.r(new p۰۴۰l1.q(context, pVar));
    }

    public static Handler r(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return c.a(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException e3) {
            e = e3;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InstantiationException e4) {
            e = e4;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (NoSuchMethodException e5) {
            e = e5;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InvocationTargetException e6) {
            Throwable cause = e6.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static final i s(Throwable th) {
        j.f(th, "exception");
        return new i(th);
    }

    public static String t(String str) {
        return str != null ? "android-app://androidx.navigation/".concat(str) : "";
    }

    public static final float u(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f3 = 0.0f;
        for (int i3 = 0; i3 < length; i3++) {
            f3 += fArr[i3] * fArr2[i3];
        }
        return f3;
    }

    public static final p۰۱۹f2.b v(Enum[] enumArr) {
        j.f(enumArr, "entries");
        return new p۰۱۹f2.b(enumArr);
    }

    public static final boolean w(int i3, int i4) {
        return i3 == i4;
    }

    public static final Object x(androidx.room.u uVar, CancellationSignal cancellationSignal, Callable callable, c2.d dVar) {
        c2.i iVarA;
        if (uVar.isOpenInternal() && uVar.inTransaction()) {
            return callable.call();
        }
        androidx.room.D d3 = (androidx.room.D) dVar.getContext().O(androidx.room.D.f۷۵۳۵j);
        if (d3 == null || (iVarA = d3.f۷۵۳۶h) == null) {
            iVarA = X.d.A(uVar);
        }
        C۰۸۶۵g r6 = new C۰۸۶۵g(1, X.k.C(dVar));
        r6.t();
        androidx.room.g gVar = new androidx.room.g(callable, r6, null);
        int i3 = 2 & 1;
        c2.j jVar = c2.j.f۷۹۱۸h;
        if (i3 != 0) {
            iVarA = jVar;
        }
        int i4 = (2 & 2) != 0 ? 1 : 0;
        c2.i iVarH = AbstractC۰۸۸۳z.h(jVar, iVarA, true);
        D2.d dVar2 = p۰۷۸w2.F.f۱۱۶۷۶a;
        if (iVarH != dVar2 && iVarH.O(c2.e.f۷۹۱۶h) == null) {
            iVarH = iVarH.k(dVar2);
        }
        if (i4 == 0) {
            throw null;
        }
        AbstractC۰۸۵۹a h0Var = i4 == 2 ? new h0(iVarH, gVar) : new n0(iVarH, true);
        h0Var.h0(i4, h0Var, gVar);
        r6.v(new C۰۰۲۶x(cancellationSignal, 19, h0Var));
        Object objS = r6.s();
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        return objS;
    }

    public static final Object y(androidx.room.u uVar, Callable callable, c2.d dVar) {
        c2.i iVarC;
        if (uVar.isOpenInternal() && uVar.inTransaction()) {
            return callable.call();
        }
        androidx.room.D d3 = (androidx.room.D) dVar.getContext().O(androidx.room.D.f۷۵۳۵j);
        if (d3 == null || (iVarC = d3.f۷۵۳۶h) == null) {
            iVarC = X.d.C(uVar);
        }
        return AbstractC۰۸۸۳z.z(iVarC, new androidx.room.f(callable, null), dVar);
    }

    public static final void z(BufferedReader bufferedReader, p۰۴۱l2.c cVar) throws IllegalAccessException, IOException, InvocationTargetException {
        try {
            Iterator it = ((p۰۶۷t2.a) h.l(new Z1.u(1, bufferedReader))).iterator();
            while (it.hasNext()) {
                cVar.i(it.next());
            }
            X.d.q(bufferedReader, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                X.d.q(bufferedReader, th);
                throw th2;
            }
        }
    }

    public abstract Object A(p۰۵۹r0.h hVar);

    public abstract void P(p۰۰۳b.H h3, p۰۰۳b.H h4, Window window, View view, boolean z3, boolean z4);

    public abstract boolean n(p۰۵۹r0.h hVar);

    public void j(Window window) {
    }
}
