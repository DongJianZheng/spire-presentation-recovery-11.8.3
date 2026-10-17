package com.spire.presentation.packages;

import com.sun.imageio.plugins.common.InputStreamAdapter;
import com.sun.imageio.plugins.common.SubImageInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import javax.imageio.stream.ImageInputStream;

public class sprsgea implements Enumeration<InputStream> {
   public boolean spr_u203C_ = true;
   public ImageInputStream spr_u201D_;
   public int spr_u2031_;

   @Override
   public boolean hasMoreElements() {
      if (this.spr_u203C_) {
         return true;
      }

      try {
         int i = this.spr_u201D_.readInt();
         this.spr_u2031_ = this.spr_u201D_.readInt();
         return this.spr_u201D_.readInt() == 1229209940;
      } catch (IOException ioexception) {
         return false;
      }
   }

   public sprsgea(ImageInputStream imageinputstream) throws IOException {
      this.spr_u201D_ = imageinputstream;
      this.spr_u2031_ = imageinputstream.readInt();
      int i = imageinputstream.readInt();
   }

   public InputStream spr_u2515__u00A9__uFEFF__u2014_/* $VF was: spr┕©﻿— */() {
      try {
         this.spr_u203C_ = false;
         SubImageInputStream subimageinputstream = new SubImageInputStream(this.spr_u201D_, this.spr_u2031_);
         return new InputStreamAdapter(subimageinputstream);
      } catch (IOException ioexception) {
         return null;
      }
   }
   @Override
   public InputStream nextElement() { return this.spr_u2515__u00A9__uFEFF__u2014_(); }
}
