package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprhuh {
   private static final long spr_u203C_ = 1L;
   private final int spr_u201D_;
   private final BigInteger spr_u2031_;

   public sprhuh spr_u253E__u233B_/* $VF was: spr┾⌻ */(sprhuh sprhuh) {
      this.spr_u2242__u233C_/* $VF was: spr≂⌼ */(sprhuh);
      return new sprhuh(this.spr_u2031_.add(sprhuh.spr_u2031_), this.spr_u201D_);
   }

   public sprhuh spr_u2440__u203C_/* $VF was: spr⑀‼ */(int i) {
      if (i < 0) {
         throw new IllegalArgumentException(sprmcp.spr_u2156__u201C_/* $VF was: spr⅖“ */("ass|w0\u007fqk0|\u007ff0pu2~wwsd{fw"));
      } else {
         return i == this.spr_u201D_ ? this : new sprhuh(this.spr_u2031_.shiftLeft(i - this.spr_u201D_), i);
      }
   }

   public sprhuh spr_u21C7__u233C_/* $VF was: spr⇇⌼ */(sprhuh sprhuh) {
      return this.spr_u253E__u233B_/* $VF was: spr┾⌻ */(sprhuh.spr_u00AE__u2030_/* $VF was: spr®‰ */());
   }

   public int spr_u25A8__u203C_/* $VF was: spr▨‼ */() {
      return this.spr_u201D_;
   }

   public BigInteger spr_u2585__u203C_/* $VF was: spr▅‼ */() {
      return this.spr_u2031_.shiftRight(this.spr_u201D_);
   }

   public int spr_u2522__u233B_/* $VF was: spr┢⌻ */(sprhuh sprhuh) {
      this.spr_u2242__u233C_/* $VF was: spr≂⌼ */(sprhuh);
      return this.spr_u2031_.compareTo(sprhuh.spr_u2031_);
   }

   public sprhuh spr_u252A__u2021_/* $VF was: spr┪‡ */(int i) {
      return new sprhuh(this.spr_u2031_.shiftLeft(i), this.spr_u201D_);
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (!(object instanceof sprhuh)) {
         return false;
      }

      sprhuh sprhuh = (sprhuh)object;
      return this.spr_u2031_.equals(sprhuh.spr_u2031_) && this.spr_u201D_ == sprhuh.spr_u201D_;
   }

   public sprhuh spr_u2539__u203C_/* $VF was: spr┹‼ */(BigInteger biginteger) {
      return new sprhuh(this.spr_u2031_.subtract(biginteger.shiftLeft(this.spr_u201D_)), this.spr_u201D_);
   }

   public sprhuh spr_u2516__u203C_/* $VF was: spr┖‼ */(BigInteger biginteger) {
      return new sprhuh(this.spr_u2031_.divide(biginteger), this.spr_u201D_);
   }

   public int spr_u25A1__u201C_/* $VF was: spr□“ */() {
      return this.spr_u2585__u203C_/* $VF was: spr▅‼ */().intValue();
   }

   public sprhuh spr_u3180__u203C_/* $VF was: sprㆀ‼ */(BigInteger biginteger) {
      return new sprhuh(this.spr_u2031_.multiply(biginteger), this.spr_u201D_);
   }

   public BigInteger spr_u2153__u2021_/* $VF was: spr⅓‡ */() {
      return this.spr_u253E__u233B_/* $VF was: spr┾⌻ */(new sprhuh(sprck.spr_u2031_, 1).spr_u2440__u203C_/* $VF was: spr⑀‼ */(this.spr_u201D_)).spr_u2585__u203C_/* $VF was: spr▅‼ */();
   }

   public int spr_u233E__u203C_/* $VF was: spr⌾‼ */(BigInteger biginteger) {
      return this.spr_u2031_.compareTo(biginteger.shiftLeft(this.spr_u201D_));
   }

   public sprhuh spr_u00AE__u2030_/* $VF was: spr®‰ */() {
      return new sprhuh(this.spr_u2031_.negate(), this.spr_u201D_);
   }

   public long spr_uFE3C__u201C_/* $VF was: spr︼“ */() {
      return this.spr_u2585__u203C_/* $VF was: spr▅‼ */().longValue();
   }

   @Override
   public String toString() {
      if (this.spr_u201D_ == 0) {
         return this.spr_u2031_.toString();
      }

      BigInteger biginteger = this.spr_u2585__u203C_/* $VF was: spr▅‼ */();
      BigInteger biginteger1 = this.spr_u2031_.subtract(biginteger.shiftLeft(this.spr_u201D_));
      if (this.spr_u2031_.signum() == -1) {
         biginteger1 = sprck.spr_u2031_.shiftLeft(this.spr_u201D_).subtract(biginteger1);
      }

      if (biginteger.signum() == -1 && !biginteger1.equals(sprck.spr_u2020_)) {
         biginteger = biginteger.add(sprck.spr_u2031_);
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

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode() ^ this.spr_u201D_;
   }

   public sprhuh spr_u322B__u20E1__u203B_/* $VF was: spr㈫⃡※ */(BigInteger biginteger) {
      return new sprhuh(this.spr_u2031_.add(biginteger.shiftLeft(this.spr_u201D_)), this.spr_u201D_);
   }

   public sprhuh(BigInteger biginteger, int i) {
      if (i < 0) {
         throw new IllegalArgumentException(sprmcp.spr_u2156__u201C_/* $VF was: spr⅖“ */("ass|w0\u007fqk0|\u007ff0pu2~wwsd{fw"));
      }

      this.spr_u2031_ = biginteger;
      this.spr_u201D_ = i;
   }

   public sprhuh spr_u2042__u233C_/* $VF was: spr⁂⌼ */(sprhuh sprhuh) {
      this.spr_u2242__u233C_/* $VF was: spr≂⌼ */(sprhuh);
      BigInteger biginteger = this.spr_u2031_.shiftLeft(this.spr_u201D_);
      return new sprhuh(biginteger.divide(sprhuh.spr_u2031_), this.spr_u201D_);
   }

   public sprhuh spr_u2449__u233C_/* $VF was: spr⑉⌼ */(sprhuh sprhuh) {
      this.spr_u2242__u233C_/* $VF was: spr≂⌼ */(sprhuh);
      return new sprhuh(this.spr_u2031_.multiply(sprhuh.spr_u2031_), this.spr_u201D_ + this.spr_u201D_);
   }

   public static sprhuh spr_u2103__u203C_/* $VF was: spr℃‼ */(BigInteger biginteger, int i) {
      return new sprhuh(biginteger.shiftLeft(i), i);
   }

   private void spr_u2242__u233C_(sprhuh arg0) {
      if (this.spr_u201D_ != arg0.spr_u201D_) {
         throw new IllegalArgumentException(sprkuh.spr_u2156__u201C_("o_LH\u0000bI\\P]EsIVdTCXMPL\u0011OW\u0000BA\\E\u0011SRA]E\u0011A]L^WTD\u0011I_\u0000PRXTYMTTXC\u0011OAECAEI^NB"));
      }
   }
}
