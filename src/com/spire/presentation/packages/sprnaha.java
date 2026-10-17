package com.spire.presentation.packages;

public abstract class sprnaha extends sprxxga {
   private int spr_u201D_;
   private sprdsa spr_u2031_;

   public int spr_u201C__u21A0__uFEFF__u2014_/* $VF was: spr“↠﻿— */() {
      if (this.spr_u2328__u21A0__uFEFF__u2014_/* $VF was: spr⌨↠﻿— */()) {
         int i;
         return (i = this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - this.spr_u257A__u2518_/* $VF was: spr╺┘ */() + 1) < 1 ? 1 : i;
      } else {
         return this.spr_u257A__u2518_/* $VF was: spr╺┘ */();
      }
   }

   public sprdsa spr_u2440__u2030__uFEFF__u2014_/* $VF was: spr⑀‰﻿— */() {
      return this.spr_u2031_;
   }

   public void spr_u2155__u21A1__uFEFF__u2014_/* $VF was: spr⅕↡﻿— */(sprdsa sprdsa) {
      this.spr_u2031_ = sprdsa;
   }

   public sprnaha(sprnaha sprnaha) {
      this.spr_u2031_ = sprnaha.spr_u2031_;
      this.spr_u201D_ = sprnaha.spr_u201D_;
   }

   @Override
   public boolean spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      if (!this.spr_u251C__u21A1__uFEFF__u2014_/* $VF was: spr├↡﻿— */()) {
         return false;
      }

      this.spr_u201D_++;
      return true;
   }

   @Override
   public int spr_u257A__u2518_/* $VF was: spr╺┘ */() {
      return this.spr_u201D_;
   }

   public sprzzga spr_u2529__u21A1__uFEFF__u2014_/* $VF was: spr┩↡﻿— */() {
      sprxxga sprxxga;
      return (sprxxga = this.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */()).spr_u258A__u00AC_/* $VF was: spr▊¬ */() ? sprxxga.spr_u2102__u2511_/* $VF was: sprℂ┑ */() : null;
   }

   public sprnaha(sprdsa sprdsa) {
      this.spr_u2031_ = sprdsa;
   }

   @Override
   public String toString() {
      if (this.spr_u2102__u2511_/* $VF was: sprℂ┑ */() != null) {
         Object[] aobject = new Object[7];
         boolean flag = true;
         aobject[0] = sprjeq.spr_u253B__u252F_/* $VF was: spr┻┯ */(sprraha.class, this.spr_u2102__u2511_/* $VF was: sprℂ┑ */().spr_u2586__u2122_/* $VF was: spr▆™ */());
         aobject[1] = "[";
         aobject[2] = this.spr_u257A__u2518_/* $VF was: spr╺┘ */();
         aobject[3] = sprcnx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011eve");
         aobject[4] = this.spr_u2102__u2511_/* $VF was: sprℂ┑ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
         aobject[5] = sprjlp.spr_u2156__u201C_/* $VF was: spr⅖“ */("~j~");
         aobject[6] = this.spr_u2102__u2511_/* $VF was: sprℂ┑ */().spr_u2540_/* $VF was: spr╀ */();
         return sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject);
      } else {
         Object[] aobject1 = new Object[4];
         boolean flag1 = true;
         aobject1[0] = sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(this).toString();
         aobject1[1] = "[";
         aobject1[2] = this.spr_u257A__u2518_/* $VF was: spr╺┘ */();
         aobject1[3] = "]";
         return sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject1);
      }
   }

   public void spr_u252A__u2508_/* $VF was: spr┪┈ */(int i) {
      this.spr_u201D_ = i;
   }

   public boolean spr_u2328__u21A0__uFEFF__u2014_/* $VF was: spr⌨↠﻿— */() {
      return false;
   }

   public abstract boolean spr_u251C__u21A1__uFEFF__u2014_/* $VF was: spr├↡﻿— */();
}
