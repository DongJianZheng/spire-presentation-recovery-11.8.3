package com.spire.presentation.packages;

import java.io.IOException;
import java.security.SecureRandom;

public class spruim extends sprzcm {
   private final byte[] spr_u2031_;

   public spruim(int i, SecureRandom securerandom) {
      this(spr_u2509__u2476_/* $VF was: spr┉⑶ */(i, securerandom));
   }

   @Override
   public void spr_u2504__u2013_/* $VF was: spr┄– */(sprjah sprjah) throws IOException {
      sprjah.spr_u2515__u232C_/* $VF was: spr┕⌬ */(21, this.spr_u2031_);
   }

   public spruim(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   public byte[] spr_u322C__u20DD__u222F_/* $VF was: spr㈬⃝∯ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public spruim(sprmam sprmam) throws IOException {
      this.spr_u2031_ = sprkqe.spr_u203C__u201D_/* $VF was: spr‼” */(sprmam);
   }

   private static byte[] spr_u2509__u2476_(int arg0, java.security.SecureRandom arg1) {
      byte[] recoveredValue0 = new byte[arg0];
      byte[] recoveredValue1 = recoveredValue0;
      ((java.security.SecureRandom)(arg1)).nextBytes((byte[])(recoveredValue1));
      return (byte[])(recoveredValue1);
   }
}
