package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprnhg implements sprxk {
   private final SecureRandom spr_u2031_;

   @Override
   public sprki spr_u2247__u00AC_/* $VF was: spr≇¬ */(spryye spryye) {
      sprblg sprblg = ((sprcfg)spryye).spr_u25D1_/* $VF was: spr◑ */().spr_u2541__u201C_/* $VF was: spr╁“ */();
      return this.spr_u2525__u2327_/* $VF was: spr┥⌧ */(spryye, sprblg.spr_u2023__u2326_/* $VF was: spr‣⌦ */());
   }

   public sprki spr_u2525__u2327_/* $VF was: spr┥⌧ */(spryye spryye, int i) {
      sprcfg sprcfg;
      sprblg sprblg = (sprcfg = (sprcfg)spryye).spr_u25D1_/* $VF was: spr◑ */().spr_u2541__u201C_/* $VF was: spr╁“ */();
      byte[] abyte2 = new byte[sprblg.spr_u2527__u2243_/* $VF was: spr┧≃ */()];
      boolean flag = true;
      byte[] abyte = abyte2;
      abyte2 = new byte[i / 8];
      flag = true;
      byte[] abyte1 = abyte2;
      sprblg.spr_u2588__u224C_/* $VF was: spr█≌ */(abyte, abyte1, sprcfg.spr_u2157_/* $VF was: spr⅗ */(), this.spr_u2031_);
      return new sprkjf(abyte1, abyte);
   }

   public sprnhg(SecureRandom securerandom) {
      this.spr_u2031_ = securerandom;
   }
}
