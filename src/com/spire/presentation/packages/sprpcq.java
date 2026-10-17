package com.spire.presentation.packages;

import java.math.BigDecimal;
import java.math.BigInteger;

public final class sprpcq extends sprrbq {
   private final Object spr_u2031_;

   @Override
   public BigDecimal spr_u2544__u2531_/* $VF was: spr╄┱ */() {
      return this.spr_u2031_ instanceof BigDecimal ? (BigDecimal)this.spr_u2031_ : new BigDecimal(this.spr_u2031_.toString());
   }

   public boolean spr_u246B__u252A_/* $VF was: spr⑫┪ */() {
      return this.spr_u2031_ instanceof Number;
   }

   @Override
   public float spr_u2533__u2531_/* $VF was: spr┳┱ */() {
      return this.spr_u246B__u252A_/* $VF was: spr⑫┪ */() ? this.spr_u2504__u2530_/* $VF was: spr┄┰ */().floatValue() : Float.parseFloat(this.spr_u246B__u2531_/* $VF was: spr⑫┱ */());
   }

   public boolean spr_u2476__u2530_/* $VF was: spr⑶┰ */() {
      return this.spr_u2031_ instanceof String;
   }

   @Override
   public Number spr_u2504__u2530_/* $VF was: spr┄┰ */() {
      return this.spr_u2031_ instanceof String ? new sprucq((String)this.spr_u2031_) : (Number)this.spr_u2031_;
   }

   @Override
   public long spr_u252F__u2530_/* $VF was: spr┯┰ */() {
      return this.spr_u246B__u252A_/* $VF was: spr⑫┪ */() ? this.spr_u2504__u2530_/* $VF was: spr┄┰ */().longValue() : Long.parseLong(this.spr_u246B__u2531_/* $VF was: spr⑫┱ */());
   }

   @Override
   public char spr_u2511__u2531_/* $VF was: spr┑┱ */() {
      return this.spr_u246B__u2531_/* $VF was: spr⑫┱ */().charAt(0);
   }

   @Override
   public String spr_u246B__u2531_/* $VF was: spr⑫┱ */() {
      if (this.spr_u246B__u252A_/* $VF was: spr⑫┪ */()) {
         return this.spr_u2504__u2530_/* $VF was: spr┄┰ */().toString();
      } else {
         return this.spr_u2551__u2531_/* $VF was: spr║┱ */() ? ((Boolean)this.spr_u2031_).toString() : (String)this.spr_u2031_;
      }
   }

   @Override
   public double spr_u2528__u2531_/* $VF was: spr┨┱ */() {
      return this.spr_u246B__u252A_/* $VF was: spr⑫┪ */() ? this.spr_u2504__u2530_/* $VF was: spr┄┰ */().doubleValue() : Double.parseDouble(this.spr_u246B__u2531_/* $VF was: spr⑫┱ */());
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object != null && this.getClass() == object.getClass()) {
         sprpcq sprpcq = (sprpcq)object;
         if (this.spr_u2031_ == null) {
            return sprpcq.spr_u2031_ == null;
         } else if (spr_u2531__u2530_/* $VF was: spr┱┰ */(this) && spr_u2531__u2530_/* $VF was: spr┱┰ */(sprpcq)) {
            return this.spr_u2504__u2530_/* $VF was: spr┄┰ */().longValue() == sprpcq.spr_u2504__u2530_/* $VF was: spr┄┰ */().longValue();
         } else if (this.spr_u2031_ instanceof Number && sprpcq.spr_u2031_ instanceof Number) {
            double d0 = this.spr_u2504__u2530_/* $VF was: spr┄┰ */().doubleValue();
            double d1 = sprpcq.spr_u2504__u2530_/* $VF was: spr┄┰ */().doubleValue();
            return d0 == d1 || Double.isNaN(d0) && Double.isNaN(d1);
         } else {
            return this.spr_u2031_.equals(sprpcq.spr_u2031_);
         }
      } else {
         return false;
      }
   }

   public sprpcq(Character character) {
      this.spr_u2031_ = sprthq.spr_u2527__u2531_/* $VF was: spr┧┱ */(character).toString();
   }

   @Override
   public short spr_u252B__u2531_/* $VF was: spr┫┱ */() {
      return this.spr_u246B__u252A_/* $VF was: spr⑫┪ */() ? this.spr_u2504__u2530_/* $VF was: spr┄┰ */().shortValue() : Short.parseShort(this.spr_u246B__u2531_/* $VF was: spr⑫┱ */());
   }

   @Override
   public int spr_u2508__u2530_/* $VF was: spr┈┰ */() {
      return this.spr_u246B__u252A_/* $VF was: spr⑫┪ */() ? this.spr_u2504__u2530_/* $VF was: spr┄┰ */().intValue() : Integer.parseInt(this.spr_u246B__u2531_/* $VF was: spr⑫┱ */());
   }

   public sprpcq(Boolean obool) {
      this.spr_u2031_ = sprthq.spr_u2527__u2531_/* $VF was: spr┧┱ */(obool);
   }

   public sprpcq spr_u2547__u2509_/* $VF was: spr╇┉ */() {
      return this;
   }

   @Override
   public boolean spr_u25A2__u2531_/* $VF was: spr▢┱ */() {
      return this.spr_u2551__u2531_/* $VF was: spr║┱ */() ? (Boolean)this.spr_u2031_ : Boolean.parseBoolean(this.spr_u246B__u2531_/* $VF was: spr⑫┱ */());
   }

   @Override
   public byte spr_u2545__u2530_/* $VF was: spr╅┰ */() {
      return this.spr_u246B__u252A_/* $VF was: spr⑫┪ */() ? this.spr_u2504__u2530_/* $VF was: spr┄┰ */().byteValue() : Byte.parseByte(this.spr_u246B__u2531_/* $VF was: spr⑫┱ */());
   }

   public sprpcq(String s) {
      this.spr_u2031_ = sprthq.spr_u2527__u2531_/* $VF was: spr┧┱ */(s);
   }

   public boolean spr_u2551__u2531_/* $VF was: spr║┱ */() {
      return this.spr_u2031_ instanceof Boolean;
   }

   @Override
   public int hashCode() {
      if (this.spr_u2031_ == null) {
         return 31;
      } else if (spr_u2531__u2530_/* $VF was: spr┱┰ */(this)) {
         long i = this.spr_u2504__u2530_/* $VF was: spr┄┰ */().longValue();
         return (int)(i ^ i >>> 32);
      } else if (this.spr_u2031_ instanceof Number) {
         long j = Double.doubleToLongBits(this.spr_u2504__u2530_/* $VF was: spr┄┰ */().doubleValue());
         return (int)(j ^ j >>> 32);
      } else {
         return this.spr_u2031_.hashCode();
      }
   }

   @Override
   public BigInteger spr_u2121__u2531_/* $VF was: spr℡┱ */() {
      return this.spr_u2031_ instanceof BigInteger ? (BigInteger)this.spr_u2031_ : new BigInteger(this.spr_u2031_.toString());
   }

   public sprpcq(Number number) {
      this.spr_u2031_ = sprthq.spr_u2527__u2531_/* $VF was: spr┧┱ */(number);
   }

   private static boolean spr_u2531__u2530_(sprpcq arg0) {
      if (arg0.spr_u2031_ instanceof Number) {
         Number var1;
         return (var1 = (Number)arg0.spr_u2031_) instanceof BigInteger || var1 instanceof Long || var1 instanceof Integer || var1 instanceof Short || var1 instanceof Byte;
      } else {
         return false;
      }
   }
}
