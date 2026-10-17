package com.spire.presentation.packages;

@sprtea
public class sprbio {
   private sprrpp spr_u201D_ = new sprrpp();
   private sprggo spr_u2031_;

   @sprtea
   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u203B__u2514_/* $VF was: spr※└ */();
      this.spr_u201D_.spr_u222D_/* $VF was: spr∭ */();
   }

   public sprxno spr_u25A8__u2514_/* $VF was: spr▨└ */() {
      return this.spr_u2031_.spr_u25A8__u2514_/* $VF was: spr▨└ */();
   }

   public void spr_u222B__u2514_/* $VF was: spr∫└ */(int i, Object object) {
      this.spr_u201D_.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, object);
   }

   public sprbio(sprggo sprggo) {
      this.spr_u2031_ = sprggo;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l = 5 << 4 ^ 3 << 1;
      int i1 = (3 ^ 5) << 4;
      int k1 = s.length();
      char[] achar1 = new char[k1];
      boolean flag = true;
      int j;
      int j1 = j = k1 - 1;
      char[] achar = achar1;
      byte b0 = 2;
      l = j1;
      int i = i1;

      while (l >= 0) {
         i1 = j;
         int k = s.charAt(j);
         j--;
         achar[i1] = (char)(k ^ i);
         if (j < 0) {
            break;
         }

         k = j--;
         achar[k] = (char)(s.charAt(k) ^ b0);
         l = j;
      }

      return new String(achar);
   }

   public Object spr_u2534_/* $VF was: spr┴ */(int i) {
      return this.spr_u201D_.spr_u2534_/* $VF was: spr┴ */(i);
   }

   private void spr_u203B__u2514_/* $VF was: spr※└ */() {
      sprhsp iterator = this.spr_u201D_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();
      while (iterator.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
         Object value = iterator.spr_u2327__u2521_/* $VF was: spr⌧┡ */();
         if (value instanceof sprxt) {
            ((sprxt)value).dispose();
         }
      }
   }
}
