package M;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import org.xmlpull.v1.XmlPullParserException;
import p۰۴۲m.C۰۶۲۴m;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۴۴۶۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f۴۴۶۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f۴۴۶۵c;

    public static m c(Resources resources, int i3, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        float f3;
        float f4;
        Object radialGradient;
        Shader.TileMode tileMode;
        Shader.TileMode tileMode2;
        int i4;
        TypedArray typedArrayObtainStyledAttributes;
        int i5 = 1;
        XmlResourceParser xml = resources.getXml(i3);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        Object obj = null;
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                return new m(V0.c.b(resources, xml, attributeSetAsAttributeSet, theme).getDefaultColor(), i5, obj);
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        int[] iArr = S0.a.f۶۳۹۸d;
        TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSetAsAttributeSet, iArr) : theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr, 0, 0);
        float f5 = !V0.b.a(xml, "startX") ? 0.0f : typedArrayObtainAttributes.getFloat(8, 0.0f);
        float f6 = !V0.b.a(xml, "startY") ? 0.0f : typedArrayObtainAttributes.getFloat(9, 0.0f);
        float f7 = !V0.b.a(xml, "endX") ? 0.0f : typedArrayObtainAttributes.getFloat(10, 0.0f);
        float f8 = !V0.b.a(xml, "endY") ? 0.0f : typedArrayObtainAttributes.getFloat(11, 0.0f);
        float f9 = !V0.b.a(xml, "centerX") ? 0.0f : typedArrayObtainAttributes.getFloat(3, 0.0f);
        float f10 = !V0.b.a(xml, "centerY") ? 0.0f : typedArrayObtainAttributes.getFloat(4, 0.0f);
        int i6 = !V0.b.a(xml, "type") ? 0 : typedArrayObtainAttributes.getInt(2, 0);
        int color = !V0.b.a(xml, "startColor") ? 0 : typedArrayObtainAttributes.getColor(0, 0);
        boolean zA = V0.b.a(xml, "centerColor");
        int color2 = !V0.b.a(xml, "centerColor") ? 0 : typedArrayObtainAttributes.getColor(7, 0);
        int color3 = !V0.b.a(xml, "endColor") ? 0 : typedArrayObtainAttributes.getColor(1, 0);
        int i7 = !V0.b.a(xml, "tileMode") ? 0 : typedArrayObtainAttributes.getInt(6, 0);
        float f11 = !V0.b.a(xml, "gradientRadius") ? 0.0f : typedArrayObtainAttributes.getFloat(5, 0.0f);
        typedArrayObtainAttributes.recycle();
        int depth = xml.getDepth() + 1;
        float f12 = f11;
        ArrayList arrayList = new ArrayList(20);
        float f13 = f8;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f3 = f7;
            if (next2 == 1) {
                f4 = f6;
                break;
            }
            int depth2 = xml.getDepth();
            f4 = f6;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                int[] iArr2 = S0.a.f۶۳۹۹e;
                if (theme == null) {
                    typedArrayObtainStyledAttributes = resources.obtainAttributes(attributeSetAsAttributeSet, iArr2);
                    i4 = 0;
                } else {
                    i4 = 0;
                    typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr2, 0, 0);
                }
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i4);
                boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayObtainStyledAttributes.getColor(0, 0);
                float f14 = typedArrayObtainStyledAttributes.getFloat(1, 0.0f);
                typedArrayObtainStyledAttributes.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f14));
            }
            f7 = f3;
            f6 = f4;
        }
        V0.i iVar = arrayList2.size() > 0 ? new V0.i(arrayList2, arrayList) : null;
        if (iVar == null) {
            iVar = zA ? new V0.i(color, color2, color3) : new V0.i(color, color3);
        }
        if (i6 == 1) {
            float f15 = f10;
            float f16 = f9;
            if (f12 <= 0.0f) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            if (i7 != 1) {
                tileMode = i7 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode = Shader.TileMode.REPEAT;
            }
            radialGradient = new RadialGradient(f16, f15, f12, iVar.f۶۵۹۴b, iVar.f۶۵۹۳a, tileMode);
        } else if (i6 != 2) {
            if (i7 != 1) {
                tileMode2 = i7 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode2 = Shader.TileMode.REPEAT;
            }
            radialGradient = new LinearGradient(f5, f4, f3, f13, iVar.f۶۵۹۴b, iVar.f۶۵۹۳a, tileMode2);
        } else {
            radialGradient = new SweepGradient(f9, f10, iVar.f۶۵۹۴b, iVar.f۶۵۹۳a);
        }
        return new m(0, 1, radialGradient);
    }

    public void a(long j3) {
        if (b(j3)) {
            return;
        }
        int i3 = this.f۴۴۶۴b;
        long[] jArr = (long[]) this.f۴۴۶۵c;
        if (i3 >= jArr.length) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i3 + 1, jArr.length * 2));
            p۰۴۵m2.j.e(jArrCopyOf, "copyOf(this, newSize)");
            this.f۴۴۶۵c = jArrCopyOf;
        }
        ((long[]) this.f۴۴۶۵c)[i3] = j3;
        if (i3 >= this.f۴۴۶۴b) {
            this.f۴۴۶۴b = i3 + 1;
        }
    }

    public boolean b(long j3) {
        int i3 = this.f۴۴۶۴b;
        for (int i4 = 0; i4 < i3; i4++) {
            if (((long[]) this.f۴۴۶۵c)[i4] == j3) {
                return true;
            }
        }
        return false;
    }

    public void d(int i3) {
        int i4 = this.f۴۴۶۴b;
        if (i3 < i4) {
            int i5 = i4 - 1;
            while (i3 < i5) {
                long[] jArr = (long[]) this.f۴۴۶۵c;
                int i6 = i3 + 1;
                jArr[i3] = jArr[i6];
                i3 = i6;
            }
            this.f۴۴۶۴b--;
        }
    }

    public String toString() {
        String str;
        switch (this.f۴۴۶۳a) {
            case 3:
                StringBuilder sb = new StringBuilder("AnimationResult(endReason=");
                int i3 = this.f۴۴۶۴b;
                if (i3 != 1) {
                    str = i3 != 2 ? "null" : "Finished";
                } else {
                    str = "BoundReached";
                }
                sb.append(str);
                sb.append(", endState=");
                sb.append((C۰۶۲۴m) this.f۴۴۶۵c);
                sb.append(')');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ m(int i3, int i4, Object obj) {
        this.f۴۴۶۳a = i4;
        this.f۴۴۶۵c = obj;
        this.f۴۴۶۴b = i3;
    }

    public m(int i3, Z0.g[] gVarArr) {
        this.f۴۴۶۳a = 2;
        this.f۴۴۶۴b = i3;
        this.f۴۴۶۵c = gVarArr;
    }
}
