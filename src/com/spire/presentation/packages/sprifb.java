package com.spire.presentation.packages;

public class sprifb {
   private final sprc spr_u203C_;
   private final sprlc spr_u201D_;
   private boolean spr_u2031_;

   public sprifb(sprc sprc, sprlc sprlc) {
      this.spr_u203C_ = sprc;
      this.spr_u201D_ = sprlc;
   }

   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      this.spr_u2031_ = (boolean)i;
      sprhgb sprhgb;
      boolean flag;
      if (sprt instanceof spraed) {
         sprhgb = (sprhgb)((spraed)sprt).spr_u25D1_/* $VF was: spr◑ */();
         flag = (boolean)i;
      } else {
         sprhgb = (sprhgb)sprt;
         flag = (boolean)i;
      }

      if (flag && sprhgb.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new IllegalArgumentException(sprpcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("O,i0s2~+d%*\u0010o3\u007f+x'ybZ7h.c!*\to;$"));
      }

      if (!i && !sprhgb.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new IllegalArgumentException(sprqhca.spr_u2156__u201C_/* $VF was: spr⅖“ */("@ g7}5p,j\"$\u0017a4q,v weT7m3e1aeO }k"));
      }

      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprt);
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
   }

   public byte[] spr_u2019__u2046_/* $VF was: spr’⁆ */() {
      if (!this.spr_u2031_) {
         throw new IllegalStateException(
            sprpcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fi\u0007f+o!o\te k0k\u000bg#c\u0006c%o1~\u0001c2b'xbd-~bc,c6c#f+y'nbl-xbo,i0s2~+d%$")
         );
      }

      byte[] abyte1 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
      Object object = null;

      try {
         return this.spr_u203C_.spr_u250B_/* $VF was: spr┋ */(abyte);
      } catch (Exception exception) {
         exception.printStackTrace();
         return (byte[])object;
      }
   }

   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u201D_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   public byte[] spr_u2509_/* $VF was: spr┉ */(byte[] abyte) {
      Object object = null;
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprqhca.spr_u2156__u201C_/* $VF was: spr⅖“ */("I&A)m g O*f$v$M(e,@,c w1G,t-a7$+k1$,j,p,e)m6a!$#k7$!a&v<t1m+ck"));
      }

      try {
         return this.spr_u203C_.spr_u2509_/* $VF was: spr┉ */(abyte);
      } catch (Exception exception) {
         exception.printStackTrace();
         return (byte[])object;
      }
   }
}
