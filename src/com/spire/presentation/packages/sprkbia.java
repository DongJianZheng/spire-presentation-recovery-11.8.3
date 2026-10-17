package com.spire.presentation.packages;

public class sprkbia extends sprluda {
   private sprrtda spr_u201D_;
   private String spr_u2031_;

   @Override
   public boolean spr_u2506_/* $VF was: spr┆ */(byte[] abyte, byte[] abyte1) {
      if (this.spr_u201D_ == null) {
         throw new sprvlia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprnvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f!a>4,-'\"n*+8n 8 '-/#\"$`")));
      } else if (this.spr_u2031_ == null) {
         throw new sprvlia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprjhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("DEz_`Bn\faMzD)MeKf^`XaA'")));
      } else if (abyte == null) {
         throw new sprkyja(sprnvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("<&,\t/2&"));
      } else if (abyte1 == null) {
         throw new sprkyja(sprjhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("^nNZEnBhX|^l"));
      } else {
         return sproaea.spr_u251A__u215E_/* $VF was: spr┚⅞ */(this.spr_u201D_, spryhda.spr_u252D__u215B_/* $VF was: spr┭⅛ */(this.spr_u2031_), abyte, abyte1);
      }
   }

   @Override
   public void spr_u2500__u215F_/* $VF was: spr─⅟ */(String s) {
      if (s == null) {
         throw new sprkyja(sprnvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("=5<\u000f/,+"));
      }

      this.spr_u2031_ = s;
   }

   @Override
   public void spr_u2529__u215E_/* $VF was: spr┩⅞ */(sprcxda sprcxda) {
      if (sprcxda == null) {
         throw new sprkyja("key");
      }

      this.spr_u201D_ = (sprrtda)sprcxda;
   }

   public sprkbia(sprcxda sprcxda) {
      this.spr_u2529__u215E_/* $VF was: spr┩⅞ */(sprcxda);
   }

   public sprkbia() {
   }
}
