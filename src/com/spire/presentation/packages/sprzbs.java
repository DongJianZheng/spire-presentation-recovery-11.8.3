package com.spire.presentation.packages;

public abstract class sprzbs {
   private spryxr spr_u2031_ = new spryxr(0.0, 0.0);

   public abstract sprdxr spr_u215A__u2543_/* $VF was: spr⅚╃ */();

   public void spr_u2556__u2544_/* $VF was: spr╖╄ */(spryxr spryxr) {
      if (null == spryxr) {
         throw new NullPointerException();
      }

      this.spr_u2031_ = spryxr;
   }

   public spryxr spr_u25A8__u21A0_/* $VF was: spr▨↠ */() {
      return this.spr_u2031_;
   }

   public static double spr_u2013__u2545_/* $VF was: spr–╅ */() {
      return 127.0;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 3;
      int k1 = 4 << 4 ^ 2 << 1;
      int l1 = (2 ^ 5) << 4 ^ 1;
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
}
