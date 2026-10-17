package com.spire.presentation.packages;

public class sprcrl extends spryil {
   private byte[] spr_u2031_;

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      if (object instanceof byte[]) {
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, (byte[])object);
      } else {
         return object instanceof sprksl ? ((sprksl)object).spr_u258F__u21A0_/* $VF was: spr▏↠ */().equals(this) : false;
      }
   }

   public sprcrl(byte[] abyte) {
      super(1);
      this.spr_u2031_ = abyte;
   }

   @Override
   public Object clone() {
      return new sprcrl(this.spr_u2031_);
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprcrl)) {
         return false;
      }

      sprcrl sprcrl = (sprcrl)object;
      return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, sprcrl.spr_u2031_);
   }

   public byte[] spr_u2589__u201C_/* $VF was: spr▉“ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }
}
