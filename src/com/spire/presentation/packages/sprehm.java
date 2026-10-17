package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;

public class sprehm extends sprklk implements sprar {
   public sprghm spr_u203C_;
   public sprghm spr_u201D_;
   public sprghm spr_u2031_;

   public BigInteger spr_u3181_() {
      return this.spr_u203C_.spr_u2540_/* $VF was: spr╀ */();
   }

   public BigInteger spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return this.spr_u201D_.spr_u2540_/* $VF was: spr╀ */();
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      try {
         return super.spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   public sprehm(sprmam sprmam) throws IOException {
      this.spr_u201D_ = new sprghm(sprmam);
      this.spr_u2031_ = new sprghm(sprmam);
      this.spr_u203C_ = new sprghm(sprmam);
   }

   @Override
   public void spr_u2504__u2013_/* $VF was: spr┄– */(sprjah sprjah) throws IOException {
      sprjah.spr_u2154__u232B_/* $VF was: spr⅔⌫ */(this.spr_u201D_);
      sprjah.spr_u2154__u232B_/* $VF was: spr⅔⌫ */(this.spr_u2031_);
      sprjah.spr_u2154__u232B_/* $VF was: spr⅔⌫ */(this.spr_u203C_);
   }

   public sprehm(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2) {
      this.spr_u201D_ = new sprghm(biginteger);
      this.spr_u2031_ = new sprghm(biginteger1);
      this.spr_u203C_ = new sprghm(biginteger2);
   }

   @Override
   public String spr_u2440__u00AC_/* $VF was: spr⑀¬ */() {
      return sprhhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u0006J");
   }

   public BigInteger spr_u2584__u2020_/* $VF was: spr▄† */() {
      return this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
   }
}
