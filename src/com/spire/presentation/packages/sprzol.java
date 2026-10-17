package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;

public class sprzol implements sprsf {
   public final sprtlm spr_u2026_;
   public final byte[] spr_u201D_;
   public final sprsol spr_u2031_;

   public ByteArrayOutputStream spr_u203C_;

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      try {
         return sprsol.spr_u203B__u2476_/* $VF was: spr※⑶ */(this.spr_u2031_).spr_u258E__uFEFF__u2014_/* $VF was: spr▎﻿— */(this.spr_u201D_, this.spr_u203C_.toByteArray());
      } catch (sprcsl sprcsl) {
         throw new sprtig(
            new StringBuilder().insert(0, sprqlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("<J:W)F0]7\u0012:S5Q,^8F0\\>\u00124S:\by")).append(sprcsl.getMessage()).toString(),
            sprcsl
         );
      }
   }

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return new sprddm(sprwy.spr_u00A7_, this.spr_u2026_);
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return this.spr_u203C_;
   }

   public sprzol(sprsol sprsol, sprtlm sprtlm, byte[] abyte) {
      this.spr_u2031_ = sprsol;
      this.spr_u2026_ = sprtlm;
      this.spr_u201D_ = abyte;
      this.spr_u203C_ = new ByteArrayOutputStream();
   }

   @Override
   public sprnfg spr_u2447_/* $VF was: spr⑇ */() {
      return new sprnfg(this.spr_u250C_/* $VF was: spr┌ */(), this.spr_u201D_);
   }
}
