package com.spire.presentation.packages;

import java.security.PublicKey;

public class sprgdc {
   public byte[] spr_u201D_;
   public final com.spire.presentation.packages.sprtcc spr_u2031_;

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof sprgdc)) {
         return false;
      }

      sprgdc sprgdc = (sprgdc)object;
      return sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_, sprgdc.spr_u201D_);
   }

   @Override
   public int hashCode() {
      return sprzra.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u201D_);
   }

   public sprgdc(sprtcc sprtcc, byte[] abyte) {
      this.spr_u2031_ = sprtcc;
      this.spr_u201D_ = abyte;
   }

   public sprgdc(sprtcc sprtcc, PublicKey publickey) {
      this.spr_u2031_ = sprtcc;
      this.spr_u201D_ = sprtcc.spr_u2026__u2022_/* $VF was: spr…• */(sprtcc, publickey).spr_u2589__u201C_/* $VF was: spr▉“ */();
   }
}
