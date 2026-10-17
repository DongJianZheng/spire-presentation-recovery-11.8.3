package com.spire.presentation.packages;

@sprtea
public final class spretz {
   private sprtyo<String, sprtyo<String, Object>> spr_u2031_ = new sprtyo<>();

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 4 << 1;
      int k1 = 5 << 3 ^ 3 ^ 5;
      int l1 = 4 << 4 ^ (2 ^ 5) << 1;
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

   public Object spr_u253C__u25CD_/* $VF was: spr┼◍ */(String s, String s1) {
      sprtyo a;
      return (a = this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s)) != null ? a.spr_u2447__u00A9_/* $VF was: spr⑇© */(s1) : null;
   }

   public void spr_u2021__u25CD_/* $VF was: spr‡◍ */(String s, String s1, Object object) {
      sprtyo a;
      if ((a = this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s)) == null) {
         a = new sprtyo();
         this.spr_u2031_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(s, a);
      }

      a.spr_u257A__u00AC_/* $VF was: spr╺¬ */(s1, object);
   }

   public sprtyo<String, Object> spr_u2551__u25CD_/* $VF was: spr║◍ */(String s) {
      return this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s);
   }
}
