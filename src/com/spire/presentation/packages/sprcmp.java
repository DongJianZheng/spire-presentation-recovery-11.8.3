package com.spire.presentation.packages;

@sprtea
public class sprcmp {
   public String spr_u203C_;
   public Object spr_u201D_;
   public int spr_u2031_;

   public boolean spr_u2514__u251F_/* $VF was: spr└┟ */() {
      return sprznp.spr_u2589__u252A_/* $VF was: spr▉┪ */(this.spr_u203C_);
   }

   public sprcmp(int i, String s, Object object) {
      this.spr_u2031_ = i;
      this.spr_u203C_ = s;
      this.spr_u201D_ = object;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 ^ 5;
      int l1 = 4 << 4;
      int i2 = 5 << 4 ^ 3 << 1;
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
