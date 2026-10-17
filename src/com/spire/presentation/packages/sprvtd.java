package com.spire.presentation.packages;

public abstract class sprvtd implements sprvn {
   private sprvre spr_u203C_;
   private byte[] spr_u201D_;
   public final sprnza spr_u2031_;

   @Override
   public final sprnue spr_u2595__uFEFF__u2014_/* $VF was: spr▕﻿— */(spreya spreya) throws sprlqd {
      byte[] abyte;
      try {
         abyte = this.spr_u2031_.spr_u251B_/* $VF was: spr┛ */(spreya);
      } catch (sprmfb sprmfb) {
         throw new sprlqd(
            new StringBuilder()
               .insert(0, sprxgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("T{RfAwXl_#FqPsAj_d\u0011`^mEf_w\u0011hTz\u000b#"))
               .append(sprmfb.getMessage())
               .toString(),
            sprmfb
         );
      }

      sprrte sprrte;
      if (this.spr_u203C_ != null) {
         sprrte = new sprrte(this.spr_u203C_);
      } else {
         sprrte = new sprrte(new sprlqe(this.spr_u201D_));
      }

      return new sprnue(new sprbte(sprrte, this.spr_u2031_.spr_u250C_/* $VF was: spr┌ */(), new sprlqe(abyte)));
   }

   public sprvtd(byte[] abyte, sprnza sprnza) {
      this.spr_u201D_ = abyte;
      this.spr_u2031_ = sprnza;
   }

   public sprvtd(sprvre sprvre, sprnza sprnza) {
      this.spr_u203C_ = sprvre;
      this.spr_u2031_ = sprnza;
   }
}
