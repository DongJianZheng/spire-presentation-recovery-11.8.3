package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprekb {
   private final BigInteger spr_u203C_;
   private final int spr_u201D_;
   private static final long spr_u2031_ = 1L;

   public int spr_u25A8__u203C_/* $VF was: spr▨‼ */() {
      return this.spr_u201D_;
   }

   public int spr_u233E__u203C_/* $VF was: spr⌾‼ */(BigInteger biginteger) {
      return this.spr_u203C_.compareTo(biginteger.shiftLeft(this.spr_u201D_));
   }

   public sprekb spr_u2539__u203C_/* $VF was: spr┹‼ */(BigInteger biginteger) {
      return new sprekb(this.spr_u203C_.subtract(biginteger.shiftLeft(this.spr_u201D_)), this.spr_u201D_);
   }

   public sprekb spr_u322B__u20E1__u203B_/* $VF was: spr㈫⃡※ */(BigInteger biginteger) {
      return new sprekb(this.spr_u203C_.add(biginteger.shiftLeft(this.spr_u201D_)), this.spr_u201D_);
   }

   public static sprekb spr_u2103__u203C_/* $VF was: spr℃‼ */(BigInteger biginteger, int i) {
      return new sprekb(biginteger.shiftLeft(i), i);
   }

   public sprekb spr_u2582__u203C_/* $VF was: spr▂‼ */(sprekb sprekb) {
      this.spr_u2520__u203C_/* $VF was: spr┠‼ */(sprekb);
      return new sprekb(this.spr_u203C_.multiply(sprekb.spr_u203C_), this.spr_u201D_ + this.spr_u201D_);
   }

   public BigInteger spr_u2585__u203C_/* $VF was: spr▅‼ */() {
      return this.spr_u203C_.shiftRight(this.spr_u201D_);
   }

   public sprekb spr_u3180__u203C_/* $VF was: sprㆀ‼ */(BigInteger biginteger) {
      return new sprekb(this.spr_u203C_.multiply(biginteger), this.spr_u201D_);
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (!(object instanceof sprekb)) {
         return false;
      }

      sprekb sprekb = (sprekb)object;
      return this.spr_u203C_.equals(sprekb.spr_u203C_) && this.spr_u201D_ == sprekb.spr_u201D_;
   }

   public sprekb spr_u2516__u203C_/* $VF was: spr┖‼ */(BigInteger biginteger) {
      return new sprekb(this.spr_u203C_.divide(biginteger), this.spr_u201D_);
   }

   public sprekb spr_u252A__u2021_/* $VF was: spr┪‡ */(int i) {
      return new sprekb(this.spr_u203C_.shiftLeft(i), this.spr_u201D_);
   }

   public sprekb spr_u2440__u203C_/* $VF was: spr⑀‼ */(int i) {
      if (i < 0) {
         throw new IllegalArgumentException(sprmqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("L%^*ZfR'FfQ)Kf]#\u001f(Z!^2V0Z"));
      } else {
         return i == this.spr_u201D_ ? this : new sprekb(this.spr_u203C_.shiftLeft(i - this.spr_u201D_), i);
      }
   }

   public BigInteger spr_u2153__u2021_/* $VF was: spr⅓‡ */() {
      return this.spr_u233C__u203C_/* $VF was: spr⌼‼ */(new sprekb(sprpb.spr_u2020_, 1).spr_u2440__u203C_/* $VF was: spr⑀‼ */(this.spr_u201D_)).spr_u2585__u203C_/* $VF was: spr▅‼ */();
   }

   public long spr_uFE3C__u201C_/* $VF was: spr︼“ */() {
      return this.spr_u2585__u203C_/* $VF was: spr▅‼ */().longValue();
   }

   public sprekb spr_u224C__u203C_/* $VF was: spr≌‼ */(sprekb sprekb) {
      return this.spr_u233C__u203C_/* $VF was: spr⌼‼ */(sprekb.spr_u00AE__u2030_/* $VF was: spr®‰ */());
   }

   public sprekb(BigInteger biginteger, int i) {
      if (i < 0) {
         throw new IllegalArgumentException(
            sprmky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bX\u0019W\u001d\u001b\u0015Z\u0001\u001b\u0016T\f\u001b\u001a^XU\u001d\\\u0019O\u0011M\u001d")
         );
      }

      this.spr_u203C_ = biginteger;
      this.spr_u201D_ = i;
   }

   public sprekb spr_u257F__u203B_/* $VF was: spr╿※ */(sprekb sprekb) {
      this.spr_u2520__u203C_/* $VF was: spr┠‼ */(sprekb);
      BigInteger biginteger = this.spr_u203C_.shiftLeft(this.spr_u201D_);
      return new sprekb(biginteger.divide(sprekb.spr_u203C_), this.spr_u201D_);
   }

   @Override
   public String toString() {
      if (this.spr_u201D_ == 0) {
         return this.spr_u203C_.toString();
      }

      BigInteger biginteger = this.spr_u2585__u203C_/* $VF was: spr▅‼ */();
      BigInteger biginteger1 = this.spr_u203C_.subtract(biginteger.shiftLeft(this.spr_u201D_));
      if (this.spr_u203C_.signum() == -1) {
         biginteger1 = sprpb.spr_u2020_.shiftLeft(this.spr_u201D_).subtract(biginteger1);
      }

      if (biginteger.signum() == -1 && !biginteger1.equals(sprpb.spr_u2026_)) {
         biginteger = biginteger.add(sprpb.spr_u2020_);
      }

      String s = biginteger.toString();
      char[] achar1 = new char[this.spr_u201D_];
      boolean flag = true;
      char[] achar = achar1;
      String s1;
      int i = (s1 = biginteger1.toString(2)).length();
      int j = this.spr_u201D_ - i;

      int k;
      for (int j1 = k = 0; j1 < j; j1 = k) {
         achar[k++] = '0';
      }

      for (int l = k = 0; l < i; l = k) {
         int i1 = j + k;
         char c0 = s1.charAt(k);
         k++;
         achar[i1] = c0;
      }

      String s2 = new String(achar);
      StringBuffer stringbuffer;
      (stringbuffer = new StringBuffer(s)).append(".");
      stringbuffer.append(s2);
      return stringbuffer.toString();
   }

   public sprekb spr_u233C__u203C_/* $VF was: spr⌼‼ */(sprekb sprekb) {
      this.spr_u2520__u203C_/* $VF was: spr┠‼ */(sprekb);
      return new sprekb(this.spr_u203C_.add(sprekb.spr_u203C_), this.spr_u201D_);
   }

   public int spr_u2022__u203C_/* $VF was: spr•‼ */(sprekb sprekb) {
      this.spr_u2520__u203C_/* $VF was: spr┠‼ */(sprekb);
      return this.spr_u203C_.compareTo(sprekb.spr_u203C_);
   }

   public int spr_u25A1__u201C_/* $VF was: spr□“ */() {
      return this.spr_u2585__u203C_/* $VF was: spr▅‼ */().intValue();
   }

   public sprekb spr_u00AE__u2030_/* $VF was: spr®‰ */() {
      return new sprekb(this.spr_u203C_.negate(), this.spr_u201D_);
   }

   @Override
   public int hashCode() {
      return this.spr_u203C_.hashCode() ^ this.spr_u201D_;
   }

   private void spr_u2520__u203C_(sprekb arg0) {
      if (this.spr_u201D_ != arg0.spr_u201D_) {
         throw new IllegalArgumentException(sprmky.spr_u2156__u201C_("t\u0016W\u0001\u001b+R\u0015K\u0014^:R\u001f\u007f\u001dX\u0011V\u0019WXT\u001e\u001b\u000bZ\u0015^XH\u001bZ\u0014^XZ\u0014W\u0017L\u001d_XR\u0016\u001b\u0019I\u0011O\u0010V\u001dO\u0011XXT\b^\nZ\fR\u0017U\u000b"));
      }
   }
}
