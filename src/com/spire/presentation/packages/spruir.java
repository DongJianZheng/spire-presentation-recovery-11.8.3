package com.spire.presentation.packages;

public class spruir {
   public int spr_u201D_;
   public String spr_u2031_;

   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) {
      this.spr_u2031_ = sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("type");
      this.spr_u201D_ = sprhfr.spr_u251F__u253B_/* $VF was: spr┟┻ */("pri", "", 0);
   }

   public spruir(sprhfr sprhfr) {
      this.spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr);
   }

   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) {
      sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("type", this.spr_u2031_);
      sprhfr.spr_u3027__u253B_/* $VF was: spr〧┻ */("pri", "", this.spr_u201D_);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3 ^ 2 ^ 5;
      int k1 = 4 << 4 ^ 2 << 1;
      int l1 = 2 << 3 ^ 2;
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
