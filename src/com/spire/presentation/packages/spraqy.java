package com.spire.presentation.packages;

public final class spraqy {
   public static final long spr_u201C_ = 5L;
   public static final long spr_u2018_ = 2L;
   public static final long spr_u2020_ = 3L;
   public static final long spr_u2026_ = 0L;
   public static final long spr_u203C_ = 4L;
   public static final long spr_u201D_ = 1L;
   public static final int spr_u2031_ = 6;

   public static long spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprcmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("7`5`2r>|-L\u0015u<`?g").equals(s)) {
         return 0L;
      } else if (sprdtq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"B B'P+^8n\u000b^:S#T").equals(s)) {
         return 1L;
      } else if (sprcmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("7`5`2r>|-L\bz9{").equals(s)) {
         return 2L;
      } else if (sprdtq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\<^<Y.U F\u0010b'P?T").equals(s)) {
         return 3L;
      } else if (sprcmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("~)|){;w5d\u0005W(r-z4t").equals(s)) {
         return 4L;
      } else if (sprdtq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\<^<Y.U F\u0010t\"S B<n\u0000C\u0010t!V=P9T").equals(s)) {
         return 5L;
      } else {
         throw new IllegalArgumentException(sprcmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("F4x4|-}z^\t\\\t[\u001bW\u0015D\u000eJ\nVz};~?="));
      }
   }

   public static long[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      long[] along = new long[6];
      boolean flag = true;
      along[0] = 0L;
      along[1] = 1L;
      along[2] = 2L;
      along[3] = 3L;
      along[4] = 4L;
      along[5] = 5L;
      return along;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ (3 ^ 5) << 1;
      int k1 = 5 << 4 ^ 3;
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

   public static String spr_u2583__u2515_/* $VF was: spr▃┕ */(long i) {
      if (0L == i) {
         return sprdtq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\<^<Y.U F\u0000W)B*E");
      } else if (1L == i) {
         return sprcmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("~)|){;w5d\u001e|/q6v");
      } else if (2L == i) {
         return sprdtq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\<^<Y.U F\u001dX,Y");
      } else if (3L == i) {
         return sprcmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("7`5`2r>|-@2r*v");
      } else if (4L == i) {
         return sprdtq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"B B'P+^8u=P8X!V");
      } else {
         return 5L == i
            ? sprcmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("7`5`2r>|-V7q5`)\\(V4t(r,v")
            : sprdtq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a_$_ F!\u0011\u0002b\u0000b\u0007p\u000b~\u0018e\u0016a\n\u00119P#D*\u001f");
      }
   }

   public static String spr_u2532__u2515_/* $VF was: spr┲┕ */(long i) {
      if (0L == i) {
         return sprcmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("7`5`2r>|-L\u0015u<`?g");
      } else if (1L == i) {
         return sprdtq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"B B'P+^8n\u000b^:S#T");
      } else if (2L == i) {
         return sprcmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("7`5`2r>|-L\bz9{");
      } else if (3L == i) {
         return sprdtq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\<^<Y.U F\u0010b'P?T");
      } else if (4L == i) {
         return sprcmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("~)|){;w5d\u0005W(r-z4t");
      } else {
         return 5L == i
            ? sprdtq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\<^<Y.U F\u0010t\"S B<n\u0000C\u0010t!V=P9T")
            : sprcmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f}1}5d43\u0017@\u0015@\u0012R\u001e\\\rG\u0003C\u001f3,r6f?=");
      }
   }
}
