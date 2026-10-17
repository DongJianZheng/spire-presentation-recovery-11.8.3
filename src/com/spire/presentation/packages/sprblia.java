package com.spire.presentation.packages;

public class sprblia extends spravda {
   private sprdzda spr_u2031_;

   @Override
   public void spr_u2529__u215E_/* $VF was: spr┩⅞ */(sprcxda sprcxda) {
      if (sprcxda != null) {
         this.spr_u2031_ = (sprdzda)sprcxda;
      } else {
         throw new sprkyja("key");
      }
   }

   @Override
   public byte[] spr_uFE3B__u215E_/* $VF was: spr︻⅞ */(byte[] abyte) {
      if (this.spr_u2031_ == null) {
         throw new sprvlia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprvse.spr_u2156__u201C_/* $VF was: spr⅖“ */("vDh^rC|\rpHb")));
      } else {
         return this.spr_u2031_.spr_uFE3B__u215E_/* $VF was: spr︻⅞ */(abyte);
      }
   }

   public sprblia(sprcxda sprcxda) {
      this.spr_u2529__u215E_/* $VF was: spr┩⅞ */(sprcxda);
   }

   public sprblia() {
   }

   @Override
   public void spr_u2500__u215F_/* $VF was: spr─⅟ */(String s) {
      if (s == null) {
         throw new sprkyja(sproeb.spr_u2156__u201C_/* $VF was: spr⅖“ */("l2m\b~+z"));
      }

      try {
         sprwtha.spr_u252D__u215B_/* $VF was: spr┭⅛ */(s);
      } catch (ClassCastException classcastexception) {
         throw new sprvlia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprvse.spr_u2156__u201C_/* $VF was: spr⅖“ */("_~Z\riHjXr_~^;~Sl*")));
      }
   }
}
