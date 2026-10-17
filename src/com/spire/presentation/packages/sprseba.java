/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprnuba
 *  com.spire.presentation.packages.sprwtba
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprnuba;
import com.spire.presentation.packages.sprwtba;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprseba
extends recovery.build.EnumBase<sprseba> {
    private static final /* synthetic */ sprseba[] spr_u2019_;
    public static final /* enum */ sprseba spr_u00B6_;
    public static final /* enum */ sprseba spr_u201C_;
    private int spr_u2018_;
    public static final /* enum */ sprseba spr_u2020_;
    public static final /* enum */ sprseba spr_u2026_;
    private String spr_u203C_;
    public static final /* enum */ sprseba spr_u201D_;
    public static final /* enum */ sprseba spr_u2031_;

    public static sprseba[] values() {
        return (sprseba[])spr_u2019_.clone();
    }

    private sprseba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2018_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }

    public static sprseba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprseba.class, name);
    }

    static {
        spr_u2020_ = new sprseba(sprwtba.spr_u2156__u201C_("\u001dw\u0007"), 0, sprnuba.spr_u2156__u201C_(":/\u0000"), 0);
        spr_u00B6_ = new sprseba(sprwtba.spr_u2156__u201C_("h\u0006j\u001eu\u0016|\u0000l\u0010g\u000fw\u0016v\u000b"), 1, sprnuba.spr_u2156__u201C_("\u0010\u00012\u0019-\u0011$'\u0014\u0017\u001f(/\u0011.\f"), 1);
        spr_u2026_ = new sprseba(sprwtba.spr_u2156__u201C_("h\u0006j\u001eu\u0016|\u0000l\u0010g\u0012y\u0007"), 2, sprnuba.spr_u2156__u201C_("\u0010\u00012\u0019-\u0011$'\u0014\u0017\u001f5!\u0000"), 2);
        spr_u201D_ = new sprseba(sprwtba.spr_u2156__u201C_("{\u0006t\u0016v\u001b}\r"), 3, sprnuba.spr_u2156__u201C_("\u0003\u0001,\u0011.\u001c%\n"), 3);
        spr_u2031_ = new sprseba(sprwtba.spr_u2156__u201C_("\u001cw\u0011}\u0000l\u0010g\u000fw\u0016v\u000b"), 4, sprnuba.spr_u2156__u201C_(";/\u0016%'\u0014\u0017\u001f(/\u0011.\f"), 4);
        spr_u201C_ = new sprseba(sprwtba.spr_u2156__u201C_("\u001cw\u0011}\u0000l\u0010g\u0012y\u0007"), 5, sprnuba.spr_u2156__u201C_(";/\u0016%'\u0014\u0017\u001f5!\u0000"), 5);
        sprseba[] sprsebaArray = new sprseba[6];
        sprsebaArray[0] = spr_u2020_;
        sprsebaArray[1] = spr_u00B6_;
        sprsebaArray[2] = spr_u2026_;
        sprsebaArray[3] = spr_u201D_;
        sprsebaArray[4] = spr_u2031_;
        sprsebaArray[5] = spr_u201C_;
        spr_u2019_ = sprsebaArray;
    }
}

