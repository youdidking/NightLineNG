package androidx.core.graphics.drawable;

import X0.a;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.lang.reflect.InvocationTargetException;
import p۰۳۳j1.i;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f۷۲۶۳k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f۷۲۶۵b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f۷۲۷۳j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f۷۲۶۴a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f۷۲۶۶c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f۷۲۶۷d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f۷۲۶۸e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f۷۲۶۹f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f۷۲۷۰g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f۷۲۷۱h = f۷۲۶۳k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f۷۲۷۲i = null;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:46:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fe  */
    public final String toString() {
        String str;
        int height;
        int iIntValue;
        if (this.f۷۲۶۴a == -1) {
            return String.valueOf(this.f۷۲۶۵b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f۷۲۶۴a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case i.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f۷۲۶۴a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f۷۲۶۵b).getWidth());
                sb.append("x");
                height = ((Bitmap) this.f۷۲۶۵b).getHeight();
                sb.append(height);
                if (this.f۷۲۷۰g != null) {
                    sb.append(" tint=");
                    sb.append(this.f۷۲۷۰g);
                }
                if (this.f۷۲۷۱h != f۷۲۶۳k) {
                    sb.append(" mode=");
                    sb.append(this.f۷۲۷۱h);
                }
                sb.append(")");
                return sb.toString();
            case 2:
                sb.append(" pkg=");
                sb.append(this.f۷۲۷۳j);
                sb.append(" id=");
                int i3 = this.f۷۲۶۴a;
                if (i3 == -1) {
                    int i4 = Build.VERSION.SDK_INT;
                    Object obj = this.f۷۲۶۵b;
                    if (i4 >= 28) {
                        iIntValue = a.a(obj);
                    } else {
                        iIntValue = 0;
                        try {
                            iIntValue = ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
                        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e3) {
                            Log.e("IconCompat", "Unable to get icon resource", e3);
                        }
                    }
                    break;
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("called getResId() on " + this);
                    }
                    iIntValue = this.f۷۲۶۸e;
                }
                sb.append(String.format("0x%08x", Integer.valueOf(iIntValue)));
                if (this.f۷۲۷۰g != null) {
                    sb.append(" tint=");
                    sb.append(this.f۷۲۷۰g);
                }
                if (this.f۷۲۷۱h != f۷۲۶۳k) {
                    sb.append(" mode=");
                    sb.append(this.f۷۲۷۱h);
                }
                sb.append(")");
                return sb.toString();
            case 3:
                sb.append(" len=");
                sb.append(this.f۷۲۶۸e);
                if (this.f۷۲۶۹f != 0) {
                    sb.append(" off=");
                    height = this.f۷۲۶۹f;
                    sb.append(height);
                }
                if (this.f۷۲۷۰g != null) {
                    sb.append(" tint=");
                    sb.append(this.f۷۲۷۰g);
                }
                if (this.f۷۲۷۱h != f۷۲۶۳k) {
                    sb.append(" mode=");
                    sb.append(this.f۷۲۷۱h);
                }
                sb.append(")");
                return sb.toString();
            case 4:
            case i.STRING_SET_FIELD_NUMBER /* 6 */:
                sb.append(" uri=");
                sb.append(this.f۷۲۶۵b);
                if (this.f۷۲۷۰g != null) {
                    sb.append(" tint=");
                    sb.append(this.f۷۲۷۰g);
                }
                if (this.f۷۲۷۱h != f۷۲۶۳k) {
                    sb.append(" mode=");
                    sb.append(this.f۷۲۷۱h);
                }
                sb.append(")");
                return sb.toString();
            default:
                if (this.f۷۲۷۰g != null) {
                    sb.append(" tint=");
                    sb.append(this.f۷۲۷۰g);
                }
                if (this.f۷۲۷۱h != f۷۲۶۳k) {
                    sb.append(" mode=");
                    sb.append(this.f۷۲۷۱h);
                }
                sb.append(")");
                return sb.toString();
        }
    }
}
