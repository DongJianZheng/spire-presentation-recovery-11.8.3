package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public abstract class sprgdn extends sprcbn {
   private int spr_u203C_;
   private boolean spr_u201D_;
   public boolean spr_u2031_ = false;

   public void spr_u25A8__u222B_/* $VF was: spr▨∫ */() throws IOException {
      super.spr_u2031_.write(0);
      super.spr_u2031_.write(0);
      if (this.spr_u2031_ && this.spr_u201D_) {
         super.spr_u2031_.write(0);
         super.spr_u2031_.write(0);
      }
   }

   public void spr_u2550__u222B_/* $VF was: spr═∫ */(int i) throws IOException {
      if (this.spr_u2031_) {
         int j = this.spr_u203C_ | 128;
         if (this.spr_u201D_) {
            this.spr_u25D0__u222B_/* $VF was: spr◐∫ */(j | 32);
            this.spr_u25D0__u222B_/* $VF was: spr◐∫ */(i);
         } else if ((i & 32) != 0) {
            this.spr_u25D0__u222B_/* $VF was: spr◐∫ */(j | 32);
         } else {
            this.spr_u25D0__u222B_/* $VF was: spr◐∫ */(j);
         }
      } else {
         this.spr_u25D0__u222B_/* $VF was: spr◐∫ */(i);
      }
   }

   public sprgdn(OutputStream outputstream, int i, boolean j) {
      super(outputstream);
      this.spr_u2031_ = true;
      this.spr_u201D_ = (boolean)j;
      this.spr_u203C_ = i;
   }

   @Override
   public OutputStream spr_u2578__u21C6_/* $VF was: spr╸⇆ */() {
      return super.spr_u2031_;
   }

   public sprgdn(OutputStream outputstream) {
      super(outputstream);
   }

   private void spr_u25D0__u222B_(int arg0) throws IOException {
      super.spr_u2031_.write(arg0);
      super.spr_u2031_.write(128);
   }
}
