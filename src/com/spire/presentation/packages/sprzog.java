package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Map;
import java.util.WeakHashMap;

public class sprzog {
   private int spr_u203C_;
   private final Map<BigInteger, Boolean> spr_u201D_ ;
   private final BigInteger[] spr_u2031_;

   public synchronized void spr_u222D_/* $VF was: spr∭ */() {
      int j = 0;
      this.spr_u201D_.clear();

      for (int i = 0; j != this.spr_u2031_.length; j = i) {
         this.spr_u2031_[i++] = null;
      }
   }

   public synchronized void spr_u322B__u20E1__u203B_/* $VF was: spr㈫⃡※ */(BigInteger biginteger) {
      this.spr_u201D_.put(biginteger, Boolean.TRUE);
      this.spr_u2031_[this.spr_u203C_] = biginteger;
      this.spr_u203C_ = (this.spr_u203C_ + 1) % this.spr_u2031_.length;
   }

   public synchronized int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u201D_.size();
   }

   public synchronized boolean spr_u251A__u222C_/* $VF was: spr┚∬ */(BigInteger biginteger) {
      return this.spr_u201D_.containsKey(biginteger);
   }


   public sprzog(com.spire.presentation.packages.sprsig arg0) {
      this();
      return;
   }

   private sprzog() {
      super();
      java.util.WeakHashMap recoveredValue1 = new java.util.WeakHashMap();
      this.spr_u201D_ = (java.util.Map<java.math.BigInteger, java.lang.Boolean>)(recoveredValue1);
      java.math.BigInteger[] recoveredValue2 = new java.math.BigInteger[8];
      this.spr_u2031_ = recoveredValue2;
      this.spr_u203C_ = 0;
      return;
   }
}
