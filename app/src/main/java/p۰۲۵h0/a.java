package p۰۲۵h0;

import A.k;
import B.X;
import M.m;
import V0.b;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.TypedValue;
import org.xmlpull.v1.XmlPullParser;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final XmlPullParser f۸۴۷۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f۸۴۷۵b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final X f۸۴۷۶c;

    public a(XmlResourceParser xmlResourceParser) {
        this.f۸۴۷۴a = xmlResourceParser;
        X x3 = new X();
        x3.f۲۳۱h = new float[64];
        this.f۸۴۷۶c = x3;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    public final m a(TypedArray typedArray, Resources.Theme theme, String str, int i3) {
        m mVar;
        if (b.a(this.f۸۴۷۴a, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i3, typedValue);
            int i4 = typedValue.type;
            if (i4 < 28 || i4 > 31) {
                try {
                    mVar = m.c(typedArray.getResources(), typedArray.getResourceId(i3, 0), theme);
                } catch (Exception e3) {
                    Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e3);
                    mVar = null;
                }
                if (mVar == null) {
                    mVar = new m(0, 1, null);
                }
            } else {
                mVar = new m(typedValue.data, 1, null);
            }
        } else {
            mVar = new m(0, 1, null);
        }
        c(typedArray.getChangingConfigurations());
        return mVar;
    }

    public final float b(TypedArray typedArray, String str, int i3, float f3) {
        if (b.a(this.f۸۴۷۴a, str)) {
            f3 = typedArray.getFloat(i3, f3);
        }
        c(typedArray.getChangingConfigurations());
        return f3;
    }

    public final void c(int i3) {
        this.f۸۴۷۵b = i3 | this.f۸۴۷۵b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return j.a(this.f۸۴۷۴a, aVar.f۸۴۷۴a) && this.f۸۴۷۵b == aVar.f۸۴۷۵b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۸۴۷۵b) + (this.f۸۴۷۴a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidVectorParser(xmlParser=");
        sb.append(this.f۸۴۷۴a);
        sb.append(", config=");
        return k.j(sb, this.f۸۴۷۵b, ')');
    }
}
