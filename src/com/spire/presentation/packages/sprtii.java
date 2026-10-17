package com.spire.presentation.packages;

public class sprtii implements sprjs {
   private sprgf spr_u203C_;
   private byte[] spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public int spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(byte[] abyte, int i, int j) throws sprddl, IllegalArgumentException {
      if (abyte.length - j < i) {
         throw new sprwjl(sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019a\u0002d\u0003`Vv\u0003r\u0010q\u00044\u0002{\u00194\u0005y\u0017x\u001a"));
      }

      long k;
      if ((k = j * 8L) > this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() * 8L * 2147483648L) {
         throw new IllegalArgumentException(sprdab.spr_u2156__u201C_/* $VF was: spr⅖“ */("]4f1g52-w/u5zaf.}a~ `&w"));
      }

      int l = (int)(k / this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */());
      byte[] abyte1 = null;
      byte[] abyte2 = new byte[this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      abyte1 = abyte2;

      int i1;
      for (int j1 = i1 = 1; j1 <= l; j1 = ++i1) {
         this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2031_, 0, this.spr_u2031_.length);
         this.spr_u203C_.spr_u244A_/* $VF was: spr⑊ */((byte)(i1 & 0xFF));
         this.spr_u203C_.spr_u244A_/* $VF was: spr⑊ */((byte)(i1 >> 8 & 0xFF));
         this.spr_u203C_.spr_u244A_/* $VF was: spr⑊ */((byte)(i1 >> 16 & 0xFF));
         this.spr_u203C_.spr_u244A_/* $VF was: spr⑊ */((byte)(i1 >> 24 & 0xFF));
         this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u201D_, 0, this.spr_u201D_.length);
         this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
         if (j - i > abyte1.length) {
            System.arraycopy(abyte1, 0, abyte, i, abyte1.length);
            i += abyte1.length;
         } else {
            System.arraycopy(abyte1, 0, abyte, i, j - i);
         }
      }

      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
      return j;
   }

   public sprgf spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2590__u2013_/* $VF was: spr▐– */(sprut sprut) {
      if (!(sprut instanceof sprook)) {
         throw new IllegalArgumentException(
            sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "=P04\u0006u\u0004u\u001bq\u0002q\u0004gVf\u0013e\u0003}\u0004q\u00124\u0010{\u00044\u0011q\u0018q\u0004u\u0002{\u0004"
            )
         );
      }

      sprook sprookx;
      sprook sprookx__local61_14 = sprookx = (sprook)sprut;
      this.spr_u2031_ = sprookx__local61_14.spr_u2339__uFE3B_/* $VF was: spr⌹︻ */();
      this.spr_u201D_ = sprookx__local61_14.spr_u252A_/* $VF was: spr┪ */();
   }

   public sprtii(sprgf sprgf) {
      this.spr_u203C_ = sprgf;
   }
}
