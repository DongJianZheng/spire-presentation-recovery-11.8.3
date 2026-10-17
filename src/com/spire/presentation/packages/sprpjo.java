package com.spire.presentation.packages;

public abstract class sprpjo {
   public abstract char spr_u00B6__u2516_/* $VF was: spr¶┖ */();

   public abstract boolean spr_uFE34__u2519_/* $VF was: spr︴┙ */(char c0, int i);

   public abstract boolean spr_u2102__u2515_/* $VF was: sprℂ┕ */();

   public abstract int spr_u257A__u21C6_/* $VF was: spr╺⇆ */();

   public void spr_u2504_/* $VF was: spr┄ */() {
      sprpjo sprpjo = this;

      while (sprpjo.spr_u00B6__u2516_/* $VF was: spr¶┖ */() != 0) {
         sprpjo = this;
      }
   }

   public abstract boolean spr_u2508__u2519_/* $VF was: spr┈┙ */(char c0, char c1, int i);

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 1;
      int k1 = 4 << 4 ^ 4 << 1;
      int l1 = (2 ^ 5) << 3 ^ 4;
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
