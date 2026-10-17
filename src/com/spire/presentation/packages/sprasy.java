package com.spire.presentation.packages;

public final class sprasy {
   public static final long spr_u00AE_ = 262144L;
   public static final long spr_u00A9_ = 8L;
   public static final int spr_u2019_ = 10;
   public static final long spr_u00B6_ = 1048576L;
   public static final long spr_u201C_ = 524288L;
   public static final long spr_u2018_ = 131072L;
   public static final long spr_u2020_ = 1L;
   public static final long spr_u2026_ = 65536L;
   public static final long spr_u203C_ = 2L;
   public static final long spr_u201D_ = 4L;
   public static final long spr_u2031_ = 16L;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 3 << 1;
      int k1 = 5 << 3;
      int l1 = 5 << 4 ^ 5;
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

   public static long spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprhcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("@;^\br8g>^n^\u0019^\u001en3r)s<h3^\u000fn)`)h2o").equals(s)) {
         return 1048576L;
      } else if (sprove.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\ A\u0013m#x%AuA\u0002A\u0014q2\u007f2w)p\u0019]#p2{4A\u0007k2q").equals(s)) {
         return 524288L;
      } else if (sprhcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("B;^\br8g>^n^\u0019^\r`/`1m8m").equals(s)) {
         return 262144L;
      } else if (sprove.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002x\u0019K5{ }\u0019-\u0019Z\u0019U#g\u0019V'l5v").equals(s)) {
         return 131072L;
      } else if (sprhcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("D;^\br8g>^n^\u0019^\u001bh1m\u0002I<s.i").equals(s)) {
         return 65536L;
      } else if (sprove.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000x%AuA\u0002A\u0005q(m2l'w(A\u0014q2\u007f2w)p").equals(s)) {
         return 16L;
      } else if (sprhcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ag>^n^\u0019^\u000fn)`)h2o\u0002B8o)d/^\u001ct)n").equals(s)) {
         return 8L;
      } else if (sprove.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000ex%AuA\u0002A\u0016\u007f4\u007f*r#r").equals(s)) {
         return 4L;
      } else if (sprhcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("H;b\u00022\u0002E\u0002J8x\u0002I<s.i").equals(s)) {
         return 2L;
      } else if (sprove.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fx%AuA\u0002A\u0000w*r\u0019V'l5v").equals(s)) {
         return 1L;
      } else {
         throw new IllegalArgumentException(sprhcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bo6o2v3!\u0018r\u000eu$m82\u0019G1`:r}o<l8/"));
      }
   }

   public static String spr_u2532__u2515_/* $VF was: spr┲┕ */(long i) {
      if (1048576L == i) {
         return sprove.spr_u2156__u201C_/* $VF was: spr⅖“ */("_ A\u0013m#x%AuA\u0002A\u0005q(m2l'w(A\u0014q2\u007f2w)p");
      } else if (524288L == i) {
         return sprhcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("C;^\br8g>^n^\u0019^\u000fn)`)h2o\u0002B8o)d/^\u001ct)n");
      } else if (262144L == i) {
         return sprove.spr_u2156__u201C_/* $VF was: spr⅖“ */("] A\u0013m#x%AuA\u0002A\u0016\u007f4\u007f*r#r");
      } else if (131072L == i) {
         return sprhcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019g\u0002T.d;b\u00022\u0002E\u0002J8x\u0002I<s.i");
      } else if (65536L == i) {
         return sprove.spr_u2156__u201C_/* $VF was: spr⅖“ */("[ A\u0013m#x%AuA\u0002A\u0000w*r\u0019V'l5v");
      } else if (16L == i) {
         return sprhcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bg>^n^\u0019^\u001en3r)s<h3^\u000fn)`)h2o");
      } else if (8L == i) {
         return sprove.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001x%AuA\u0002A\u0014q2\u007f2w)p\u0019]#p2{4A\u0007k2q");
      } else if (4L == i) {
         return sprhcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015g>^n^\u0019^\r`/`1m8m");
      } else if (2L == i) {
         return sprove.spr_u2156__u201C_/* $VF was: spr⅖“ */("W }\u0019-\u0019Z\u0019U#g\u0019V'l5v");
      } else {
         return 1L == i
            ? sprhcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017g>^n^\u0019^\u001bh1m\u0002I<s.i")
            : sprove.spr_u2156__u201C_/* $VF was: spr⅖“ */("K(u(q1pf[5M2g*{uZ\u0000r'y5>0\u007f*k#0");
      }
   }

   public static long[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      long[] along = new long[10];
      boolean flag = true;
      along[0] = 1048576L;
      along[1] = 524288L;
      along[2] = 262144L;
      along[3] = 131072L;
      along[4] = 65536L;
      along[5] = 16L;
      along[6] = 8L;
      along[7] = 4L;
      along[8] = 2L;
      along[9] = 1L;
      return along;
   }

   public static String spr_u2583__u2515_/* $VF was: spr▃┕ */(long i) {
      if (1048576L == i) {
         return sprhcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cg\br8g>2\u0019B2o.u/`4o\u000fn)`)h2o");
      } else if (524288L == i) {
         return sprove.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\ K5{ }uZ\u0014q2\u007f2w)p\u0005{(j#l\u0007k2q");
      } else if (262144L == i) {
         return sprhcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("B;T.d;bnE\r`/`1m8m");
      } else if (131072L == i) {
         return sprove.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z K5{ }uZ\r{?V'l5v");
      } else if (65536L == i) {
         return sprhcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018g\br8g>2\u0019G4m1I<s.i");
      } else if (16L == i) {
         return sprove.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000x%-\u0002])p5j4\u007f/p\u0014q2\u007f2w)p");
      } else if (8L == i) {
         return sprhcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("F;bnE\u000fn)`)h2o\u001ed3u8s\u001ct)n");
      } else if (4L == i) {
         return sprove.spr_u2156__u201C_/* $VF was: spr⅖“ */("V }uZ\u0016\u007f4\u007f*r#r");
      } else if (2L == i) {
         return sprhcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("H;bnE\u0016d$I<s.i");
      } else {
         return 1L == i ? sprove.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fx%-\u0002X/r*V'l5v") : sprhcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("T3j3n*o}D.R)x1dnE\u001bm<f.!+`1t8/");
      }
   }
}
