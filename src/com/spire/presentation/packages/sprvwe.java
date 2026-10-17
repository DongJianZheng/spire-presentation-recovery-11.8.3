package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Random;

public class sprvwe extends sprdcf {
   private spragf spr_u201D_;
   private static final int[] spr_u2031_ = new int[]{
      1,
      2,
      4,
      8,
      16,
      32,
      64,
      128,
      256,
      512,
      1024,
      2048,
      4096,
      8192,
      16384,
      32768,
      65536,
      131072,
      262144,
      524288,
      1048576,
      2097152,
      4194304,
      8388608,
      16777216,
      33554432,
      67108864,
      134217728,
      268435456,
      536870912,
      1073741824,
      Integer.MIN_VALUE,
      0
   };

   private void spr_u252E__u222E_/* $VF was: spr┮∮ */(Random random) {
      this.spr_u201D_.spr_u21A1__u2046_/* $VF was: spr↡⁆ */(super.spr_u2031_);
      this.spr_u201D_.spr_u252E__u222E_/* $VF was: spr┮∮ */(random);
   }

   private spragf spr_u258F__u2020_/* $VF was: spr▏† */() {
      return new spragf(this.spr_u201D_);
   }

   private sprvwe spr_u25CF__u2020_/* $VF was: spr●† */() throws RuntimeException {
      if ((super.spr_u2031_ & 1) == 0) {
         throw new RuntimeException();
      }

      sprvwe result = new sprvwe(this);
      for (int i = 1; i <= ((super.spr_u2031_ - 1) >> 1); i++) {
         result.spr_u25D1__u2021_/* $VF was: spr◑‡ */();
         result.spr_u25D1__u2021_/* $VF was: spr◑‡ */();
         result.spr_u2550__uFEFF__u2014_/* $VF was: spr═﻿— */(this);
      }
      return result;
   }

   @Override
   public sprzd spr_u2505__uFEFF__u2014_/* $VF was: spr┅﻿— */(sprzd sprzd) throws RuntimeException {
      sprvwe sprvwe = new sprvwe(this);
      sprvwe.spr_u322D__u20DF_/* $VF was: spr㈭⃟ */(sprzd);
      return sprvwe;
   }

   @Override
   public byte[] spr_u21C7_/* $VF was: spr⇇ */() {
      return this.spr_u201D_.spr_u21C7_/* $VF was: spr⇇ */();
   }

   @Override
   public sprdcf spr_u253B__u2020_/* $VF was: spr┻† */() throws RuntimeException {
      if (this.spr_u21AE_/* $VF was: spr↮ */()) {
         return spr_u250A__u222E_/* $VF was: spr┊∮ */((sprbbf)super.spr_u201D_);
      }

      if ((super.spr_u2031_ & 1) == 1) {
         return this.spr_u25CF__u2020_/* $VF was: spr●† */();
      }

      sprvwe result;
      sprvwe copy;
      sprvwe randomSample;
      do {
         randomSample = new sprvwe((sprbbf)super.spr_u201D_, new Random());
         result = spr_u250A__u222E_/* $VF was: spr┊∮ */((sprbbf)super.spr_u201D_);
         copy = (sprvwe)randomSample.clone();

         int i;
         for (int j = i = 1; j < super.spr_u2031_; j = i) {
            result.spr_u25D1__u2021_/* $VF was: spr◑‡ */();
            copy.spr_u25D1__u2021_/* $VF was: spr◑‡ */();
            i++;
            result.spr_u2550__uFEFF__u2014_/* $VF was: spr═﻿— */(copy.spr_u2505__uFEFF__u2014_/* $VF was: spr┅﻿— */(this));
            copy.spr_u2550__uFEFF__u2014_/* $VF was: spr═﻿— */(randomSample);
         }
      } while (copy.spr_u21AE_/* $VF was: spr↮ */());

      if (!this.equals(result.spr_u2584__u2021_/* $VF was: spr▄‡ */().spr_u2524__uFEFF__u2014_/* $VF was: spr┤﻿— */(result))) {
         throw new RuntimeException();
      } else {
         return result;
      }
   }

   @Override
   public void spr_u2530__u2020_/* $VF was: spr┰† */() {
      this.spr_u201D_.spr_u2530__u2020_/* $VF was: spr┰† */();
   }

