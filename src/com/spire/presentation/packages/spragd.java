package com.spire.presentation.packages;

public class spragd implements sprko, sprrj {
   private sprend spr_u2026_;
   public static final int spr_u203C_ = 512;
   public static final int spr_u201D_ = 256;
   public static final int spr_u2031_ = 1024;

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u2026_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   public void spr_u2587__u06E9_/* $VF was: spr▇۩ */(sprgrc sprgrc) {
      this.spr_u2026_.spr_u2587__u06E9_/* $VF was: spr▇۩ */(sprgrc);
   }

   @Override
   public sprrj spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new spragd(this);
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      return this.spr_u2026_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
   }

   public spragd(int i, int j) {
      this.spr_u2026_ = new sprend(i, j);
      this.spr_u2587__u06E9_/* $VF was: spr▇۩ */(null);
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2026_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public int spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */() {
      return this.spr_u2026_.spr_u257C_/* $VF was: spr╼ */();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2026_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u2579_/* $VF was: spr╹ */(sprrj sprrj) {
      spragd spragd = (spragd)sprrj;
      this.spr_u2026_.spr_u2579_/* $VF was: spr╹ */(spragd.spr_u2026_);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder()
         .insert(0, sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("4v\u0002t\t0"))
         .append(this.spr_u2026_.spr_u257C_/* $VF was: spr╼ */() * 8)
         .append("-")
         .append(this.spr_u2026_.spr_u250F__u06E9_/* $VF was: spr┏۩ */() * 8)
         .toString();
   }

   public spragd(spragd spragd) {
      this.spr_u2026_ = new sprend(spragd.spr_u2026_);
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return this.spr_u2026_.spr_u250F__u06E9_/* $VF was: spr┏۩ */();
   }
}
