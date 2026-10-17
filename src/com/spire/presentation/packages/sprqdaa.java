package com.spire.presentation.packages;

@sprtea
public final class sprqdaa {
   public static final int spr_u201C_ = 0;
   public static final int spr_u2018_ = 5;
   public static final int spr_u2020_ = 1;
   public static final int spr_u2026_ = 6;
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 4;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprafz.spr_u2156__u201C_/* $VF was: spr⅖“ */("5u\u0018d\u0013b");
         case 1:
            return sprosq.spr_u2156__u201C_/* $VF was: spr⅖“ */("9k\u000ev\u000fk\u001fw\tg1g\tv\u0018p");
         case 2:
            return sprafz.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u001fc\u0002b\u001fr\u0003d\u0013C\u0006q\u0015u");
         case 3:
            return "Left";
         case 4:
            return "Right";
         case 5:
            return sprosq.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u0014e\u0015v+g\u000fv\u0014a\u001cn");
         default:
            return sprafz.spr_u2156__u201C_/* $VF was: spr⅖“ */("#~\u001d~\u0019g\u00180$e\u0014i7|\u001fw\u00180\u0000q\u001ae\u0013>");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 5;
      int l1 = 3 << 3 ^ 2 ^ 5;
      int i2 = (3 ^ 5) << 3 ^ 3;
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

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[6];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprosq.spr_u2156__u201C_/* $VF was: spr⅖“ */(">g\u0013v\u0018p");
         case 1:
            return sprafz.spr_u2156__u201C_/* $VF was: spr⅖“ */("2y\u0005d\u0004y\u0014e\u0002u:u\u0002d\u0013b");
         case 2:
            return sprosq.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u0014q\tp\u0014`\bv\u0018Q\rc\u001eg");
         case 3:
            return "Left";
         case 4:
            return "Right";
         case 5:
            return sprafz.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u001fw\u001ed u\u0004d\u001fs\u0017|");
         default:
            return sprosq.spr_u2156__u201C_/* $VF was: spr⅖“ */("(l\u0016l\u0012u\u0013\"/w\u001f{<n\u0014e\u0013\"\u000bc\u0011w\u0018,");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprafz.spr_u2156__u201C_/* $VF was: spr⅖“ */("5u\u0018d\u0013b").equals(s)) {
         return 0;
      } else if (sprosq.spr_u2156__u201C_/* $VF was: spr⅖“ */("9k\u000ev\u000fk\u001fw\tg1g\tv\u0018p").equals(s)) {
         return 1;
      } else if (sprafz.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u001fc\u0002b\u001fr\u0003d\u0013C\u0006q\u0015u").equals(s)) {
         return 2;
      } else if ("Left".equals(s)) {
         return 3;
      } else if ("Right".equals(s)) {
         return 4;
      } else if (sprosq.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u0014e\u0015v+g\u000fv\u0014a\u001cn").equals(s)) {
         return 5;
      } else {
         throw new IllegalArgumentException(sprafz.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\u0018{\u0018\u007f\u0001~VB\u0003r\u000fQ\u001ay\u0011~V~\u0017}\u0013>"));
      }
   }
}
