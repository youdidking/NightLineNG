package p۰۰۵b1;

import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public abstract class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Field f۷۸۰۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Field f۷۸۰۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Field f۷۸۰۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f۷۸۰۴d;

    static {
        try {
            Field declaredField = View.class.getDeclaredField("mAttachInfo");
            f۷۸۰۱a = declaredField;
            declaredField.setAccessible(true);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            Field declaredField2 = cls.getDeclaredField("mStableInsets");
            f۷۸۰۲b = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = cls.getDeclaredField("mContentInsets");
            f۷۸۰۳c = declaredField3;
            declaredField3.setAccessible(true);
            f۷۸۰۴d = true;
        } catch (ReflectiveOperationException e3) {
            Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e3.getMessage(), e3);
        }
    }
}
