package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprvmg {
      private sprvmg(String name, int strength, boolean variant) {
      this.spr_u00B6_ = name;
      this.spr_u2019_ = strength;
      this.spr_u2026_ = variant;
   }

   private final int spr_u2019_;
   private final String spr_u00B6_;
   public static final sprvmg spr_u201C_ = new sprvmg(spryio.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u001aO\u001aW\u001bJ\u0006NA"), 2, false);
   public static final sprvmg spr_u2018_ = new sprvmg(spryio.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u001aO\u001aW\u001bJ\u0006N@"), 3, false);
   public static final sprvmg spr_u2020_ = new sprvmg(sprtbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("M$E$]%@8D\u007f\u0004,L>"), 2, true);
   private final boolean spr_u2026_;
   public static final sprvmg spr_u203C_ = new sprvmg(sprtbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("M$E$]%@8D~\u0004,L>"), 3, true);
   public static final sprvmg spr_u201D_ = new sprvmg(sprtbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("M$E$]%@8Dx\u0004,L>"), 5, true);
   public static final sprvmg spr_u2031_ = new sprvmg(spryio.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u001aO\u001aW\u001bJ\u0006NF"), 5, false);

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u00B6_;
   }

   public sprvpg spr_u257A__u2247_/* $VF was: spr╺≇ */(SecureRandom securerandom) {
      return new sprvpg(this.spr_u2019_, securerandom, this.spr_u2026_);
   }
}
