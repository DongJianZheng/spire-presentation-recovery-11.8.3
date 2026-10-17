package com.spire.presentation.packages;

public class sprpkea {
   public double[] spr_u00B6_;
   public double spr_u201C_;
   public double[] spr_u2018_;
   public double spr_u2020_;
   public double[] spr_u2026_;
   public double[] spr_u203C_;
   public final int spr_u201D_;
   public double spr_u2031_;

   public sprpkea(sprnkea sprnkea) {
      double[] adouble3 = new double[4];
      boolean flag3 = true;
      adouble3[0] = 0.0;
      adouble3[1] = 0.0;
      adouble3[2] = 0.0;
      adouble3[3] = 0.0;
      this.spr_u2018_ = adouble3;
      double[] adouble2 = new double[4];
      boolean flag1 = true;
      adouble2[0] = -8.988465674311579E307;
      adouble2[1] = -8.988465674311579E307;
      adouble2[2] = -8.988465674311579E307;
      adouble2[3] = -8.988465674311579E307;
      this.spr_u2026_ = adouble2;
      double[] adouble1 = new double[4];
      boolean flag = true;
      adouble1[0] = 8.988465674311579E307;
      adouble1[1] = 8.988465674311579E307;
      adouble1[2] = 8.988465674311579E307;
      adouble1[3] = 8.988465674311579E307;
      this.spr_u00B6_ = adouble1;
      this.spr_u2031_ = 0.0;
      this.spr_u201C_ = -8.988465674311579E307;
      this.spr_u2020_ = 8.988465674311579E307;
      double[] adouble = new double[4];
      boolean flag2 = true;
      adouble[0] = -8.988465674311579E307;
      adouble[1] = -8.988465674311579E307;
      adouble[2] = -8.988465674311579E307;
      adouble[3] = 8.988465674311579E307;
      this.spr_u203C_ = adouble;
      this.spr_u201D_ = sprnkea.spr_u201C_;
      if (sprnkea.spr_u201C_ < 3) {
         throw new sprseea(sprgjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fw$} V,t I1{1ieu+v<:2u7q6:#u7:\u0017]\u0007:h:\u0017]\u0007["));
      }

      int i = 0;

      int j;
      for (int i1 = j = 0; i1 < sprnkea.spr_u00A9_.spr_u2021_; i1 = ++j) {
         double d0 = 0.0;

         for (int k = i = this.spr_u201D_ - 1; k >= 0; k = --i) {
            double d1 = sprrmea.spr_u2593__u00AC__uFEFF__u2014_/* $VF was: spr▓¬﻿— */(sprnkea, sprnkea.spr_u2018_[j * this.spr_u201D_]);
            if (i < 3) {
               d0 += d1;
            }

            this.spr_u2018_[i] = this.spr_u2018_[i] + d1;
            if (d1 > this.spr_u2026_[i]) {
               this.spr_u2026_[i] = d1;
            }

            if (d1 < this.spr_u00B6_[i]) {
               this.spr_u00B6_[i] = d1;
            }

            double d2;
            if (j >= this.spr_u201D_ && (d2 = Math.abs(d1 - sprrmea.spr_u2593__u00AC__uFEFF__u2014_/* $VF was: spr▓¬﻿— */(sprnkea, sprnkea.spr_u2018_[j - this.spr_u201D_]))) > this.spr_u203C_[i]) {
               this.spr_u203C_[i] = d2;
            }
         }

         this.spr_u2031_ += d0;
         if (d0 > this.spr_u201C_) {
            this.spr_u201C_ = d0;
         }

         if (d0 < this.spr_u2020_) {
            this.spr_u2020_ = d0;
         }
      }

      for (int l = i = 0; l < this.spr_u201D_; l = i) {
         int j1 = i;
         double d3 = this.spr_u2018_[i] / sprnkea.spr_u00A9_.spr_u2021_;
         i++;
         this.spr_u2018_[j1] = d3;
      }

      this.spr_u2031_ = this.spr_u2031_ / (sprnkea.spr_u00A9_.spr_u2021_ * 3.0);
      this.spr_u201C_ /= 3.0;
      this.spr_u2020_ /= 3.0;
   }

   @Override
   public String toString() {
      if (this.spr_u201D_ == 3) {
         StringBuilder stringbuilder = new StringBuilder();
         String s = sprhry.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "]HBW\u0010\u001f\u0003\u000bK\u001a\u0005\u001f\u0003\u000bK\u001a\b\u0014\u001c\\\r\u001f\u0003\u000bK\u0013\rWLB\u0010\u001f\u0003\u000bK\u001a\u0005\u001f\u0003\u000bK\u001a\b\u0014\u001c\\\r\u001f\u0003\u000bK\u0013\rWDT\u0010\u001f\u0003\u000bK\u001a\u0005\u001f\u0003\u000bK\u001a\b\u0014\u001c\\\r\u001f\u0003\u000bK\u0013"
         );
         Object[] aobject = new Object[12];
         boolean flag = true;
         aobject[0] = this.spr_u2031_;
         aobject[1] = this.spr_u2018_[0];
         aobject[2] = this.spr_u2018_[1];
         aobject[3] = this.spr_u2018_[2];
         aobject[4] = this.spr_u201C_;
         aobject[5] = this.spr_u2026_[0];
         aobject[6] = this.spr_u2026_[1];
         aobject[7] = this.spr_u2026_[2];
         aobject[8] = this.spr_u2020_;
         aobject[9] = this.spr_u00B6_[0];
         aobject[10] = this.spr_u00B6_[1];
         aobject[11] = this.spr_u00B6_[2];
         stringbuilder = stringbuilder.append(String.format(s, aobject));
         s = sprgjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("ew$b!s#'m?k+#:`4t|e?k+#3");
         aobject = new Object[3];
         flag = true;
         aobject[0] = this.spr_u203C_[0];
         aobject[1] = this.spr_u203C_[1];
         aobject[2] = this.spr_u203C_[2];
         return stringbuilder.append(String.format(s, aobject)).toString();
      } else {
         StringBuilder stringbuilder1 = new StringBuilder();
         String s1 = sprhry.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "J_U@\u0007\b\u0014\u001c\\\r\u0012\b\u0014\u001c\\\r\u001f\u0003\u000bK\u001a\b\u0014\u001c\\\r\u001f\u0003\u000bK\u0013\rWLB\u0010\u001f\u0003\u000bK\u001a\u0005\u001f\u0003\u000bK\u001a\b\u0014\u001c\\\r\u001f\u0003\u000bK\u001a\b\u0014\u001c\\\u0004\u001a@SC\u0007\b\u0014\u001c\\\r\u0012\b\u0014\u001c\\\r\u001f\u0003\u000bK\u001a\b\u0014\u001c\\\r\u001f\u0003\u000bK\u0013"
         );
         Object[] aobject1 = new Object[15];
         boolean flag1 = true;
         aobject1[0] = this.spr_u2031_;
         aobject1[1] = this.spr_u2018_[0];
         aobject1[2] = this.spr_u2018_[1];
         aobject1[3] = this.spr_u2018_[2];
         aobject1[4] = this.spr_u2018_[3];
         aobject1[5] = this.spr_u201C_;
         aobject1[6] = this.spr_u2026_[0];
         aobject1[7] = this.spr_u2026_[1];
         aobject1[8] = this.spr_u2026_[2];
         aobject1[9] = this.spr_u2026_[3];
         aobject1[10] = this.spr_u2020_;
         aobject1[11] = this.spr_u00B6_[0];
         aobject1[12] = this.spr_u00B6_[1];
         aobject1[13] = this.spr_u00B6_[2];
         aobject1[14] = this.spr_u00B6_[3];
         stringbuilder1 = stringbuilder1.append(String.format(s1, aobject1));
         s1 = sprgjy.spr_u2156__u201C_/* $VF was: spr⅖“ */(":({=~,|x2`4t|e?k+#:`4t|e?k+#3");
         aobject1 = new Object[4];
         flag1 = true;
         aobject1[0] = this.spr_u203C_[0];
         aobject1[1] = this.spr_u203C_[1];
         aobject1[2] = this.spr_u203C_[2];
         aobject1[3] = this.spr_u203C_[3];
         return stringbuilder1.append(String.format(s1, aobject1)).toString();
      }
   }
}
