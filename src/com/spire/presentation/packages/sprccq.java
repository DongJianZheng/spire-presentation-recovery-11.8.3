package com.spire.presentation.packages;

import java.io.IOException;

public class sprccq implements Runnable {
   public final sprfaq spr_u2031_;

   @Override
   public void run() {
      synchronized (this.spr_u2031_) {
         boolean flag;
         sprccq sprccq;
         if (!sprfaq.spr_u253D__u2535_/* $VF was: spr┽┵ */(this.spr_u2031_)) {
            flag = true;
            sprccq = this;
         } else {
            flag = false;
            sprccq = this;
         }

         if (!(flag | sprfaq.spr_u224B__u2535_/* $VF was: spr≋┵ */(sprccq.spr_u2031_))) {
            try {
               sprfaq.spr_uFEFF__u2014__u2534_/* $VF was: spr﻿—┴ */(this.spr_u2031_);
               if (sprfaq.spr_u257A__u2535_/* $VF was: spr╺┵ */(this.spr_u2031_)) {
                  sprfaq.spr_u203C__u2534_/* $VF was: spr‼┴ */(this.spr_u2031_);
                  sprfaq.spr_u258D__u2535_/* $VF was: spr▍┵ */(this.spr_u2031_, 0);
               }
            } catch (IOException ioexception) {
               throw new RuntimeException(ioexception);
            }
         }
      }
   }

   public sprccq(sprfaq sprfaq) {
      this.spr_u2031_ = sprfaq;
   }
}
