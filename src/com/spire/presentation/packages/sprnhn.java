package com.spire.presentation.packages;

@sprtea
public final class sprnhn {
   public static final int spr_u2020_ = 2;
   public static final int spr_u2026_ = 3;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 1;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (spryny.spr_u2156__u201C_/* $VF was: spr⅖“ */("{KIFV\\NLyFVFH@WLN[SJ").equals(s)) {
         return 0;
      } else if (sprhzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u0013'\u0017?\u001f=\u0013\b\u0019'\u00199\u001f&\u0013?\u0004\"\u0015").equals(s)) {
         return 1;
      } else if (spryny.spr_u2156__u201C_/* $VF was: spr⅖“ */("iHN\\HHN@UG").equals(s)) {
         return 2;
      } else if (sprhzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u00139\u0015.\u0006?\u0003*\u001a").equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(spryny.spr_u2156__u201C_/* $VF was: spr⅖“ */("oGQGU^T\thLTM_[SG]`T]_GNZ\u001aG[D_\u0007"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 3 << 3 ^ 3 ^ 5;
      int k1 = 3 << 3 ^ 5;
      int l1 = (2 ^ 5) << 3 ^ 3;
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

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprhzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\u00148\u0019'\u0003?\u0013\b\u0019'\u00199\u001f&\u0013?\u0004\"\u0015");
         case 1:
            return spryny.spr_u2156__u201C_/* $VF was: spr⅖“ */("hLVHN@LLyFVFH@WLN[SJ");
         case 2:
            return sprhzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\u0017?\u00039\u0017?\u001f$\u0018");
         case 3:
            return spryny.spr_u2156__u201C_/* $VF was: spr⅖“ */("jLHJ_YN\\[E");
         default:
            return sprhzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("#%\u001d%\u0019<\u0018k$.\u0018/\u00139\u001f%\u0011\u0002\u0018?\u0013%\u00028V=\u0017'\u0003.X");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return spryny.spr_u2156__u201C_/* $VF was: spr⅖“ */("{KIFV\\NLyFVFH@WLN[SJ");
         case 1:
            return sprhzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u0013'\u0017?\u001f=\u0013\b\u0019'\u00199\u001f&\u0013?\u0004\"\u0015");
         case 2:
            return spryny.spr_u2156__u201C_/* $VF was: spr⅖“ */("iHN\\HHN@UG");
         case 3:
            return sprhzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u00139\u0015.\u0006?\u0003*\u001a");
         default:
            return spryny.spr_u2156__u201C_/* $VF was: spr⅖“ */("|TBTFMG\u001a{_G^LH@TNsGNLT]I\tLHV\\_\u0007");
      }
   }
}
