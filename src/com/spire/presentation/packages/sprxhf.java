package com.spire.presentation.packages;

public class sprxhf implements sprbj {
   public static final int spr_u201C_ = 50;
   private int spr_u2018_;
   public static final int spr_u2020_ = 11;
   private int spr_u2026_;
   private sprgf spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public sprxhf(sprgf sprgf) {
      this(11, 50, sprgf);
   }

   public sprxhf(int i, int j, int k) {
      this(i, j, k, null);
   }

   public sprxhf(int i, sprgf sprgf) {
      if (i < 1) {
         throw new IllegalArgumentException(spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\\.\u0019$P-\\wT\"J#\u00195\\wI8J>M>O2"));
      }

      sprxhf sprxhf = this;
      this.spr_u201D_ = 0;

      for (this.spr_u2026_ = 1; sprxhf.spr_u2026_ < i; this.spr_u201D_++) {
         sprxhf = this;
         this.spr_u2026_ <<= 1;
      }

      this.spr_u2018_ = this.spr_u2026_ >>> 1;
      this.spr_u2018_ = this.spr_u2018_ / this.spr_u201D_;
      this.spr_u2031_ = sprrgf.spr_u2026__u2020_/* $VF was: spr…† */(this.spr_u201D_);
      this.spr_u203C_ = sprgf;
   }

   public sprxhf() {
      this(11, 50);
   }

   public sprxhf(int i, int j, int k, sprgf sprgf) {
      this.spr_u201D_ = i;
      if (i < 1) {
         throw new IllegalArgumentException(sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fb\u000f7\u00116B \u0007b\u0012-\u0011+\u0016+\u0014'"));
      }

      if (i > 32) {
         throw new IllegalArgumentException(spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("wTwP$\u0019#V8\u0019;X%^2"));
      }

      this.spr_u2026_ = 1 << i;
      this.spr_u2018_ = j;
      if (j < 0) {
         throw new IllegalArgumentException(sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016b\u000f7\u00116B \u0007b\u0012-\u0011+\u0016+\u0014'"));
      }

      if (j > this.spr_u2026_) {
         throw new IllegalArgumentException(spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\u0019:L$Mw[2\u0019;\\$JwM?X9\u00199\u0019j\u0019eg:"));
      }

      if (sprrgf.spr_u252F__u2021_/* $VF was: spr┯‡ */(k) == i && sprrgf.spr_u203B__u2020_/* $VF was: spr※† */(k)) {
         this.spr_u2031_ = k;
         this.spr_u203C_ = sprgf;
      } else {
         throw new IllegalArgumentException(
            sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0012-\u000e;\f-\u000f+\u0003.B+\u0011b\f-\u0016b\u0003b\u0004+\u0007.\u0006b\u0012-\u000e;\f-\u000f+\u0003.B$\r0B\u0005$jP\u001c\u000fk"
            )
         );
      }
   }

   public int spr_u2103__u2020_/* $VF was: spr℃† */() {
      return this.spr_u2031_;
   }

   public sprxhf(int i, int j) {
      this(i, j, null);
   }

   public int spr_u2449__u2046_/* $VF was: spr⑉⁆ */() {
      return this.spr_u2018_;
   }

   public int spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u2026_;
   }

   public sprxhf(int i) {
      this(i, null);
   }

   public sprxhf(int i, int j, sprgf sprgf) {
      if (i < 1) {
         throw new IllegalArgumentException(spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("TwT\"J#\u00195\\wI8J>M>O2"));
      }

      if (i > 32) {
         throw new IllegalArgumentException(sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fb\u000b1B6\r-B.\u00030\u0005'"));
      }

      this.spr_u201D_ = i;
      this.spr_u2026_ = 1 << i;
      if (j < 0) {
         throw new IllegalArgumentException(spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("MwT\"J#\u00195\\wI8J>M>O2"));
      }

      if (j > this.spr_u2026_) {
         throw new IllegalArgumentException(sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */("6B/\u00171\u0016b\u0000'B.\u00071\u0011b\u0016*\u0003,B,B\u007fBp</"));
      }

      this.spr_u2018_ = j;
      this.spr_u2031_ = sprrgf.spr_u2026__u2020_/* $VF was: spr…† */(i);
      this.spr_u203C_ = sprgf;
   }

   public int spr_u21AE__u2042_/* $VF was: spr↮⁂ */() {
      return this.spr_u201D_;
   }
}
