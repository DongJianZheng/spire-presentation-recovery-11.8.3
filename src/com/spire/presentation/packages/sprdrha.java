package com.spire.presentation.packages;

public final class sprdrha extends sprvzha {
   public static final String spr_u203C_ = null;
   public static final String spr_u201D_ = "1.3.6.1.4.1.311.88.2.1";
   private String spr_u2031_;

   public sprdrha(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja(sprfvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("'`!a&k&J-m7c'`6@#c'"));
      }

      spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this, sprxaia.class).spr_u2590__u222C__uFEFF__u2014_/* $VF was: spr▐∬﻿— */(new spravha("1.3.6.1.4.1.311.88.2.1", spr_u203C_));
      this.spr_u2535__u2584_/* $VF was: spr┵▄ */(abyte);
      this.spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(abyte);
   }

   public String spr_u250B__u00AE__uFEFF__u2014_/* $VF was: spr┋®﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2516__u222C__uFEFF__u2014_/* $VF was: spr┖∬﻿— */(sprxaia sprxaia) {
      super.spr_u2516__u222C__uFEFF__u2014_/* $VF was: spr┖∬﻿— */(sprxaia);
      this.spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(this.spr_u2556__u00A9_/* $VF was: spr╖© */());
   }

   public sprdrha() {
      spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this, sprxaia.class).spr_u2590__u222C__uFEFF__u2014_/* $VF was: spr▐∬﻿— */(new spravha("1.3.6.1.4.1.311.88.2.1", spr_u203C_));
   }

   public void spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(byte[] abyte) {
      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[0], 6) == 4) {
         byte[] abyte1;
         int i = (abyte1 = new sprosda(abyte).spr_u2540_/* $VF was: spr╀ */()).length;
         if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte1[i - 2], 6) == 0) {
            i -= 2;
         }

         this.spr_u2031_ = sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */().spr_u252C__u215B_/* $VF was: spr┬⅛ */(abyte1, 0, i);
      }
   }

   public sprdrha(String s) {
      if (s == null) {
         throw new sprkyja(sprzcf.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u000eP\u0014^\u0004]\u0015}\u0000^\u0004"));
      }

      spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this, sprxaia.class).spr_u2590__u222C__uFEFF__u2014_/* $VF was: spr▐∬﻿— */(new spravha("1.3.6.1.4.1.311.88.2.1", spr_u203C_));
      this.spr_u2031_ = s;
      this.spr_u2535__u2584_/* $VF was: spr┵▄ */(this.spr_u25D0__u2510_/* $VF was: spr◐┐ */());
   }

   public byte[] spr_u25D0__u2510_/* $VF was: spr◐┐ */() {
      sprszca sprszca = com.spire.presentation.packages.sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */();
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = this.spr_u2031_;
      aobject[1] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */('\u0000');
      return new sprosda((byte)4, sprszca.spr_u2557__u2513_/* $VF was: spr╗┓ */(sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject))).spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }
}
