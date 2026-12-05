package W0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class g extends p۰۳۶k0.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Class f۶۶۳۱j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Constructor f۶۶۳۲k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Method f۶۶۳۳l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static Method f۶۶۳۴m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static boolean f۶۶۳۵n = false;

    public static boolean C0(Object obj, String str, int i3, boolean z3) throws NoSuchMethodException {
        D0();
        try {
            return ((Boolean) f۶۶۳۳l.invoke(obj, str, Integer.valueOf(i3), Boolean.valueOf(z3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    public static void D0() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f۶۶۳۵n) {
            return;
        }
        f۶۶۳۵n = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e3) {
            Log.e("TypefaceCompatApi21Impl", e3.getClass().getName(), e3);
            method = null;
            cls = null;
            method2 = null;
        }
        f۶۶۳۲k = constructor;
        f۶۶۳۱j = cls;
        f۶۶۳۳l = method2;
        f۶۶۳۴m = method;
    }

    @Override // p۰۳۶k0.c
    public Typeface T(Context context, V0.f fVar, Resources resources) throws NoSuchMethodException {
        D0();
        try {
            Object objNewInstance = f۶۶۳۲k.newInstance(null);
            for (V0.g gVar : fVar.f۶۵۸۴a) {
                File fileZ = p۰۵۳o2.a.Z(context);
                if (fileZ == null) {
                    return null;
                }
                try {
                    if (!p۰۵۳o2.a.K(fileZ, resources, gVar.f۶۵۹۰f)) {
                        fileZ.delete();
                        return null;
                    }
                    boolean zC0 = C0(objNewInstance, fileZ.getPath(), gVar.f۶۵۸۶b, gVar.f۶۵۸۷c);
                    fileZ.delete();
                    if (!zC0) {
                        return null;
                    }
                } catch (RuntimeException unused) {
                    fileZ.delete();
                    return null;
                } catch (Throwable th) {
                    fileZ.delete();
                    throw th;
                }
            }
            D0();
            try {
                Object objNewInstance2 = Array.newInstance((Class<?>) f۶۶۳۱j, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) f۶۶۳۴m.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e3) {
                throw new RuntimeException(e3);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e4) {
            throw new RuntimeException(e4);
        }
    }

    @Override // p۰۳۶k0.c
    public Typeface U(Context context, Z0.g[] gVarArr) {
        File file;
        if (gVarArr.length < 1) {
            return null;
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(Z(gVarArr).f۶۸۲۴a, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                try {
                    String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptorOpenFileDescriptor.getFd());
                    file = OsConstants.S_ISREG(Os.stat(str).st_mode) ? new File(str) : null;
                } catch (Throwable th) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (ErrnoException unused) {
            }
            if (file != null && file.canRead()) {
                Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                parcelFileDescriptorOpenFileDescriptor.close();
                return typefaceCreateFromFile;
            }
            FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
            try {
                Typeface typefaceV = V(context, fileInputStream);
                fileInputStream.close();
                parcelFileDescriptorOpenFileDescriptor.close();
                return typefaceV;
            } catch (Throwable th3) {
                try {
                    fileInputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException unused2) {
            return null;
        }
    }
}
