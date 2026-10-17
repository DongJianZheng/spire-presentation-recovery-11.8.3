/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprawha
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprnfq
 *  com.spire.presentation.packages.sprpwp
 */
package com.spire.presentation.pdf.security;

import com.spire.presentation.packages.sprawha;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprnfq;
import com.spire.presentation.packages.sprpwp;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class PdfPermissionsFlags
extends recovery.build.EnumBase<PdfPermissionsFlags> {
    public static final /* enum */ PdfPermissionsFlags Edit_Annotations;
    public static final /* enum */ PdfPermissionsFlags Edit_Content;
    private int spr_u2026_;
    public static final /* enum */ PdfPermissionsFlags Default;
    public static final /* enum */ PdfPermissionsFlags Accessibility_Copy_Content;
    public static final /* enum */ PdfPermissionsFlags Full_Quality_Print;
    public static final /* enum */ PdfPermissionsFlags Copy_Content;
    public static final /* enum */ PdfPermissionsFlags Print;
    private static final /* synthetic */ PdfPermissionsFlags[] spr_u203C_;
    public static final /* enum */ PdfPermissionsFlags Assemble_Document;
    public static final /* enum */ PdfPermissionsFlags None;
    public static final /* enum */ PdfPermissionsFlags Fill_Fields;
    public static final int spr_u201D_ = 10;
    private String spr_u2031_;

    public static PdfPermissionsFlags valueOf(String name) {
        return recovery.build.EnumBase.valueOf(PdfPermissionsFlags.class, name);
    }

    private PdfPermissionsFlags(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u2026_ = value;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static String spr_u322E__u20DE__u252F_(PdfPermissionsFlags pdfPermissionsFlags) {
        switch (sprnfq.spr_u2031_[pdfPermissionsFlags.ordinal()]) {
            case 1: {
                return sprpwp.spr_u2156__u201C_("\u0001^!T");
            }
            case 2: {
                return "Default";
            }
            case 3: {
                return sprawha.spr_u2156__u201C_("bq[mF");
            }
            case 4: {
                return sprpwp.spr_u2156__u201C_("\nU&E\u0010r _;T!E");
            }
            case 5: {
                return sprawha.spr_u2156__u201C_("@]sK\\ql\\wWmF");
            }
            case 6: {
                return sprpwp.spr_u2156__u201C_("\nU&E\u0010p!_ E.E&^!B");
            }
            case 7: {
                return sprawha.spr_u2156__u201C_("tj^omE[f^gA");
            }
            case 8: {
                return sprpwp.spr_u2156__u201C_("\u000eR,T<B&S&]&E6n\f^?H\u0010r _;T!E");
            }
            case 9: {
                return sprawha.spr_u2156__u201C_("spAf_a^fmG]`GnWmF");
            }
            case 10: {
                return sprpwp.spr_u2156__u201C_("\tD#]\u0010`:P#X;H\u0010a=X!E");
            }
        }
        return sprawha.spr_u2156__u201C_("V\\h\\lEm\u0012SVebf@n[pAj]mAE^bUp\u0012uSoGf\u001c");
    }

    public static PdfPermissionsFlags spr_u3027__u2501_(Set<String> pdfPermissionsFlagsNames) {
        Iterator<String> a;
        int a2 = 0;
        Iterator<String> iterator = a = pdfPermissionsFlagsNames.iterator();
        while (iterator.hasNext()) {
            String a3 = a.next();
            a2 |= PdfPermissionsFlags.spr_u322B__u20E1__u222F_((String)a3).spr_u2026_;
            iterator = a;
        }
        return PdfPermissionsFlags.spr_u2591__u2530_(a2);
    }

    static {
        None = new PdfPermissionsFlags(sprpwp.spr_u2156__u201C_("\u0001^!T"), 0, sprawha.spr_u2156__u201C_("M]mW"), 0);
        Default = new PdfPermissionsFlags("Default", 1, "Default", 2876);
        Print = new PdfPermissionsFlags(sprpwp.spr_u2156__u201C_("a=X!E"), 2, sprawha.spr_u2156__u201C_("bq[mF"), 4);
        Edit_Content = new PdfPermissionsFlags(sprpwp.spr_u2156__u201C_("\nU&E\u0010r _;T!E"), 3, sprawha.spr_u2156__u201C_("FVjF\\ql\\wWmF"), 8);
        Copy_Content = new PdfPermissionsFlags(sprpwp.spr_u2156__u201C_("\f^?H\u0010r _;T!E"), 4, sprawha.spr_u2156__u201C_("@]sK\\ql\\wWmF"), 16);
        Edit_Annotations = new PdfPermissionsFlags(sprpwp.spr_u2156__u201C_("\nU&E\u0010p!_ E.E&^!B"), 5, sprawha.spr_u2156__u201C_("FVjF\\sm\\lFbFj]mA"), 32);
        Fill_Fields = new PdfPermissionsFlags(sprpwp.spr_u2156__u201C_("w&]#n\tX*]+B"), 6, sprawha.spr_u2156__u201C_("tj^omE[f^gA"), 256);
        Accessibility_Copy_Content = new PdfPermissionsFlags(sprpwp.spr_u2156__u201C_("\u000eR,T<B&S&]&E6n\f^?H\u0010r _;T!E"), 7, sprawha.spr_u2156__u201C_("BQ`WpAjPj^jFzm@]sK\\ql\\wWmF"), 512);
        Assemble_Document = new PdfPermissionsFlags(sprpwp.spr_u2156__u201C_("p<B*\\-]*n\u000b^,D\"T!E"), 8, sprawha.spr_u2156__u201C_("spAf_a^fmG]`GnWmF"), 1024);
        Full_Quality_Print = new PdfPermissionsFlags(sprpwp.spr_u2156__u201C_("\tD#]\u0010`:P#X;H\u0010a=X!E"), 9, sprawha.spr_u2156__u201C_("EGo^\\cvSo[wK\\bq[mF"), 2244);
        PdfPermissionsFlags[] pdfPermissionsFlagsArray = new PdfPermissionsFlags[10];
        pdfPermissionsFlagsArray[0] = None;
        pdfPermissionsFlagsArray[1] = Default;
        pdfPermissionsFlagsArray[2] = Print;
        pdfPermissionsFlagsArray[3] = Edit_Content;
        pdfPermissionsFlagsArray[4] = Copy_Content;
        pdfPermissionsFlagsArray[5] = Edit_Annotations;
        pdfPermissionsFlagsArray[6] = Fill_Fields;
        pdfPermissionsFlagsArray[7] = Accessibility_Copy_Content;
        pdfPermissionsFlagsArray[8] = Assemble_Document;
        pdfPermissionsFlagsArray[9] = Full_Quality_Print;
        spr_u203C_ = pdfPermissionsFlagsArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static String spr_u246B__u252F_(PdfPermissionsFlags pdfPermissionsFlags) {
        switch (sprnfq.spr_u2031_[pdfPermissionsFlags.ordinal()]) {
            case 1: {
                return sprpwp.spr_u2156__u201C_("\u0001^!T");
            }
            case 2: {
                return "Default";
            }
            case 3: {
                return sprawha.spr_u2156__u201C_("bq[mF");
            }
            case 4: {
                return sprpwp.spr_u2156__u201C_("t+X;r _;T!E");
            }
            case 5: {
                return sprawha.spr_u2156__u201C_("qlBzql\\wWmF");
            }
            case 6: {
                return sprpwp.spr_u2156__u201C_("t+X;p!_ E.E&^!B");
            }
            case 7: {
                return sprawha.spr_u2156__u201C_("E[o^E[f^gA");
            }
            case 8: {
                return sprpwp.spr_u2156__u201C_("\u000eR,T<B&S&]&E6r A6r _;T!E");
            }
            case 9: {
                return sprawha.spr_u2156__u201C_("BApWnPoWG]`GnWmF");
            }
            case 10: {
                return sprpwp.spr_u2156__u201C_("\tD#]\u001eD.]&E6a=X!E");
            }
        }
        return sprawha.spr_u2156__u201C_("V\\h\\lEm\u0012SVebf@n[pAj]mAE^bUp\u0012uSoGf\u001c");
    }

    public static PdfPermissionsFlags[] spr_u2551__u00AC_() {
        PdfPermissionsFlags[] pdfPermissionsFlagsArray = new PdfPermissionsFlags[10];
        pdfPermissionsFlagsArray[0] = None;
        pdfPermissionsFlagsArray[1] = Default;
        pdfPermissionsFlagsArray[2] = Print;
        pdfPermissionsFlagsArray[3] = Edit_Content;
        pdfPermissionsFlagsArray[4] = Copy_Content;
        pdfPermissionsFlagsArray[5] = Edit_Annotations;
        pdfPermissionsFlagsArray[6] = Fill_Fields;
        pdfPermissionsFlagsArray[7] = Accessibility_Copy_Content;
        pdfPermissionsFlagsArray[8] = Assemble_Document;
        pdfPermissionsFlagsArray[9] = Full_Quality_Print;
        return pdfPermissionsFlagsArray;
    }

    public int getValue() {
        return this.spr_u2026_;
    }

    public static PdfPermissionsFlags spr_u322B__u20E1__u222F_(String pdfPermissionsFlagsName) {
        if (sprpwp.spr_u2156__u201C_("\u0001^!T").equals(pdfPermissionsFlagsName)) {
            return None;
        }
        if ("Default".equals(pdfPermissionsFlagsName)) {
            return Default;
        }
        if (sprawha.spr_u2156__u201C_("bq[mF").equals(pdfPermissionsFlagsName)) {
            return Print;
        }
        if (sprpwp.spr_u2156__u201C_("\nU&E\u0010r _;T!E").equals(pdfPermissionsFlagsName)) {
            return Edit_Content;
        }
        if (sprawha.spr_u2156__u201C_("@]sK\\ql\\wWmF").equals(pdfPermissionsFlagsName)) {
            return Copy_Content;
        }
        if (sprpwp.spr_u2156__u201C_("\nU&E\u0010p!_ E.E&^!B").equals(pdfPermissionsFlagsName)) {
            return Edit_Annotations;
        }
        if (sprawha.spr_u2156__u201C_("tj^omE[f^gA").equals(pdfPermissionsFlagsName)) {
            return Fill_Fields;
        }
        if (sprpwp.spr_u2156__u201C_("\u000eR,T<B&S&]&E6n\f^?H\u0010r _;T!E").equals(pdfPermissionsFlagsName)) {
            return Accessibility_Copy_Content;
        }
        if (sprawha.spr_u2156__u201C_("spAf_a^fmG]`GnWmF").equals(pdfPermissionsFlagsName)) {
            return Assemble_Document;
        }
        if (sprpwp.spr_u2156__u201C_("\tD#]\u0010`:P#X;H\u0010a=X!E").equals(pdfPermissionsFlagsName)) {
            return Full_Quality_Print;
        }
        throw new IllegalArgumentException(sprawha.spr_u2156__u201C_("gmYm]t\\#bgTSWq_jAp[l\\ptoSdA#\\b_f\u001c"));
    }

    public static PdfPermissionsFlags[] values() {
        return (PdfPermissionsFlags[])spr_u203C_.clone();
    }

    public static PdfPermissionsFlags spr_u2591__u2530_(int value) {
        int a;
        PdfPermissionsFlags[] a2 = PdfPermissionsFlags.spr_u2551__u00AC_();
        int n = a = 0;
        while (n < a2.length) {
            if (value == a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(new StringBuilder().insert(0, sprpwp.spr_u2156__u201C_("\u007f \u0011'P9ToE'X<\u00119P#D*\u0011")).append(value).toString());
    }

    public static Set<String> spr_u2581__u252F_(PdfPermissionsFlags pdfPermissionsFlags) {
        HashSet<String> a = new HashSet<String>();
        if ((None.getValue() & pdfPermissionsFlags.getValue()) == None.getValue()) {
            a.add(sprawha.spr_u2156__u201C_("M]mW"));
        }
        if ((Default.getValue() & pdfPermissionsFlags.getValue()) == Default.getValue()) {
            a.add("Default");
        }
        if ((Print.getValue() & pdfPermissionsFlags.getValue()) == Print.getValue()) {
            a.add(sprpwp.spr_u2156__u201C_("a=X!E"));
        }
        if ((Edit_Content.getValue() & pdfPermissionsFlags.getValue()) == Edit_Content.getValue()) {
            a.add(sprawha.spr_u2156__u201C_("FVjF\\ql\\wWmF"));
        }
        if ((Copy_Content.getValue() & pdfPermissionsFlags.getValue()) == Copy_Content.getValue()) {
            a.add(sprpwp.spr_u2156__u201C_("\f^?H\u0010r _;T!E"));
        }
        if ((Edit_Annotations.getValue() & pdfPermissionsFlags.getValue()) == Edit_Annotations.getValue()) {
            a.add(sprawha.spr_u2156__u201C_("FVjF\\sm\\lFbFj]mA"));
        }
        if ((Fill_Fields.getValue() & pdfPermissionsFlags.getValue()) == Fill_Fields.getValue()) {
            a.add(sprpwp.spr_u2156__u201C_("w&]#n\tX*]+B"));
        }
        if ((Accessibility_Copy_Content.getValue() & pdfPermissionsFlags.getValue()) == Accessibility_Copy_Content.getValue()) {
            a.add(sprawha.spr_u2156__u201C_("BQ`WpAjPj^jFzm@]sK\\ql\\wWmF"));
        }
        if ((Assemble_Document.getValue() & pdfPermissionsFlags.getValue()) == Assemble_Document.getValue()) {
            a.add(sprpwp.spr_u2156__u201C_("p<B*\\-]*n\u000b^,D\"T!E"));
        }
        if ((Full_Quality_Print.getValue() & pdfPermissionsFlags.getValue()) == Full_Quality_Print.getValue()) {
            a.add(sprawha.spr_u2156__u201C_("EGo^\\cvSo[wK\\bq[mF"));
        }
        return a;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }
}