   public void spr_u2532__u2021_/* $VF was: spr┲‡ */() {
      spragf spragf = new spragf(super.spr_u2031_);

      int i;
      for (int j = i = 0; j < super.spr_u2031_; j = ++i) {
         if (this.spr_u201D_.spr_u21A1__u222E_/* $VF was: spr↡∮ */(((sprbbf)super.spr_u201D_).spr_u2031_[super.spr_u2031_ - i - 1])) {
            spragf.spr_u233A__u2046_/* $VF was: spr⌺⁆ */(i);
         }
      }

      this.spr_u201D_ = spragf;
   }

   public sprvwe spr_u2523__u2021_/* $VF was: spr┣‡ */() {
      sprvwe sprvwe = new sprvwe(this);
      sprvwe.spr_u2532__u2021_/* $VF was: spr┲‡ */();
      sprvwe.spr_u2046__u2020_/* $VF was: spr⁆† */();
      return sprvwe;
   }

   @Override
   public sprdcf spr_u2584__u2021_/* $VF was: spr▄‡ */() {
      return this.spr_u253C__u2021_/* $VF was: spr┼‡ */();
   }

   @Override
   public sprzd spr_u2524__uFEFF__u2014_/* $VF was: spr┤﻿— */(sprzd sprzd) throws RuntimeException {
      sprvwe sprvwe = new sprvwe(this);
      sprvwe.spr_u2550__uFEFF__u2014_/* $VF was: spr═﻿— */(sprzd);
      return sprvwe;
   }

   public sprvwe spr_u2021__u2020_/* $VF was: spr‡† */() {
      sprvwe sprvwe = new sprvwe(this);
      sprvwe.spr_u2551__u2020_/* $VF was: spr║† */();
      sprvwe.spr_u2046__u2020_/* $VF was: spr⁆† */();
      return sprvwe;
   }

   @Override
   public void spr_u322D__u20DF_/* $VF was: spr㈭⃟ */(sprzd sprzd) throws RuntimeException {
      if (!(sprzd instanceof sprvwe)) {
         throw new RuntimeException();
      }

      if (!super.spr_u201D_.equals(((sprdcf)sprzd).spr_u201D_)) {
         throw new RuntimeException();
      }

      if (this.equals(sprzd)) {
         this.spr_u25D1__u2021_/* $VF was: spr◑‡ */();
      } else {
         this.spr_u201D_ = this.spr_u201D_.spr_u3020__u222D_/* $VF was: spr〠∭ */(((sprvwe)sprzd).spr_u201D_);
         this.spr_u2046__u2020_/* $VF was: spr⁆† */();
      }
   }

   @Override
   public boolean spr_u2444__u2020_/* $VF was: spr⑄† */(int i) {
      return this.spr_u201D_.spr_u2444__u2020_/* $VF was: spr⑄† */(i);
   }

   @Override
   public void spr_u25A5__u2021_/* $VF was: spr▥‡ */() {
      this.spr_u201D_.spr_u25A5__u2021_/* $VF was: spr▥‡ */();
   }

   @Override
   public int spr_u2157__u2021_/* $VF was: spr⅗‡ */() {
      sprvwe sprvwe = new sprvwe(this);

      int i;
      for (int j = i = 1; j < super.spr_u2031_; j = i) {
         i++;
         sprvwe.spr_u25D1__u2021_/* $VF was: spr◑‡ */();
         sprvwe.spr_u2550__uFEFF__u2014_/* $VF was: spr═﻿— */(this);
      }

      return sprvwe.spr_u224C_/* $VF was: spr≌ */() ? 1 : 0;
   }

   @Override
   public sprdcf spr_u2589__u2020_/* $VF was: spr▉† */() {
      sprvwe sprvwe = new sprvwe(this);
      sprvwe.spr_u233B__u2020_/* $VF was: spr⌻† */();
      return sprvwe;
   }

   public sprvwe spr_u253C__u2021_/* $VF was: spr┼‡ */() {
      sprvwe sprvwe = new sprvwe(this);
      sprvwe.spr_u2585__u2020_/* $VF was: spr▅† */();
      sprvwe.spr_u2046__u2020_/* $VF was: spr⁆† */();
      return sprvwe;
   }

