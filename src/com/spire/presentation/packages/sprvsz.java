package com.spire.presentation.packages;

@sprtea
public final class sprvsz {
   public static final int spr_u00B6_ = 6;
   public static final int spr_u201C_ = 4;
   public static final int spr_u2018_ = 7;
   public static final int spr_u2020_ = 0;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 5;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 2;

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

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\n{\tq\u0004z");
         case 1:
            return sprspq.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\u0002[\u001en\t]\u001aV");
         case 2:
            return sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u001c`\u0000B\u0004x\u0010q");
         case 3:
            return sprspq.spr_u2156__u201C_/* $VF was: spr⅖“ */("2A\u000fy\u001aC\u000eJ");
         case 4:
            return sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("6|\nf\u0011B\u0004x\u0010q");
         case 5:
            return sprspq.spr_u2156__u201C_/* $VF was: spr⅖“ */("z2A\u000fy\u001aC\u000eJ");
         case 6:
            return sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("A6|\nf\u0011B\u0004x\u0010q");
         default:
            return sprspq.spr_u2156__u201C_/* $VF was: spr⅖“ */(".A\u0010A\u0014X\u0015\u000f(_\tB8@\u0016_\u001a]\u001e{\u0002_\u001e\u000f\rN\u0017Z\u001e\u0001");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 2 ^ 5;
      int l1 = (2 ^ 5) << 3 ^ 1;
      int i2 = 5 << 3 ^ 2;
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

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\n{\tq\u0004z").equals(s)) {
         return 0;
      } else if (sprspq.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\u0002[\u001en\t]\u001aV").equals(s)) {
         return 1;
      } else if (sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u001c`\u0000B\u0004x\u0010q").equals(s)) {
         return 2;
      } else if (sprspq.spr_u2156__u201C_/* $VF was: spr⅖“ */("2A\u000fy\u001aC\u000eJ").equals(s)) {
         return 3;
      } else if (sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("6|\nf\u0011B\u0004x\u0010q").equals(s)) {
         return 4;
      } else if (sprspq.spr_u2156__u201C_/* $VF was: spr⅖“ */("z2A\u000fy\u001aC\u000eJ").equals(s)) {
         return 5;
      } else if (sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("A6|\nf\u0011B\u0004x\u0010q").equals(s)) {
         return 6;
      } else {
         throw new IllegalArgumentException(
            sprspq.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0015D\u0015@\fA[|\u000b]\u0016l\u0014B\u000bN\tJ/V\u000bJ[A\u001aB\u001e\u0001")
         );
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\n{\tq\u0004z");
         case 1:
            return sprspq.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\u0002[\u001en\t]\u001aV");
         case 2:
            return sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u001c`\u0000B\u0004x\u0010q");
         case 3:
            return sprspq.spr_u2156__u201C_/* $VF was: spr⅖“ */("2A\u000fy\u001aC\u000eJ");
         case 4:
            return sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("6|\nf\u0011B\u0004x\u0010q");
         case 5:
            return sprspq.spr_u2156__u201C_/* $VF was: spr⅖“ */("z2A\u000fy\u001aC\u000eJ");
         case 6:
            return sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("A6|\nf\u0011B\u0004x\u0010q");
         default:
            return sprspq.spr_u2156__u201C_/* $VF was: spr⅖“ */(".A\u0010A\u0014X\u0015\u000f(_\tB8@\u0016_\u001a]\u001e{\u0002_\u001e\u000f\rN\u0017Z\u001e\u0001");
      }
   }
}
