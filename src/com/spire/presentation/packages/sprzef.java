package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;

public class sprzef implements AlgorithmParameterSpec {
   private final int spr_u2022_;
   private final int spr_u00AE_;
   public static final String spr_u00A9_ = "SHA-1";
   public static final String spr_u2019_ = "SHA-384";
   public static final int spr_u00B6_ = 50;
   public static final String spr_u201C_ = "SHA-224";
   public static final int spr_u2018_ = 11;
   public static final String spr_u2020_ = "SHA-256";
   private final String spr_u2026_;
   public static final String spr_u203C_ = "SHA-512";
   private final int spr_u201D_;
   private int spr_u2031_;

   public int spr_u21AE__u2042_/* $VF was: spr↮⁂ */() {
      return this.spr_u201D_;
   }

   public sprzef(int i, int j) {
      this(i, j, "SHA-256");
   }

   public String spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u2026_;
   }

   public sprzef(int i) {
      this(i, "SHA-256");
   }

   public sprzef() {
      this(11, 50, "SHA-256");
   }

   public int spr_u2449__u2046_/* $VF was: spr⑉⁆ */() {
      return this.spr_u00AE_;
   }

   public sprzef(int i, int j, int k) {
      this(i, j, k, "SHA-256");
   }

   public sprzef(int i, int j, String s) {
      if (i < 1) {
         throw new IllegalArgumentException(sprvse.spr_u2156__u201C_/* $VF was: spr⅖“ */("@;@n^o\ryH;]t^rYr[~"));
      }

      if (i > 32) {
         throw new IllegalArgumentException(spryky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010r\u0014!]&\u0012=]>\u001c \u001a7"));
      }

      this.spr_u201D_ = i;
      this.spr_u2022_ = 1 << i;
      if (j < 0) {
         throw new IllegalArgumentException(sprvse.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y;@n^o\ryH;]t^rYr[~"));
      }

      if (j > this.spr_u2022_) {
         throw new IllegalArgumentException(spryky.spr_u2156__u201C_/* $VF was: spr⅖“ */("&]?\b!\tr\u001f7]>\u0018!\u000er\t:\u001c<]<]o]`#?"));
      }

      this.spr_u00AE_ = j;
      this.spr_u2031_ = sprrgf.spr_u2026__u2020_/* $VF was: spr…† */(i);
      this.spr_u2026_ = s;
   }

   public sprzef(int i, String s) {
      if (i < 1) {
         throw new IllegalArgumentException(sprvse.spr_u2156__u201C_/* $VF was: spr⅖“ */("pHb\rhDaH;@n^o\ryH;]t^rYr[~"));
      }

      int j = 0;

      byte b0;
      for (byte b1 = b0 = 1; b1 < i; b1 = b0) {
         j++;
         b0 <<= 1;
      }

      this.spr_u00AE_ = (b0 >>> 1) / j;
      this.spr_u201D_ = j;
      this.spr_u2022_ = b0;
      this.spr_u2031_ = sprrgf.spr_u2026__u2020_/* $VF was: spr…† */(j);
      this.spr_u2026_ = s;
   }

   public sprzef(int i, int j, int k, String s) {
      this.spr_u201D_ = i;
      if (i < 1) {
         throw new IllegalArgumentException(spryky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010r\u0010'\u000e&]0\u0018r\r=\u000e;\t;\u000b7"));
      }

      if (i > 32) {
         throw new IllegalArgumentException(sprvse.spr_u2156__u201C_/* $VF was: spr⅖“ */(";@;Dh\roBt\rwLiJ~"));
      }

      this.spr_u2022_ = 1 << i;
      this.spr_u00AE_ = j;
      if (j < 0) {
         throw new IllegalArgumentException(spryky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tr\u0010'\u000e&]0\u0018r\r=\u000e;\t;\u000b7"));
      }

      if (j > this.spr_u2022_) {
         throw new IllegalArgumentException(sprvse.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\rvXhY;O~\rwHh^;YsLu\ru\r&\r)sv"));
      }

      if (sprrgf.spr_u252F__u2021_/* $VF was: spr┯‡ */(k) == i && sprrgf.spr_u203B__u2020_/* $VF was: spr※† */(k)) {
         this.spr_u2031_ = k;
         this.spr_u2026_ = s;
      } else {
         throw new IllegalArgumentException(
            spryky.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\r=\u0011+\u0013=\u0010;\u001c>];\u000er\u0013=\tr\u001cr\u001b;\u0018>\u0019r\r=\u0011+\u0013=\u0010;\u001c>]4\u0012 ]\u0015;zO\f\u0010{"
            )
         );
      }
   }

   public int spr_u2103__u2020_/* $VF was: spr℃† */() {
      return this.spr_u2031_;
   }

   public int spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u2022_;
   }
}
