package com.spire.presentation.packages;

public class sprhtd extends sprjxd {
   private byte[] spr_u2031_;

   @Override
   public int hashCode() {
      return sprzra.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
   }

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      if (object instanceof byte[]) {
         return sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, (byte[])object);
      } else {
         return object instanceof sprxyd ? ((sprxyd)object).spr_u258F__u21A0_/* $VF was: spr▏↠ */().equals(this) : false;
      }
   }

   public sprhtd(byte[] abyte) {
      super(1);
      this.spr_u2031_ = abyte;
   }

   @Override
   public Object clone() {
      return new sprhtd(this.spr_u2031_);
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprhtd)) {
         return false;
      }

      sprhtd sprhtd = (sprhtd)object;
      return sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, sprhtd.spr_u2031_);
   }

   public byte[] spr_u2589__u201C_/* $VF was: spr▉“ */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }
}
