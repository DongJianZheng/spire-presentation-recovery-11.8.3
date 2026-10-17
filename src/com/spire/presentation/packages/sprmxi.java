package com.spire.presentation.packages;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public class sprmxi implements spriz {
   private final int spr_u2018_;
   private final spriz spr_u2020_;
   private final AtomicReference spr_u2026_ = new AtomicReference();
   private final AtomicBoolean spr_u203C_ = new AtomicBoolean(false);
   private final sprifj spr_u201D_;
   private final AtomicBoolean spr_u2031_;

   @Override
   public byte[] spr_u2530__u2013_/* $VF was: spr┰– */(long i) throws InterruptedException {
      byte[] abyte;
      if ((abyte = (byte[])this.spr_u2026_.getAndSet(null)) != null && abyte.length == this.spr_u2018_) {
         this.spr_u203C_.set(false);
         return abyte;
      } else {
         return this.spr_u2020_.spr_u2530__u2013_/* $VF was: spr┰– */(i);
      }
   }

   @Override
   public boolean spr_u258A_/* $VF was: spr▊ */() {
      return true;
   }

   @Override
   public byte[] spr_u2557_/* $VF was: spr╗ */() {
      try {
         return this.spr_u2530__u2013_/* $VF was: spr┰– */(0L);
      } catch (InterruptedException interruptedexception) {
         Thread.currentThread().interrupt();
         throw new IllegalStateException(sprugb.spr_u2156__u201C_/* $VF was: spr⅖“ */("g>g$g1bpk>z\"a wph5z3fpg>z5|\"{ z5j"));
      }
   }

   public sprmxi(sprifj sprifj, AtomicBoolean atomicboolean, sprgo sprgo, int i) {
      this.spr_u201D_ = sprifj;
      this.spr_u2031_ = atomicboolean;
      this.spr_u2020_ = (spriz)sprgo.spr_u2534_/* $VF was: spr┴ */(i);
      this.spr_u2018_ = (i + 7) / 8;
   }

   @Override
   public int spr_u2243__uFEFF__u2014_/* $VF was: spr≃﻿— */() {
      return this.spr_u2018_ * 8;
   }

   public void spr_u00A9__u233E_/* $VF was: spr©⌾ */() {
      if (!this.spr_u203C_.getAndSet(true)) {
         this.spr_u201D_.spr_u3004__u233C_/* $VF was: spr〄⌼ */(new sprkcj(this.spr_u2020_, this.spr_u2031_, this.spr_u2026_));
      }
   }
}
