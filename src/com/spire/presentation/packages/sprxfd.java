package com.spire.presentation.packages;

public class sprxfd implements sprt {
   private sprnld spr_u2026_;
   private int spr_u203C_;
   private byte[] spr_u201D_;
   private byte[] spr_u2031_;

   public sprxfd(sprnld sprnld, int i, byte[] abyte) {
      this(sprnld, i, abyte, null);
   }

   public sprxfd(sprnld sprnld, int i, byte[] abyte, byte[] abyte1) {
      this.spr_u2026_ = sprnld;
      this.spr_u2031_ = abyte;
      this.spr_u203C_ = i;
      this.spr_u201D_ = abyte1;
   }

   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return this.spr_u203C_;
   }

   public byte[] spr_u2587__u2013_/* $VF was: spr▇– */() {
      return this.spr_u2031_;
   }

   public byte[] spr_u232C__uFE3C_/* $VF was: spr⌬︼ */() {
      return this.spr_u201D_;
   }

   public sprnld spr_u2447_/* $VF was: spr⑇ */() {
      return this.spr_u2026_;
   }
}
