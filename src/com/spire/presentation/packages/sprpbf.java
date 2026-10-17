package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class sprpbf implements AlgorithmParameterSpec {
   private sprpbf(sprnxf value) {
      this.spr_u2018_ = value.spr_u232D__uFEFF__u2014_();
   }

   public static final sprpbf spr_u2122_ = new sprpbf(sprnxf.spr_u2026_);
   public static final sprpbf spr_u2021_ = new sprpbf(sprnxf.spr_u2018_);
   public static final sprpbf spr_u2022_ = new sprpbf(sprnxf.spr_u2022_);
   public static final sprpbf spr_u00AE_ = new sprpbf(sprnxf.spr_u203C_);
   public static final sprpbf spr_u00A9_ = new sprpbf(sprnxf.spr_u2031_);
   public static final sprpbf spr_u2019_ = new sprpbf(sprnxf.spr_u00A9_);
   public static final sprpbf spr_u00B6_ = new sprpbf(sprnxf.spr_u2020_);
   public static final sprpbf spr_u201C_ = new sprpbf(sprnxf.spr_u2021_);
   private final String spr_u2018_;
   public static final sprpbf spr_u2020_ = new sprpbf(sprnxf.spr_u201D_);
   private static Map spr_u2026_ = new HashMap();
   public static final sprpbf spr_u203C_ = new sprpbf(sprnxf.spr_u00AE_);
   public static final sprpbf spr_u201D_ = new sprpbf(sprnxf.spr_u00B6_);
   public static final sprpbf spr_u2031_ = new sprpbf(sprnxf.spr_u2122_);

   static {
      spr_u2026_.put(spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019'\n \u0000-\u0005\u007f\u000f="), spr_u2021_);
      spr_u2026_.put(sprpgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("bTqS{^~\fgO"), spr_u203C_);
      spr_u2026_.put(spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019'\n \u0000-\u0005}\u000f="), spr_u201D_);
      spr_u2026_.put(sprpgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("bTqS{^~\u000egO"), spr_u201C_);
      spr_u2026_.put(spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019'\n \u0000-\u0005{\u000f="), spr_u2019_);
      spr_u2026_.put(sprpgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("bTqS{^~\bgO"), spr_u00A9_);
      spr_u2026_.put(spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\u0000-\u0007'\n}\u0005\u007f"), spr_u00B6_);
      spr_u2026_.put(sprpgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("M{^|Tq\u000e~\u000e"), spr_u2122_);
      spr_u2026_.put(spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\u0000-\u0007'\n}\u0005{"), spr_u2031_);
      spr_u2026_.put(sprpgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("bTqS{^~\ftH~Q"), spr_u2022_);
      spr_u2026_.put(spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019'\n \u0000-\u0005}\u000f;\u0005\""), spr_u00AE_);
      spr_u2026_.put(sprpgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("bTqS{^~\btH~Q"), spr_u2020_);
   }

   public static sprpbf spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      return (sprpbf)spr_u2026_.get(sprkoe.spr_u2578__u201D_/* $VF was: spr╸” */(s));
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2018_;
   }
}