   @Override
   public String spr_u2243_/* $VF was: spr≃ */(int i) {
      return this.spr_u201D_.spr_u2243_/* $VF was: spr≃ */(i);
   }

   @Override
   public void spr_u233B__u2020_/* $VF was: spr⌻† */() {
      int j = 0;
      this.spr_u201D_.spr_u21A1__u2046_/* $VF was: spr↡⁆ */((super.spr_u2031_ << 1) + 32);
      this.spr_u201D_.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();

      for (int i = 0; j < super.spr_u201D_.spr_u2528_/* $VF was: spr┨ */() - 1; j = i) {
         i++;
         this.spr_u25D1__u2021_/* $VF was: spr◑‡ */();
      }
   }

   public sprvwe spr_u25A9__u2020_/* $VF was: spr▩† */(int i) {
      if (i == 1) {
         return new sprvwe(this);
      }

      sprvwe sprvwex = spr_u251F__u222E_/* $VF was: spr┟∮ */((sprbbf)super.spr_u201D_);
      if (i == 0) {
         return sprvwex;
      }

      sprvwe multiplier = new sprvwe(this);
      int k = 0;
      multiplier.spr_u201D_.spr_u21A1__u2046_/* $VF was: spr↡⁆ */((((sprdcf)sprvwex).spr_u2031_ << 1) + 32);
      multiplier.spr_u201D_.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();

      for (int j = 0; k < super.spr_u2031_; k = j) {
         if ((i & 1 << j) != 0) {
            sprvwex.spr_u322D__u20DF_/* $VF was: spr㈭⃟ */(sprvwex);
         }

         j++;
         multiplier.spr_u2584__u2021_/* $VF was: spr▄‡ */();
      }

      return sprvwex;
   }

   public sprvwe(sprbbf sprbbf, Random random) {
      super.spr_u201D_ = sprbbf;
      super.spr_u2031_ = super.spr_u201D_.spr_u2528_/* $VF was: spr┨ */();
      this.spr_u201D_ = new spragf(super.spr_u2031_);
      this.spr_u252E__u222E_/* $VF was: spr┮∮ */(random);
   }

   public sprvwe spr_u250E__u2020_/* spr┎† */() throws ArithmeticException {
      if (this.spr_u21AE_()) throw new ArithmeticException();
      spragf coefficient = new spragf(super.spr_u2031_, sprndda.spr_u2156__u201C_("XlR"));
      spragf otherCoefficient = new spragf(super.spr_u2031_);
      spragf remainder = this.spr_u258F__u2020_();
      spragf otherRemainder = super.spr_u201D_.spr_u252B__u2020_();
      spragf current = remainder;
      while (true) {
         if (!current.spr_u2444__u2020_(0)) {
            remainder.spr_u2525__u2046_();
            if (!coefficient.spr_u2444__u2020_(0)) {
               current = remainder;
               coefficient.spr_u2525__u2046_();
               continue;
            }
            coefficient.spr_u2544__u222D_(super.spr_u201D_.spr_u252B__u2020_());
            coefficient.spr_u2525__u2046_();
            current = remainder;
            continue;
         }
         if (remainder.spr_u224C_()) return new sprvwe((sprbbf)super.spr_u201D_, coefficient);
         remainder.spr_u322B__u20E1__u2046_();
         otherRemainder.spr_u322B__u20E1__u2046_();
         if (remainder.spr_u2031__u2013_() < otherRemainder.spr_u2031__u2013_()) {
            spragf tmp = remainder; remainder = otherRemainder; otherRemainder = tmp;
            tmp = coefficient; coefficient = otherCoefficient; otherCoefficient = tmp;
         }
         current = remainder;
         remainder.spr_u2544__u222D_(otherRemainder);
         coefficient.spr_u2544__u222D_(otherCoefficient);
      }
   }

   @Override
   public sprdcf spr_u2556__u2021_/* $VF was: spr╖‡ */() {
      sprvwe sprvwe = new sprvwe(this);
      sprvwe.spr_u2542__u2020_/* $VF was: spr╂† */();
      return sprvwe;
   }

