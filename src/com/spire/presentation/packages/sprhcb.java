package com.spire.presentation.packages;

public class sprhcb {
   private final sprc spr_u203C_;
   private final sprlc spr_u201D_;
   private boolean spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 2 ^ 5;
      int l1 = (3 ^ 5) << 4 ^ 5 << 1;
      int i2 = 2 << 3 ^ 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public byte[] spr_u2019__u2046_/* $VF was: spr’⁆ */() {
      if (!this.spr_u2031_) {
         throw new IllegalStateException(
            sprcrh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0003\u0018\u000b\u0017'\u001e-\u001e\b\u000e$\u0012=\u001a%\u0012\n\u0012)\u001e=\u000f\r\u0012>\u0013+\tn\u0015!\u000fn\u0012 \u0012:\u0012/\u0017'\b+\u001fn\u001d!\tn\u001e \u0018<\u0002>\u000f'\u0015)U"
            )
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

   public byte[] spr_u2509_/* $VF was: spr┉ */(byte[] abyte) {
      Object object = null;
      if (this.spr_u2031_) {
         throw new IllegalStateException(
            sprjuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ">!6.\u001a'\u0010'57\u0019+\u0000#\u0018+7+\u0014'\u000060+\u0003*\u00160S,\u001c6S+\u001d+\u0007+\u0012.\u001a1\u0016&S$\u001c0S&\u0016!\u0001;\u00036\u001a,\u0014l"
            )
         );
      }

      try {
         return this.spr_u203C_.spr_u2509_/* $VF was: spr┉ */(abyte);
      } catch (Exception exception) {
         exception.printStackTrace();
         return (byte[])object;
      }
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
         throw new IllegalArgumentException(
            sprcrh.spr_u2156__u201C_/* $VF was: spr⅖“ */("> \u0018<\u0002>\u000f'\u0015)[\u001c\u001e?\u000e'\t+\bn+;\u0019\"\u0012-[\u0005\u001e7U")
         );
      }

      if (!i && !sprhgb.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new IllegalArgumentException(
            sprjuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("7'\u00100\n2\u0007+\u001d%S\u0010\u00163\u0006+\u0001'\u0000b#0\u001a4\u00126\u0016b8'\nl")
         );
      }

      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprt);
   }

   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u201D_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
   }

   public sprhcb(sprc sprc, sprlc sprlc) {
      this.spr_u203C_ = sprc;
      this.spr_u201D_ = sprlc;
   }
}
