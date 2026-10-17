package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprtik implements sprrs {
   private sprqxk spr_u2031_;

   public sprtik(sprqxk sprqxk) {
      this.spr_u2031_ = sprqxk;
   }

   @Override
   public spryye spr_u2328__uFEFF__u2014_/* $VF was: spr⌨﻿— */(InputStream inputstream) throws IOException {
      byte[] abyte;
      int i;
      byte[] abyte1;
      switch (i = inputstream.read()) {
         case 0:
            throw new IOException(
               sprejy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  ":\u0012\u0007\u0013\f\u0005N\u0004I\u0007\u001c\u0015\u0005\u001e\nW\u0002\u0012\u0010W\u0000\u0019\u001f\u0016\u0005\u001e\rY"
               )
            );
         case 1:
         case 5:
         default:
            throw new IOException(
               new StringBuilder()
                  .insert(
                     0,
                     spruaka.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "*\u0006\u0017\u0007\u001c\u0011^\u0010Y\u0013\f\u0001\u0015\n\u001aC\u0012\u0006\u0000C\u0011\u0002\nC\u0010\r\u000f\u0002\u0015\n\u001dC\t\f\u0010\r\rC\u001c\r\u001a\f\u001d\n\u0017\u0004YS\u0001"
                     )
                  )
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
      sprkqe.spr_u2542__u201D_/* $VF was: spr╂” */(inputstream, abyte, 1, abyte.length - 1);
      return new sprnzk(this.spr_u2031_.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u322B__u20E1__u203C_/* $VF was: spr㈫⃡‼ */(abyte), this.spr_u2031_);
   }
}
