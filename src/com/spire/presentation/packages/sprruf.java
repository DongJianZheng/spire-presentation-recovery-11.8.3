package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprruf {
   private byte[] spr_u2026_ = null;
   private byte[] spr_u203C_ = null;
   private boolean spr_u201D_ = false;
   public final SecureRandom spr_u2031_;

   public byte[] spr_u2553__u2243_/* $VF was: spr╓≃ */(byte[] abyte) {
      sprkbg sprkbg = new sprkbg(this.spr_u2031_);
      sprjog sprjog = sprkbg.spr_u232D__u00AC_/* $VF was: spr⌭¬ */(new spryvf(abyte));
      this.spr_u203C_ = sprjog.spr_u2539__u2327_/* $VF was: spr┹⌧ */();
      return ((spryvf)sprjog.spr_u2157_/* $VF was: spr⅗ */()).spr_u2555__u224B_/* $VF was: spr╕≋ */();
   }

   public sprezf spr_u2535__u2013_/* $VF was: spr┵– */() {
      if (this.spr_u201D_) {
         throw new IllegalStateException(sprfmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("[ZPC]JK\u000fXCKJXK@\u000fL\\\\K"));
      }

      this.spr_u201D_ = true;
      return new sprezf(this.spr_u203C_, this.spr_u2026_, null);
   }

   public sprruf(SecureRandom securerandom) {
      this.spr_u2031_ = securerandom;
   }

   public sprruf spr_u2540__u224B_/* $VF was: spr╀≋ */(byte[] abyte) {
      this.spr_u2026_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      return this;
   }
}
