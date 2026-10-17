package com.spire.presentation.packages;

public class sprqxx extends sprwmx {
   private sprtyo spr_u201D_ = new sprtyo();
   private byte[] spr_u2031_;

   public void spr_u322E__u20DE__u2587_/* $VF was: spr㈮⃞▇ */(sprymy sprymy) {
      this.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sprymy);
   }

   public sprymy spr_u2535__u2587_/* $VF was: spr┵▇ */(long i) throws Exception {
      sprppx sprppx = null;
      sprppx[] asprppx1 = new sprppx[1];
      boolean flag = true;
      asprppx1[0] = sprppx;
      sprppx[] asprppx = asprppx1;
      this.spr_u201D_.spr_u257B__u00AC_/* $VF was: spr╻¬ */(i, asprppx);
      sprppx = asprppx[0];
      if (sprppx != null) {
         return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprppx, sprymy.class);
      }

      if (i >= 0L && i < this.spr_u2031_.length) {
         sprpdja sprpdja = new sprpdja(this.spr_u2031_);
         sprujo sprujo = new sprujo(sprpdja);
         sprpdja.spr_u25CF__u2501_/* $VF was: spr●━ */(i);
         sprery a;
         if (!((sprppx = sprryx.spr_u250B__u2587_/* $VF was: spr┋▇ */(a = new sprery(sprujo), null, null, sprujo)) instanceof sprymy)) {
            return null;
         }

         sprppx.spr_u232B__u2584_/* $VF was: spr⌫▄ */(sprujo, a);
         this.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sprppx);
         this.spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(i, sprppx);
         return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprppx, sprymy.class);
      } else {
         return null;
      }
   }

   public sprqxx() {
   }

   public boolean spr_u257E__u2587_/* $VF was: spr╾▇ */() {
      return this.spr_u2031_ != null && this.spr_u2031_.length > 7;
   }

   public sprqxx(sprcfba sprcfba) {
      sprsaba a;
      if ((a = (sprsaba)sprcfba.spr_u2510__u322F__u20E0_/* $VF was: spr┐㈯⃠ */().spr_u232E__u2504_/* $VF was: spr⌮┄ */(sprewi.spr_u2156__u201C_/* $VF was: spr⅖“ */("J4y)o/\u007f."))) != null) {
         this.spr_u2031_ = a.spr_u2534__u00AE_/* $VF was: spr┴® */();
      }
   }
}
