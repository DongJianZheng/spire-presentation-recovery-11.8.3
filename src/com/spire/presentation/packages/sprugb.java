package com.spire.presentation.packages;

public class sprugb {
   private final sprc spr_u203C_;
   private boolean spr_u201D_;
   private final sprlc spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 5 << 1;
      int k1 = 1 << 3 ^ 3 ^ 5;
      int l1 = 5 << 4;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public sprugb(sprc sprc, sprlc sprlc) {
      this.spr_u203C_ = sprc;
      this.spr_u2031_ = sprlc;
   }

   public byte[] spr_u2019__u2046_/* $VF was: spr’⁆ */() {
      if (!this.spr_u201D_) {
         throw new IllegalStateException(
            sprrhq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "*,\"#\u000e*\u0004*7 \u000e!\u0013,\u000f*\u0011.\u000b\u000b\u000e(\u0002<\u0013\f\u000e?\u000f*\u0015o\t \u0013o\u000e!\u000e;\u000e.\u000b&\u0014*\u0003o\u0001 \u0015o\u0002!\u0004=\u001e?\u0013&\t(I"
            )
         );
      }

      byte[] abyte1 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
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
      if (this.spr_u201D_) {
         throw new IllegalStateException(
            sprjmb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ")\u001a!\u0015\r\u001c\u0007\u001c4\u0016\r\u0017\u0010\u001a\f\u001c\u0012\u0018\b=\r\u001e\u0001\n\u0010:\r\t\f\u001c\u0016Y\n\u0016\u0010Y\r\u0017\r\r\r\u0018\b\u0010\u0017\u001c\u0000Y\u0002\u0016\u0016Y\u0000\u001c\u0007\u000b\u001d\t\u0010\u0010\n\u001eJ"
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

   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      this.spr_u201D_ = (boolean)i;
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
            sprrhq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"!\u0004=\u001e?\u0013&\t(G\u001d\u0002>\u0012&\u0015*\u0014o7:\u0005#\u000e,G\u0004\u00026I")
         );
      }

      if (!i && !sprhgb.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new IllegalArgumentException(
            sprjmb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "=\u0001\u001a\u0016\u0000\u0014\r\r\u0017\u0003Y6\u001c\u0015\f\r\u000b\u0001\nD)\u0016\u0010\u0012\u0018\u0010\u001cD2\u0001\u0000J"
            )
         );
      }

      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprt);
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }
}
