package p۰۶۷t2;

import A.k;
import B.X;
import B0.I;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H0.A;
import M.m;
import Z1.w;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.inputmethod.ExtractedText;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۱a0.C۰۴۵۰g;
import p۰۰۱a0.C۰۴۶۰q;
import p۰۰۱a0.K;
import p۰۰۱a0.Q;
import p۰۰۱a0.u;
import p۰۱۷f0.a;
import p۰۲۱g0.AbstractC۰۵۵۲b;
import p۰۲۱g0.C۰۵۵۴d;
import p۰۲۱g0.C۰۵۵۵e;
import p۰۲۱g0.F;
import p۰۲۱g0.G;
import p۰۲۱g0.J;
import p۰۳۱j.q;
import p۰۴۱l2.e;
import p۰۴۵m2.j;
import p۰۵۶q0.V;
import p۰۶۰r2.d;
import p۰۶۲s0.b0;
import p۰۷۱u2.g;
import p۰۷۱u2.n;
import p۰۸۴y0.l;
import p۰۸۸z0.h;
import p۰۸۸z0.t;
import p۰۸۹z1.b;
import p۰۸۹z1.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static final ExtractedText a(A a3) {
        ExtractedText extractedText = new ExtractedText();
        String str = a3.f۲۹۱۹a.f۴۶۳a;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j3 = a3.f۲۹۲۰b;
        extractedText.selectionStart = I.e(j3);
        extractedText.selectionEnd = I.d(j3);
        extractedText.flags = !g.z(a3.f۲۹۱۹a.f۴۶۳a, '\n') ? 1 : 0;
        return extractedText;
    }

    public static void b(int i3) {
        if (2 > i3 || i3 >= 37) {
            StringBuilder sbL = k.l(i3, "radix ", " was not in valid range ");
            sbL.append(new d(2, 36, 1));
            throw new IllegalArgumentException(sbL.toString());
        }
    }

    public static Integer c(char c3) {
        Integer numValueOf = Integer.valueOf(Character.digit((int) c3, 10));
        if (numValueOf.intValue() >= 0) {
            return numValueOf;
        }
        return null;
    }

    public static final boolean d(char c3, char c4, boolean z3) {
        if (c3 == c4) {
            return true;
        }
        if (!z3) {
            return false;
        }
        char upperCase = Character.toUpperCase(c3);
        char upperCase2 = Character.toUpperCase(c4);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static final int e(Cursor cursor, String str) {
        String string;
        j.f(cursor, "c");
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex < 0) {
            columnIndex = cursor.getColumnIndex("`" + str + '`');
            if (columnIndex < 0) {
                int i3 = -1;
                if (Build.VERSION.SDK_INT <= 25 && str.length() != 0) {
                    String[] columnNames = cursor.getColumnNames();
                    j.e(columnNames, "columnNames");
                    String strConcat = ".".concat(str);
                    String str2 = "." + str + '`';
                    int length = columnNames.length;
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < length) {
                        String str3 = columnNames[i4];
                        int i6 = i5 + 1;
                        if (str3.length() >= str.length() + 2 && (n.o(str3, strConcat, false) || (str3.charAt(0) == '`' && n.o(str3, str2, false)))) {
                            i3 = i5;
                            break;
                        }
                        i4++;
                        i5 = i6;
                    }
                }
                columnIndex = i3;
            }
        }
        if (columnIndex >= 0) {
            return columnIndex;
        }
        try {
            String[] columnNames2 = cursor.getColumnNames();
            j.e(columnNames2, "c.columnNames");
            StringBuilder sb = new StringBuilder();
            sb.append((CharSequence) "");
            int i7 = 0;
            for (String str4 : columnNames2) {
                i7++;
                if (i7 > 1) {
                    sb.append((CharSequence) ", ");
                }
                p۰۶۸u.k.c(sb, str4, null);
            }
            sb.append((CharSequence) "");
            string = sb.toString();
            j.e(string, "toString(...)");
        } catch (Exception e3) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e3);
            string = "unknown";
        }
        throw new IllegalArgumentException("column '" + str + "' does not exist. Available columns: " + string);
    }

    public static b f(c cVar, SQLiteDatabase sQLiteDatabase) {
        j.f(cVar, "refHolder");
        j.f(sQLiteDatabase, "sqLiteDatabase");
        b bVar = cVar.f۱۲۴۵۷a;
        if (bVar != null && j.a(bVar.f۱۲۴۵۶h, sQLiteDatabase)) {
            return bVar;
        }
        b bVar2 = new b(sQLiteDatabase);
        cVar.f۱۲۴۵۷a = bVar2;
        return bVar2;
    }

    public static boolean g(char c3) {
        return Character.isWhitespace(c3) || Character.isSpaceChar(c3);
    }

    public static g h(e eVar) {
        j.f(eVar, "block");
        g gVar = new g();
        gVar.f۱۱۵۲۷j = X.k.w(gVar, gVar, eVar);
        return gVar;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x02df  */
    /* JADX WARN: Code duplicated, block: B:157:0x0409  */
    /* JADX WARN: Code duplicated, block: B:158:0x040e  */
    /* JADX WARN: Code duplicated, block: B:161:0x041e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0421  */
    /* JADX WARN: Code duplicated, block: B:164:0x0424  */
    /* JADX WARN: Code duplicated, block: B:165:0x0427  */
    /* JADX WARN: Code duplicated, block: B:168:0x0467  */
    /* JADX WARN: Code duplicated, block: B:169:0x046c  */
    /* JADX WARN: Code duplicated, block: B:174:0x0488 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:175:0x048a  */
    /* JADX WARN: Code duplicated, block: B:176:0x0492  */
    /* JADX WARN: Code duplicated, block: B:182:0x04ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:183:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:184:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:187:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:188:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:45:0x0118  */
    /* JADX WARN: Code duplicated, block: B:74:0x019e  */
    public static final p۰۱۷f0.b i(int i3, C۰۲۰۷q r55, int i4) throws XmlPullParserException, IOException {
        TypedValue typedValue;
        C۰۲۰۷q r3;
        p۰۱۷f0.b aVar;
        int next;
        long jC;
        int i5;
        int i6;
        byte b3;
        char c3;
        int i7;
        TypedArray typedArrayObtainStyledAttributes;
        int i8;
        TypedArray typedArrayObtainStyledAttributes2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        Shader shader;
        AbstractC۰۴۵۹p q3;
        int i15;
        Shader shader2;
        AbstractC۰۴۵۹p q4;
        int i16;
        ColorStateList colorStateListA;
        int i17 = 1;
        Context context = (Context) r55.l(AndroidCompositionLocals_androidKt.f۷۲۴۷b);
        r55.l(AndroidCompositionLocals_androidKt.f۷۲۴۶a);
        Resources resources = context.getResources();
        p۰۸۰x0.d dVar = (p۰۸۰x0.d) r55.l(AndroidCompositionLocals_androidKt.f۷۲۴۹d);
        synchronized (dVar) {
            typedValue = (TypedValue) dVar.f۱۲۱۴۰a.f(i3);
            if (typedValue == null) {
                typedValue = new TypedValue();
                resources.getValue(i3, typedValue, true);
                q qVar = dVar.f۱۲۱۴۰a;
                int iD = qVar.d(i3);
                Object[] objArr = qVar.f۸۶۰۸c;
                Object obj = objArr[iD];
                qVar.f۸۶۰۷b[iD] = i3;
                objArr[iD] = typedValue;
            }
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence == null || !g.B(charSequence, ".xml")) {
            r3 = r55;
            boolean z3 = true;
            r3.Z(-802884675);
            Resources.Theme theme = context.getTheme();
            boolean zG = r3.g(charSequence);
            if ((((i4 & 14) ^ 6) <= 4 || !r3.e(i3)) && (i4 & 6) != 4) {
                z3 = false;
            }
            boolean zG2 = z3 | zG | r3.g(theme);
            Object objP = r55.P();
            if (zG2 || objP == C۰۱۹۹m.f۲۷۷۱a) {
                try {
                    Drawable drawable = resources.getDrawable(i3, null);
                    j.d(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
                    objP = new C۰۴۵۰g(((BitmapDrawable) drawable).getBitmap());
                    r3.j0(objP);
                } catch (Exception e3) {
                    throw new B1.c("Error attempting to load resource: " + ((Object) charSequence), e3);
                }
            }
            aVar = new a((C۰۴۵۰g) objP);
        } else {
            r55.Z(-803040357);
            Resources.Theme theme2 = context.getTheme();
            int i18 = typedValue.changingConfigurations;
            p۰۸۰x0.c cVar = (p۰۸۰x0.c) r55.l(AndroidCompositionLocals_androidKt.f۷۲۴۸c);
            p۰۸۰x0.b bVar = new p۰۸۰x0.b(theme2, i3);
            WeakReference weakReference = (WeakReference) cVar.f۱۲۱۳۹a.get(bVar);
            p۰۸۰x0.a aVar2 = weakReference != null ? (p۰۸۰x0.a) weakReference.get() : null;
            if (aVar2 == null) {
                XmlResourceParser xml = resources.getXml(i3);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!j.a(xml.getName(), "vector")) {
                    throw new IllegalArgumentException("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP");
                }
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                p۰۲۵h0.a aVar3 = new p۰۲۵h0.a(xml);
                int[] iArr = p۰۲۵h0.b.f۸۴۷۷a;
                TypedArray typedArrayObtainAttributes = theme2 == null ? resources.obtainAttributes(attributeSetAsAttributeSet, iArr) : theme2.obtainStyledAttributes(attributeSetAsAttributeSet, iArr, 0, 0);
                aVar3.c(typedArrayObtainAttributes.getChangingConfigurations());
                boolean z4 = !V0.b.a(xml, "autoMirrored") ? false : typedArrayObtainAttributes.getBoolean(5, false);
                aVar3.c(typedArrayObtainAttributes.getChangingConfigurations());
                float fB = aVar3.b(typedArrayObtainAttributes, "viewportWidth", 7, 0.0f);
                float fB2 = aVar3.b(typedArrayObtainAttributes, "viewportHeight", 8, 0.0f);
                if (fB <= 0.0f) {
                    throw new XmlPullParserException(typedArrayObtainAttributes.getPositionDescription() + "<VectorGraphic> tag requires viewportWidth > 0");
                }
                if (fB2 <= 0.0f) {
                    throw new XmlPullParserException(typedArrayObtainAttributes.getPositionDescription() + "<VectorGraphic> tag requires viewportHeight > 0");
                }
                int i19 = 3;
                float dimension = typedArrayObtainAttributes.getDimension(3, 0.0f);
                aVar3.c(typedArrayObtainAttributes.getChangingConfigurations());
                float dimension2 = typedArrayObtainAttributes.getDimension(2, 0.0f);
                aVar3.c(typedArrayObtainAttributes.getChangingConfigurations());
                if (typedArrayObtainAttributes.hasValue(1)) {
                    TypedValue typedValue2 = new TypedValue();
                    typedArrayObtainAttributes.getValue(1, typedValue2);
                    if (typedValue2.type != 2) {
                        if (V0.b.a(xml, "tint")) {
                            TypedValue typedValue3 = new TypedValue();
                            typedArrayObtainAttributes.getValue(1, typedValue3);
                            int i20 = typedValue3.type;
                            if (i20 == 2) {
                                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue3);
                            }
                            if (i20 < 28 || i20 > 31) {
                                Resources resources2 = typedArrayObtainAttributes.getResources();
                                int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
                                ThreadLocal threadLocal = V0.c.f۶۵۸۳a;
                                try {
                                    colorStateListA = V0.c.a(resources2, resources2.getXml(resourceId), theme2);
                                } catch (Exception e4) {
                                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e4);
                                    colorStateListA = null;
                                }
                            } else {
                                colorStateListA = ColorStateList.valueOf(typedValue3.data);
                            }
                        } else {
                            colorStateListA = null;
                        }
                        aVar3.c(typedArrayObtainAttributes.getChangingConfigurations());
                        if (colorStateListA != null) {
                            jC = K.c(colorStateListA.getDefaultColor());
                        } else {
                            jC = u.f۶۹۸۲g;
                        }
                    } else {
                        jC = u.f۶۹۸۲g;
                    }
                } else {
                    jC = u.f۶۹۸۲g;
                }
                long j3 = jC;
                int i21 = typedArrayObtainAttributes.getInt(6, -1);
                aVar3.c(typedArrayObtainAttributes.getChangingConfigurations());
                if (i21 == -1) {
                    i5 = 5;
                } else if (i21 == 3) {
                    i5 = 3;
                } else if (i21 == 5) {
                    i5 = 5;
                } else if (i21 != 9) {
                    switch (i21) {
                        case 14:
                            i5 = 13;
                            break;
                        case 15:
                            i5 = 14;
                            break;
                        case 16:
                            i5 = 12;
                            break;
                        default:
                            i5 = 5;
                            break;
                    }
                } else {
                    i5 = 9;
                }
                float f3 = dimension / resources.getDisplayMetrics().density;
                float f4 = dimension2 / resources.getDisplayMetrics().density;
                typedArrayObtainAttributes.recycle();
                C۰۵۵۵e r9 = new C۰۵۵۵e(null, f3, f4, fB, fB2, j3, i5, z4, 1);
                int i22 = 0;
                while (xml.getEventType() != i17 && (xml.getDepth() >= i17 || xml.getEventType() != i19)) {
                    XmlPullParser xmlPullParser = aVar3.f۸۴۷۴a;
                    int eventType = xmlPullParser.getEventType();
                    if (eventType == 2) {
                        Resources resources3 = resources;
                        i18 = i18;
                        cVar = cVar;
                        C۰۵۵۵e r25 = r9;
                        bVar = bVar;
                        xml = xml;
                        String name = xmlPullParser.getName();
                        if (name != null) {
                            int iHashCode = name.hashCode();
                            List listN = w.f۶۸۷۷h;
                            X x3 = aVar3.f۸۴۷۶c;
                            if (iHashCode != -1649314686) {
                                if (iHashCode == 3433509) {
                                    r9 = r25;
                                    resources = resources3;
                                    if (name.equals("path")) {
                                        int[] iArr2 = p۰۲۵h0.b.f۸۴۷۹c;
                                        if (theme2 == null) {
                                            typedArrayObtainStyledAttributes2 = resources.obtainAttributes(attributeSetAsAttributeSet, iArr2);
                                            i8 = 0;
                                        } else {
                                            i8 = 0;
                                            typedArrayObtainStyledAttributes2 = theme2.obtainStyledAttributes(attributeSetAsAttributeSet, iArr2, 0, 0);
                                        }
                                        aVar3.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                        if (!V0.b.a(xmlPullParser, "pathData")) {
                                            throw new IllegalArgumentException("No path data available");
                                        }
                                        String string = typedArrayObtainStyledAttributes2.getString(i8);
                                        aVar3.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                        String str = string == null ? "" : string;
                                        String string2 = typedArrayObtainStyledAttributes2.getString(2);
                                        aVar3.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                        if (string2 == null) {
                                            int i23 = G.f۸۱۲۱a;
                                        } else {
                                            listN = X.n(x3, string2);
                                        }
                                        List list = listN;
                                        m mVarA = aVar3.a(typedArrayObtainStyledAttributes2, theme2, "fillColor", 1);
                                        float fB3 = aVar3.b(typedArrayObtainStyledAttributes2, "fillAlpha", 12, 1.0f);
                                        int i24 = !V0.b.a(aVar3.f۸۴۷۴a, "strokeLineCap") ? -1 : typedArrayObtainStyledAttributes2.getInt(8, -1);
                                        aVar3.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                        if (i24 != 0) {
                                            i9 = 2;
                                            if (i24 == 1) {
                                                i10 = 1;
                                            } else if (i24 == 2) {
                                                i10 = 2;
                                            }
                                            if (V0.b.a(aVar3.f۸۴۷۴a, "strokeLineJoin")) {
                                                b3 = -1;
                                                c3 = '\t';
                                                i11 = typedArrayObtainStyledAttributes2.getInt(9, -1);
                                            } else {
                                                i11 = -1;
                                                b3 = -1;
                                                c3 = '\t';
                                            }
                                            aVar3.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                            if (i11 != 0) {
                                                i12 = 0;
                                            } else if (i11 != 1) {
                                                i12 = i9;
                                            } else {
                                                i12 = 1;
                                            }
                                            float fB4 = aVar3.b(typedArrayObtainStyledAttributes2, "strokeMiterLimit", 10, 1.0f);
                                            m mVarA2 = aVar3.a(typedArrayObtainStyledAttributes2, theme2, "strokeColor", 3);
                                            float fB5 = aVar3.b(typedArrayObtainStyledAttributes2, "strokeAlpha", 11, 1.0f);
                                            float fB6 = aVar3.b(typedArrayObtainStyledAttributes2, "strokeWidth", 4, 1.0f);
                                            float fB7 = aVar3.b(typedArrayObtainStyledAttributes2, "trimPathEnd", 6, 1.0f);
                                            float fB8 = aVar3.b(typedArrayObtainStyledAttributes2, "trimPathOffset", 7, 0.0f);
                                            float fB9 = aVar3.b(typedArrayObtainStyledAttributes2, "trimPathStart", 5, 0.0f);
                                            if (V0.b.a(aVar3.f۸۴۷۴a, "fillType")) {
                                                i13 = typedArrayObtainStyledAttributes2.getInt(13, 0);
                                            } else {
                                                i13 = 0;
                                            }
                                            aVar3.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                            typedArrayObtainStyledAttributes2.recycle();
                                            i14 = mVarA.f۴۴۶۴b;
                                            shader = (Shader) mVarA.f۴۴۶۵c;
                                            if (shader == null && i14 == 0) {
                                                q3 = null;
                                            } else if (shader != null) {
                                                q3 = new C۰۴۶۰q(shader);
                                            } else {
                                                q3 = new Q(K.c(i14));
                                            }
                                            i15 = mVarA2.f۴۴۶۴b;
                                            shader2 = (Shader) mVarA2.f۴۴۶۵c;
                                            if (shader2 == null && i15 == 0) {
                                                q4 = null;
                                            } else if (shader2 != null) {
                                                q4 = new C۰۴۶۰q(shader2);
                                            } else {
                                                q4 = new Q(K.c(i15));
                                            }
                                            if (i13 == 0) {
                                                i16 = 0;
                                            } else {
                                                i16 = 1;
                                            }
                                            r9.b();
                                            ArrayList arrayList = r9.f۸۱۸۶i;
                                            ((C۰۵۵۴d) arrayList.get(arrayList.size() - 1)).f۸۱۷۷j.add(new J(str, list, i16, q3, fB3, q4, fB5, fB6, i10, i12, fB4, fB9, fB7, fB8));
                                            i6 = 1;
                                            i19 = 3;
                                        } else {
                                            i9 = 2;
                                        }
                                        i10 = 0;
                                        if (V0.b.a(aVar3.f۸۴۷۴a, "strokeLineJoin")) {
                                            i11 = -1;
                                            b3 = -1;
                                            c3 = '\t';
                                        } else {
                                            b3 = -1;
                                            c3 = '\t';
                                            i11 = typedArrayObtainStyledAttributes2.getInt(9, -1);
                                        }
                                        aVar3.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                        if (i11 != 0) {
                                            i12 = 0;
                                        } else if (i11 != 1) {
                                            i12 = i9;
                                        } else {
                                            i12 = 1;
                                        }
                                        float fB10 = aVar3.b(typedArrayObtainStyledAttributes2, "strokeMiterLimit", 10, 1.0f);
                                        m mVarA3 = aVar3.a(typedArrayObtainStyledAttributes2, theme2, "strokeColor", 3);
                                        float fB11 = aVar3.b(typedArrayObtainStyledAttributes2, "strokeAlpha", 11, 1.0f);
                                        float fB12 = aVar3.b(typedArrayObtainStyledAttributes2, "strokeWidth", 4, 1.0f);
                                        float fB13 = aVar3.b(typedArrayObtainStyledAttributes2, "trimPathEnd", 6, 1.0f);
                                        float fB14 = aVar3.b(typedArrayObtainStyledAttributes2, "trimPathOffset", 7, 0.0f);
                                        float fB15 = aVar3.b(typedArrayObtainStyledAttributes2, "trimPathStart", 5, 0.0f);
                                        if (V0.b.a(aVar3.f۸۴۷۴a, "fillType")) {
                                            i13 = 0;
                                        } else {
                                            i13 = typedArrayObtainStyledAttributes2.getInt(13, 0);
                                        }
                                        aVar3.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                        typedArrayObtainStyledAttributes2.recycle();
                                        i14 = mVarA.f۴۴۶۴b;
                                        shader = (Shader) mVarA.f۴۴۶۵c;
                                        if (shader == null) {
                                            q3 = null;
                                        } else if (shader != null) {
                                            q3 = new C۰۴۶۰q(shader);
                                        } else {
                                            q3 = new Q(K.c(i14));
                                        }
                                        i15 = mVarA3.f۴۴۶۴b;
                                        shader2 = (Shader) mVarA3.f۴۴۶۵c;
                                        if (shader2 == null) {
                                            q4 = null;
                                        } else if (shader2 != null) {
                                            q4 = new C۰۴۶۰q(shader2);
                                        } else {
                                            q4 = new Q(K.c(i15));
                                        }
                                        if (i13 == 0) {
                                            i16 = 0;
                                        } else {
                                            i16 = 1;
                                        }
                                        r9.b();
                                        ArrayList arrayList2 = r9.f۸۱۸۶i;
                                        ((C۰۵۵۴d) arrayList2.get(arrayList2.size() - 1)).f۸۱۷۷j.add(new J(str, list, i16, q3, fB3, q4, fB11, fB12, i10, i12, fB10, fB15, fB13, fB14));
                                        i6 = 1;
                                        i19 = 3;
                                    }
                                } else if (iHashCode == 98629247 && name.equals("group")) {
                                    int[] iArr3 = p۰۲۵h0.b.f۸۴۷۸b;
                                    resources = resources3;
                                    TypedArray typedArrayObtainAttributes2 = theme2 == null ? resources.obtainAttributes(attributeSetAsAttributeSet, iArr3) : theme2.obtainStyledAttributes(attributeSetAsAttributeSet, iArr3, 0, 0);
                                    aVar3.c(typedArrayObtainAttributes2.getChangingConfigurations());
                                    float fB16 = aVar3.b(typedArrayObtainAttributes2, "rotation", 5, 0.0f);
                                    float f5 = typedArrayObtainAttributes2.getFloat(1, 0.0f);
                                    aVar3.c(typedArrayObtainAttributes2.getChangingConfigurations());
                                    float f6 = typedArrayObtainAttributes2.getFloat(2, 0.0f);
                                    aVar3.c(typedArrayObtainAttributes2.getChangingConfigurations());
                                    float fB17 = aVar3.b(typedArrayObtainAttributes2, "scaleX", 3, 1.0f);
                                    float fB18 = aVar3.b(typedArrayObtainAttributes2, "scaleY", 4, 1.0f);
                                    float fB19 = aVar3.b(typedArrayObtainAttributes2, "translateX", 6, 0.0f);
                                    float fB20 = aVar3.b(typedArrayObtainAttributes2, "translateY", 7, 0.0f);
                                    String string3 = typedArrayObtainAttributes2.getString(0);
                                    aVar3.c(typedArrayObtainAttributes2.getChangingConfigurations());
                                    String str2 = string3 == null ? "" : string3;
                                    typedArrayObtainAttributes2.recycle();
                                    int i25 = G.f۸۱۲۱a;
                                    r25.b();
                                    r9 = r25;
                                    r9.f۸۱۸۶i.add(new C۰۵۵۴d(str2, fB16, f5, f6, fB17, fB18, fB19, fB20, listN, 512));
                                } else {
                                    r9 = r25;
                                    resources = resources3;
                                }
                                i6 = 1;
                                i19 = 3;
                            } else {
                                r9 = r25;
                                resources = resources3;
                                i19 = 3;
                                b3 = -1;
                                c3 = '\t';
                                if (name.equals("clip-path")) {
                                    int[] iArr4 = p۰۲۵h0.b.f۸۴۸۰d;
                                    if (theme2 == null) {
                                        typedArrayObtainStyledAttributes = resources.obtainAttributes(attributeSetAsAttributeSet, iArr4);
                                        i7 = 0;
                                    } else {
                                        i7 = 0;
                                        typedArrayObtainStyledAttributes = theme2.obtainStyledAttributes(attributeSetAsAttributeSet, iArr4, 0, 0);
                                    }
                                    aVar3.c(typedArrayObtainStyledAttributes.getChangingConfigurations());
                                    String string4 = typedArrayObtainStyledAttributes.getString(i7);
                                    aVar3.c(typedArrayObtainStyledAttributes.getChangingConfigurations());
                                    String str3 = string4 == null ? "" : string4;
                                    String string5 = typedArrayObtainStyledAttributes.getString(1);
                                    aVar3.c(typedArrayObtainStyledAttributes.getChangingConfigurations());
                                    if (string5 == null) {
                                        int i26 = G.f۸۱۲۱a;
                                    } else {
                                        listN = X.n(x3, string5);
                                    }
                                    List list2 = listN;
                                    typedArrayObtainStyledAttributes.recycle();
                                    r9.b();
                                    r9.f۸۱۸۶i.add(new C۰۵۵۴d(str3, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, list2, 512));
                                    i6 = 1;
                                    i22++;
                                } else {
                                    i6 = 1;
                                }
                            }
                        } else {
                            r9 = r25;
                            resources = resources3;
                            i6 = 1;
                            i19 = 3;
                        }
                        xml.next();
                        i17 = i6;
                        resources = resources;
                        r9 = r9;
                        i19 = i19;
                        bVar = bVar;
                        cVar = cVar;
                        i18 = i18;
                        xml = xml;
                    } else if (eventType == i19 && "group".equals(xmlPullParser.getName())) {
                        int i27 = 1;
                        int i28 = i22 + 1;
                        int i29 = 0;
                        while (i29 < i28) {
                            r9.b();
                            ArrayList arrayList3 = r9.f۸۱۸۶i;
                            C۰۵۵۴d r14 = (C۰۵۵۴d) arrayList3.remove(arrayList3.size() - i27);
                            ((C۰۵۵۴d) arrayList3.get(arrayList3.size() - 1)).f۸۱۷۷j.add(new F(r14.f۸۱۶۸a, r14.f۸۱۶۹b, r14.f۸۱۷۰c, r14.f۸۱۷۱d, r14.f۸۱۷۲e, r14.f۸۱۷۳f, r14.f۸۱۷۴g, r14.f۸۱۷۵h, r14.f۸۱۷۶i, r14.f۸۱۷۷j));
                            i29++;
                            i27 = 1;
                            i28 = i28;
                            bVar = bVar;
                            cVar = cVar;
                            i18 = i18;
                            xml = xml;
                            r9 = r9;
                            resources = resources;
                            i19 = 3;
                        }
                        i18 = i18;
                        cVar = cVar;
                        bVar = bVar;
                        xml = xml;
                        i19 = i19;
                        i6 = i27;
                        resources = resources;
                        r9 = r9;
                        i22 = 0;
                    } else {
                        i6 = 1;
                    }
                    b3 = -1;
                    c3 = '\t';
                    xml.next();
                    i17 = i6;
                    resources = resources;
                    r9 = r9;
                    i19 = i19;
                    bVar = bVar;
                    cVar = cVar;
                    i18 = i18;
                    xml = xml;
                }
                p۰۸۰x0.c cVar2 = cVar;
                p۰۸۰x0.b bVar2 = bVar;
                aVar2 = new p۰۸۰x0.a(r9.a(), i18);
                cVar2.f۱۲۱۳۹a.put(bVar2, new WeakReference(aVar2));
            }
            r3 = r55;
            aVar = AbstractC۰۵۵۲b.c(aVar2.f۱۲۱۳۵a, r3);
        }
        r3.r(false);
        return aVar;
    }

    public static final void j(p۰۸۸z0.n nVar, int i3, p۰۸۴y0.j jVar) {
        J.d dVar = new J.d(new p۰۸۸z0.n[16]);
        List listG = nVar.g(false, false, false);
        while (true) {
            dVar.d(dVar.f۴۰۱۵j, listG);
            while (dVar.m()) {
                p۰۸۸z0.n nVar2 = (p۰۸۸z0.n) dVar.o(dVar.f۴۰۱۵j - 1);
                b0 b0VarC = nVar2.c();
                if (!(b0VarC != null ? b0VarC.X0() : false)) {
                    t tVar = p۰۸۸z0.q.f۱۲۴۳۴m;
                    p۰۸۸z0.j jVar2 = nVar2.f۱۲۳۹۷d;
                    if (jVar2.f۱۲۳۸۹h.containsKey(tVar)) {
                        continue;
                    } else {
                        t tVar2 = p۰۸۸z0.q.f۱۲۴۳۰i;
                        LinkedHashMap linkedHashMap = jVar2.f۱۲۳۸۹h;
                        if (linkedHashMap.containsKey(tVar2)) {
                            continue;
                        } else {
                            b0 b0VarC2 = nVar2.c();
                            if (b0VarC2 == null) {
                                Y0.d.S("Expected semantics node to have a coordinator.");
                                throw null;
                            }
                            Z.d dVarE = V.e(b0VarC2);
                            int iRound = Math.round(dVarE.f۶۷۹۶a);
                            int iRound2 = Math.round(dVarE.f۶۷۹۷b);
                            int iRound3 = Math.round(dVarE.f۶۷۹۸c);
                            int iRound4 = Math.round(dVarE.f۶۷۹۹d);
                            N0.i iVar = new N0.i(iRound, iRound2, iRound3, iRound4);
                            if (iRound < iRound3 && iRound2 < iRound4) {
                                e eVar = (e) p۰۶۸u.k.e(jVar2, p۰۸۸z0.i.f۱۲۳۶۷e);
                                Object obj = linkedHashMap.get(p۰۸۸z0.q.f۱۲۴۳۷p);
                                h hVar = (h) (obj != null ? obj : null);
                                if (eVar == null || hVar == null || ((Number) hVar.f۱۲۳۶۰b.invoke()).floatValue() <= 0.0f) {
                                    listG = nVar2.g(false, false, false);
                                } else {
                                    int i4 = i3 + 1;
                                    jVar.i(new l(nVar2, i4, iVar, b0VarC2));
                                    j(nVar2, i4, jVar);
                                }
                            }
                        }
                    }
                }
            }
            return;
        }
    }
}
