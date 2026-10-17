package com.spire.presentation.packages;

public class sproll implements sprud, sprgf {
   private final int spr_u2020_;
   private static final byte[] spr_u2026_ = sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(sprrmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005+!24\u00160-9"));
   private final int spr_u203C_;
   private boolean spr_u201D_;
   private final sproel spr_u2031_;

   @Override
   public int spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */() {
      return this.spr_u2031_.spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */();
   }

   public sproll(int i, byte[] abyte, int j) {
      this.spr_u2031_ = new sproel(i, spr_u2026_, abyte);
      this.spr_u203C_ = i;
      this.spr_u2020_ = (j + 7) / 8;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) throws sprddl, IllegalStateException {
      byte[] abyte1 = sprrgl.spr_u233B__u201D_/* $VF was: spr⌻” */(abyte, i, j);
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, sprbva.spr_u2156__u201C_/* $VF was: spr⅖“ */("GWcNvjrQ{")).append(this.spr_u2031_.spr_u2589_/* $VF was: spr▉ */().substring(6)).toString();
   }

   public sproll(int i, byte[] abyte) {
      this(i, abyte, i * 2);
   }

   public sproll(sproll sproll) {
      this.spr_u2031_ = new sproel(sproll.spr_u2031_);
      this.spr_u203C_ = this.spr_u2031_.spr_u2026_;
      this.spr_u2020_ = this.spr_u203C_ * 2 / 8;
      this.spr_u201D_ = sproll.spr_u201D_;
   }

   @Override
   public int spr_u2543__u2013_/* $VF was: spr╃– */(byte[] abyte, int i, int j) {
      if (this.spr_u201D_) {
         this.spr_u2511__u244A_/* $VF was: spr┑⑊ */(this.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */());
      }

      int k = this.spr_u2031_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte, i, j);
      this.spr_u2504_/* $VF was: spr┄ */();
      return k;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201D_ = true;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) throws IllegalStateException {
      byte[] abyte = sprrgl.spr_u215D__u2449_/* $VF was: spr⅝⑉ */((byte)i);
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws sprddl, IllegalStateException {
      if (this.spr_u201D_) {
         this.spr_u2511__u244A_/* $VF was: spr┑⑊ */(this.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */());
      }

      int j = this.spr_u2031_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte, i, this.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */());
      this.spr_u2504_/* $VF was: spr┄ */();
      return j;
   }

   @Override
   public int spr_u2511__u2013_/* $VF was: spr┑– */(byte[] abyte, int i, int j) {
      if (this.spr_u201D_) {
         this.spr_u2511__u244A_/* $VF was: spr┑⑊ */(0);
      }

      return this.spr_u2031_.spr_u2511__u2013_/* $VF was: spr┑– */(abyte, i, j);
   }

   private void spr_u2511__u244A_(int arg0) {
      byte[] var2 = sprrgl.spr_u2535__u244A_((long)arg0 * 8L);
      this.spr_u2031_.spr_u2449_(var2, 0, var2.length);
      this.spr_u201D_ = false;
   }
}
