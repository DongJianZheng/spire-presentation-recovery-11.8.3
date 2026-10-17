package com.spire.presentation.packages;

public class sprnog implements sprud {
   private final sprud spr_u201D_;
   private final int spr_u2031_;

   @Override
   public int spr_u2511__u2013_/* $VF was: spr┑– */(byte[] abyte, int i, int j) {
      return this.spr_u201D_.spr_u2511__u2013_/* $VF was: spr┑– */(abyte, i, j);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u201D_.spr_u2589_/* $VF was: spr▉ */()).append("-").append(this.spr_u2031_).toString();
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      return this.spr_u2543__u2013_/* $VF was: spr╃– */(abyte, i, this.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */());
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return (this.spr_u2031_ + 7) / 8;
   }

   public sprnog(sprud sprud, int i) {
      this.spr_u201D_ = sprud;
      this.spr_u2031_ = i;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u201D_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public int spr_u2543__u2013_/* $VF was: spr╃– */(byte[] abyte, int i, int j) {
      return this.spr_u201D_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte, i, j);
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public int spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */() {
      return this.spr_u201D_.spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */();
   }
}
