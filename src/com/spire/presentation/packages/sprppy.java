package com.spire.presentation.packages;

public final class sprppy {
   public static final long spr_u2026_ = 2L;
   public static final long spr_u203C_ = 4L;
   public static final int spr_u201D_ = 3;
   public static final long spr_u2031_ = 1L;

   public static long[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      long[] along = new long[3];
      boolean flag = true;
      along[0] = 1L;
      along[1] = 2L;
      along[2] = 4L;
      return along;
   }

   public static String spr_u2532__u2515_/* $VF was: spr┲┕ */(long i) {
      if (1L == i) {
         return sprjil.spr_u2156__u201C_/* $VF was: spr⅖“ */("vyhVD@c~UsR");
      } else if (2L == i) {
         return spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u007f<P\u0010F7x\u0001u\u0006F3u\u0002z\u0006q\fu\u0007|\u0011");
      } else {
         return 4L == i ? sprjil.spr_u2156__u201C_/* $VF was: spr⅖“ */("tyhVD@c~UsR@eK{") : spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */("6w\bw\fn\r9&j7X!U&_/X$JCo\u0002u\u0016|M");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3;
      int k1 = 5 << 4 ^ 2 << 2 ^ 1;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      int i1 = k;
      byte b0 = 5;

      while (i1 >= 0) {
         j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   public static String spr_u2583__u2515_/* $VF was: spr▃┕ */(long i) {
      if (1L == i) {
         return sprjil.spr_u2156__u201C_/* $VF was: spr⅖“ */("vy~lc~UsR");
      } else if (2L == i) {
         return spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u0005P\u0010M\u0002{\u000f|3u\u0002z\u0006q\fu\u0007|\u0011");
      } else {
         return 4L == i ? sprjil.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\QVDKV}[zeK{") : spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */("6w\bw\fn\r9&j7X!U&_/X$JCo\u0002u\u0016|M");
      }
   }

   public static long spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprjil.spr_u2156__u201C_/* $VF was: spr⅖“ */("vyhVD@c~UsR").equals(s)) {
         return 1L;
      } else if (spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u007f<P\u0010F7x\u0001u\u0006F3u\u0002z\u0006q\fu\u0007|\u0011").equals(s)) {
         return 2L;
      } else if (sprjil.spr_u2156__u201C_/* $VF was: spr⅖“ */("tyhVD@c~UsR@eK{").equals(s)) {
         return 4L;
      } else {
         throw new IllegalArgumentException(spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\rr\rv\u0014wC\\\u0010M\"[/\\%U\"^09\rx\u000e|M"));
      }
   }
}
