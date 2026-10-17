package com.spire.presentation.packages;

public class sprikia extends sprluda {
   private sprdzda spr_u2031_;

   @Override
   public void spr_u2500__u215F_/* $VF was: spr─⅟ */(String s) {
      if (s == null) {
         throw new sprkyja(sprasp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u0001\u001b;\b\u0018\f"));
      }

      try {
         sprwtha.spr_u252D__u215B_/* $VF was: spr┭⅛ */(s);
      } catch (ClassCastException classcastexception) {
         throw new sprvlia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprsly.spr_u2156__u201C_/* $VF was: spr⅖“ */("6$3W\u0000\u0012\u0003\u0002\u001b\u0005\u0017\u0004R$:6C")));
      }
   }

   @Override
   public boolean spr_u2506_/* $VF was: spr┆ */(byte[] abyte, byte[] abyte1) {
      if (this.spr_u2031_ == null) {
         throw new sprvlia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprasp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u001c\u001a\u0006\u0000\u001b\u000eU\u0002\u0010\u0010")));
      } else {
         return this.spr_u2031_.spr_u2506_/* $VF was: spr┆ */(abyte, abyte1);
      }
   }

   public sprikia() {
   }

   @Override
   public void spr_u2529__u215E_/* $VF was: spr┩⅞ */(sprcxda sprcxda) {
      if (sprcxda != null) {
         this.spr_u2031_ = (sprdzda)sprcxda;
      } else {
         throw new sprkyja("key");
      }
   }

   public sprikia(sprcxda sprcxda) {
      this.spr_u2529__u215E_/* $VF was: spr┩⅞ */(sprcxda);
   }
}
