package I1;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: I1.p1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C۰۲۹۹p1 implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۳۸۸۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ JSONArray f۳۸۸۵i;

    public /* synthetic */ C۰۲۹۹p1(JSONArray jSONArray, int i3) {
        this.f۳۸۸۴h = i3;
        this.f۳۸۸۵i = jSONArray;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        Object objOpt;
        String strOptString;
        int i3 = this.f۳۸۸۴h;
        int iIntValue = ((Integer) obj).intValue();
        switch (i3) {
            case 0:
                return String.valueOf(this.f۳۸۸۵i.optInt(iIntValue));
            default:
                JSONObject jSONObjectOptJSONObject = this.f۳۸۸۵i.optJSONObject(iIntValue);
                String str = "";
                if (jSONObjectOptJSONObject == null || (objOpt = jSONObjectOptJSONObject.opt("code")) == null) {
                    objOpt = "";
                }
                if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("message")) != null) {
                    str = strOptString;
                }
                return p۰۷۱u2.g.d0(objOpt + " " + str).toString();
        }
    }
}
