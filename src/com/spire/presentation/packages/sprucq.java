package com.spire.presentation.packages;

import java.math.BigDecimal;

public final class sprucq extends Number {
   private final String spr_u2031_;

   public sprucq(String s) {
      this.spr_u2031_ = s;
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      } else if (object instanceof sprucq) {
         sprucq sprucq = (sprucq)object;
         return this.spr_u2031_ == sprucq.spr_u2031_ || this.spr_u2031_.equals(sprucq.spr_u2031_);
      } else {
         return false;
      }
   }

   @Override
   public int intValue() {
      try {
         return Integer.parseInt(this.spr_u2031_);
      } catch (NumberFormatException numberformatexception1) {
         try {
            return (int)Long.parseLong(this.spr_u2031_);
         } catch (NumberFormatException numberformatexception) {
            return new BigDecimal(this.spr_u2031_).intValue();
         }
      }
   }

   @Override
   public float floatValue() {
      return Float.parseFloat(this.spr_u2031_);
   }

   @Override
   public String toString() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3 ^ 3;
      int k1 = (2 ^ 5) << 3 ^ 1;
      int l1 = 5 << 4 ^ (3 ^ 5) << 1;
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

   @Override
   public long longValue() {
      try {
         return Long.parseLong(this.spr_u2031_);
      } catch (NumberFormatException numberformatexception) {
         return new BigDecimal(this.spr_u2031_).longValue();
      }
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   @Override
   public double doubleValue() {
      return Double.parseDouble(this.spr_u2031_);
   }
}
