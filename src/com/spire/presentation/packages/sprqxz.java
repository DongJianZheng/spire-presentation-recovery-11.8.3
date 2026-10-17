package com.spire.presentation.packages;

public final class sprqxz {
   public static final int spr_u2019_ = 3;
   public static final int spr_u00B6_ = 0;
   public static final int spr_u201C_ = 2;
   public static final int spr_u2018_ = -1;
   public static final int spr_u2020_ = 8;
   public static final int spr_u2026_ = 4;
   public static final int spr_u203C_ = 5;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 1;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e{.q").equals(s)) {
         return 0;
      } else if ("Left".equals(s)) {
         return 1;
      } else if (sprvan.spr_u2156__u201C_/* $VF was: spr⅖“ */("}dPu[s").equals(s)) {
         return 2;
      } else if ("Right".equals(s)) {
         return 3;
      } else if (sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tz3}$q").equals(s)) {
         return 4;
      } else if (sprvan.spr_u2156__u201C_/* $VF was: spr⅖“ */("NKuMhZd").equals(s)) {
         return 5;
      } else if (sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tz,}.q").equals(s)) {
         return -1;
      } else if ("Default".equals(s)) {
         return 0;
      } else {
         throw new IllegalArgumentException(sprvan.spr_u2156__u201C_/* $VF was: spr⅖“ */("koUoQvP!vnLhDnPu_mnnMhJhQo\u001eo_l[/"));
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case -1:

            return sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tz,}.q");
         case 0:
            return sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e{.q`h`P%r!a,`");
         case 1:
            return "Left";
         case 2:
            return sprvan.spr_u2156__u201C_/* $VF was: spr⅖“ */("}dPu[s");
         case 3:
            return "Right";
         case 4:
            return sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tz3}$q");
         case 5:
            return sprvan.spr_u2156__u201C_/* $VF was: spr⅖“ */("NKuMhZd");
         default:
            return sprvan.spr_u2156__u201C_/* $VF was: spr⅖“ */("TPjPnIo\u001eIQsW{QoJ`RQQrWuWnP!H`Rt[/");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[8];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      aint[6] = -1;
      aint[7] = 0;
      return aint;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l1 = 4 << 4 ^ 3 << 2 ^ 3;
      int i2 = 4 << 4 ^ 5 << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int j1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int k1 = 2;
      int l = j1;
      int i = l1;

      while (l >= 0) {
         int i1 = j;
         char c0 = s.charAt(j);
         j--;
         achar[i1] = (char)(c0 ^ i);
         if (j < 0) {
            break;
         }

         k1 = j--;
         achar[k1] = (char)(s.charAt(k1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case -1:

            return sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tz,}.q");
         case 0:
            return sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e{.q`h`P%r!a,`");
         case 1:
            return "Left";
         case 2:
            return sprvan.spr_u2156__u201C_/* $VF was: spr⅖“ */("}dPu[s");
         case 3:
            return "Right";
         case 4:
            return sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tz3}$q");
         case 5:
            return sprvan.spr_u2156__u201C_/* $VF was: spr⅖“ */("NKuMhZd");
         default:
            return sprvan.spr_u2156__u201C_/* $VF was: spr⅖“ */("TPjPnIo\u001eIQsW{QoJ`RQQrWuWnP!H`Rt[/");
      }
   }
}
