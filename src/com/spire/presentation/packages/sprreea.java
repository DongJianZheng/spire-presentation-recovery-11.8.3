package com.spire.presentation.packages;

import java.io.IOException;
import javax.imageio.stream.ImageInputStream;
import javax.imageio.stream.ImageOutputStream;

public class sprreea {
   public int spr_u00B6_;
   public int spr_u201C_;
   public short spr_u2018_;
   public int spr_u2020_;
   public int spr_u2026_;
   public int spr_u203C_;
   public short spr_u201D_;
   public byte spr_u2031_;

   public sprreea() {
      this.spr_u203C_ = 0;
      this.spr_u2026_ = 0;
      this.spr_u2020_ = 0;
      this.spr_u201D_ = 1;
      this.spr_u2031_ = 0;
      this.spr_u2018_ = 0;
      this.spr_u201C_ = 0;
      this.spr_u00B6_ = 0;
   }

   public void spr_u2543__u2013__uFEFF__u2014_/* $VF was: spr╃–﻿— */(ImageOutputStream imageoutputstream) throws IOException {
      imageoutputstream.writeByte(this.spr_u203C_);
      imageoutputstream.writeByte(this.spr_u2026_);
      imageoutputstream.writeByte(this.spr_u2020_);
      imageoutputstream.writeByte(this.spr_u2031_);
      imageoutputstream.writeShort(this.spr_u201D_);
      imageoutputstream.writeShort(this.spr_u2018_);
      imageoutputstream.writeInt(this.spr_u201C_);
      imageoutputstream.writeInt(this.spr_u00B6_);
   }

   public sprreea(ImageInputStream imageinputstream) throws IOException {
      this.spr_u203C_ = imageinputstream.readUnsignedByte();
      this.spr_u2026_ = imageinputstream.readUnsignedByte();
      this.spr_u2020_ = imageinputstream.readUnsignedByte();
      this.spr_u2031_ = imageinputstream.readByte();
      this.spr_u201D_ = imageinputstream.readShort();
      this.spr_u2018_ = imageinputstream.readShort();
      this.spr_u201C_ = imageinputstream.readInt();
      this.spr_u00B6_ = imageinputstream.readInt();
   }
}
