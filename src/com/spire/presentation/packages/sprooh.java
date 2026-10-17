/*
 * Decompiled with CFR 0.152.
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprbd;
import com.spire.presentation.packages.sprnbm;
import com.spire.presentation.packages.sprtw;
import com.spire.presentation.packages.spruu;
import java.security.cert.TrustAnchor;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;
import javax.security.auth.x500.X500Principal;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class sprooh {
    public static sprnbm spr_u2594__u233C_(X509Certificate arg0) {
        if (arg0 instanceof sprtw) {
            return sprooh.spr_u25A7__u233E_(((sprtw)arg0).spr_u203B__u00AC_());
        }
        return sprooh.spr_u224B__u2326_(sprooh.spr_u233E__u233E_(arg0).getIssuerX500Principal());
    }

    private static /* synthetic */ X509CRL spr_u3028__u233E_(X509CRL arg0) {
        if (null == arg0) {
            throw new IllegalStateException();
        }
        return arg0;
    }

    private static /* synthetic */ byte[] spr_u2121__u233C_(byte[] arg0) {
        if (null == arg0) {
            throw new IllegalStateException();
        }
        return arg0;
    }

    public static sprnbm spr_u2449__u201C_(X509Certificate arg0) {
        if (arg0 instanceof sprtw) {
            return sprooh.spr_u25A7__u233E_(((sprtw)arg0).spr_u232C__u2013_());
        }
        return sprooh.spr_u224B__u2326_(sprooh.spr_u233E__u233E_(arg0).getSubjectX500Principal());
    }

    public static sprnbm spr_u250F__u233E_(spruu arg0, X500Principal arg1) {
        return sprooh.spr_u25A7__u233E_(sprnbm.spr_u2531__u2500_((spruu)arg0, (Object)sprooh.spr_u2121__u233C_(sprooh.spr_u2022__u233E_(arg1).getEncoded())));
    }

    public static sprnbm spr_u2535__u201C_(Object arg0) {
        if (arg0 instanceof X509Certificate) {
            return sprooh.spr_u2594__u233C_((X509Certificate)arg0);
        }
        return sprooh.spr_u224B__u2326_((X500Principal)((sprbd)arg0).spr_u2022_().spr_u2021__u201D_()[0]);
    }

    private static /* synthetic */ TrustAnchor spr_u2555__u233C_(TrustAnchor arg0) {
        if (null == arg0) {
            throw new IllegalStateException();
        }
        return arg0;
    }

    private static /* synthetic */ X509Certificate spr_u233E__u233E_(X509Certificate arg0) {
        if (null == arg0) {
            throw new IllegalStateException();
        }
        return arg0;
    }

    public static sprnbm spr_u2550__u201C_(X509CRL arg0) {
        return sprooh.spr_u224B__u2326_(sprooh.spr_u3028__u233E_(arg0).getIssuerX500Principal());
    }

    public static sprnbm spr_u224B__u2326_(X500Principal arg0) {
        return sprooh.spr_u25A7__u233E_(sprnbm.spr_u2531__u201C_((Object)sprooh.spr_u2121__u233C_(sprooh.spr_u2022__u233E_(arg0).getEncoded())));
    }

    private static /* synthetic */ X500Principal spr_u2022__u233E_(X500Principal arg0) {
        if (null == arg0) {
            throw new IllegalStateException();
        }
        return arg0;
    }

    public static sprnbm spr_u2585__u233E_(TrustAnchor arg0) {
        return sprooh.spr_u224B__u2326_(sprooh.spr_u2555__u233C_(arg0).getCA());
    }

    private static /* synthetic */ sprnbm spr_u25A7__u233E_(sprnbm arg0) {
        if (null == arg0) {
            throw new IllegalStateException();
        }
        return arg0;
    }
}

