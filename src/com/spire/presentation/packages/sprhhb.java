package com.spire.presentation.packages;

import com.spire.presentation.charts.entity.ChartLegend;
import java.security.InvalidParameterException;
import java.security.spec.AlgorithmParameterSpec;

public class sprhhb implements AlgorithmParameterSpec {
   private int spr_u2018_;
   private int spr_u2020_;
   public static final int spr_u2026_ = 50;
   private int spr_u203C_;
   private int spr_u201D_;
   public static final int spr_u2031_ = 11;

   public int spr_u2103__u2020_/* $VF was: spr℃† */() {
      return this.spr_u201D_;
   }

   public int spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u2018_;
   }

   public sprhhb(int i, int j) throws InvalidParameterException {
      if (i < 1) {
         throw new InvalidParameterException(spriad.spr_u2156__u201C_/* $VF was: spr⅖“ */("3T3\u0001-\u0000~\u0016;T.\u001b-\u001d*\u001d(\u0011"));
      }

      if (i > 32) {
         throw new InvalidParameterException(ChartLegend.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u0011\u0013BZE\u0015^Z]\u001bC\u001dT"));
      }

      this.spr_u2020_ = i;
      this.spr_u2018_ = 1 << i;
      if (j < 0) {
         throw new InvalidParameterException(spriad.spr_u2156__u201C_/* $VF was: spr⅖“ */("*T3\u0001-\u0000~\u0016;T.\u001b-\u001d*\u001d(\u0011"));
      }

      if (j > this.spr_u2018_) {
         throw new InvalidParameterException(
            ChartLegend.spr_u2156__u201C_/* $VF was: spr⅖“ */("EZ\\\u000fB\u000e\u0011\u0018TZ]\u001fB\t\u0011\u000eY\u001b_Z_Z\fZ\u0003$\\")
         );
      }

      this.spr_u203C_ = j;
      this.spr_u201D_ = sprhna.spr_u2026__u2020_/* $VF was: spr…† */(i);
   }

   public sprhhb(int i) throws InvalidParameterException {
      if (i < 1) {
         throw new InvalidParameterException(spriad.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f;\r~\u00077\u000e;T3\u0001-\u0000~\u0016;T.\u001b-\u001d*\u001d(\u0011"));
      }

      sprhhb sprhhb = this;
      this.spr_u2020_ = 0;

      for (this.spr_u2018_ = 1; sprhhb.spr_u2018_ < i; this.spr_u2020_++) {
         sprhhb = this;
         this.spr_u2018_ <<= 1;
      }

      this.spr_u203C_ = this.spr_u2018_ >>> 1;
      this.spr_u203C_ = this.spr_u203C_ / this.spr_u2020_;
      this.spr_u201D_ = sprhna.spr_u2026__u2020_/* $VF was: spr…† */(this.spr_u2020_);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 3 ^ 5;
      int l1 = 5 << 3 ^ 3;
      int i2 = 3 << 3;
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

   public sprhhb() {
      this(11, 50);
   }

   public int spr_u21AE__u2042_/* $VF was: spr↮⁂ */() {
      return this.spr_u2020_;
   }

   public int spr_u2449__u2046_/* $VF was: spr⑉⁆ */() {
      return this.spr_u203C_;
   }

   public sprhhb(int i, int j, int k) throws InvalidParameterException {
      this.spr_u2020_ = i;
      if (i < 1) {
         throw new InvalidParameterException(ChartLegend.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u0011\u0017D\tEZS\u001f\u0011\n^\tX\u000eX\fT"));
      }

      if (i > 32) {
         throw new InvalidParameterException(spriad.spr_u2156__u201C_/* $VF was: spr⅖“ */("T3T7\u0007~\u00001\u001b~\u0018?\u00069\u0011"));
      }

      this.spr_u2018_ = 1 << i;
      this.spr_u203C_ = j;
      if (j < 0) {
         throw new InvalidParameterException(ChartLegend.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e\u0011\u0017D\tEZS\u001f\u0011\n^\tX\u000eX\fT"));
      }

      if (j > this.spr_u2018_) {
         throw new InvalidParameterException(
            spriad.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000~\u0019+\u0007*T<\u0011~\u0018;\u0007-T*\u001c?\u001a~\u001a~I~F\u0000\u0019")
         );
      }

      if (sprhna.spr_u252F__u2021_/* $VF was: spr┯‡ */(k) == i && sprhna.spr_u203B__u2020_/* $VF was: spr※† */(k)) {
         this.spr_u201D_ = k;
      } else {
         throw new InvalidParameterException(
            ChartLegend.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\n^\u0016H\u0014^\u0017X\u001b]ZX\t\u0011\u0014^\u000e\u0011\u001b\u0011\u001cX\u001f]\u001e\u0011\n^\u0016H\u0014^\u0017X\u001b]ZW\u0015CZv<\u0019Ho\u0017\u0018"
            )
         );
      }
   }
}
