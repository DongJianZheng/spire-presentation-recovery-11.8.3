package com.spire.presentation.packages;

public final class sprhkaa {
   public static final int spr_u00B6_ = 4;
   public static final int spr_u201C_ = 0;
   public static final int spr_u2018_ = 255;
   public static final int spr_u2020_ = 57;
   public static final int spr_u2026_ = 7;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 1;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3;
      int l1 = 5 << 4 ^ 3 << 2 ^ 3;
      int i2 = (2 ^ 5) << 4 ^ 1 << 1;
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
      int[] aint = new int[7];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 57;
      aint[6] = 255;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprkbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u0000O\u0010G\u0011");
         case 1:
            return sprvih.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u0001i\u000fj;t\u001ea\u001c");
         case 2:
            return sprkbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u001dC\u0013@>A\u0005K\u0000");
         case 3:
            return sprvih.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"a\u001ap\u000bv;t\u001ea\u001c");
         case 4:
            return sprkbb.spr_u2156__u201C_/* $VF was: spr⅖“ */(">K\u0006Z\u0017\\>A\u0005K\u0000");
         case 57:
            return sprvih.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u001bi\fa\u001cM\u0000@\u000fw\u0006");
         case 255:
            return sprkbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u001d@\u0017");
         default:
            return sprvih.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0000o\u0000k\u0019jNT\u000fc\u000bJ\u001bi\fa\u001cW\u001a}\u0002aNr\u000fh\u001ba@");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprkbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u0000O\u0010G\u0011").equals(s)) {
         return 0;
      } else if (sprvih.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u0001i\u000fj;t\u001ea\u001c").equals(s)) {
         return 1;
      } else if (sprkbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u001dC\u0013@>A\u0005K\u0000").equals(s)) {
         return 2;
      } else if (sprvih.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"a\u001ap\u000bv;t\u001ea\u001c").equals(s)) {
         return 3;
      } else if (sprkbb.spr_u2156__u201C_/* $VF was: spr⅖“ */(">K\u0006Z\u0017\\>A\u0005K\u0000").equals(s)) {
         return 4;
      } else if (sprvih.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u001bi\fa\u001cM\u0000@\u000fw\u0006").equals(s)) {
         return 57;
      } else if (sprkbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u001d@\u0017").equals(s)) {
         return 255;
      } else {
         throw new IllegalArgumentException(sprvih.spr_u2156__u201C_/* $VF was: spr⅖“ */(";j\u0005j\u0001s\u0000$>e\ta q\u0003f\u000bv=p\u0017h\u000b$\u0000e\u0003a@"));
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprkbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u0000O\u0010G\u0011");
         case 1:
            return sprvih.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u0001i\u000fj;t\u001ea\u001c");
         case 2:
            return sprkbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u001dC\u0013@>A\u0005K\u0000");
         case 3:
            return sprvih.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"a\u001ap\u000bv;t\u001ea\u001c");
         case 4:
            return sprkbb.spr_u2156__u201C_/* $VF was: spr⅖“ */(">K\u0006Z\u0017\\>A\u0005K\u0000");
         case 57:
            return sprvih.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u001bi\fa\u001cM\u0000@\u000fw\u0006");
         case 255:
            return sprkbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u001d@\u0017");
         default:
            return sprvih.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0000o\u0000k\u0019jNT\u000fc\u000bJ\u001bi\fa\u001cW\u001a}\u0002aNr\u000fh\u001ba@");
      }
   }
}
