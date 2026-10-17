package com.spire.presentation.packages;

public class sprvfd implements spruc {
   private byte[] spr_u2018_;
   private int spr_u2020_;
   private byte[] spr_u2026_;
   private spradd spr_u203C_;
   private int spr_u201D_;
   private sprmf spr_u2031_ = null;

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (j < 0) {
         throw new IllegalArgumentException(
            sprugk.spr_u2156__u201C_/* $VF was: spr⅖“ */(")%\u0004c\u001ed\u0002%\u001c!J%J*\u000f#\u000b0\u00032\u000fd\u0003*\u001a1\u001ed\u0006!\u0004#\u001e,K")
         );
      }

      int k = this.spr_u203C_.spr_u257C_/* $VF was: spr╼ */();
      int l = 0;
      int i1 = k - this.spr_u2020_;
      if (j > i1) {
         System.arraycopy(abyte, i, this.spr_u2026_, this.spr_u2020_, i1);
         l += this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2026_, 0, this.spr_u2018_, 0);
         this.spr_u2020_ = 0;
         j -= i1;
         i += i1;

         for (int j1 = j; j1 > k; j1 = j) {
            l += this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(abyte, i, this.spr_u2018_, 0);
            j -= k;
            i += k;
         }
      }

      System.arraycopy(abyte, i, this.spr_u2026_, this.spr_u2020_, j);
      this.spr_u2020_ += j;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      int j = this.spr_u203C_.spr_u257C_/* $VF was: spr╼ */();
      if (this.spr_u2031_ == null) {
         for (sprvfd sprvfd = this; sprvfd.spr_u2020_ < j; this.spr_u2020_++) {
            sprvfd = this;
            this.spr_u2026_[this.spr_u2020_] = 0;
         }
      } else {
         this.spr_u2031_.spr_u253B__uFEFF__u2014_/* $VF was: spr┻﻿— */(this.spr_u2026_, this.spr_u2020_);
      }

      this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2026_, 0, this.spr_u2018_, 0);
      this.spr_u203C_.spr_u00AE__u06E9_/* $VF was: spr®۩ */(this.spr_u2018_);
      System.arraycopy(this.spr_u2018_, 0, abyte, i, this.spr_u201D_);
      this.spr_u2504_/* $VF was: spr┄ */();
      return this.spr_u201D_;
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return this.spr_u201D_;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u203C_.spr_u2589_/* $VF was: spr▉ */();
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      if (this.spr_u2020_ == this.spr_u2026_.length) {
         this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2026_, 0, this.spr_u2018_, 0);
         this.spr_u2020_ = 0;
      }

      this.spr_u2026_[this.spr_u2020_++] = (byte)i;
   }

   public sprvfd(sprff sprff, sprmf sprmf) {
      this(sprff, 8, sprff.spr_u257C_/* $VF was: spr╼ */() * 8 / 2, sprmf);
   }

   @Override
   public void spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt sprt) {
      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_.spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt);
   }

   public sprvfd(sprff sprff, int i, int j, sprmf sprmf) {
      if (j % 8 != 0) {
         throw new IllegalArgumentException(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u0014Qua<h028g&fup028g9f<b9wu}32m"));
      }

      byte[] abyte1 = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag1 = true;
      this.spr_u2018_ = abyte1;
      this.spr_u203C_ = new spradd(sprff, i);
      this.spr_u2031_ = sprmf;
      this.spr_u201D_ = j / 8;
      byte[] abyte = new byte[this.spr_u203C_.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      this.spr_u2026_ = abyte;
      this.spr_u2020_ = 0;
   }

   public sprvfd(sprff sprff, int i, int j) {
      this(sprff, i, j, null);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int i;
      for (int j = i = 0; j < this.spr_u2026_.length; j = i) {
         this.spr_u2026_[i++] = 0;
      }

      this.spr_u2020_ = 0;
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
   }

   public sprvfd(sprff sprff) {
      this(sprff, 8, sprff.spr_u257C_/* $VF was: spr╼ */() * 8 / 2, null);
   }
}
