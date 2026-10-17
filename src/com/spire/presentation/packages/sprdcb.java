package com.spire.presentation.packages;

import com.spire.presentation.charts.entity.ChartTextArea;

public class sprdcb implements sprt {
   private int spr_u2018_;
   public static final int spr_u2020_ = 50;
   public static final int spr_u2026_ = 11;
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public sprdcb(int i, int j, int k) throws IllegalArgumentException {
      this.spr_u2031_ = i;
      if (i < 1) {
         throw new IllegalArgumentException(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("o[o\u000eq\u000f\"\u0019g[r\u0014q\u0012v\u0012t\u001e"));
      }

      if (i > 32) {
         throw new IllegalArgumentException(sprchk.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\u000b<\u000foFh\tsFp\u0007n\u0001y"));
      }

      this.spr_u203C_ = 1 << i;
      this.spr_u201D_ = j;
      if (j < 0) {
         throw new IllegalArgumentException(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("v[o\u000eq\u000f\"\u0019g[r\u0014q\u0012v\u0012t\u001e"));
      }

      if (j > this.spr_u203C_) {
         throw new IllegalArgumentException(sprchk.spr_u2156__u201C_/* $VF was: spr⅖“ */("hFq\u0013o\u0012<\u0004yFp\u0003o\u0015<\u0012t\u0007rFrF!F.8q"));
      }

      if (sprhna.spr_u252F__u2021_/* $VF was: spr┯‡ */(k) == i && sprhna.spr_u203B__u2020_/* $VF was: spr※† */(k)) {
         this.spr_u2018_ = k;
      } else {
         throw new IllegalArgumentException(
            ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "r\u0014n\u0002l\u0014o\u0012c\u0017\"\u0012q[l\u0014v[c[d\u0012g\u0017f[r\u0014n\u0002l\u0014o\u0012c\u0017\"\u001dm\t\"<DS0%oR"
            )
         );
      }
   }

   public int spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u203C_;
   }

   public int spr_u2449__u2046_/* $VF was: spr⑉⁆ */() {
      return this.spr_u201D_;
   }

   public sprdcb(int i) throws IllegalArgumentException {
      if (i < 1) {
         throw new IllegalArgumentException(sprchk.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0003eFo\u000ff\u0003<\u000bi\u0015hF~\u0003<\u0016s\u0015u\u0012u\u0010y"));
      }

      sprdcb sprdcb = this;
      this.spr_u2031_ = 0;

      for (this.spr_u203C_ = 1; sprdcb.spr_u203C_ < i; this.spr_u2031_++) {
         sprdcb = this;
         this.spr_u203C_ <<= 1;
      }

      this.spr_u201D_ = this.spr_u203C_ >>> 1;
      this.spr_u201D_ = this.spr_u201D_ / this.spr_u2031_;
      this.spr_u2018_ = sprhna.spr_u2026__u2020_/* $VF was: spr…† */(this.spr_u2031_);
   }

   public sprdcb(int i, int j) throws IllegalArgumentException {
      if (i < 1) {
         throw new IllegalArgumentException(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("o[o\u000eq\u000f\"\u0019g[r\u0014q\u0012v\u0012t\u001e"));
      }

      if (i > 32) {
         throw new IllegalArgumentException(sprchk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b<\u000foFh\tsFp\u0007n\u0001y"));
      }

      this.spr_u2031_ = i;
      this.spr_u203C_ = 1 << i;
      if (j < 0) {
         throw new IllegalArgumentException(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("v[o\u000eq\u000f\"\u0019g[r\u0014q\u0012v\u0012t\u001e"));
      }

      if (j > this.spr_u203C_) {
         throw new IllegalArgumentException(sprchk.spr_u2156__u201C_/* $VF was: spr⅖“ */("hFq\u0013o\u0012<\u0004yFp\u0003o\u0015<\u0012t\u0007rFrF!F.8q"));
      }

      this.spr_u201D_ = j;
      this.spr_u2018_ = sprhna.spr_u2026__u2020_/* $VF was: spr…† */(i);
   }

   public sprdcb() {
      this(11, 50);
   }

   public int spr_u21AE__u2042_/* $VF was: spr↮⁂ */() {
      return this.spr_u2031_;
   }

   public int spr_u2103__u2020_/* $VF was: spr℃† */() {
      return this.spr_u2018_;
   }
}
