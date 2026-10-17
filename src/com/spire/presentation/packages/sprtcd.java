package com.spire.presentation.packages;

public class sprtcd implements spruc {
   public static final int spr_u2026_ = 256;
   public static final int spr_u203C_ = 1024;
   public static final int spr_u201D_ = 512;
   private sprend spr_u2031_;

   public sprtcd(sprtcd sprtcd) {
      this.spr_u2031_ = new sprend(sprtcd.spr_u2031_);
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt sprt) throws IllegalArgumentException {
      sprgrc sprgrcx;
      sprgrc sprgrc;
      if (sprt instanceof sprgrc) {
         sprgrc = sprgrcx = (sprgrc)sprt;
      } else {
         if (!(sprt instanceof sprnld)) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("o:P5J=BtV5T5K1R1TtV5U'C0\u0006 Itu?C=Htk\u0015etO:O \u0006y\u0006"))
                  .append(sprt.getClass().getName())
                  .toString()
            );
         }

         sprgrc = sprgrcx = new sprkwc().spr_u2501__u2022_/* $VF was: spr━• */(((sprnld)sprt).spr_u2447_/* $VF was: spr⑇ */()).spr_u2535__u2013_/* $VF was: spr┵– */();
      }

      if (sprgrc.spr_u2447_/* $VF was: spr⑇ */() == null) {
         throw new IllegalArgumentException(
            sprppr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "$\f\u0012\u000e\u0019G:&4G\u0005\u0002\u0006\u0012\u001e\u0015\u0012\u0014W\u0006W\f\u0012\u001eW\u0017\u0016\u0015\u0016\n\u0012\u0013\u0012\u0015Y"
            )
         );
      }

      this.spr_u2031_.spr_u2587__u06E9_/* $VF was: spr▇۩ */(sprgrcx);
   }

   public sprtcd(int i, int j) {
      this.spr_u2031_ = new sprend(i, j);
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder()
         .insert(0, sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007M1O:\u000b\u0019g\u0017\u000b"))
         .append(this.spr_u2031_.spr_u257C_/* $VF was: spr╼ */() * 8)
         .append("-")
         .append(this.spr_u2031_.spr_u250F__u06E9_/* $VF was: spr┏۩ */() * 8)
         .toString();
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      return this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return this.spr_u2031_.spr_u250F__u06E9_/* $VF was: spr┏۩ */();
   }
}
