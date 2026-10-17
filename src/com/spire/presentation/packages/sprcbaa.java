package com.spire.presentation.packages;

@sprtea
public final class sprcbaa {
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 1;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ycmcw");
         case 1:
            return sprycq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aF#J%");
         case 2:
            return sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("Iinh\u007f");
         default:
            return sprycq.spr_u2156__u201C_/* $VF was: spr⅖“ */("z9D9@ Aw|#]8D2e8F9|#V;JwY6C\"Jy");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = (3 ^ 5) << 3 ^ 2 ^ 5;
      int k1 = 1 << 3 ^ 3 ^ 5;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      i1 = k;
      byte b0 = 2;

      while (i1 >= 0) {
         int j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ycmcw").equals(s)) {
         return 0;
      } else if (sprycq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aF#J%").equals(s)) {
         return 1;
      } else if (sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("Iinh\u007f").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprycq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002A<A8X9\u000f\u0004[%@<J\u001d@>A\u0004[.C2\u000f9N:Jy"));
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ycmcw");
         case 1:
            return sprycq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aF#J%");
         case 2:
            return sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("Iinh\u007f");
         default:
            return sprycq.spr_u2156__u201C_/* $VF was: spr⅖“ */("z9D9@ Aw|#]8D2e8F9|#V;JwY6C\"Jy");
      }
   }
}
