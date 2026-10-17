package com.spire.presentation.packages;

@sprtea
public final class sprsnn {
   public static final int spr_u2026_ = 3;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 2;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprqzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("94\u0003");
         case 1:
            return sprigk.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u001ay\u0015|\u0019R\u001dk\u0014");
         case 2:
            return sprqzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("+4\u0003");
         default:
            return sprigk.spr_u2156__u201C_/* $VF was: spr⅖“ */(")q\u0017q\u0013h\u0012?0p\u001bv\u001f~\u0010L\bm\t|\bj\u000ez:v\u001bj\u000ez(f\fz\\i\u001ds\tzR");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprqzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("94\u0003").equals(s)) {
         return 0;
      } else if (sprigk.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u001ay\u0015|\u0019R\u001dk\u0014").equals(s)) {
         return 1;
      } else if (sprqzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("+4\u0003").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(
            sprigk.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "J\u0012t\u0012p\u000bq\\S\u0013x\u0015|\u001ds/k\u000ej\u001fk\tm\u0019Y\u0015x\tm\u0019K\u0005o\u0019?\u0012~\u0011zR"
            )
         );
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprqzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("94\u0003");
         case 1:
            return sprigk.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u001ay\u0015|\u0019R\u001dk\u0014");
         case 2:
            return sprqzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("+4\u0003");
         default:
            return sprigk.spr_u2156__u201C_/* $VF was: spr⅖“ */(")q\u0017q\u0013h\u0012?0p\u001bv\u001f~\u0010L\bm\t|\bj\u000ez:v\u001bj\u000ez(f\fz\\i\u001ds\tzR");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      return aint;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 3 ^ 5;
      int l1 = 4 << 4 ^ 4 << 1;
      int i2 = 4 << 3 ^ 1;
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
