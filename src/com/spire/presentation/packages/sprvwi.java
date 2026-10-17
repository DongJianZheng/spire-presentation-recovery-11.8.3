package com.spire.presentation.packages;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public class sprvwi implements spriz {
   private final AtomicReference spr_u2020_ = new AtomicReference();
   private final spriz spr_u2026_;
   private final AtomicBoolean spr_u203C_ = new AtomicBoolean(false);
   private final AtomicBoolean spr_u201D_;
   private final int spr_u2031_;

   @Override
   public byte[] spr_u2557_/* $VF was: spr╗ */() {
      try {
         return this.spr_u2530__u2013_/* $VF was: spr┰– */(0L);
      } catch (InterruptedException interruptedexception) {
         Thread.currentThread().interrupt();
         throw new IllegalStateException(
            sprhml.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001b\u0006\u001b\u001c\u001b\t\u001eH\u0017\u0006\u0006\u001a\u001d\u0018\u000bH\u0014\r\u0006\u000b\u001aH\u001b\u0006\u0006\r\u0000\u001a\u0007\u0018\u0006\r\u0016"
            )
         );
      }
   }

   @Override
   public boolean spr_u258A_/* $VF was: spr▊ */() {
      return true;
   }

   @Override
   public byte[] spr_u2530__u2013_/* $VF was: spr┰– */(long i) throws InterruptedException {
      byte[] abyte;
      if ((abyte = (byte[])this.spr_u2020_.getAndSet(null)) != null && abyte.length == this.spr_u2031_) {
         this.spr_u203C_.set(false);
         return abyte;
      } else {
         return this.spr_u2026_.spr_u2530__u2013_/* $VF was: spr┰– */(i);
      }
   }

   @Override
   public int spr_u2243__uFEFF__u2014_/* $VF was: spr≃﻿— */() {
      return this.spr_u2031_ * 8;
   }

   public sprvwi(AtomicBoolean atomicboolean, sprgo sprgo, int i) {
      this.spr_u201D_ = atomicboolean;
      this.spr_u2026_ = (spriz)sprgo.spr_u2534_/* $VF was: spr┴ */(i);
      this.spr_u2031_ = (i + 7) / 8;
   }

   public void spr_u00A9__u233E_/* $VF was: spr©⌾ */() {
      if (!this.spr_u203C_.getAndSet(true)) {
         Thread thread = new Thread(new sprkcj(this.spr_u2026_, this.spr_u201D_, this.spr_u2020_));
         thread.setDaemon(true);
         thread.start();
      }
   }
}
