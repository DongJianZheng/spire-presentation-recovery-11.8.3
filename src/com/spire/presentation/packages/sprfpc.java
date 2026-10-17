package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;

public class sprfpc implements sprlc {
   public final spryic spr_u2031_;

   private ByteArrayOutputStream spr_u2026_;
   private sprlc spr_u203C_;
   private boolean spr_u201D_;

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u2026_.write(abyte, i, j);
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      byte[] abyte1 = this.spr_u2026_.toByteArray();
      sprfpc sprfpc;
      if (this.spr_u201D_) {
         System.arraycopy(abyte1, 0, abyte, i, abyte1.length);
         sprfpc = this;
      } else {
         this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
         sprfpc = this;
         this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
      }

      sprfpc.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201D_ = !this.spr_u201D_;
      return abyte1.length;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2026_.write(i);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2026_.reset();
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
   }

   public sprfpc(spryic spryic, sprlc sprlc) {
      this.spr_u2031_ = spryic;
      this.spr_u2026_ = new ByteArrayOutputStream();
      this.spr_u201D_ = true;
      this.spr_u203C_ = sprlc;
   }

   public int spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */() {
      return 0;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00056\u0007/");
   }
}
