package com.spire.presentation.packages;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class spryej implements sprwj {
   private final sprvwi spr_u2018_;
   private final AtomicBoolean spr_u2020_ = new AtomicBoolean(false);
   private final sprlhk spr_u2026_;
   private final byte[] spr_u203C_;
   private final AtomicInteger spr_u201D_ = new AtomicInteger(0);
   private final int spr_u2031_;

   public spryej(int i) {
      this.spr_u203C_ = sprpxe.spr_u201C__u2021_/* $VF was: spr“‡ */(System.currentTimeMillis());
      sprgo sprgo = sprvcj.spr_u2158__u233E_/* $VF was: spr⅘⌾ */();
      this.spr_u2031_ = (i + 7) / 8;
      this.spr_u2018_ = new sprvwi(this.spr_u2020_, sprgo, 256);
      this.spr_u2026_ = new sprnpk(new sprpgj(this))
         .spr_u215A__uFE34_/* $VF was: spr⅚︴ */(
            sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(
               sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u0000?\u0001)\u0016j,+\u001c>\u0003/O\u0002\u0016(\u001d#\u000bj*$\u001b8\u0000:\u0016j<%\u001a8\f/")
            )
         )
         .spr_u2513__u2446_/* $VF was: spr┓⑆ */(new sprfwk(new sprocl()), this.spr_u2018_.spr_u2557_/* $VF was: spr╗ */(), false);
   }

   @Override
   public byte[] spr_u2557_/* $VF was: spr╗ */() {
      byte[] abyte;
      spryej spryej;
      label15: {
         byte[] abyte1 = new byte[this.spr_u2031_];
         boolean flag = true;
         abyte = abyte1;
         if (this.spr_u201D_.getAndIncrement() > 1024) {
            if (this.spr_u2020_.getAndSet(false)) {
               this.spr_u201D_.set(0);
               spryej = this;
               this.spr_u2026_.spr_u233C__uFEFF__u2014_/* $VF was: spr⌼﻿— */(this.spr_u203C_);
               break label15;
            }

            this.spr_u2018_.spr_u00A9__u233E_/* $VF was: spr©⌾ */();
         }

         spryej = this;
      }

      spryej.spr_u2026_.nextBytes(abyte);
      return abyte;
   }

   @Override
   public boolean spr_u258A_/* $VF was: spr▊ */() {
      return true;
   }

   @Override
   public int spr_u2243__uFEFF__u2014_/* $VF was: spr≃﻿— */() {
      return this.spr_u2031_ * 8;
   }

   public static com.spire.presentation.packages.sprvwi spr_u2553__u233E_(com.spire.presentation.packages.spryej arg0) {
      com.spire.presentation.packages.sprvwi recoveredValue0 = arg0.spr_u2018_;
      return recoveredValue0;
   }
}
