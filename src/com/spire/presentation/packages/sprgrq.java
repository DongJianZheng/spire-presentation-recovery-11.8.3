package com.spire.presentation.packages;

public abstract class sprgrq {
   public spreen spr_u201D_;
   public sprgga spr_u2031_;

   public static sprgrq spr_u252B__u252C_/* $VF was: spr┫┬ */(sprgga sprgga, spreen spreen) {
      sprgrq sprgrq = null;
      sprgrq sprgrqx;
      if (sprgga instanceof sprnqq) {
         sprgrqx = sprgrq = new sprekq();
      } else if (sprgga instanceof sprrkq) {
         sprgrqx = sprgrq = new sprdsq();
      } else if (sprgga instanceof sprbtq) {
         sprgrqx = sprgrq = new sprxnq();
      } else {
         if (!(sprgga instanceof spruyq)) {
            throw new sprmvq("Fail to save. Saving of requested font type is not supported.");
         }

         sprgrqx = sprgrq = new sprxar();
      }

      sprgrqx.spr_u2031_ = sprgga;
      sprgrq.spr_u201D_ = spreen;
      return sprgrq;
   }

   public abstract void spr_u2513__u00A9_/* $VF was: spr┓© */();
}
