package com.spire.presentation.packages;

@sprtea
public final class sprlwz {
   public static final int spr_u2018_ = 1;
   public static final int spr_u2020_ = 4;
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 5;
   public static final int spr_u2031_ = 0;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 3;
      int k1 = 1 << 3 ^ 4;
      int l1 = 4 << 4 ^ 2 ^ 5;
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

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprnyn.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0001N\u001ci\u000fg");
         case 1:
            return sprsqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u0007i!q\u000ek\u000fp");
         case 2:
            return sprnyn.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u000b{>m\ti");
         case 3:
            return sprsqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("'h\u0007p2\u007f\u0005{");
         case 4:
            return sprnyn.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\nh\u001em\ti");
         default:
            return sprsqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("7p\tp\ri\f>5q\u0010z l\u0007\u007f\t]\rz\u0007>\u0014\u007f\u000ek\u00070");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[5];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprnyn.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0001N\u001ci\u000fg");
         case 1:
            return sprsqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u0007i!q\u000ek\u000fp");
         case 2:
            return sprnyn.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u000b{>m\ti");
         case 3:
            return sprsqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("'h\u0007p2\u007f\u0005{");
         case 4:
            return sprnyn.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\nh\u001em\ti");
         default:
            return sprsqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("7p\tp\ri\f>5q\u0010z l\u0007\u007f\t]\rz\u0007>\u0014\u007f\u000ek\u00070");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprnyn.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0001N\u001ci\u000fg").equals(s)) {
         return 0;
      } else if (sprsqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u0007i!q\u000ek\u000fp").equals(s)) {
         return 1;
      } else if (sprnyn.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u000b{>m\ti").equals(s)) {
         return 2;
      } else if (sprsqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("'h\u0007p2\u007f\u0005{").equals(s)) {
         return 3;
      } else if (sprnyn.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\nh\u001em\ti").equals(s)) {
         return 4;
      } else {
         throw new IllegalArgumentException(sprsqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\fu\fq\u0015pBI\rl\u0006\\\u0010{\u0003u!q\u0006{Bp\u0003s\u00070"));
      }
   }
}
