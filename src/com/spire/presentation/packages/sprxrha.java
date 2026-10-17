package com.spire.presentation.packages;

public final class sprxrha extends sprvzha {
   public static final String spr_u203C_ = "1.3.6.1.4.1.311.88.2.2";
   private String spr_u201D_;
   public static final String spr_u2031_ = null;

   public byte[] spr_u25D0__u2510_/* $VF was: spr◐┐ */() {
      sprszca sprszca = com.spire.presentation.packages.sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */();
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = this.spr_u201D_;
      aobject[1] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */('\u0000');
      return new sprosda((byte)4, sprszca.spr_u2557__u2513_/* $VF was: spr╗┓ */(sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject))).spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }

   public sprxrha() {
      spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this, sprxaia.class).spr_u2590__u222C__uFEFF__u2014_/* $VF was: spr▐∬﻿— */(new spravha("1.3.6.1.4.1.311.88.2.2", spr_u2031_));
   }

   public String spr_u21C6__u222E__uFEFF__u2014_/* $VF was: spr⇆∮﻿— */() {
      return this.spr_u201D_;
   }

   public sprxrha(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja(sprywh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"t$u#\u007f#^(y2w\"t3^\"i$h.j3s(t"));
      }

      spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this, sprxaia.class).spr_u2590__u222C__uFEFF__u2014_/* $VF was: spr▐∬﻿— */(new spravha("1.3.6.1.4.1.311.88.2.2", spr_u2031_));
      this.spr_u2535__u2584_/* $VF was: spr┵▄ */(abyte);
      this.spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(abyte);
   }

   @Override
   public void spr_u2516__u222C__uFEFF__u2014_/* $VF was: spr┖∬﻿— */(sprxaia sprxaia) {
      super.spr_u2516__u222C__uFEFF__u2014_/* $VF was: spr┖∬﻿— */(sprxaia);
      this.spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(this.spr_u2556__u00A9_/* $VF was: spr╖© */());
   }

   public void spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(byte[] abyte) {
      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[0], 6) == 4) {
         byte[] abyte1;
         int i = (abyte1 = new sprosda(abyte).spr_u2540_/* $VF was: spr╀ */()).length;
         if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte1[i - 2], 6) == 0) {
            i -= 2;
         }

         this.spr_u201D_ = sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */().spr_u252C__u215B_/* $VF was: spr┬⅛ */(abyte1, 0, i);
      }
   }

   public sprxrha(String s) {
      if (s == null) {
         throw new sprkyja(sprmwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003H\u0004R\nB\tS)F\nB"));
      }

      spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this, sprxaia.class).spr_u2590__u222C__uFEFF__u2014_/* $VF was: spr▐∬﻿— */(new spravha("1.3.6.1.4.1.311.88.2.2", spr_u2031_));
      this.spr_u201D_ = s;
      this.spr_u2535__u2584_/* $VF was: spr┵▄ */(this.spr_u25D0__u2510_/* $VF was: spr◐┐ */());
   }
}
