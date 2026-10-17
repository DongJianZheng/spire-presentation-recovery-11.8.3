package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;

public class sprlpb implements AlgorithmParameterSpec {
   private BigInteger spr_u2020_;
   private BigInteger spr_u2026_;
   private byte[] spr_u203C_;
   private sprpib spr_u201D_;
   private sprrlb spr_u2031_;

   public sprlpb(sprpib sprpib, sprrlb sprrlb, BigInteger biginteger, BigInteger biginteger1, byte[] abyte) {
      this.spr_u201D_ = sprpib;
      this.spr_u2031_ = sprrlb.spr_u253D__u203C_/* $VF was: spr┽‼ */();
      this.spr_u2026_ = biginteger;
      this.spr_u2020_ = biginteger1;
      this.spr_u203C_ = abyte;
   }

   public byte[] spr_u222E__u2031_/* $VF was: spr∮‱ */() {
      return this.spr_u203C_;
   }

   public sprrlb spr_u2584__u2020_/* $VF was: spr▄† */() {
      return this.spr_u2031_;
   }

   public sprpib spr_u00AC__u203C_/* $VF was: spr¬‼ */() {
      return this.spr_u201D_;
   }

   public sprlpb(sprpib sprpib, sprrlb sprrlb, BigInteger biginteger, BigInteger biginteger1) {
      this.spr_u201D_ = sprpib;
      this.spr_u2031_ = sprrlb.spr_u253D__u203C_/* $VF was: spr┽‼ */();
      this.spr_u2026_ = biginteger;
      this.spr_u2020_ = biginteger1;
      this.spr_u203C_ = null;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4;
      int k1 = (2 ^ 5) << 4 ^ 5 << 1;
      int l1 = (2 ^ 5) << 4 ^ 5 << 1;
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

   public BigInteger spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u2026_;
   }

   public sprlpb(sprpib sprpib, sprrlb sprrlb, BigInteger biginteger) {
      this.spr_u201D_ = sprpib;
      this.spr_u2031_ = sprrlb.spr_u253D__u203C_/* $VF was: spr┽‼ */();
      this.spr_u2026_ = biginteger;
      this.spr_u2020_ = BigInteger.valueOf(1L);
      this.spr_u203C_ = null;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprlpb)) {
         return false;
      }

      sprlpb sprlpb = (sprlpb)object;
      return this.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u3181__u203C_/* $VF was: sprㆁ‼ */(sprlpb.spr_u00AC__u203C_/* $VF was: spr¬‼ */())
         && this.spr_u2584__u2020_/* $VF was: spr▄† */().spr_u322C__u20DD__u203C_/* $VF was: spr㈬⃝‼ */(sprlpb.spr_u2584__u2020_/* $VF was: spr▄† */());
   }

   public BigInteger spr_u2507__u2046_/* $VF was: spr┇⁆ */() {
      return this.spr_u2020_;
   }

   @Override
   public int hashCode() {
      return this.spr_u00AC__u203C_/* $VF was: spr¬‼ */().hashCode() ^ this.spr_u2584__u2020_/* $VF was: spr▄† */().hashCode();
   }
}
