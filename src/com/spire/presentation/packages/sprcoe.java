package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprcoe extends sprpue {
   public sprcoe(OutputStream outputstream) throws IOException {
      super(outputstream);
      this.spr_u2550__u222B_/* $VF was: spr═∫ */(36);
   }

   public OutputStream spr_u257C__u222B_/* $VF was: spr╼∫ */() {
      byte[] abyte = new byte[1000];
      boolean flag = true;
      return this.spr_u257C__u21C6_/* $VF was: spr╼⇆ */(abyte);
   }

   public OutputStream spr_u257C__u21C6_/* $VF was: spr╼⇆ */(byte[] abyte) {
      return new sprlve(this, abyte);
   }

   public sprcoe(OutputStream outputstream, int i, boolean j) throws IOException {
      super(outputstream, i, (boolean)j);
      this.spr_u2550__u222B_/* $VF was: spr═∫ */(36);
   }
}
