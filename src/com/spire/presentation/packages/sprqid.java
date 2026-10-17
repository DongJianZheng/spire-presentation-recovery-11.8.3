package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprqid implements sprpb {
   private sprrlb spr_u00B6_;
   private BigInteger spr_u201C_;
   private BigInteger spr_u2018_;
   private sprpib spr_u201D_;
   private byte[] spr_u2031_;

   public sprqid(sprpib sprpib, sprrlb sprrlb, BigInteger biginteger) {
      this(sprpib, sprrlb, biginteger, spr_u2020_, null);
   }

   public BigInteger spr_u2507__u2046_/* $VF was: spr┇⁆ */() {
      return this.spr_u2018_;
   }

   public sprqid(sprpib sprpib, sprrlb sprrlb, BigInteger biginteger, BigInteger biginteger1) {
      this(sprpib, sprrlb, biginteger, biginteger1, null);
   }

   public sprqid(sprpib sprpib, sprrlb sprrlb, BigInteger biginteger, BigInteger biginteger1, byte[] abyte) {
      this.spr_u201D_ = sprpib;
      this.spr_u00B6_ = sprrlb.spr_u253D__u203C_/* $VF was: spr┽‼ */();
      this.spr_u201C_ = biginteger;
      this.spr_u2018_ = biginteger1;
      this.spr_u2031_ = abyte;
   }

   public byte[] spr_u222E__u2031_/* $VF was: spr∮‱ */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public sprrlb spr_u2584__u2020_/* $VF was: spr▄† */() {
      return this.spr_u00B6_;
   }

   public sprpib spr_u00AC__u203C_/* $VF was: spr¬‼ */() {
      return this.spr_u201D_;
   }

   public BigInteger spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u201C_;
   }
}
