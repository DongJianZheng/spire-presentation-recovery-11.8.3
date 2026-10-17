package com.spire.presentation.packages;

@sprtea
public class sprqqy {
   @sprtea
   public static void spr_u222B__u258E_/* $VF was: spr∫▎ */(sprvly sprvly, spruny spruny) {
      sprfly a = spruny.spr_u25A5__u251F_/* $VF was: spr▥┟ */();
      double ax = sprvly.spr_u2031_ * Math.cos(sprvly.spr_u201D_ * Math.PI / 180.0);
      double d1 = sprvly.spr_u2031_ * Math.sin(sprvly.spr_u201D_ * Math.PI / 180.0);
      long i = (long)(ax * 12700.0 + Math.signum(ax) * 0.5) & 4294967295L;
      long j = (long)(d1 * 12700.0 + Math.signum(d1) * 0.5) & 4294967295L;
      if ((i & 4294967295L) != 25400L) {
         a.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprnqy(517, i));
      }

      if ((j & 4294967295L) != 25400L) {
         a.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprnqy(518, j));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 << 3 ^ 2;
      int l1 = 5 << 4 ^ (3 ^ 5) << 1;
      int i2 = (3 ^ 5) << 4 ^ 3 << 2 ^ 1;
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
