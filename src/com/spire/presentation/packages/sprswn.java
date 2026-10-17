package com.spire.presentation.packages;

@sprtea
public class sprswn implements sprcq {
   private String spr_u201D_;
   private sprbln spr_u2031_;

   private sprswn(String text, sprbln content) {
      this.spr_u201D_ = text;
      this.spr_u2031_ = content;
   }

   @Override
   public String spr_u2534__u00AC_/* $VF was: spr┴¬ */() {
      return this.spr_u201D_;
   }

   public static sprswn spr_u2510__u250C_/* $VF was: spr┐┌ */(sprgdo sprgdo, String s, sprgdp sprgdp) {
      sprqgp sprqgp = spr_u21C6__u250C_/* $VF was: spr⇆┌ */(sprgdp.spr_u203B__u2122_/* $VF was: spr※™ */(), spr_u253C__u250B_/* $VF was: spr┼┋ */(sprgdo));
      sprkhn sprkhn = new sprkhn(sprgdo, sprgdp, sprqgp);
      return new sprswn(s, sprkhn);
   }

   @Override
   public String spr_u2528__u00A9_/* $VF was: spr┨© */() {
      return this.spr_u2031_.spr_u2528__u00A9_/* $VF was: spr┨© */();
   }

   public void spr_u258E__u250C_/* $VF was: spr▎┌ */(sprfy sprfy) {
      this.spr_u2031_.spr_u258E__u250C_/* $VF was: spr▎┌ */(sprfy);
   }

   public static sprswn spr_u2046__u250C_/* $VF was: spr⁆┌ */(sprgdo sprgdo, String s, sprpip sprpip, sprgeja sprgeja) {
      sprqgp sprqgp = spr_u21C6__u250C_/* $VF was: spr⇆┌ */(sprpip.spr_u203B__u2122_/* $VF was: spr※™ */(), spr_u253C__u250B_/* $VF was: spr┼┋ */(sprgdo));
      sprmin sprmin = new sprmin(sprgdo, sprpip, sprgeja, sprqgp);
      return new sprswn(s, sprmin);
   }

   public static sprswn spr_u2154__u250C_/* $VF was: spr⅔┌ */(sprgdo sprgdo, String s, sprhlp sprhlp) {
      sprqgp sprqgp = spr_u21C6__u250C_/* $VF was: spr⇆┌ */(null, spr_u253C__u250B_/* $VF was: spr┼┋ */(sprgdo));
      sprcao sprcao = new sprcao(sprgdo, sprhlp, sprqgp);
      return new sprswn(s, sprcao);
   }

   private static sprqgp spr_u253C__u250B_(sprgdo arg0) {
      return arg0.spr_u253B__u250D_().spr_u252F__u250B_().spr_u2540__u00AC_().spr_u322E__u20DE__u2013_();
   }

   private static sprqgp spr_u21C6__u250C_(sprqgp arg0, sprqgp arg1) {
      if (arg0 == null) {
         float var3 = (float)sprnmp.spr_u2534__u252B_((double)1.0F);
         return new sprqgp(var3, 0.0F, 0.0F, var3, 0.0F, 0.0F);
      } else {
         sprqgp var10000 = arg0.spr_u322E__u20DE__u2013_();
         var10000.spr_u2544__u2520_(arg1, 1);
         return var10000;
      }
   }
}
