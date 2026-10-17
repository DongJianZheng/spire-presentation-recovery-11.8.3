package com.spire.presentation.packages;

@sprtea
public final class sprnjo {
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 2;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 1:

            return sprkto.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0016\u0001\b\u0006\u0018\u0010\u0019\u0011\u0012\u0017\u0014\t\u0018\u0006\u001c\u0012\u001e\u0016\u0012"
            );
         case 2:
            return sprcxm.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u001d}\u001an\u0016a\u0012u\u0010q\u001c");
         default:
            return sprkto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00109.9* +w\u0000:#\u001674\u0001>72&#,8+w36)\" y");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 1:

            return sprcxm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018f\u0006a\u0016w\u0017v\u001cp\u001an\u0016a\u0012u\u0010q\u001c");
         case 2:
            return sprkto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u0013\u001a\u0014\t\u0018\u0006\u001c\u0012\u001e\u0016\u0012");
         default:
            return sprcxm.spr_u2156__u201C_/* $VF was: spr⅖“ */("w7I7M.Lyg4D\u0018P:f0P<A-K6LyT8N,Gw");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return new int[]{1, 2};
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprkto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\u0001\b\u0006\u0018\u0010\u0019\u0011\u0012\u0017\u0014\t\u0018\u0006\u001c\u0012\u001e\u0016\u0012")
         .equals(s)) {
         return 1;
      } else if (sprcxm.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u001d}\u001an\u0016a\u0012u\u0010q\u001c").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprkto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002+<+829e\u0012(1\u0004%&\u0013,% 41>*9e9$: y"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 5;
      int l1 = (2 ^ 5) << 4 ^ 3;
      int i2 = (3 ^ 5) << 3 ^ 5;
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
