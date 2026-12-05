package I1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class I1 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۳۵۰۰a;

    public /* synthetic */ I1(int i3) {
        this.f۳۵۰۰a = i3;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:109:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:111:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:112:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:115:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:116:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:118:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:122:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:123:0x01db  */
    /* JADX WARN: Code duplicated, block: B:125:0x01de  */
    /* JADX WARN: Code duplicated, block: B:126:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:130:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:132:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:135:0x0203  */
    /* JADX WARN: Code duplicated, block: B:136:0x0206  */
    /* JADX WARN: Code duplicated, block: B:138:0x0209  */
    /* JADX WARN: Code duplicated, block: B:139:0x020c  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        H1 h1;
        Object objS;
        D d3;
        D a3;
        Object obj;
        Number number;
        long jLongValue;
        Object obj2;
        Number number2;
        long jLongValue2;
        Object obj3;
        Number number3;
        long jLongValue3;
        Object obj4;
        Number number4;
        Object obj5;
        String str;
        String str2;
        Object objS2;
        String stringExtra;
        switch (this.f۳۵۰۰a) {
            case 0:
                p۰۴۵m2.j.f(context, "receiverContext");
                p۰۴۵m2.j.f(intent, "intent");
                if (p۰۴۵m2.j.a(intent.getAction(), "com.youdidking.nightlineng.bridge.QUERY")) {
                    p۰۴۱l2.c cVar = E.f۳۴۳۵a;
                    E.f();
                    return;
                }
                return;
            default:
                p۰۴۵m2.j.f(context, "receiveContext");
                p۰۴۵m2.j.f(intent, "intent");
                String action = intent.getAction();
                if (action != null) {
                    int iHashCode = action.hashCode();
                    if (iHashCode != -1398648097) {
                        if (iHashCode == 1272279314 && action.equals("com.youdidking.nightlineng.bridge.LOG") && (stringExtra = intent.getStringExtra("line")) != null) {
                            L.f۳۵۲۶a.a(stringExtra);
                            return;
                        }
                        return;
                    }
                    if (action.equals("com.youdidking.nightlineng.bridge.STATE")) {
                        boolean z3 = J1.f۳۵۱۱a;
                        HashMap map = new HashMap();
                        for (String str3 : Z1.o.S("kind", "name", "engine", "message", "sender", "epoch")) {
                            String stringExtra2 = intent.getStringExtra(str3);
                            if (stringExtra2 != null) {
                                map.put(str3, stringExtra2);
                            }
                        }
                        for (String str4 : Z1.o.S("up", "down", "since", "seq")) {
                            if (intent.hasExtra(str4)) {
                                map.put(str4, Long.valueOf(intent.getLongExtra(str4, 0L)));
                            }
                        }
                        if (intent.hasExtra("proxyPort")) {
                            map.put("proxyPort", Integer.valueOf(intent.getIntExtra("proxyPort", 0)));
                        }
                        Object obj6 = map.get("sender");
                        String str5 = obj6 instanceof String ? (String) obj6 : null;
                        B b3 = B.f۳۴۰۵a;
                        if (str5 == null) {
                            h1 = null;
                        } else {
                            Object obj7 = map.get("seq");
                            Number number5 = obj7 instanceof Number ? (Number) obj7 : null;
                            if (number5 != null) {
                                long jLongValue4 = number5.longValue();
                                Object obj8 = map.get("kind");
                                String str6 = obj8 instanceof String ? (String) obj8 : null;
                                if (str6 != null) {
                                    switch (str6.hashCode()) {
                                        case -2087582999:
                                            if (str6.equals("CONNECTED")) {
                                                try {
                                                    Object obj9 = map.get("engine");
                                                    String str7 = obj9 instanceof String ? (String) obj9 : null;
                                                    if (str7 == null) {
                                                        str7 = "";
                                                    }
                                                    objS = K.valueOf(str7);
                                                } catch (Throwable th) {
                                                    objS = Y0.d.s(th);
                                                }
                                                if (objS instanceof Y1.i) {
                                                    objS = null;
                                                }
                                                K k2 = (K) objS;
                                                if (k2 == null) {
                                                    h1 = null;
                                                } else {
                                                    Object obj10 = map.get("name");
                                                    String str8 = obj10 instanceof String ? (String) obj10 : null;
                                                    if (str8 == null) {
                                                        str8 = "";
                                                    }
                                                    d3 = new C۰۳۲۳z(str8, k2);
                                                    obj = map.get("up");
                                                    if (obj instanceof Number) {
                                                        number = (Number) obj;
                                                    } else {
                                                        number = null;
                                                    }
                                                    if (number != null) {
                                                        jLongValue = number.longValue();
                                                    } else {
                                                        jLongValue = 0;
                                                    }
                                                    obj2 = map.get("down");
                                                    if (obj2 instanceof Number) {
                                                        number2 = (Number) obj2;
                                                    } else {
                                                        number2 = null;
                                                    }
                                                    if (number2 != null) {
                                                        jLongValue2 = number2.longValue();
                                                    } else {
                                                        jLongValue2 = 0;
                                                    }
                                                    obj3 = map.get("since");
                                                    if (obj3 instanceof Number) {
                                                        number3 = (Number) obj3;
                                                    } else {
                                                        number3 = null;
                                                    }
                                                    if (number3 != null) {
                                                        jLongValue3 = number3.longValue();
                                                    } else {
                                                        jLongValue3 = 0;
                                                    }
                                                    obj4 = map.get("proxyPort");
                                                    if (obj4 instanceof Number) {
                                                        number4 = (Number) obj4;
                                                    } else {
                                                        number4 = null;
                                                    }
                                                    int iIntValue = number4 != null ? number4.intValue() : 0;
                                                    obj5 = map.get("epoch");
                                                    if (obj5 instanceof String) {
                                                        str = (String) obj5;
                                                    } else {
                                                        str = null;
                                                    }
                                                    if (str == null) {
                                                        str2 = "";
                                                    } else {
                                                        str2 = str;
                                                    }
                                                    h1 = new H1(d3, jLongValue, jLongValue2, jLongValue3, str5, jLongValue4, iIntValue, str2);
                                                }
                                            } else {
                                                h1 = null;
                                            }
                                            break;
                                        case -290559304:
                                            if (str6.equals("CONNECTING")) {
                                                Object obj11 = map.get("name");
                                                String str9 = obj11 instanceof String ? (String) obj11 : null;
                                                if (str9 == null) {
                                                    str9 = "";
                                                }
                                                a3 = new A(str9);
                                                d3 = a3;
                                                obj = map.get("up");
                                                if (obj instanceof Number) {
                                                    number = (Number) obj;
                                                } else {
                                                    number = null;
                                                }
                                                if (number != null) {
                                                    jLongValue = number.longValue();
                                                } else {
                                                    jLongValue = 0;
                                                }
                                                obj2 = map.get("down");
                                                if (obj2 instanceof Number) {
                                                    number2 = (Number) obj2;
                                                } else {
                                                    number2 = null;
                                                }
                                                if (number2 != null) {
                                                    jLongValue2 = number2.longValue();
                                                } else {
                                                    jLongValue2 = 0;
                                                }
                                                obj3 = map.get("since");
                                                if (obj3 instanceof Number) {
                                                    number3 = (Number) obj3;
                                                } else {
                                                    number3 = null;
                                                }
                                                if (number3 != null) {
                                                    jLongValue3 = number3.longValue();
                                                } else {
                                                    jLongValue3 = 0;
                                                }
                                                obj4 = map.get("proxyPort");
                                                if (obj4 instanceof Number) {
                                                    number4 = (Number) obj4;
                                                } else {
                                                    number4 = null;
                                                }
                                                int iIntValue2 = number4 != null ? number4.intValue() : 0;
                                                obj5 = map.get("epoch");
                                                if (obj5 instanceof String) {
                                                    str = (String) obj5;
                                                } else {
                                                    str = null;
                                                }
                                                if (str == null) {
                                                    str2 = "";
                                                } else {
                                                    str2 = str;
                                                }
                                                h1 = new H1(d3, jLongValue, jLongValue2, jLongValue3, str5, jLongValue4, iIntValue2, str2);
                                            } else {
                                                h1 = null;
                                            }
                                            break;
                                        case 66247144:
                                            if (str6.equals("ERROR")) {
                                                Object obj12 = map.get("message");
                                                String str10 = obj12 instanceof String ? (String) obj12 : null;
                                                if (str10 == null) {
                                                    str10 = "";
                                                }
                                                a3 = new C(str10);
                                                d3 = a3;
                                                obj = map.get("up");
                                                if (obj instanceof Number) {
                                                    number = (Number) obj;
                                                } else {
                                                    number = null;
                                                }
                                                if (number != null) {
                                                    jLongValue = number.longValue();
                                                } else {
                                                    jLongValue = 0;
                                                }
                                                obj2 = map.get("down");
                                                if (obj2 instanceof Number) {
                                                    number2 = (Number) obj2;
                                                } else {
                                                    number2 = null;
                                                }
                                                if (number2 != null) {
                                                    jLongValue2 = number2.longValue();
                                                } else {
                                                    jLongValue2 = 0;
                                                }
                                                obj3 = map.get("since");
                                                if (obj3 instanceof Number) {
                                                    number3 = (Number) obj3;
                                                } else {
                                                    number3 = null;
                                                }
                                                if (number3 != null) {
                                                    jLongValue3 = number3.longValue();
                                                } else {
                                                    jLongValue3 = 0;
                                                }
                                                obj4 = map.get("proxyPort");
                                                if (obj4 instanceof Number) {
                                                    number4 = (Number) obj4;
                                                } else {
                                                    number4 = null;
                                                }
                                                int iIntValue3 = number4 != null ? number4.intValue() : 0;
                                                obj5 = map.get("epoch");
                                                if (obj5 instanceof String) {
                                                    str = (String) obj5;
                                                } else {
                                                    str = null;
                                                }
                                                if (str == null) {
                                                    str2 = "";
                                                } else {
                                                    str2 = str;
                                                }
                                                h1 = new H1(d3, jLongValue, jLongValue2, jLongValue3, str5, jLongValue4, iIntValue3, str2);
                                            } else {
                                                h1 = null;
                                            }
                                            break;
                                        case 935892539:
                                            if (str6.equals("DISCONNECTED")) {
                                                d3 = b3;
                                                obj = map.get("up");
                                                if (obj instanceof Number) {
                                                    number = (Number) obj;
                                                } else {
                                                    number = null;
                                                }
                                                if (number != null) {
                                                    jLongValue = number.longValue();
                                                } else {
                                                    jLongValue = 0;
                                                }
                                                obj2 = map.get("down");
                                                if (obj2 instanceof Number) {
                                                    number2 = (Number) obj2;
                                                } else {
                                                    number2 = null;
                                                }
                                                if (number2 != null) {
                                                    jLongValue2 = number2.longValue();
                                                } else {
                                                    jLongValue2 = 0;
                                                }
                                                obj3 = map.get("since");
                                                if (obj3 instanceof Number) {
                                                    number3 = (Number) obj3;
                                                } else {
                                                    number3 = null;
                                                }
                                                if (number3 != null) {
                                                    jLongValue3 = number3.longValue();
                                                } else {
                                                    jLongValue3 = 0;
                                                }
                                                obj4 = map.get("proxyPort");
                                                if (obj4 instanceof Number) {
                                                    number4 = (Number) obj4;
                                                } else {
                                                    number4 = null;
                                                }
                                                int iIntValue4 = number4 != null ? number4.intValue() : 0;
                                                obj5 = map.get("epoch");
                                                if (obj5 instanceof String) {
                                                    str = (String) obj5;
                                                } else {
                                                    str = null;
                                                }
                                                if (str == null) {
                                                    str2 = "";
                                                } else {
                                                    str2 = str;
                                                }
                                                h1 = new H1(d3, jLongValue, jLongValue2, jLongValue3, str5, jLongValue4, iIntValue4, str2);
                                            } else {
                                                h1 = null;
                                            }
                                            break;
                                        default:
                                            h1 = null;
                                            break;
                                    }
                                } else {
                                    h1 = null;
                                }
                            } else {
                                h1 = null;
                            }
                        }
                        if (h1 == null) {
                            return;
                        }
                        p۰۸۷z.s sVar = J1.f۳۵۱۲b;
                        sVar.getClass();
                        HashMap map2 = (HashMap) sVar.f۱۲۳۰۵i;
                        String str11 = h1.f۳۴۹۳e;
                        C۰۳۱۴v r6 = (C۰۳۱۴v) map2.get(str11);
                        long j3 = h1.f۳۴۹۴f;
                        String str12 = h1.f۳۴۹۶h;
                        if (r6 == null || !p۰۴۵m2.j.a(r6.f۳۹۵۱a, str12)) {
                            p۰۴۵m2.j.f(str12, "epoch");
                            C۰۳۱۴v r7 = new C۰۳۱۴v();
                            r7.f۳۹۵۱a = str12;
                            r7.f۳۹۵۲b = j3;
                            map2.put(str11, r7);
                        } else if (j3 <= r6.f۳۹۵۲b) {
                            return;
                        } else {
                            r6.f۳۹۵۲b = j3;
                        }
                        D d4 = h1.f۳۴۸۹a;
                        if ((d4 instanceof A) || (d4 instanceof C۰۳۲۳z)) {
                            sVar.f۱۲۳۰۶j = str11;
                        } else {
                            if (!p۰۴۵m2.j.a(d4, b3) && !(d4 instanceof C)) {
                                throw new B1.c();
                            }
                            String str13 = (String) sVar.f۱۲۳۰۶j;
                            if (str13 != null && !str13.equals(str11)) {
                                return;
                            } else {
                                sVar.f۱۲۳۰۶j = null;
                            }
                        }
                        p۰۴۱l2.c cVar2 = E.f۳۴۳۵a;
                        D d5 = h1.f۳۴۸۹a;
                        long j4 = h1.f۳۴۹۰b;
                        long j5 = h1.f۳۴۹۱c;
                        long j6 = h1.f۳۴۹۲d;
                        int i3 = h1.f۳۴۹۵g;
                        try {
                            objS2 = K.valueOf(h1.f۳۴۹۳e);
                            break;
                        } catch (Throwable th2) {
                            objS2 = Y0.d.s(th2);
                        }
                        if (objS2 instanceof Y1.i) {
                            objS2 = null;
                        }
                        K k3 = (K) objS2;
                        p۰۴۵m2.j.f(d5, "state");
                        E.f۳۴۴۳i = j6;
                        E.f۳۴۴۴j = i3;
                        if (k3 != null) {
                            E.f۳۴۴۸n = k3;
                        }
                        if ((d5 instanceof B) || (d5 instanceof C)) {
                            E.f۳۴۴۸n = null;
                        }
                        E.f۳۴۴۶l = System.currentTimeMillis();
                        p۰۹۰z2.V v3 = E.f۳۴۴۲h;
                        Y1.g gVar = new Y1.g(Long.valueOf(j4), Long.valueOf(j5));
                        v3.getClass();
                        v3.l(null, gVar);
                        p۰۹۰z2.V v4 = E.f۳۴۴۰f;
                        v4.getClass();
                        v4.l(null, d5);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
