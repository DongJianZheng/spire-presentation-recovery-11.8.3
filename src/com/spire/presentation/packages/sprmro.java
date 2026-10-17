package com.spire.presentation.packages;

@sprtea
public final class sprmro {
   public short spr_u203C_;
   public short spr_u201D_;
   public short spr_u2031_;

   public static sprmro spr_u2013__u251B_/* $VF was: spr–┛ */(short[] ashort, int i) {
      int j = i * 3;
      return new sprmro(ashort[j], ashort[j + 1], ashort[j + 2]);
   }

   public sprmro(int i, int j, int k) {
      this((short)i, (short)j, (short)k);
   }

   public sprmro(short i, short j, short k) {
      this.spr_u201D_ = (short)i;
      this.spr_u2031_ = (short)j;
      this.spr_u203C_ = (short)k;
   }

   public sprmro() {
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int l1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int i2 = (3 ^ 5) << 3 ^ 4;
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
}
