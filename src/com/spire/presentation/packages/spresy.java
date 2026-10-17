package com.spire.presentation.packages;

@sprtea
public final class spresy {
   public static final int spr_u2020_ = 0;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 4;
   public static final int spr_u2031_ = 3;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprpsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u0019d\u001a");
         case 1:
            return sprsjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\rf");
         case 2:
            return sprpsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("0g\u0019j\u0002");
         case 3:
            return sprsjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("0f\u0011{\ru");
         default:
            return sprpsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u0018`\u0018d\u0001eV_\u001ff\u0013]\u0017y\u001fj\u0018\u007f\"r\u0006n3e\u0003fV}\u0017g\u0003nX");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprsjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("!}\f~").equals(s)) {
         return 0;
      } else if (sprpsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("?e\u0002").equals(s)) {
         return 1;
      } else if (sprsjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u000f}\u0002f").equals(s)) {
         return 2;
      } else if (sprpsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\u0002y\u001fe\u0011").equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(
            sprsjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\ry\r}\u0014|CF\n\u007f\u0006D\u0002`\ns\rf7k\u0013w&|\u0016\u007fC|\u0002\u007f\u0006<")
         );
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprpsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u0019d\u001a");
         case 1:
            return sprsjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\rf");
         case 2:
            return sprpsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("0g\u0019j\u0002");
         case 3:
            return sprsjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("0f\u0011{\ru");
         default:
            return sprpsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u0018`\u0018d\u0001eV_\u001ff\u0013]\u0017y\u001fj\u0018\u007f\"r\u0006n3e\u0003fV}\u0017g\u0003nX");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int k1 = 4 << 3 ^ 1;
      int l1 = (2 ^ 5) << 3;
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
