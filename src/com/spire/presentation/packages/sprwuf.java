package com.spire.presentation.packages;

public class sprwuf implements sprih {
      private sprwuf(String name, int strength, int rate, boolean variant) {
      this.spr_u2018_ = name;
      this.spr_u2026_ = strength;
      this.spr_u2020_ = rate;
      this.spr_u2031_ = variant;
   }

   public static final sprwuf spr_u00A9_ = new sprwuf(sprqqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("?66*&xbw"), 3, 192, false);
   public static final sprwuf spr_u2019_ = new sprwuf(sprxqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006)\u000f5\u001fg[h@1\b#"), 3, 192, true);
   public static final sprwuf spr_u00B6_ = new sprwuf(sprqqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("$--1=e\u007ff{y.1<"), 4, 256, true);
   public static final sprwuf spr_u201C_ = new sprwuf(sprxqr.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\u00142\b\"\\`_d"), 4, 256, false);
   private final String spr_u2018_;
   private final int spr_u2020_;
   private final int spr_u2026_;
   public static final sprwuf spr_u203C_ = new sprwuf(sprxqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006)\u000f5\u001fe\\b"), 2, 128, false);
   public static final sprwuf spr_u201D_ = new sprwuf(sprqqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("?66*&ze}y.1<"), 2, 128, true);
   private final boolean spr_u2031_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2018_;
   }

   public int spr_u244A__u2243_/* $VF was: spr⑊≃ */() {
      return this.spr_u2020_;
   }

   public sprhfg spr_u2541__u201C_/* $VF was: spr╁“ */() {
      return new sprhfg(this.spr_u2026_, this.spr_u2031_);
   }
}
