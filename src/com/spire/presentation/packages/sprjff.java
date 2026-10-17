package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Map;
import java.util.WeakHashMap;

public class sprjff {
   private final BigInteger[] spr_u203C_;
   private final Map<BigInteger, Boolean> spr_u201D_ = new WeakHashMap<>();
   private int spr_u2031_;

   public synchronized int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u201D_.size();
   }

   public synchronized void spr_u322B__u20E1__u203B_/* $VF was: spr㈫⃡※ */(BigInteger biginteger) {
      this.spr_u201D_.put(biginteger, Boolean.TRUE);
      this.spr_u203C_[this.spr_u2031_] = biginteger;
      this.spr_u2031_ = (this.spr_u2031_ + 1) % this.spr_u203C_.length;
   }

   public synchronized boolean spr_u251A__u222C_/* $VF was: spr┚∬ */(BigInteger biginteger) {
      return this.spr_u201D_.containsKey(biginteger);
   }

   public sprjff() {
      BigInteger[] abiginteger = new BigInteger[8];
      boolean flag = true;
      this.spr_u203C_ = abiginteger;
      this.spr_u2031_ = 0;
   }

   public synchronized void spr_u222D_/* $VF was: spr∭ */() {
      int j = 0;
      this.spr_u201D_.clear();

      for (int i = 0; j != this.spr_u203C_.length; j = i) {
         this.spr_u203C_[i++] = null;
      }
   }
}
