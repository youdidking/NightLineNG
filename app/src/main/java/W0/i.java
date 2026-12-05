package W0;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class i extends g {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Class f۶۶۴۰o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Constructor f۶۶۴۱p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Method f۶۶۴۲q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Method f۶۶۴۳r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Method f۶۶۴۴s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Method f۶۶۴۵t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Method f۶۶۴۶u;

    public i() throws NoSuchMethodException {
        Method methodL0;
        Constructor<?> constructor;
        Method methodK0;
        Method method;
        Method method2;
        Method method3;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            methodK0 = K0(cls2);
            Class cls3 = Integer.TYPE;
            method = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method2 = cls2.getMethod("freeze", null);
            method3 = cls2.getMethod("abortCreation", null);
            methodL0 = L0(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e3) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e3.getClass().getName()), e3);
            methodL0 = null;
            constructor = null;
            methodK0 = null;
            method = null;
            method2 = null;
            method3 = null;
        }
        this.f۶۶۴۰o = cls;
        this.f۶۶۴۱p = constructor;
        this.f۶۶۴۲q = methodK0;
        this.f۶۶۴۳r = method;
        this.f۶۶۴۴s = method2;
        this.f۶۶۴۵t = method3;
        this.f۶۶۴۶u = methodL0;
    }

    public static Method K0(Class cls) {
        Class cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    public final void E0(Object obj) {
        try {
            this.f۶۶۴۵t.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public final boolean F0(Context context, Object obj, String str, int i3, int i4, int i5, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f۶۶۴۲q.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface G0(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f۶۶۴۰o, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f۶۶۴۶u.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean H0(Object obj) {
        try {
            return ((Boolean) this.f۶۶۴۴s.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final boolean I0() {
        Method method = this.f۶۶۴۲q;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return method != null;
    }

    public final Object J0() {
        try {
            return this.f۶۶۴۱p.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public Method L0(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // W0.g, p۰۳۶k0.c
    public final Typeface T(Context context, V0.f fVar, Resources resources) {
        if (!I0()) {
            return super.T(context, fVar, resources);
        }
        Object objJ0 = J0();
        if (objJ0 == null) {
            return null;
        }
        for (V0.g gVar : fVar.f۶۵۸۴a) {
            if (!F0(context, objJ0, gVar.f۶۵۸۵a, gVar.f۶۵۸۹e, gVar.f۶۵۸۶b, gVar.f۶۵۸۷c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(gVar.f۶۵۸۸d))) {
                E0(objJ0);
                return null;
            }
        }
        if (H0(objJ0)) {
            return G0(objJ0);
        }
        return null;
    }

    @Override // W0.g, p۰۳۶k0.c
    public final Typeface U(Context context, Z0.g[] gVarArr) {
        Typeface typefaceG0;
        boolean zBooleanValue;
        if (gVarArr.length < 1) {
            return null;
        }
        if (!I0()) {
            Z0.g gVarZ = Z(gVarArr);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(gVarZ.f۶۸۲۴a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(gVarZ.f۶۸۲۶c).setItalic(gVarZ.f۶۸۲۷d).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } catch (Throwable th) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException unused) {
                return null;
            }
        }
        HashMap map = new HashMap();
        for (Z0.g gVar : gVarArr) {
            if (gVar.f۶۸۲۸e == 0) {
                Uri uri = gVar.f۶۸۲۴a;
                if (!map.containsKey(uri)) {
                    map.put(uri, p۰۵۳o2.a.h0(context, uri));
                }
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        Object objJ0 = J0();
        if (objJ0 == null) {
            return null;
        }
        int length = gVarArr.length;
        int i3 = 0;
        boolean z3 = false;
        while (i3 < length) {
            Z0.g gVar2 = gVarArr[i3];
            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(gVar2.f۶۸۲۴a);
            if (byteBuffer != null) {
                try {
                    zBooleanValue = ((Boolean) this.f۶۶۴۳r.invoke(objJ0, byteBuffer, Integer.valueOf(gVar2.f۶۸۲۵b), null, Integer.valueOf(gVar2.f۶۸۲۶c), Integer.valueOf(gVar2.f۶۸۲۷d ? 1 : 0))).booleanValue();
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                    zBooleanValue = false;
                }
                if (!zBooleanValue) {
                    E0(objJ0);
                    return null;
                }
                z3 = true;
            }
            i3++;
            z3 = z3;
        }
        if (!z3) {
            E0(objJ0);
            return null;
        }
        if (H0(objJ0) && (typefaceG0 = G0(objJ0)) != null) {
            return Typeface.create(typefaceG0, 0);
        }
        return null;
    }

    @Override // p۰۳۶k0.c
    public final Typeface W(Context context, Resources resources, int i3, String str) {
        if (!I0()) {
            return super.W(context, resources, i3, str);
        }
        Object objJ0 = J0();
        if (objJ0 == null) {
            return null;
        }
        if (!F0(context, objJ0, str, 0, -1, -1, null)) {
            E0(objJ0);
            return null;
        }
        if (H0(objJ0)) {
            return G0(objJ0);
        }
        return null;
    }
}
