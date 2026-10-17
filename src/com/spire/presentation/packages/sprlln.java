/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprjvo
 *  com.spire.presentation.packages.sprjzo
 *  com.spire.presentation.packages.sproqn
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprjvo;
import com.spire.presentation.packages.sprjzo;
import com.spire.presentation.packages.sproqn;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprlln
extends recovery.build.EnumBase<sprlln> {
    public static final /* enum */ sprlln spr_u2046_;
    public static final /* enum */ sprlln spr_u2122_;
    public static final /* enum */ sprlln spr_u2021_;
    public static final /* enum */ sprlln spr_u2022_;
    public static final /* enum */ sprlln spr_u00AE_;
    public static final /* enum */ sprlln spr_u00A9_;
    public static final /* enum */ sprlln spr_u2019_;
    private int spr_u00B6_;
    private static final /* synthetic */ sprlln[] spr_u201C_;
    private String spr_u2018_;
    public static final int spr_u2020_ = 11;
    public static final /* enum */ sprlln spr_u2026_;
    public static final /* enum */ sprlln spr_u203C_;
    public static final /* enum */ sprlln spr_u201D_;
    public static final /* enum */ sprlln spr_u2031_;

    private sprlln(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u00B6_ = value;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static String spr_u203C__u2506_(sprlln arg0) {
        switch (sproqn.spr_u2031_[arg0.ordinal()]) {
            case 1: {
                return sprjvo.spr_u2156__u201C_("=#\u0003#\u0007:\u0006");
            }
            case 2: {
                return sprjzo.spr_u2156__u201C_("{\u0004V\u0007\\\nW");
            }
            case 3: {
                return "Choice";
            }
            case 4: {
                return sprjvo.spr_u2156__u201C_("\u000e\u001d?\u001a(\u0006.\u0011");
            }
            case 5: {
                return sprjzo.spr_u2156__u201C_("/X\u001f\\?P\u0006\\");
            }
            case 6: {
                return sprjvo.spr_u2156__u201C_("\u0001\u0007\"\u00038\u0018");
            }
            case 7: {
                return sprjzo.spr_u2156__u201C_("%V\u001f\\");
            }
            case 8: {
                return sprjvo.spr_u2156__u201C_("\u0003\u001d \n(\u001a");
            }
            case 9: {
                return "Text";
            }
            case 10: {
                return "Url";
            }
            case 11: {
                return "User";
            }
        }
        return sprjzo.spr_u2156__u201C_("l\u0005R\u0005V\u001cWKt\u000eM\ni\u0019V\u001b\\\u0019M\u0012m\u0012I\u000e\u0019\u001dX\u0007L\u000e\u0017");
    }

    public int spr_u2540_() {
        return this.spr_u00B6_;
    }

    public static sprlln spr_u322B__u20E1__u222F_(String arg0) {
        if (sprjvo.spr_u2156__u201C_("=#\u0003#\u0007:\u0006").equals(arg0)) {
            return spr_u2019_;
        }
        if (sprjzo.spr_u2156__u201C_("{\u0004V\u0007\\\nW").equals(arg0)) {
            return spr_u2021_;
        }
        if ("Choice".equals(arg0)) {
            return spr_u2122_;
        }
        if (sprjvo.spr_u2156__u201C_("\u000e\u001d?\u001a(\u0006.\u0011").equals(arg0)) {
            return spr_u201D_;
        }
        if (sprjzo.spr_u2156__u201C_("/X\u001f\\?P\u0006\\").equals(arg0)) {
            return spr_u00AE_;
        }
        if (sprjvo.spr_u2156__u201C_("\u0001\u0007\"\u00038\u0018").equals(arg0)) {
            return spr_u00A9_;
        }
        if (sprjzo.spr_u2156__u201C_("%V\u001f\\").equals(arg0)) {
            return spr_u203C_;
        }
        if (sprjvo.spr_u2156__u201C_("\u0003\u001d \n(\u001a").equals(arg0)) {
            return spr_u2046_;
        }
        if ("Text".equals(arg0)) {
            return spr_u2026_;
        }
        if ("Url".equals(arg0)) {
            return spr_u2022_;
        }
        if ("User".equals(arg0)) {
            return spr_u2031_;
        }
        throw new IllegalArgumentException(sprjzo.spr_u2156__u201C_(">W\u0000W\u0004N\u0005\u0019&\\\u001fX;K\u0004I\u000eK\u001f@?@\u001b\\KW\nT\u000e\u0017"));
    }

    static {
        spr_u2019_ = new sprlln(sprjvo.spr_u2156__u201C_("=#\u0003#\u0007:\u0006"), 0, sprjzo.spr_u2156__u201C_("l\u0005R\u0005V\u001cW"), 0);
        spr_u2021_ = new sprlln(sprjvo.spr_u2156__u201C_("*\"\u0007!\r,\u0006"), 1, sprjzo.spr_u2156__u201C_("{\u0004V\u0007\\\nW"), 1);
        spr_u2122_ = new sprlln("Choice", 2, "Choice", 2);
        spr_u201D_ = new sprlln(sprjvo.spr_u2156__u201C_("\u000e\u001d?\u001a(\u0006.\u0011"), 3, sprjzo.spr_u2156__u201C_("(L\u0019K\u000eW\b@"), 5);
        spr_u00AE_ = new sprlln(sprjvo.spr_u2156__u201C_("\t\t9\r\u0019\u0001 \r"), 4, sprjzo.spr_u2156__u201C_("/X\u001f\\?P\u0006\\"), 6);
        spr_u00A9_ = new sprlln(sprjvo.spr_u2156__u201C_("\u0001\u0007\"\u00038\u0018"), 5, sprjzo.spr_u2156__u201C_("'V\u0004R\u001eI"), 10);
        spr_u203C_ = new sprlln(sprjvo.spr_u2156__u201C_("\u0003\u00079\r"), 6, sprjzo.spr_u2156__u201C_("%V\u001f\\"), 14);
        spr_u2046_ = new sprlln(sprjvo.spr_u2156__u201C_("\u0003\u001d \n(\u001a"), 7, sprjzo.spr_u2156__u201C_("%L\u0006[\u000eK"), 15);
        spr_u2026_ = new sprlln("Text", 8, "Text", 16);
        spr_u2022_ = new sprlln("Url", 9, "Url", 17);
        spr_u2031_ = new sprlln("User", 10, "User", 18);
        sprlln[] sprllnArray = new sprlln[11];
        sprllnArray[0] = spr_u2019_;
        sprllnArray[1] = spr_u2021_;
        sprllnArray[2] = spr_u2122_;
        sprllnArray[3] = spr_u201D_;
        sprllnArray[4] = spr_u00AE_;
        sprllnArray[5] = spr_u00A9_;
        sprllnArray[6] = spr_u203C_;
        sprllnArray[7] = spr_u2046_;
        sprllnArray[8] = spr_u2026_;
        sprllnArray[9] = spr_u2022_;
        sprllnArray[10] = spr_u2031_;
        spr_u201C_ = sprllnArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static String spr_u215F__u2505_(sprlln arg0) {
        switch (sproqn.spr_u2031_[arg0.ordinal()]) {
            case 1: {
                return sprjvo.spr_u2156__u201C_("=#\u0003#\u0007:\u0006");
            }
            case 2: {
                return sprjzo.spr_u2156__u201C_("{\u0004V\u0007\\\nW");
            }
            case 3: {
                return "Choice";
            }
            case 4: {
                return sprjvo.spr_u2156__u201C_("\u000e\u001d?\u001a(\u0006.\u0011");
            }
            case 5: {
                return sprjzo.spr_u2156__u201C_("/X\u001f\\?P\u0006\\");
            }
            case 6: {
                return sprjvo.spr_u2156__u201C_("\u0001\u0007\"\u00038\u0018");
            }
            case 7: {
                return sprjzo.spr_u2156__u201C_("%V\u001f\\");
            }
            case 8: {
                return sprjvo.spr_u2156__u201C_("\u0003\u001d \n(\u001a");
            }
            case 9: {
                return "Text";
            }
            case 10: {
                return "Url";
            }
            case 11: {
                return "User";
            }
        }
        return sprjzo.spr_u2156__u201C_("l\u0005R\u0005V\u001cWKt\u000eM\ni\u0019V\u001b\\\u0019M\u0012m\u0012I\u000e\u0019\u001dX\u0007L\u000e\u0017");
    }

    public static sprlln[] values() {
        return (sprlln[])spr_u201C_.clone();
    }

    public static sprlln valueOf(String arg0) {
        return recovery.build.EnumBase.valueOf(sprlln.class, arg0);
    }

    public static sprlln[] spr_u2551__u00AC_() {
        sprlln[] sprllnArray = new sprlln[11];
        sprllnArray[0] = spr_u2019_;
        sprllnArray[1] = spr_u2021_;
        sprllnArray[2] = spr_u2122_;
        sprllnArray[3] = spr_u201D_;
        sprllnArray[4] = spr_u00AE_;
        sprllnArray[5] = spr_u00A9_;
        sprllnArray[6] = spr_u203C_;
        sprllnArray[7] = spr_u2046_;
        sprllnArray[8] = spr_u2026_;
        sprllnArray[9] = spr_u2022_;
        sprllnArray[10] = spr_u2031_;
        return sprllnArray;
    }

    public static sprlln spr_u25A2__u2506_(int arg0) {
        int n;
        sprlln[] sprllnArray = sprlln.spr_u2551__u00AC_();
        int n2 = n = 0;
        while (n2 < sprllnArray.length) {
            if (arg0 == sprllnArray[n].spr_u2540_()) {
                return sprllnArray[n];
            }
            n2 = ++n;
        }
        throw new sprdmia(new StringBuilder().insert(0, sprjvo.spr_u2156__u201C_("&\"H%\t;\rm\u001c%\u0001>H;\t!\u001d(H")).append(arg0).toString());
    }
}

