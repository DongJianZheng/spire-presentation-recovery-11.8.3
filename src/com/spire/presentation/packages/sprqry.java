package com.spire.presentation.packages;

public final class sprqry {
   public static final int spr_uFE3B_ = 10;
   public static final int spr_u203B_ = 5;
   public static final int spr_u00A7_ = 9;
   public static final int spr_u2046_ = 3;
   public static final int spr_u2122_ = 1;
   public static final int spr_u2021_ = 8;
   public static final int spr_u2022_ = 6;
   public static final int spr_u00AE_ = 12;
   public static final int spr_u00A9_ = 15;
   public static final int spr_u2019_ = 16;
   public static final int spr_u00B6_ = 7;
   public static final int spr_u201C_ = 14;
   public static final int spr_u2018_ = 17;
   public static final int spr_u2020_ = 2;
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 13;
   public static final int spr_u201D_ = 11;
   public static final int spr_u2031_ = 4;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[17];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      aint[6] = 6;
      aint[7] = 7;
      aint[8] = 8;
      aint[9] = 9;
      aint[10] = 10;
      aint[11] = 11;
      aint[12] = 12;
      aint[13] = 13;
      aint[14] = 14;
      aint[15] = 15;
      aint[16] = 16;
      return aint;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 3;
      int k1 = 2 << 3 ^ 2;
      int l1 = 4 << 3 ^ 5;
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

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("$%\u001a").equals(s)) {
         return 0;
      } else if ("Product".equals(s)) {
         return 1;
      } else if (sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000O)").equals(s)) {
         return 2;
      } else if (sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u0015#\u0018<\u0002$\u0012").equals(s)) {
         return 3;
      } else if (sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000O#").equals(s)) {
         return 4;
      } else if (sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */(":1\u000f").equals(s)) {
         return 5;
      } else if (sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("o+").equals(s)) {
         return 6;
      } else if (sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */(":?\u0013").equals(s)) {
         return 7;
      } else if (sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fy\u0019G#y\u007f").equals(s)) {
         return 8;
      } else if (sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("$9\u0019").equals(s)) {
         return 9;
      } else if (sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eI>").equals(s)) {
         return 10;
      } else if (sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("4?\u0004\u000f6\u000f#1\u0019\u000fE").equals(s)) {
         return 11;
      } else if (sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eO#y\fy\u0019G#y\u007f").equals(s)) {
         return 12;
      } else if (sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003\u0006\"\u0003").equals(s)) {
         return 13;
      } else if (sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eS y\fH*J(").equals(s)) {
         return 14;
      } else if (sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("2<\u001b9\u0007#\u0012").equals(s)) {
         return 15;
      } else if (sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019G#").equals(s)) {
         return 16;
      } else {
         throw new IllegalArgumentException(
            sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\">\u001c>\u0018'\u0019p2#05\u0018=\u0012$\u0005)0%\u001e4\u0012p\u00191\u001a5Y")
         );
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eS ");
         case 1:
            return "Product";
         case 2:
            return sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */(":9\u0013");
         case 3:
            return sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("g/U\"J8R(");
         case 4:
            return sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */(":9\u0019");
         case 5:
            return sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000G5");
         case 6:
            return sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u0011");
         case 7:
            return sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000I)");
         case 8:
            return sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u0004\u0016>E");
         case 9:
            return sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eO#");
         case 10:
            return sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("4?\u0004");
         case 11:
            return sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\"U\fr,H\u007f");
         case 12:
            return sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003\u001e>6\u0004\u0016>E");
         case 13:
            return sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("u<T9");
         case 14:
            return sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003\u0002=6>\u0010<\u0012");
         case 15:
            return sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bJ!O=U(");
         case 16:
            return sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("#1\u0019");
         default:
            return sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("s#M#I:Hmc>a(I C9T4a8O)CmP,J8Cc");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("$%\u001a");
         case 1:
            return "Product";
         case 2:
            return sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000O)");
         case 3:
            return sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u0015#\u0018<\u0002$\u0012");
         case 4:
            return sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000O#");
         case 5:
            return sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */(":1\u000f");
         case 6:
            return sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("o+");
         case 7:
            return sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */(":?\u0013");
         case 8:
            return sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fy\u0019G#y\u007f");
         case 9:
            return sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("$9\u0019");
         case 10:
            return sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eI>");
         case 11:
            return sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("4?\u0004\u000f6\u000f#1\u0019\u000fE");
         case 12:
            return sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eO#y\fy\u0019G#y\u007f");
         case 13:
            return sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003\u0006\"\u0003");
         case 14:
            return sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eS y\fH*J(");
         case 15:
            return sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("2<\u001b9\u0007#\u0012");
         case 16:
            return sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019G#");
         default:
            return sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0005\u0019;\u0019?\u0000>W\u0015\u0004\u0017\u0012?\u001a5\u0003\"\u000e\u0017\u00029\u00135W&\u0016<\u00025Y"
            );
      }
   }
}
