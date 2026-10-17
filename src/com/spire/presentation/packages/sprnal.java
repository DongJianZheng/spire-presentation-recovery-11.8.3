package com.spire.presentation.packages;

public class sprnal implements spraq {
   public static final int spr_u2026_ = 256;
   private sprbml spr_u203C_;
   public static final int spr_u201D_ = 512;
   public static final int spr_u2031_ = 1024;

   public sprnal(int i, int j) {
      this.spr_u203C_ = new sprbml(i, j);
   }

   public sprnal(sprnal sprnal) {
      this.spr_u203C_ = new sprbml(sprnal.spr_u203C_);
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      return this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u203C_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return this.spr_u203C_.spr_u250F__u06E9_/* $VF was: spr┏۩ */();
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder()
         .insert(0, sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("2?\u0004=\u000fy,\u0015\"y"))
         .append(this.spr_u203C_.spr_u257C_/* $VF was: spr╼ */() * 8)
         .append("-")
         .append(this.spr_u203C_.spr_u250F__u06E9_/* $VF was: spr┏۩ */() * 8)
         .toString();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) throws IllegalArgumentException {
      sprahk sprahkx;
      sprahk sprahk;
      if (sprbj instanceof sprahk) {
         sprahk = sprahkx = (sprahk)sprbj;
      } else {
         if (!(sprbj instanceof sprtpk)) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0,
                     sprfoo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "`\u001a_\u0015E\u001dMTY\u0015[\u0015D\u0011]\u0011[TY\u0015Z\u0007L\u0010\t\u0000FTz\u001fL\u001dGTd5jT@\u001a@\u0000\tY\t"
                     )
                  )
                  .append(sprbj.getClass().getName())
                  .toString()
            );
         }

         sprahk = sprahkx = new sprwlk().spr_u2501__u2022_/* $VF was: spr━• */(((sprtpk)sprbj).spr_u2447_/* $VF was: spr⑇ */()).spr_u2535__u2013_/* $VF was: spr┵– */();
      }

      if (sprahk.spr_u2447_/* $VF was: spr⑇ */() == null) {
         throw new IllegalArgumentException(
            sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\n1\b:A\u0019 \u0017A&\u0004%\u0014=\u00131\u0012t\u0000t\n1\u0018t\u00115\u00135\f1\u00151\u0013z")
         );
      }

      this.spr_u203C_.spr_u251C__u244A_/* $VF was: spr├⑊ */(sprahkx);
   }
}
