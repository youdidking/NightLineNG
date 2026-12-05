package p۰۶۵t0;

import B0.C;
import B0.C۰۰۳۲d;
import B0.C۰۰۳۴f;
import G0.v;
import G0.w;
import G0.z;
import M0.a;
import M0.n;
import N0.m;
import X.d;
import Z.c;
import Z1.o;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Parcel;
import android.text.Annotation;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.Base64;
import java.util.ArrayList;
import java.util.List;
import p۰۰۱a0.N;
import p۰۰۱a0.u;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: t0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۲۲h implements InterfaceC۰۸۱۹f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClipboardManager f۱۱۲۳۶a;

    public C۰۸۲۲h(Context context) {
        Object systemService = context.getSystemService("clipboard");
        j.d(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        this.f۱۱۲۳۶a = (ClipboardManager) systemService;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0118  */
    public final C۰۰۳۴f a() {
        int i3;
        byte b3 = 2;
        int i4 = 0;
        ClipData primaryClip = this.f۱۱۲۳۶a.getPrimaryClip();
        if (primaryClip == null || primaryClip.getItemCount() <= 0) {
            return null;
        }
        ClipData.Item itemAt = primaryClip.getItemAt(0);
        CharSequence text = itemAt != null ? itemAt.getText() : null;
        if (text == null) {
            return null;
        }
        if (!(text instanceof Spanned)) {
            return new C۰۰۳۴f(text.toString(), null, 6);
        }
        Spanned spanned = (Spanned) text;
        Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, text.length(), Annotation.class);
        ArrayList arrayList = new ArrayList();
        j.f(annotationArr, "<this>");
        int length = annotationArr.length - 1;
        if (length >= 0) {
            int i5 = 0;
            while (true) {
                Annotation annotation = annotationArr[i5];
                if (j.a(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                    int spanStart = spanned.getSpanStart(annotation);
                    int spanEnd = spanned.getSpanEnd(annotation);
                    String value = annotation.getValue();
                    C۰۸۲۹k0 r5 = new C۰۸۲۹k0();
                    Parcel parcelObtain = Parcel.obtain();
                    r5.f۱۱۲۸۳a = parcelObtain;
                    byte[] bArrDecode = Base64.decode(value, i4);
                    parcelObtain.unmarshall(bArrDecode, i4, bArrDecode.length);
                    parcelObtain.setDataPosition(i4);
                    long j3 = u.f۶۹۸۲g;
                    long j4 = j3;
                    long jA = m.f۴۶۱۲c;
                    long jA2 = jA;
                    z zVar = null;
                    v vVar = null;
                    w wVar = null;
                    String string = null;
                    a aVar = null;
                    n nVar = null;
                    M0.j jVar = null;
                    N n3 = null;
                    while (true) {
                        Parcel parcel = r5.f۱۱۲۸۳a;
                        if (parcel.dataAvail() > 1) {
                            byte b4 = parcel.readByte();
                            if (b4 == 1) {
                                if (parcel.dataAvail() >= 8) {
                                    j3 = parcel.readLong();
                                    int i6 = u.f۶۹۸۳h;
                                }
                            } else if (b4 != b3) {
                                int i7 = 3;
                                if (b4 == 3) {
                                    if (parcel.dataAvail() < 4) {
                                        i3 = 0;
                                        break;
                                    }
                                    zVar = new z(parcel.readInt());
                                    i4 = 0;
                                } else if (b4 == 4) {
                                    if (parcel.dataAvail() < 1) {
                                        i3 = 0;
                                        break;
                                    }
                                    byte b5 = parcel.readByte();
                                    vVar = new v((b5 != 0 && b5 == 1) ? 1 : 0);
                                    b3 = 2;
                                    i4 = 0;
                                } else if (b4 != 5) {
                                    if (b4 == 6) {
                                        string = parcel.readString();
                                    } else if (b4 == 7) {
                                        if (parcel.dataAvail() < 5) {
                                            i3 = 0;
                                            break;
                                        }
                                        jA2 = r5.a();
                                    } else if (b4 != 8) {
                                        if (b4 != 9) {
                                            if (b4 != 10) {
                                                if (b4 != 11) {
                                                    i3 = 0;
                                                    if (b4 == 12) {
                                                        if (parcel.dataAvail() < 20) {
                                                            break;
                                                        }
                                                        long j5 = parcel.readLong();
                                                        int i8 = u.f۶۹۸۳h;
                                                        n3 = new N(j5, d.g(parcel.readFloat(), parcel.readFloat()), parcel.readFloat());
                                                    }
                                                } else if (parcel.dataAvail() >= 4) {
                                                    int i9 = parcel.readInt();
                                                    boolean z3 = (i9 & 2) != 0;
                                                    boolean z4 = (i9 & 1) != 0;
                                                    M0.j jVar2 = M0.j.f۴۴۹۵d;
                                                    M0.j jVar3 = M0.j.f۴۴۹۴c;
                                                    if (z3 && z4) {
                                                        List listS = o.S(jVar2, jVar3);
                                                        i3 = 0;
                                                        Integer numValueOf = 0;
                                                        int size = listS.size();
                                                        for (int i10 = 0; i10 < size; i10++) {
                                                            numValueOf = Integer.valueOf(numValueOf.intValue() | ((M0.j) listS.get(i10)).f۴۴۹۶a);
                                                        }
                                                        jVar = new M0.j(numValueOf.intValue());
                                                    } else {
                                                        i3 = 0;
                                                        if (z3) {
                                                            jVar = jVar2;
                                                        } else {
                                                            if (!z4) {
                                                                jVar3 = M0.j.f۴۴۹۳b;
                                                            }
                                                            jVar = jVar3;
                                                        }
                                                    }
                                                }
                                                i4 = i3;
                                                b3 = 2;
                                            } else if (parcel.dataAvail() >= 8) {
                                                j4 = parcel.readLong();
                                                int i11 = u.f۶۹۸۳h;
                                            }
                                            i3 = 0;
                                            break;
                                        }
                                        if (parcel.dataAvail() < 8) {
                                            i3 = 0;
                                            break;
                                        }
                                        nVar = new n(parcel.readFloat(), parcel.readFloat());
                                    } else {
                                        if (parcel.dataAvail() < 4) {
                                            i3 = 0;
                                            break;
                                        }
                                        aVar = new a(parcel.readFloat());
                                    }
                                    b3 = 2;
                                    i4 = 0;
                                } else {
                                    if (parcel.dataAvail() < 1) {
                                        i3 = 0;
                                        break;
                                    }
                                    byte b6 = parcel.readByte();
                                    if (b6 == 0) {
                                        i7 = 0;
                                    } else if (b6 == 1) {
                                        i7 = 1;
                                    } else if (b6 != 3) {
                                        if (b6 == 2) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                    }
                                    wVar = new w(i7);
                                    b3 = 2;
                                    i4 = 0;
                                }
                            } else {
                                if (parcel.dataAvail() < 5) {
                                    i3 = 0;
                                    break;
                                }
                                jA = r5.a();
                                i4 = 0;
                            }
                        }
                        i3 = i4;
                        break;
                    }
                    arrayList.add(new C۰۰۳۲d(spanStart, spanEnd, new C(j3, jA, zVar, vVar, wVar, null, string, jA2, aVar, nVar, null, j4, jVar, n3, 49152)));
                } else {
                    i3 = i4;
                }
                if (i5 == length) {
                    break;
                }
                i5++;
                i4 = i3;
                b3 = 2;
            }
        }
        return new C۰۰۳۴f(text.toString(), arrayList, 4);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00ab  */
    public final void b(C۰۰۳۴f r18) {
        boolean zIsEmpty = r18.a().isEmpty();
        CharSequence charSequence = r18.f۴۶۳a;
        if (!zIsEmpty) {
            SpannableString spannableString = new SpannableString(charSequence);
            C۰۸۲۹k0 r3 = new C۰۸۲۹k0();
            r3.f۱۱۲۸۳a = Parcel.obtain();
            List listA = r18.a();
            int size = listA.size();
            for (int i3 = 0; i3 < size; i3++) {
                C۰۰۳۲d r6 = (C۰۰۳۲d) listA.get(i3);
                C c3 = (C) r6.f۴۵۹a;
                r3.f۱۱۲۸۳a.recycle();
                r3.f۱۱۲۸۳a = Parcel.obtain();
                long jB = c3.f۳۹۴a.b();
                long j3 = u.f۶۹۸۲g;
                if (!u.c(jB, j3)) {
                    r3.b((byte) 1);
                    r3.f۱۱۲۸۳a.writeLong(c3.f۳۹۴a.b());
                }
                long j4 = m.f۴۶۱۲c;
                long j5 = c3.f۳۹۵b;
                byte b3 = 2;
                if (!m.a(j5, j4)) {
                    r3.b((byte) 2);
                    r3.d(j5);
                }
                z zVar = c3.f۳۹۶c;
                if (zVar != null) {
                    r3.b((byte) 3);
                    r3.f۱۱۲۸۳a.writeInt(zVar.f۲۴۷۰h);
                }
                v vVar = c3.f۳۹۷d;
                if (vVar != null) {
                    r3.b((byte) 4);
                    int i4 = vVar.f۲۴۶۰a;
                    r3.b((!v.a(i4, 0) && v.a(i4, 1)) ? (byte) 1 : (byte) 0);
                }
                w wVar = c3.f۳۹۸e;
                if (wVar != null) {
                    r3.b((byte) 5);
                    int i5 = wVar.f۲۴۶۱a;
                    if (w.a(i5, 0)) {
                        b3 = 0;
                    } else if (w.a(i5, 1)) {
                        b3 = 1;
                    } else if (!w.a(i5, 2)) {
                        if (w.a(i5, 3)) {
                            b3 = 3;
                        } else {
                            b3 = 0;
                        }
                    }
                    r3.b(b3);
                }
                String str = c3.f۴۰۰g;
                if (str != null) {
                    r3.b((byte) 6);
                    r3.f۱۱۲۸۳a.writeString(str);
                }
                long j6 = c3.f۴۰۱h;
                if (!m.a(j6, j4)) {
                    r3.b((byte) 7);
                    r3.d(j6);
                }
                a aVar = c3.f۴۰۲i;
                if (aVar != null) {
                    r3.b((byte) 8);
                    r3.c(aVar.f۴۴۷۶a);
                }
                n nVar = c3.f۴۰۳j;
                if (nVar != null) {
                    r3.b((byte) 9);
                    r3.c(nVar.f۴۵۰۰a);
                    r3.c(nVar.f۴۵۰۱b);
                }
                long j7 = c3.f۴۰۵l;
                if (!u.c(j7, j3)) {
                    r3.b((byte) 10);
                    r3.f۱۱۲۸۳a.writeLong(j7);
                }
                M0.j jVar = c3.f۴۰۶m;
                if (jVar != null) {
                    r3.b((byte) 11);
                    r3.f۱۱۲۸۳a.writeInt(jVar.f۴۴۹۶a);
                }
                N n3 = c3.f۴۰۷n;
                if (n3 != null) {
                    r3.b((byte) 12);
                    r3.f۱۱۲۸۳a.writeLong(n3.f۶۹۲۳a);
                    long j8 = n3.f۶۹۲۴b;
                    r3.c(c.d(j8));
                    r3.c(c.e(j8));
                    r3.c(n3.f۶۹۲۵c);
                }
                spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(r3.f۱۱۲۸۳a.marshall(), 0)), r6.f۴۶۰b, r6.f۴۶۱c, 33);
            }
            charSequence = spannableString;
        }
        this.f۱۱۲۳۶a.setPrimaryClip(ClipData.newPlainText("plain text", charSequence));
    }
}
