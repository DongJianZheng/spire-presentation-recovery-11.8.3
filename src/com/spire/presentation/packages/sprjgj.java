package com.spire.presentation.packages;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class sprjgj implements sprwj {
   private final sprlhk spr_u2018_;
   private final AtomicBoolean spr_u2020_ = new AtomicBoolean(false);
   private final sprmxi spr_u2026_;
   private final byte[] spr_u203C_;
   private final int spr_u201D_;
   private final AtomicInteger spr_u2031_ = new AtomicInteger(0);

   @Override
   public byte[] spr_u2557_/* $VF was: spr╗ */() {
      byte[] abyte;
      sprjgj sprjgj;
      label15: {
         byte[] abyte1 = new byte[this.spr_u201D_];
         boolean flag = true;
         abyte = abyte1;
         if (this.spr_u2031_.getAndIncrement() > 128) {
            if (this.spr_u2020_.getAndSet(false)) {
               this.spr_u2031_.set(0);
               sprjgj = this;
               this.spr_u2018_.spr_u233C__uFEFF__u2014_/* $VF was: spr⌼﻿— */(this.spr_u203C_);
               break label15;
            }

            this.spr_u2026_.spr_u00A9__u233E_/* $VF was: spr©⌾ */();
         }

         sprjgj = this;
      }

      sprjgj.spr_u2018_.nextBytes(abyte);
      return abyte;
   }

   @Override
   public int spr_u2243__uFEFF__u2014_/* $VF was: spr≃﻿— */() {
      return this.spr_u201D_ * 8;
   }

   @Override
   public boolean spr_u258A_/* $VF was: spr▊ */() {
      return true;
   }

   public sprjgj(sprifj sprifj, int i) {
      this.spr_u203C_ = sprpxe.spr_u201C__u2021_/* $VF was: spr“‡ */(System.currentTimeMillis());
      sprgo sprgo = sprvcj.spr_u2158__u233E_/* $VF was: spr⅘⌾ */();
      this.spr_u201D_ = (i + 7) / 8;
      this.spr_u2026_ = new sprmxi(sprifj, this.spr_u2020_, sprgo, 256);
      this.spr_u2018_ = new sprnpk(new sprrxi(this))
         .spr_u215A__uFE34_/* $VF was: spr⅚︴ */(
            sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(
               sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\"\u0015\u0015\u0014\u0003\u0003@9\u0001\t\u0014\u0016\u0005Z(\u0003\u0002\b\t\u001e@?\u000e\u000e\u0012\u0015\u0010\u0003@)\u000f\u000f\u0012\u0019\u0005"
               )
            )
         )
         .spr_u2513__u2446_/* $VF was: spr┓⑆ */(new sprfwk(new sprocl()), this.spr_u2026_.spr_u2557_/* $VF was: spr╗ */(), false);
   }

   public static com.spire.presentation.packages.sprmxi spr_u2582__u233C_(com.spire.presentation.packages.sprjgj arg0) {
      com.spire.presentation.packages.sprmxi recoveredValue0 = arg0.spr_u2026_;
      return recoveredValue0;
   }
}
