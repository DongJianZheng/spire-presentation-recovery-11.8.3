package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;

public class sprrxh implements AlgorithmParameterSpec {
   private byte[] spr_u2020_;
   private spreuh spr_u2026_;
   private BigInteger spr_u203C_;
   private BigInteger spr_u201D_;
   private sprgxh spr_u2031_;

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprrxh)) {
         return false;
      }

      sprrxh sprrxh = (sprrxh)object;
      return this.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u232C__u233C_/* $VF was: spr⌬⌼ */(sprrxh.spr_u00AC__u203C_/* $VF was: spr¬‼ */())
         && this.spr_u2584__u2020_/* $VF was: spr▄† */().spr_u250A__u233B_/* $VF was: spr┊⌻ */(sprrxh.spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   public BigInteger spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u201D_;
   }

   public sprgxh spr_u00AC__u203C_/* $VF was: spr¬‼ */() {
      return this.spr_u2031_;
   }

   @Override
   public int hashCode() {
      return this.spr_u00AC__u203C_/* $VF was: spr¬‼ */().hashCode() ^ this.spr_u2584__u2020_/* $VF was: spr▄† */().hashCode();
   }

   public spreuh spr_u2584__u2020_/* $VF was: spr▄† */() {
      return this.spr_u2026_;
   }

   public sprrxh(sprgxh sprgxh, spreuh spreuh, BigInteger biginteger, BigInteger biginteger1, byte[] abyte) {
      this.spr_u2031_ = sprgxh;
      this.spr_u2026_ = spreuh.spr_u253D__u203C_/* $VF was: spr┽‼ */();
      this.spr_u201D_ = biginteger;
      this.spr_u203C_ = biginteger1;
      this.spr_u2020_ = abyte;
   }

   public BigInteger spr_u2507__u2046_/* $VF was: spr┇⁆ */() {
      return this.spr_u203C_;
   }

   public byte[] spr_u222E__u2031_/* $VF was: spr∮‱ */() {
      return this.spr_u2020_;
   }

   public sprrxh(sprgxh sprgxh, spreuh spreuh, BigInteger biginteger) {
      this.spr_u2031_ = sprgxh;
      this.spr_u2026_ = spreuh.spr_u253D__u203C_/* $VF was: spr┽‼ */();
      this.spr_u201D_ = biginteger;
      this.spr_u203C_ = BigInteger.valueOf(1L);
      this.spr_u2020_ = null;
   }

   public sprrxh(sprgxh sprgxh, spreuh spreuh, BigInteger biginteger, BigInteger biginteger1) {
      this.spr_u2031_ = sprgxh;
      this.spr_u2026_ = spreuh.spr_u253D__u203C_/* $VF was: spr┽‼ */();
      this.spr_u201D_ = biginteger;
      this.spr_u203C_ = biginteger1;
      this.spr_u2020_ = null;
   }
}