   @Override
   public boolean equals(Object object) {
      if (object != null && object instanceof sprvwe) {
         sprvwe sprvwe = (sprvwe)object;
         if (super.spr_u201D_ != ((sprdcf)sprvwe).spr_u201D_
            && !super.spr_u201D_.spr_u252B__u2020_/* $VF was: spr┫† */().equals(((sprdcf)sprvwe).spr_u201D_.spr_u252B__u2020_/* $VF was: spr┫† */())) {
            return false;
         }
         return this.spr_u201D_.equals(sprvwe.spr_u201D_);
      } else {
         return false;
      }
   }

   @Override
   public void spr_u25D1__u2021_/* $VF was: spr◑‡ */() {
      this.spr_u2585__u2020_/* $VF was: spr▅† */();
   }

   @Override
   public BigInteger spr_u222E_/* $VF was: spr∮ */() {
      return this.spr_u201D_.spr_u222E_/* $VF was: spr∮ */();
   }

   public static sprvwe spr_u250A__u222E_/* $VF was: spr┊∮ */(sprbbf sprbbf) {
      spragf spragf = new spragf(sprbbf.spr_u2528_/* $VF was: spr┨ */());
      return new sprvwe(sprbbf, spragf);
   }

   @Override
   public int hashCode() {
      return super.spr_u201D_.hashCode() + this.spr_u201D_.hashCode();
   }

   @Override
   public void spr_u2550__uFEFF__u2014_/* $VF was: spr═﻿— */(sprzd sprzd) throws RuntimeException {
      if (!(sprzd instanceof sprvwe)) {
         throw new RuntimeException();
      }

      if (!super.spr_u201D_.equals(((sprdcf)sprzd).spr_u201D_)) {
         throw new RuntimeException();
      }

      this.spr_u201D_.spr_u2544__u222D_/* $VF was: spr╄∭ */(((sprvwe)sprzd).spr_u201D_);
   }

   public sprvwe(sprbbf sprbbf, int[] aint) {
      super.spr_u201D_ = sprbbf;
      super.spr_u2031_ = super.spr_u201D_.spr_u2528_/* $VF was: spr┨ */();
      this.spr_u201D_ = new spragf(super.spr_u2031_, aint);
      this.spr_u201D_.spr_u21A1__u2046_/* $VF was: spr↡⁆ */(((sprtbf)sprbbf).spr_u201D_);
   }

   public sprvwe(sprvwe sprvwe) {
      super.spr_u201D_ = ((sprdcf)sprvwe).spr_u201D_;
      super.spr_u2031_ = ((sprdcf)sprvwe).spr_u2031_;
      this.spr_u201D_ = new spragf(sprvwe.spr_u201D_);
   }

   public sprvwe spr_u2522__u2020_/* $VF was: spr┢† */() throws ArithmeticException {
      if (this.spr_u21AE_/* $VF was: spr↮ */()) {
         throw new ArithmeticException();
      }

      int l = super.spr_u201D_.spr_u2528_/* $VF was: spr┨ */() - 1;
      sprvwe sprvwex = new sprvwe(this);
      sprvwex.spr_u201D_.spr_u21A1__u2046_/* $VF was: spr↡⁆ */((super.spr_u2031_ << 1) + 32);
      sprvwex.spr_u201D_.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();
      int k = 1;

      int i;
      for (int j1 = i = sproef.spr_u258E__u2020_/* $VF was: spr▎† */(l) - 1; j1 >= 0; j1 = --i) {
         sprvwe inner = new sprvwe(sprvwex);

         int j;
         for (int i1 = j = 1; i1 <= k; i1 = j) {
            j++;
            inner.spr_u2585__u2020_/* $VF was: spr▅† */();
         }

         sprvwex.spr_u322D__u20DF_/* $VF was: spr㈭⃟ */(inner);
         k <<= 1;
         if ((l & spr_u2031_[i]) != 0) {
            k++;
            inner.spr_u2585__u2020_/* $VF was: spr▅† */();
            sprvwex.spr_u322D__u20DF_/* $VF was: spr㈭⃟ */(this);
         }
      }

      sprvwex.spr_u2585__u2020_/* $VF was: spr▅† */();
      return sprvwex;
   }

   @Override
   public sprzd spr_u233A_/* $VF was: spr⌺ */() throws ArithmeticException {
      return this.spr_u250E__u2020_/* $VF was: spr┎† */();
   }

