package com.spire.presentation.packages;

@sprtea
public final class sprzgn {
   public static final int spr_u2020_ = 3;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 0;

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

            return sprcgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u007fi~Au~\u007f");
         case 1:
            return sprjre.spr_u2156__u201C_/* $VF was: spr⅖“ */("]'p(t\u000fp%z");
         case 2:
            return sprcgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\eteidIx{~ni~");
         case 3:
            return sprjre.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rv%v8w\u000fp%z");
         default:
            return sprcgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Obqbu{t,X`uoq_nmni:z{`oi4");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprjre.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005z.{\u0006p9z").equals(s)) {
         return 0;
      } else if (sprcgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("X`uoqHub\u007f").equals(s)) {
         return 1;
      } else if (sprjre.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y\"q\"l#L?~9k.{").equals(s)) {
         return 2;
      } else if (sprcgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Jsbs\u007frHub\u007f").equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(sprjre.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eq q$h%?\ts$| L?~?zkq*r.1"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 3 ^ 3;
      int k1 = 1 << 3 ^ 2 ^ 5;
      int l1 = (2 ^ 5) << 3 ^ 1;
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

            return sprcgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u007fi~Au~\u007f");
         case 1:
            return sprjre.spr_u2156__u201C_/* $VF was: spr⅖“ */("]'p(t\u000fp%z");
         case 2:
            return sprcgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\eteidIx{~ni~");
         case 3:
            return sprjre.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rv%v8w\u000fp%z");
         default:
            return sprcgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Obqbu{t,X`uoq_nmni:z{`oi4");
      }
   }
}
