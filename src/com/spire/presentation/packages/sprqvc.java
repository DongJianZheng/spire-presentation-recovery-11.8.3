package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprqvc implements sprpi {
   private sprqid spr_u2031_;

   @Override
   public sprhgb spr_u2328__uFEFF__u2014_/* $VF was: spr⌨﻿— */(InputStream inputstream) throws IOException {
      byte[] abyte;
      int i;
      byte[] abyte1;
      switch (i = inputstream.read()) {
         case 0:
            throw new IOException(spryqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("+{\u0016z\u001dl_mXn\r|\u0014w\u001b>\u0013{\u0001>\u0011p\u000e\u007f\u0014w\u001c0"));
         case 1:
         case 5:
         default:
            throw new IOException(
               new StringBuilder()
                  .insert(0, sprnraa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r[0Z;LyM~N+\\2W=\u001e5['\u001e6_-\u001e7P(_2W:\u001e.Q7P*\u001e;P=Q:W0Y~\u000e&"))
                  .append(Integer.toString(i, 16))
                  .toString()
            );
         case 2:
         case 3:

            abyte1 = new byte[1 + (this.spr_u2031_.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u2588_/* $VF was: spr█ */() + 7) / 8];
            boolean flag = true;
            abyte = abyte1;
            break;
         case 4:
         case 6:
         case 7:
            abyte1 = new byte[1 + 2 * ((this.spr_u2031_.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u2588_/* $VF was: spr█ */() + 7) / 8)];
            boolean flag1 = true;
            abyte = abyte1;
      }

      abyte1[0] = (byte)i;
      inputstream.read(abyte, 1, abyte.length - 1);
      return new sprwmd(this.spr_u2031_.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u322B__u20E1__u203C_/* $VF was: spr㈫⃡‼ */(abyte), this.spr_u2031_);
   }

   public sprqvc(sprqid sprqid) {
      this.spr_u2031_ = sprqid;
   }
}
