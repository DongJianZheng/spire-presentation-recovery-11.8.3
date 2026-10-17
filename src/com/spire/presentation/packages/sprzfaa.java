package com.spire.presentation.packages;

@sprtea
public final class sprzfaa {
   public static final int spr_u00B6_ = 4;
   public static final int spr_u201C_ = 6;
   public static final int spr_u2018_ = 1;
   public static final int spr_u2020_ = 5;
   public static final int spr_u2026_ = 7;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 2;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 2 << 1;
      int k1 = (3 ^ 5) << 3 ^ 3 ^ 5;
      int l1 = (3 ^ 5) << 4 ^ 4 << 1;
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

            return sprzyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tA!Z\u001bO-B*");
         case 1:
            return sprdhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u0015C\bd\u001dR\u0010U");
         case 2:
            return sprzyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("m B \\\u001bO-B*");
         case 3:
            return sprdhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u0015C\b\u007f\nU\u000eB\u0015T\u0019d\u001dR\u0010U");
         case 4:
            return sprzyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("};W#K\u001cF*K;");
         case 5:
            return sprdhea.spr_u2156__u201C_/* $VF was: spr⅖“ */(",W\fd\u001dR\u0010U");
         case 6:
            return sprzyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("` @*");
         default:
            return sprdhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0012[\u0012_\u000b^\\b\bV(Q\u001e\\\u0019d\u0005@\u0019\u0010\nQ\u0010E\u0019\u001e");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprzyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tA!Z\u001bO-B*").equals(s)) {
         return 0;
      } else if (sprdhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u0015C\bd\u001dR\u0010U").equals(s)) {
         return 1;
      } else if (sprzyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("m B \\\u001bO-B*").equals(s)) {
         return 2;
      } else if (sprdhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u0015C\b\u007f\nU\u000eB\u0015T\u0019d\u001dR\u0010U").equals(s)) {
         return 3;
      } else if (sprzyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("};W#K\u001cF*K;").equals(s)) {
         return 4;
      } else if (sprdhea.spr_u2156__u201C_/* $VF was: spr⅖“ */(",W\fd\u001dR\u0010U").equals(s)) {
         return 5;
      } else if (sprzyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("` @*").equals(s)) {
         return 6;
      } else {
         throw new IllegalArgumentException(sprdhea.spr_u2156__u201C_/* $VF was: spr⅖“ */(")^\u0017^\u0013G\u0012\u0010.D\u001ad\u001dR\u0010U(I\fU\\^\u001d]\u0019\u001e"));
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprzyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tA!Z\u001bO-B*");
         case 1:
            return sprdhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u0015C\bd\u001dR\u0010U");
         case 2:
            return sprzyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("m B \\\u001bO-B*");
         case 3:
            return sprdhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u0015C\b\u007f\nU\u000eB\u0015T\u0019d\u001dR\u0010U");
         case 4:
            return sprzyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("};W#K\u001cF*K;");
         case 5:
            return sprdhea.spr_u2156__u201C_/* $VF was: spr⅖“ */(",W\fd\u001dR\u0010U");
         case 6:
            return sprzyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("` @*");
         default:
            return sprdhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0012[\u0012_\u000b^\\b\bV(Q\u001e\\\u0019d\u0005@\u0019\u0010\nQ\u0010E\u0019\u001e");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[7];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      aint[6] = 6;
      return aint;
   }
}
