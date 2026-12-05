package W0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;
import p۰۳۱j.H;

/* JADX INFO: loaded from: classes.dex */
public final class h extends p۰۳۶k0.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Class f۶۶۳۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Constructor f۶۶۳۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Method f۶۶۳۸l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Method f۶۶۳۹m;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e3) {
            Log.e("TypefaceCompatApi24Impl", e3.getClass().getName(), e3);
            cls = null;
            method = null;
            method2 = null;
        }
        f۶۶۳۷k = constructor;
        f۶۶۳۶j = cls;
        f۶۶۳۸l = method2;
        f۶۶۳۹m = method;
    }

    public static boolean C0(Object obj, ByteBuffer byteBuffer, int i3, int i4, boolean z3) {
        try {
            return ((Boolean) f۶۶۳۸l.invoke(obj, byteBuffer, Integer.valueOf(i3), null, Integer.valueOf(i4), Boolean.valueOf(z3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Typeface D0(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f۶۶۳۶j, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f۶۶۳۹m.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069 A[LOOP:0: B:9:0x0014->B:37:0x0069, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x005b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0068 A[SYNTHETIC] */
    @Override // p۰۳۶k0.c
    public final Typeface T(Context context, V0.f fVar, Resources resources) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        MappedByteBuffer map;
        try {
            objNewInstance = f۶۶۳۷k.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        for (V0.g gVar : fVar.f۶۵۸۴a) {
            int i3 = gVar.f۶۵۹۰f;
            File fileZ = p۰۵۳o2.a.Z(context);
            if (fileZ != null) {
                try {
                    if (p۰۵۳o2.a.K(fileZ, resources, i3)) {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(fileZ);
                            try {
                                FileChannel channel = fileInputStream.getChannel();
                                map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                fileInputStream.close();
                            } catch (Throwable th) {
                                try {
                                    fileInputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (IOException unused2) {
                            map = null;
                        }
                        fileZ.delete();
                    } else {
                        fileZ.delete();
                    }
                    if (map == null) {
                        return null;
                    }
                    if (!C0(objNewInstance, map, gVar.f۶۵۸۹e, gVar.f۶۵۸۶b, gVar.f۶۵۸۷c)) {
                        return null;
                    }
                } catch (Throwable th3) {
                    fileZ.delete();
                    throw th3;
                }
            }
            map = null;
            if (map == null) {
                return null;
            }
            if (!C0(objNewInstance, map, gVar.f۶۵۸۹e, gVar.f۶۵۸۶b, gVar.f۶۵۸۷c)) {
                return null;
            }
        }
        return D0(objNewInstance);
    }

    @Override // p۰۳۶k0.c
    public final Typeface U(Context context, Z0.g[] gVarArr) {
        Object objNewInstance;
        try {
            objNewInstance = f۶۶۳۷k.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        H h3 = new H();
        for (Z0.g gVar : gVarArr) {
            Uri uri = gVar.f۶۸۲۴a;
            ByteBuffer byteBufferH0 = (ByteBuffer) h3.get(uri);
            if (byteBufferH0 == null) {
                byteBufferH0 = p۰۵۳o2.a.h0(context, uri);
                h3.put(uri, byteBufferH0);
            }
            if (byteBufferH0 == null) {
                return null;
            }
            if (!C0(objNewInstance, byteBufferH0, gVar.f۶۸۲۵b, gVar.f۶۸۲۶c, gVar.f۶۸۲۷d)) {
                return null;
            }
        }
        Typeface typefaceD0 = D0(objNewInstance);
        if (typefaceD0 == null) {
            return null;
        }
        return Typeface.create(typefaceD0, 0);
    }
}
