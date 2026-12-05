package V0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import com.youdidking.nightlineng.R;
import java.io.IOException;
import java.lang.reflect.Array;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f۶۵۸۳a = new ThreadLocal();

    public static ColorStateList a(Resources resources, XmlResourceParser xmlResourceParser, Resources.Theme theme) {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return b(resources, xmlResourceParser, attributeSetAsAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r33v0, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.content.res.TypedArray] */
    public static ColorStateList b(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int color;
        int i3;
        int[] iArr;
        boolean z3;
        int iB;
        float f3;
        float f4;
        TypedValue typedValue;
        resources = resources;
        attributeSet = attributeSet;
        theme = theme;
        String name = xmlResourceParser.getName();
        if (!name.equals("selector")) {
            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": invalid color state list tag " + name);
        }
        ?? r4 = 1;
        int depth2 = xmlResourceParser.getDepth() + 1;
        Object[] objArr = new int[20][];
        int[] iArr2 = new int[20];
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == r4 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlResourceParser.getName().equals("item")) {
                int[] iArr3 = S0.a.f۶۳۹۵a;
                ?? ObtainAttributes = theme == null ? resources.obtainAttributes(attributeSet, iArr3) : theme.obtainStyledAttributes(attributeSet, iArr3, i4, i4);
                int resourceId = ObtainAttributes.getResourceId(i4, -1);
                if (resourceId != -1) {
                    ThreadLocal threadLocal = f۶۵۸۳a;
                    TypedValue typedValue2 = (TypedValue) threadLocal.get();
                    if (typedValue2 == null) {
                        typedValue = new TypedValue();
                        threadLocal.set(typedValue);
                    } else {
                        typedValue = typedValue2;
                    }
                    resources.getValue(resourceId, typedValue, r4);
                    int i6 = typedValue.type;
                    if (i6 < 28 || i6 > 31) {
                        try {
                            color = a(resources, resources.getXml(resourceId), theme).getDefaultColor();
                        } catch (Exception unused) {
                            color = ObtainAttributes.getColor(i4, -65281);
                        }
                    } else {
                        color = ObtainAttributes.getColor(i4, -65281);
                    }
                } else {
                    color = ObtainAttributes.getColor(i4, -65281);
                }
                float f5 = ObtainAttributes.hasValue(r4) ? ObtainAttributes.getFloat(r4, 1.0f) : ObtainAttributes.hasValue(3) ? ObtainAttributes.getFloat(3, 1.0f) : 1.0f;
                float f6 = (Build.VERSION.SDK_INT < 31 || !ObtainAttributes.hasValue(2)) ? ObtainAttributes.getFloat(4, -1.0f) : ObtainAttributes.getFloat(2, -1.0f);
                ObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr4 = new int[attributeCount];
                int i7 = i4;
                for (int i8 = i7; i8 < attributeCount; i8++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i8);
                    if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R.attr.alpha && attributeNameResource != R.attr.lStar) {
                        int i9 = i7 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i8, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr4[i7] = attributeNameResource;
                        i7 = i9;
                    }
                }
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr4, i7);
                float f7 = 0.0f;
                float f8 = 100.0f;
                boolean z4 = f6 >= 0.0f && f6 <= 100.0f;
                if (f5 != 1.0f || z4) {
                    int iAlpha = (int) ((Color.alpha(color) * f5) + 0.5f);
                    if (iAlpha < 0) {
                        i3 = 0;
                    } else {
                        i3 = 255;
                        if (iAlpha <= 255) {
                            i3 = iAlpha;
                        }
                    }
                    if (z4) {
                        a aVarA = a.a(color);
                        l lVar = l.f۶۵۹۹k;
                        float f9 = aVarA.f۶۵۷۴b;
                        if (f9 < 1.0d || Math.round(f6) <= 0.0d || Math.round(f6) >= 100.0d) {
                            iArr = iArrTrimStateSet;
                            depth2 = depth2;
                            z3 = true;
                        } else {
                            float f10 = aVarA.f۶۵۷۳a;
                            float fMin = f10 < 0.0f ? 0.0f : Math.min(360.0f, f10);
                            float f11 = 0.0f;
                            float f12 = f9;
                            a aVar = null;
                            boolean z5 = true;
                            while (true) {
                                if (Math.abs(f11 - f9) < 0.4f) {
                                    iArr = iArrTrimStateSet;
                                    depth2 = depth2;
                                    z3 = true;
                                    if (aVar != null) {
                                        iB = aVar.c(lVar);
                                        break;
                                    }
                                    break;
                                }
                                float f13 = 1000.0f;
                                float f14 = f7;
                                float f15 = f8;
                                float f16 = 1000.0f;
                                a aVar2 = null;
                                while (true) {
                                    if (Math.abs(f14 - f15) <= 0.01f) {
                                        depth2 = depth2;
                                        fMin = fMin;
                                        f8 = f8;
                                        z3 = true;
                                        float f17 = f7;
                                        iArr = iArrTrimStateSet;
                                        f3 = f17;
                                        break;
                                    }
                                    float f18 = ((f15 - f14) / 2.0f) + f14;
                                    int iC = a.b(f18, f12, fMin).c(l.f۶۵۹۹k);
                                    float fC = b.c(Color.red(iC));
                                    float fC2 = b.c(Color.green(iC));
                                    float fC3 = b.c(Color.blue(iC));
                                    z3 = true;
                                    float[] fArr = b.f۶۵۸۲d[1];
                                    f8 = 100.0f;
                                    float f19 = ((fC3 * fArr[2]) + ((fC2 * fArr[1]) + (fC * fArr[0]))) / 100.0f;
                                    float fCbrt = f19 <= 0.008856452f ? f19 * 903.2963f : (((float) Math.cbrt(f19)) * 116.0f) - 16.0f;
                                    float fAbs = Math.abs(f6 - fCbrt);
                                    if (fAbs < 0.2f) {
                                        a aVarA2 = a.a(iC);
                                        a aVarB = a.b(aVarA2.f۶۵۷۵c, aVarA2.f۶۵۷۴b, fMin);
                                        f4 = f18;
                                        float f20 = aVarA2.f۶۵۷۶d - aVarB.f۶۵۷۶d;
                                        fMin = fMin;
                                        float f21 = aVarA2.f۶۵۷۷e - aVarB.f۶۵۷۷e;
                                        float f22 = aVarA2.f۶۵۷۸f - aVarB.f۶۵۷۸f;
                                        double dSqrt = Math.sqrt((f22 * f22) + (f21 * f21) + (f20 * f20));
                                        iArr = iArrTrimStateSet;
                                        float fPow = (float) (Math.pow(dSqrt, 0.63d) * 1.41d);
                                        if (fPow <= 1.0f) {
                                            f16 = fPow;
                                            aVar2 = aVarA2;
                                            f13 = fAbs;
                                        }
                                    } else {
                                        f4 = f18;
                                        fMin = fMin;
                                        iArr = iArrTrimStateSet;
                                    }
                                    f3 = 0.0f;
                                    if (f13 == 0.0f && f16 == 0.0f) {
                                        break;
                                    }
                                    if (fCbrt < f6) {
                                        f14 = f4;
                                    } else {
                                        f15 = f4;
                                    }
                                    f8 = 100.0f;
                                    depth2 = depth2;
                                    fMin = fMin;
                                    int[] iArr5 = iArr;
                                    f7 = 0.0f;
                                    iArrTrimStateSet = iArr5;
                                }
                                a aVar3 = aVar2;
                                if (!z5) {
                                    if (aVar3 == null) {
                                        f9 = f12;
                                    } else {
                                        aVar = aVar3;
                                        f11 = f12;
                                    }
                                    f12 = ((f9 - f11) / 2.0f) + f11;
                                } else {
                                    if (aVar3 != null) {
                                        iB = aVar3.c(lVar);
                                        break;
                                    }
                                    f12 = ((f9 - f11) / 2.0f) + f11;
                                    z5 = false;
                                }
                                int[] iArr6 = iArr;
                                f7 = f3;
                                iArrTrimStateSet = iArr6;
                            }
                            color = iB;
                        }
                        iB = b.b(f6);
                        color = iB;
                    } else {
                        iArr = iArrTrimStateSet;
                        depth2 = depth2;
                        z3 = true;
                    }
                    color = (16777215 & color) | (i3 << 24);
                } else {
                    iArr = iArrTrimStateSet;
                    depth2 = depth2;
                    z3 = true;
                }
                int i10 = i5 + 1;
                if (i10 > iArr2.length) {
                    int[] iArr7 = new int[i5 <= 4 ? 8 : i5 * 2];
                    System.arraycopy(iArr2, 0, iArr7, 0, i5);
                    iArr2 = iArr7;
                }
                iArr2[i5] = color;
                if (i10 > objArr.length) {
                    Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i5 > 4 ? i5 * 2 : 8);
                    System.arraycopy(objArr, 0, objArr2, 0, i5);
                    objArr = objArr2;
                }
                objArr[i5] = iArr;
                objArr = (int[][]) objArr;
                i5 = i10;
                r4 = z3;
                depth2 = depth2;
                i4 = 0;
            } else {
                int i11 = depth2;
                r4 = r4 == true ? 1 : 0;
                depth2 = i11;
                i4 = 0;
            }
        }
        int[] iArr8 = new int[i5];
        int[][] iArr9 = new int[i5][];
        System.arraycopy(iArr2, 0, iArr8, 0, i5);
        System.arraycopy(objArr, 0, iArr9, 0, i5);
        return new ColorStateList(iArr9, iArr8);
    }
}