   public void spr_u2551__u2020_/* $VF was: spr║† */() {
      this.spr_u201D_.spr_u2551__u2020_/* $VF was: spr║† */();
      this.spr_u2046__u2020_/* $VF was: spr⁆† */();
   }

   public void spr_u2585__u2020_/* $VF was: spr▅† */() {
      this.spr_u201D_.spr_u2585__u2020_/* $VF was: spr▅† */();
      this.spr_u2046__u2020_/* $VF was: spr⁆† */();
   }

   @Override
   public boolean spr_u2542__u2021_/* $VF was: spr╂‡ */() {
      return this.spr_u201D_.spr_u2444__u2020_/* $VF was: spr⑄† */(0);
   }

   @Override
   public boolean spr_u21AE_/* $VF was: spr↮ */() {
      return this.spr_u201D_.spr_u21AE_/* $VF was: spr↮ */();
   }

   @Override
   public String toString() {
      return this.spr_u201D_.spr_u2243_/* $VF was: spr≃ */(16);
   }

   public sprvwe(sprbbf sprbbf, byte[] abyte) {
      super.spr_u201D_ = sprbbf;
      super.spr_u2031_ = super.spr_u201D_.spr_u2528_/* $VF was: spr┨ */();
      this.spr_u201D_ = new spragf(super.spr_u2031_, abyte);
      this.spr_u201D_.spr_u21A1__u2046_/* $VF was: spr↡⁆ */(super.spr_u2031_);
   }

   @Override
   public void spr_u2542__u2020_/* $VF was: spr╂† */() {
      this.spr_u201D_.spr_u2542__u2020_/* $VF was: spr╂† */();
   }

   @Override
   public Object clone() {
      return new sprvwe(this);
   }

   @Override
   public boolean spr_u224C_/* $VF was: spr≌ */() {
      return this.spr_u201D_.spr_u224C_/* $VF was: spr≌ */();
   }

   public sprvwe spr_u2580__u2021_/* spr▀‡ */() throws ArithmeticException {
      if (this.spr_u21AE_()) throw new ArithmeticException();
      spragf coefficient = new spragf(super.spr_u2031_ + 32, sprzuy.spr_u2156__u201C_(";*1"));
      coefficient.spr_u322B__u20E1__u2046_();
      spragf otherCoefficient = new spragf(super.spr_u2031_ + 32);
      otherCoefficient.spr_u322B__u20E1__u2046_();
      spragf remainder = this.spr_u258F__u2020_();
      spragf otherRemainder = super.spr_u201D_.spr_u252B__u2020_();
      spragf current = remainder;
      remainder.spr_u322B__u20E1__u2046_();
      while (!current.spr_u224C_()) {
         remainder.spr_u322B__u20E1__u2046_();
         otherRemainder.spr_u322B__u20E1__u2046_();
         int difference = remainder.spr_u2031__u2013_() - otherRemainder.spr_u2031__u2013_();
         if (difference < 0) {
            spragf tmp = remainder; remainder = otherRemainder; otherRemainder = tmp;
            tmp = coefficient; coefficient = otherCoefficient; otherCoefficient = tmp;
            difference = -difference;
            otherCoefficient.spr_u322B__u20E1__u2046_();
         }
         current = remainder;
         remainder.spr_u2156__u222D_(otherRemainder, difference);
         coefficient.spr_u2156__u222D_(otherCoefficient, difference);
      }
      coefficient.spr_u322B__u20E1__u2046_();
      return new sprvwe((sprbbf)super.spr_u201D_, coefficient);
   }

   public sprvwe(sprbbf sprbbf, spragf spragf) {
      super.spr_u201D_ = sprbbf;
      super.spr_u2031_ = super.spr_u201D_.spr_u2528_/* $VF was: spr┨ */();
      this.spr_u201D_ = new spragf(spragf);
      this.spr_u201D_.spr_u21A1__u2046_/* $VF was: spr↡⁆ */(super.spr_u2031_);
   }

   public static sprvwe spr_u251F__u222E_/* $VF was: spr┟∮ */(sprbbf sprbbf) {
      spragf spragf = new spragf(sprbbf.spr_u2528_/* $VF was: spr┨ */(), new int[]{1});
      return new sprvwe(sprbbf, spragf);
   }

