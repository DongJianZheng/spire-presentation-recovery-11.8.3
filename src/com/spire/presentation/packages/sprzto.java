package com.spire.presentation.packages;

@sprtea
public abstract class sprzto {
   public static final int spr_u2026_ = 8;
   public int spr_u203C_;
   public byte spr_u201D_;
   public boolean spr_u2031_;

   public byte spr_u203C__u2517_/* $VF was: spr‼┗ */() {
      return this.spr_u2031_ ? (byte)(128 >> this.spr_u203C_) : (byte)(1 << this.spr_u203C_);
   }

   public sprzto(boolean i) {
      this.spr_u2031_ = (boolean)i;
      this.spr_u258A__u2517_/* $VF was: spr▊┗ */();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 3 << 1;
      int k1 = 4 << 3 ^ 2 ^ 5;
      int l1 = 5 << 4 ^ 1;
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

   public void spr_u258A__u2517_/* $VF was: spr▊┗ */() {
      this.spr_u201D_ = 0;
      this.spr_u203C_ = 0;
   }
}
