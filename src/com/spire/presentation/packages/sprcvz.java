package com.spire.presentation.packages;

public final class sprcvz {
   public static final int spr_u00A9_ = 0;
   public static final int spr_u2019_ = 7;
   public static final int spr_u00B6_ = 1;
   public static final int spr_u201C_ = 4;
   public static final int spr_u2018_ = 2;
   public static final int spr_u2020_ = 6;
   public static final int spr_u2026_ = 5;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 9;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprfbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("P~oxtq");
         case 1:
            return sprwvj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\u000e+\n");
         case 2:
            return sprfbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("^pqjpq=c=[xy|jqk");
         case 3:
            return sprwvj.spr_u2156__u201C_/* $VF was: spr⅖“ */(",$\u000e>\u000e/\u001b)\u001d");
         case 4:
            return "LeftMargin";
         case 5:
            return "RightMargin";
         case 6:
            return sprfbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("TqnvyzP~oxtq");
         case 7:
            return sprwvj.spr_u2156__u201C_/* $VF was: spr⅖“ */(" 9\u001b?\u0006(\n\u0001\u000e>\b%\u0001");
         default:
            return sprfbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("Jstspjq=Mxs|ktixWrmterqi~qOrltktps?k~qjx1");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprwvj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001\u000e>\b%\u0001");
         case 1:
            return sprfbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("M~zz");
         case 2:
            return sprwvj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u0000 \u001a!\u0001l\u0013l+)\t-\u001a \u001b");
         case 3:
            return sprfbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\u~o~~kxm");
         case 4:
            return "LeftMargin";
         case 5:
            return "RightMargin";
         case 6:
            return sprwvj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\u0001?\u0006(\n\u0001\u000e>\b%\u0001");
         case 7:
            return sprfbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("PhknvyzP~oxtq");
         default:
            return sprwvj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ":\"\u0004\"\u0000;\u0001l=)\u0003-\u001b%\u0019)'#\u001d%\u0015#\u00018\u000e ?#\u001c%\u001b%\u0000\"O:\u000e \u001a)A"
            );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = 4 << 4 ^ 5;
      int j1 = 3 << 3 ^ 2;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int j;
      int k1 = j = l1 - 1;
      char[] achar = achar1;
      byte b0 = 2;
      int k = k1;
      int i = i1;

      while (k >= 0) {
         j1 = j;
         int l = s.charAt(j);
         j--;
         achar[j1] = (char)(l ^ i);
         if (j < 0) {
            break;
         }

         l = j--;
         achar[l] = (char)(s.charAt(l) ^ b0);
         k = j;
      }

      return new String(achar);
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprfbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("P~oxtq").equals(s)) {
         return 0;
      } else if (sprwvj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\u000e+\n").equals(s)) {
         return 1;
      } else if (sprfbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("^pqjpq").equals(s)) {
         return 2;
      } else if (sprwvj.spr_u2156__u201C_/* $VF was: spr⅖“ */(",$\u000e>\u000e/\u001b)\u001d").equals(s)) {
         return 3;
      } else if ("LeftMargin".equals(s)) {
         return 4;
      } else if ("RightMargin".equals(s)) {
         return 5;
      } else if (sprfbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("TqnvyzP~oxtq").equals(s)) {
         return 6;
      } else if (sprwvj.spr_u2156__u201C_/* $VF was: spr⅖“ */(" 9\u001b?\u0006(\n\u0001\u000e>\b%\u0001").equals(s)) {
         return 7;
      } else if ("Default".equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprfbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("Hqvqrhs?Ozq~ivkzUpovgpsk|sMpnvivrq=q|rx1"));
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[9];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      aint[6] = 6;
      aint[7] = 7;
      aint[8] = 2;
      return aint;
   }
}