   private void spr_u2533__u2021_/* spr┳‡ */(int[] terms) {
      int a = super.spr_u2031_ - terms[2];
      int b = super.spr_u2031_ - terms[1];
      int c = super.spr_u2031_ - terms[0];
      for (int i = this.spr_u201D_.spr_u2031__u2013_() - 1; i >= super.spr_u2031_; --i) {
         if (this.spr_u201D_.spr_u2444__u2020_(i)) {
            this.spr_u201D_.spr_u3020__u2020_(i);
            this.spr_u201D_.spr_u3020__u2020_(i - a);
            this.spr_u201D_.spr_u3020__u2020_(i - b);
            this.spr_u201D_.spr_u3020__u2020_(i - c);
            this.spr_u201D_.spr_u3020__u2020_(i - super.spr_u2031_);
         }
      }
      this.spr_u201D_.spr_u322B__u20E1__u2046_();
      this.spr_u201D_.spr_u21A1__u2046_(super.spr_u2031_);
   }

   private void spr_u2018__u2020_/* spr‘† */(int term) {
      int shift = super.spr_u2031_ - term;
      for (int i = this.spr_u201D_.spr_u2031__u2013_() - 1; i >= super.spr_u2031_; --i) {
         if (this.spr_u201D_.spr_u2444__u2020_(i)) {
            this.spr_u201D_.spr_u3020__u2020_(i);
            this.spr_u201D_.spr_u3020__u2020_(i - shift);
            this.spr_u201D_.spr_u3020__u2020_(i - super.spr_u2031_);
         }
      }
      this.spr_u201D_.spr_u322B__u20E1__u2046_();
      this.spr_u201D_.spr_u21A1__u2046_(super.spr_u2031_);
   }

   private void spr_u2046__u2020_/* spr⁆† */() {
      if (this.spr_u201D_.spr_u2031__u2013_() > super.spr_u2031_) {
         sprbbf modulus = (sprbbf)super.spr_u201D_;
         if (modulus.spr_u257A__u2020_()) {
            int term;
            try {
               term = modulus.spr_u2527__u2020_();
            } catch (RuntimeException ex) {
               throw new RuntimeException(sprzuy.spr_u2156__u201C_("3\"F\n$\u000b\u0018\u001d\u001a\u000b\u0019\r\u0015\b1\b\u0011\t\u0011\n\u0000J\u0006\u0001\u0010\u0011\u0017\u0001ND\u0000\f\u0011D\u0012\r\u0011\b\u0010D\u0004\u000b\u0018\u001d\u001a\u000b\u0019\r\u0015\bT\r\u0007D\u001a\u000b\u0000D\u0015D\u0000\u0016\u001d\n\u001b\t\u001d\u0005\u0018"));
            }
            if (super.spr_u2031_ - term > 32 && this.spr_u201D_.spr_u2031__u2013_() <= super.spr_u2031_ << 1) {
               this.spr_u201D_.spr_u2541__u2046_(super.spr_u2031_, term);
               return;
            }
            this.spr_u2018__u2020_(term);
            return;
         }
         if (modulus.spr_u2536__u2021_()) {
            int[] terms;
            try {
               terms = modulus.spr_u21C7__u2020_();
            } catch (RuntimeException ex) {
               throw new RuntimeException(sprndda.spr_u2156__u201C_("Pd%LGM{[yMzKvNRNrOrLc\feGsWtG-\u0002cJr\u0002qKrNs\u0002gM{[yMzKvN7Kd\u0002yMc\u0002v\u0002gGyVvLxO~C{"));
            }
            if (super.spr_u2031_ - terms[2] > 32 && this.spr_u201D_.spr_u2031__u2013_() <= super.spr_u2031_ << 1) {
               this.spr_u201D_.spr_u2013__u2042_(super.spr_u2031_, terms);
               return;
            }
            this.spr_u2533__u2021_(terms);
            return;
         }
         this.spr_u201D_ = this.spr_u201D_.spr_u252A__u222D_(super.spr_u201D_.spr_u252B__u2020_());
         this.spr_u201D_.spr_u21A1__u2046_(super.spr_u2031_);
         return;
      }
      if (this.spr_u201D_.spr_u2031__u2013_() < super.spr_u2031_) {
         this.spr_u201D_.spr_u21A1__u2046_(super.spr_u2031_);
      }
   }
}
