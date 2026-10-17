package com.spire.presentation.packages;

public class sprrej implements spraq {
   private int spr_u201D_;
   private final sprfq spr_u2031_;

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) throws IllegalStateException {
      this.spr_u2031_.spr_u2555_/* $VF was: spr╕ */((byte)i);
   }

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) throws IllegalArgumentException {
      this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
      this.spr_u201D_ = this.spr_u2031_.spr_u2444_/* $VF was: spr⑄ */().length;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u2031_.spr_u2589_/* $VF was: spr▉ */()).append(sprwvj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"-\f")).toString();
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws sprddl, IllegalStateException {
      try {
         return this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
      } catch (sprull sprull) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprjvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("VQPLC]ZF]\t\\G\u0013M\\oZGRE\u001b\u0000\t\t"))
               .append(sprull.toString())
               .toString()
         );
      }
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) throws sprddl, IllegalStateException {
      this.spr_u2031_.spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(abyte, i, j);
   }

   public sprrej(com.spire.presentation.packages.sprvxi arg0) {
      this();
   }

   private sprrej() {
      super();
      com.spire.presentation.packages.sprcw recoveredValue0 = com.spire.presentation.packages.sprael.spr_u258F__u2449_();
      com.spire.presentation.packages.sprfq recoveredValue1 = com.spire.presentation.packages.sprjqk.spr_u253E__u2447_((com.spire.presentation.packages.sprmr)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
      this.spr_u201D_ = 8;
   }
}
