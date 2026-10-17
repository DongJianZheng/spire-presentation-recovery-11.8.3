package com.spire.presentation.packages;

@sprtea
public abstract class sprcgo {
   private static final int spr_u2031_ = 2;

   public abstract int spr_u2505__u2515_/* $VF was: spr┅┕ */(int i);

   public static sprcgo spr_u25D0__u203C_/* $VF was: spr◐‼ */(int i) {
      if (i == 2) {
         return new spraio();
      }

      int j = sprctp.spr_u25D1__u2529_/* $VF was: spr◑┩ */(i, 1252);
      return new sprkfo(sprszca.spr_u2545__u215C_/* $VF was: spr╅⅜ */(j));
   }

   public abstract String spr_u2532__u2518_/* $VF was: spr┲┘ */(byte[] abyte);

   public abstract String spr_u2536__u2515_/* $VF was: spr┶┕ */(byte[] abyte);

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 2 ^ 5;
      int k1 = 3 << 3 ^ 2;
      int l1 = 1 << 3 ^ 4;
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
