package com.spire.presentation.packages;

import java.awt.image.DataBuffer;
import java.awt.image.DataBufferInt;

public final class sprtjea extends DataBuffer {
   public final java.awt.image.DataBufferInt spr_u2031_;

   public final int[] spr_u201D_;

   @Override
   public void setElem(int i, int j, int k) {
      int l = j / 4;
      int i1;
      int j1 = (i1 = j % 4) * 8;
      int k1 = this.spr_u2031_.getElem(l) & this.spr_u201D_[i1] | (k & 0xFF) << j1;
      this.spr_u2031_.setElem(l, k1);
   }

   public sprtjea(int i, int j, DataBufferInt databufferint) {
      super(i, j);
      this.spr_u2031_ = databufferint;
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = -256;
      aint[1] = -65281;
      aint[2] = -16711681;
      aint[3] = 16777215;
      this.spr_u201D_ = aint;
   }

   @Override
   public int getElem(int i, int j) {
      int k = j / 4;
      int l = j % 4 * 8;
      return this.spr_u2031_.getElem(k) >>> l & 0xFF;
   }
}
