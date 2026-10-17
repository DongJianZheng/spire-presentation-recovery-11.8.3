package com.spire.presentation.packages;

import java.io.IOException;
import javax.imageio.stream.ImageInputStream;

public class sprwrfa {
   public int[] spr_u2031_;

   public sprwrfa(int i, int j, int k, int l) {
      int[] aint = new int[4];
      boolean flag = true;
      this.spr_u2031_ = aint;
      this.spr_u2031_[0] = k;
      this.spr_u2031_[1] = j;
      this.spr_u2031_[2] = i;
      this.spr_u2031_[3] = l;
   }

   public sprwrfa(ImageInputStream imageinputstream) throws IOException {
      int[] aint = new int[4];
      boolean flag = true;
      this.spr_u2031_ = aint;
      this.spr_u2031_[0] = imageinputstream.readUnsignedByte();
      this.spr_u2031_[1] = imageinputstream.readUnsignedByte();
      this.spr_u2031_[2] = imageinputstream.readUnsignedByte();
      this.spr_u2031_[3] = imageinputstream.readUnsignedByte();
   }
}
