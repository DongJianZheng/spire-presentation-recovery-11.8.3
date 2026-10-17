package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sproxm implements sprme {
   private sprden spr_u2031_;

   @Override
   public sprxgf spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */() throws IOException {
      return spr_u2538__u2502_/* $VF was: spr┸│ */(this.spr_u2031_);
   }

   public static sprfwm spr_u2538__u2502_/* $VF was: spr┸│ */(sprden sprden) throws IOException {
      return new sprfwm(sprkqe.spr_u203C__u201D_/* $VF was: spr‼” */(new spraxm(sprden)));
   }

   @Override
   public InputStream spr_u2578__uFEFF__u2014_/* $VF was: spr╸﻿— */() {
      return new spraxm(this.spr_u2031_);
   }

   public sproxm(sprden sprden) {
      this.spr_u2031_ = sprden;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      try {
         return this.spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */();
      } catch (IOException ioexception) {
         throw new sprhbn(
            new StringBuilder()
               .insert(
                  0,
                  sprwzj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "=!1\u0016\u0017\u000b\u0004\u001a\u001d\u0001\u001aN\u0017\u0001\u001a\u0018\u0011\u001c\u0000\u0007\u001a\tT\u001d\u0000\u001c\u0011\u000f\u0019N\u0000\u0001T\f\r\u001a\u0011N\u0015\u001c\u0006\u000f\rTT"
                  )
               )
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }
}
