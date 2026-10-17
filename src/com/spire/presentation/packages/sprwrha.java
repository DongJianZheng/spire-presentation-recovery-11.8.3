package com.spire.presentation.packages;

public class sprwrha extends spravda {
   private sprrtda spr_u201D_;
   private spryhda spr_u2031_;

   @Override
   public void spr_u2529__u215E_/* $VF was: spr┩⅞ */(sprcxda sprcxda) {
      if (sprcxda == null) {
         throw new sprkyja("key");
      }

      this.spr_u201D_ = (sprrtda)sprcxda;
   }

   public sprwrha(sprcxda sprcxda) {
      this.spr_u2529__u215E_/* $VF was: spr┩⅞ */(sprcxda);
   }

   @Override
   public void spr_u2500__u215F_/* $VF was: spr─⅟ */(String s) {
      this.spr_u2031_ = spryhda.spr_u252D__u215B_/* $VF was: spr┭⅛ */(s);
   }

   @Override
   public byte[] spr_uFE3B__u215E_/* $VF was: spr︻⅞ */(byte[] abyte) {
      if (this.spr_u201D_ == null) {
         throw new sprvlia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprhym.spr_u2156__u201C_/* $VF was: spr⅖“ */("&6H2\r H)\t0\u001ay\t/\t0\u00048\n5\rw")));
      } else if (this.spr_u2031_ == null) {
         throw new sprvlia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprery.spr_u2156__u201C_/* $VF was: spr⅖“ */("`Q^KDVJ\u0018EY^P\rYA_BJDLEU\u0003")));
      } else if (abyte == null) {
         throw new sprkyja(sprhym.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u000f; 8\u001b1"));
      } else {
         return sproaea.spr_u25A8__u215E_/* $VF was: spr▨⅞ */(this.spr_u201D_, this.spr_u2031_, abyte);
      }
   }

   public sprwrha() {
   }
}
