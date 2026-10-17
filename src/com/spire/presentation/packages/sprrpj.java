package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;

public class sprrpj implements sprgf {
   private ByteArrayOutputStream spr_u203C_ = new ByteArrayOutputStream();
   private sprgf spr_u201D_;
   private boolean spr_u2031_ = true;

   public int spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */() {
      return 0;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u203C_.reset();
      this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u203C_.write(i);
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprdxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u001cl\u0005");
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u203C_.write(abyte, i, j);
   }

   public sprrpj(sprgf sprgf) {
      this.spr_u201D_ = sprgf;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      byte[] abyte1 = this.spr_u203C_.toByteArray();
      sprrpj sprrpj;
      if (this.spr_u2031_) {
         System.arraycopy(abyte1, 0, abyte, i, abyte1.length);
         sprrpj = this;
      } else {
         this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
         sprrpj = this;
         this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
      }

      sprrpj.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2031_ = !this.spr_u2031_;
      return abyte1.length;
   }
}
