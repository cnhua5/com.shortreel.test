package com.fasterxml.jackson.core;

/* loaded from: classes4.dex */
public class JsonProcessingException extends JacksonException {
    private static final long serialVersionUID = 123;
    protected O00ooO00oo _location;

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (message == null) {
            message = "N/A";
        }
        O00ooO00oo o00ooO00ooM8032oOooOoOooO = m8032oOooOoOooO();
        String strMo8033oOooooOooo = mo8033oOooooOooo();
        if (o00ooO00ooM8032oOooOoOooO == null && strMo8033oOooooOooo == null) {
            return message;
        }
        StringBuilder sb = new StringBuilder(100);
        sb.append(message);
        if (strMo8033oOooooOooo != null) {
            sb.append(strMo8033oOooooOooo);
        }
        if (o00ooO00ooM8032oOooOoOooO != null) {
            sb.append('\n');
            sb.append(" at ");
            sb.append(o00ooO00ooM8032oOooOoOooO.toString());
        }
        return sb.toString();
    }

    /* renamed from: oOooOęoOooOၑę */
    public O00ooO00oo m8032oOooOoOooO() {
        return this._location;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public String mo8033oOooooOooo() {
        return null;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return getClass().getName() + ": " + getMessage();
    }
}
