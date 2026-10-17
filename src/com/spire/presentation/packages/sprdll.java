package com.spire.presentation.packages;

public class sprdll implements sprpl, sprhx {
   public static final int spr_u2020_ = 512;
   private sprbml spr_u2026_;
   public static final int spr_u203C_ = 1024;
   private final spriil spr_u201D_;
   public static final int spr_u2031_ = 256;

   public sprdll(int i, int j) {
      this(i, j, spriil.spr_u2020_);
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return this.spr_u2026_.spr_u250F__u06E9_/* $VF was: spr┏۩ */();
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u2026_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public sprhx spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprdll(this);
   }

   public sprdll(sprdll sprdll) {
      this.spr_u2026_ = new sprbml(sprdll.spr_u2026_);
      this.spr_u201D_ = sprdll.spr_u201D_;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprhel.spr_u2546__u2449_/* $VF was: spr╆⑉ */(this, sprdll.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() * 4, this.spr_u201D_));
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2026_.spr_u2504_/* $VF was: spr┄ */();
   }

   public sprdll(int i, int j, spriil spriil) {
      this.spr_u2026_ = new sprbml(i, j);
      this.spr_u201D_ = spriil;
      this.spr_u251C__u244A_/* $VF was: spr├⑊ */(null);
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprhel.spr_u2546__u2449_/* $VF was: spr╆⑉ */(this, this.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() * 4, spriil));
   }

   public void spr_u251C__u244A_/* $VF was: spr├⑊ */(sprahk sprahk) {
      this.spr_u2026_.spr_u251C__u244A_/* $VF was: spr├⑊ */(sprahk);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder()
         .insert(0, sproci.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\tj\u000baO"))
         .append(this.spr_u2026_.spr_u257C_/* $VF was: spr╼ */() * 8)
         .append("-")
         .append(this.spr_u2026_.spr_u250F__u06E9_/* $VF was: spr┏۩ */() * 8)
         .toString();
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      return this.spr_u2026_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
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
   public void spr_u224C__u00AC_/* $VF was: spr≌¬ */(sprhx sprhx) {
      sprdll sprdll = (sprdll)sprhx;
      this.spr_u2026_.spr_u224C__u00AC_/* $VF was: spr≌¬ */(sprdll.spr_u2026_);
   }
}
