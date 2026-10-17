package com.spire.presentation.packages;

public class sprwtk implements spraq {
   private final sprvml spr_u2031_;

   public sprwtk(sprvml sprvml) {
      this.spr_u2031_ = sprvml;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u2031_.spr_u2589_/* $VF was: spr▉ */()).append(sproxc.spr_u2156__u201C_/* $VF was: spr⅖“ */(":I\u0014")).toString();
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      return this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
   }

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) {
      sprbj sprbjx = sprbj;
      if (sprbj instanceof sprtpk) {
         sprbjx = sprfrk.spr_u322E__u20DE__u2447_/* $VF was: spr㈮⃞⑇ */(((sprtpk)sprbjx).spr_u2447_/* $VF was: spr⑇ */());
      }

      if (!(sprbjx instanceof sprfrk)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprjvg.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "9V\u0006Y\u001cQ\u0014\u0018\u0000Y\u0002Y\u001d]\u0004]\u0002\u0018\u0000Y\u0003K\u0015\\PL\u001f\u00182T\u0011S\u0015\u000b=Y\u0013\u0018\u0019V\u0019LP\u0015P"
                  )
               )
               .append(sprbj.getClass().getName())
               .toString()
         );
      }

      sprfrk sprfrk;
      if ((sprfrk = (sprfrk)sprbjx).spr_u2447_/* $VF was: spr⑇ */() == null) {
         throw new IllegalArgumentException(
            sproxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("5D\u0016C\u0012\u001b:I\u0014\b\u0005M\u0006]\u001eZ\u0012[WIWC\u0012QWX\u0016Z\u0016E\u0012\\\u0012ZY")
         );
      }

      this.spr_u2031_.spr_u2547__u244A_/* $VF was: spr╇⑊ */(sprfrk);
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }
}
