package com.spire.presentation.packages;

import java.io.IOException;
import javax.imageio.stream.ImageInputStream;

public class spryrfa {
   public static int spr_u2026_ = 19778;
   public long spr_u203C_;
   public long spr_u201D_;
   public int spr_u2031_;

   public spryrfa(ImageInputStream imageinputstream) throws IOException {
      this.spr_u2031_ = imageinputstream.readUnsignedShort();
      if (this.spr_u2031_ != spr_u2026_) {
         throw new IOException(sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("Xrg}}uu<Sqa<yypxtn"));
      }

      this.spr_u203C_ = imageinputstream.readUnsignedInt();
      imageinputstream.skipBytes(4);
      this.spr_u201D_ = imageinputstream.readUnsignedInt();
   }
}
