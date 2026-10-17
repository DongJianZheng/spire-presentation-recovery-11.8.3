package com.spire.presentation.packages;

@sprtea
public final class sprmip {
   public static final int spr_u2020_ = 3;
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 1;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprbrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\rU\u001fh\tI\u0005]");
         case 1:
            return sprjpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000h!d5");
         case 2:
            return sprbrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u0003U\u0003H\u001cZ\u000f^");
         case 3:
            return sprjpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010l>o!d2");
         default:
            return sprbrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u0002P\u0002T\u001bUL}\u0003U\u0018o\u0015K\t]\rX\t\u001b\u001aZ\u0000N\t\u0015");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprjpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000l=~\u0000h!d5").equals(s)) {
         return 0;
      } else if (sprbrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\tI\u0005]").equals(s)) {
         return 1;
      } else if (sprjpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eb=b }2n6").equals(s)) {
         return 2;
      } else if (sprbrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\rV\u000eI\u0005Z").equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(sprjpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("X=f=b$csK<c'Y*}6k2n6-=l>h}"));
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      return aint;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 5 << 1;
      int k1 = (3 ^ 5) << 4 ^ 1;
      int l1 = 5 << 4 ^ 1;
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

            return sprbrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\rU\u001fh\tI\u0005]");
         case 1:
            return sprjpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000h!d5");
         case 2:
            return sprbrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u0003U\u0003H\u001cZ\u000f^");
         case 3:
            return sprjpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010l>o!d2");
         default:
            return sprbrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u0002P\u0002T\u001bUL}\u0003U\u0018o\u0015K\t]\rX\t\u001b\u001aZ\u0000N\t\u0015");
      }
   }
}
