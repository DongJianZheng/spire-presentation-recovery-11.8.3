package com.spire.presentation.packages;

import java.io.IOException;
import javax.imageio.stream.ImageInputStream;
import javax.imageio.stream.ImageOutputStream;

public class sprheea {
   public short spr_u2022_;
   public short spr_u00AE_;
   public int spr_u00A9_;
   public int spr_u2019_;
   public int spr_u00B6_;
   public int spr_u201C_;
   public int spr_u2018_;
   public int spr_u2020_;
   public int spr_u2026_;
   public int spr_u203C_;
   public int spr_u201D_;
   public int spr_u2031_;

   public sprheea(ImageInputStream imageinputstream, int i) throws IOException {
      this.spr_u2510__u00A9__uFEFF__u2014_/* $VF was: spr┐©﻿— */(imageinputstream, i);
   }

   public static int spr_u2042__u00A9__uFEFF__u2014_/* $VF was: spr⁂©﻿— */(int i) {
      return (i & 0xFF) << 24 | (i & 0xFF00) << 8 | i >> 16 & 0xFF | i >> 24 & 0xFF;
   }

   public sprheea(ImageInputStream imageinputstream, int i, boolean j) throws IOException {
      if (j) {
         this.spr_u2476__u00A9__uFEFF__u2014_/* $VF was: spr⑶©﻿— */(imageinputstream, i);
      } else {
         this.spr_u2510__u00A9__uFEFF__u2014_/* $VF was: spr┐©﻿— */(imageinputstream, i);
      }
   }

   public void spr_u2476__u00A9__uFEFF__u2014_/* $VF was: spr⑶©﻿— */(ImageInputStream imageinputstream, int i) throws IOException {
      this.spr_u00A9_ = i;
      this.spr_u201C_ = Math.abs(spr_u2042__u00A9__uFEFF__u2014_/* $VF was: spr⁂©﻿— */(imageinputstream.readInt()));
      this.spr_u2020_ = Math.abs(spr_u2042__u00A9__uFEFF__u2014_/* $VF was: spr⁂©﻿— */(imageinputstream.readInt()));
      this.spr_u00AE_ = spr_u25A8__u00AC__uFEFF__u2014_/* $VF was: spr▨¬﻿— */(imageinputstream.readShort());
      this.spr_u2022_ = spr_u25A8__u00AC__uFEFF__u2014_/* $VF was: spr▨¬﻿— */(imageinputstream.readShort());
      this.spr_u203C_ = (int)Math.pow(2.0, this.spr_u2022_);
      this.spr_u2026_ = spr_u2042__u00A9__uFEFF__u2014_/* $VF was: spr⁂©﻿— */(imageinputstream.readInt());
      this.spr_u2031_ = spr_u2042__u00A9__uFEFF__u2014_/* $VF was: spr⁂©﻿— */(imageinputstream.readInt());
      this.spr_u00B6_ = spr_u2042__u00A9__uFEFF__u2014_/* $VF was: spr⁂©﻿— */(imageinputstream.readInt());
      this.spr_u2018_ = spr_u2042__u00A9__uFEFF__u2014_/* $VF was: spr⁂©﻿— */(imageinputstream.readInt());
      this.spr_u201D_ = spr_u2042__u00A9__uFEFF__u2014_/* $VF was: spr⁂©﻿— */(imageinputstream.readInt());
      this.spr_u2019_ = spr_u2042__u00A9__uFEFF__u2014_/* $VF was: spr⁂©﻿— */(imageinputstream.readInt());
   }

   public void spr_u2543__u2013__uFEFF__u2014_/* $VF was: spr╃–﻿— */(ImageOutputStream imageoutputstream) throws IOException {
      imageoutputstream.writeInt(spr_u222E__u00AC__uFEFF__u2014_/* $VF was: spr∮¬﻿— */(this.spr_u00A9_));
      imageoutputstream.writeInt(spr_u222E__u00AC__uFEFF__u2014_/* $VF was: spr∮¬﻿— */(this.spr_u201C_));
      imageoutputstream.writeInt(spr_u222E__u00AC__uFEFF__u2014_/* $VF was: spr∮¬﻿— */(this.spr_u2020_));
      imageoutputstream.writeShort(spr_u25D0__u00AC__uFEFF__u2014_/* $VF was: spr◐¬﻿— */(this.spr_u00AE_));
      imageoutputstream.writeShort(spr_u25D0__u00AC__uFEFF__u2014_/* $VF was: spr◐¬﻿— */(this.spr_u2022_));
      imageoutputstream.writeInt(spr_u222E__u00AC__uFEFF__u2014_/* $VF was: spr∮¬﻿— */(this.spr_u2026_));
      imageoutputstream.writeInt(spr_u222E__u00AC__uFEFF__u2014_/* $VF was: spr∮¬﻿— */(this.spr_u2031_));
      imageoutputstream.writeInt(spr_u222E__u00AC__uFEFF__u2014_/* $VF was: spr∮¬﻿— */(this.spr_u00B6_));
      imageoutputstream.writeInt(spr_u222E__u00AC__uFEFF__u2014_/* $VF was: spr∮¬﻿— */(this.spr_u2018_));
      imageoutputstream.writeInt(spr_u222E__u00AC__uFEFF__u2014_/* $VF was: spr∮¬﻿— */(this.spr_u201D_));
      imageoutputstream.writeInt(spr_u222E__u00AC__uFEFF__u2014_/* $VF was: spr∮¬﻿— */(this.spr_u2019_));
   }

   public sprheea(ImageInputStream imageinputstream) throws IOException {
      this.spr_u00A9_ = imageinputstream.readInt();
      this.spr_u2510__u00A9__uFEFF__u2014_/* $VF was: spr┐©﻿— */(imageinputstream, this.spr_u00A9_);
   }

   public static int spr_u222E__u00AC__uFEFF__u2014_/* $VF was: spr∮¬﻿— */(int i) {
      return i;
   }

   public static int spr_u25D0__u00AC__uFEFF__u2014_/* $VF was: spr◐¬﻿— */(int i) {
      return i;
   }

   public sprheea(ImageInputStream imageinputstream, boolean i) throws IOException {
      if (i) {
         this.spr_u00A9_ = spr_u2042__u00A9__uFEFF__u2014_/* $VF was: spr⁂©﻿— */(imageinputstream.readInt());
         this.spr_u2476__u00A9__uFEFF__u2014_/* $VF was: spr⑶©﻿— */(imageinputstream, this.spr_u00A9_);
      } else {
         this.spr_u00A9_ = imageinputstream.readInt();
         this.spr_u2510__u00A9__uFEFF__u2014_/* $VF was: spr┐©﻿— */(imageinputstream, this.spr_u00A9_);
      }
   }

   public void spr_u2510__u00A9__uFEFF__u2014_/* $VF was: spr┐©﻿— */(ImageInputStream imageinputstream, int i) throws IOException {
      this.spr_u00A9_ = i;
      this.spr_u201C_ = Math.abs(imageinputstream.readInt());
      this.spr_u2020_ = Math.abs(imageinputstream.readInt());
      this.spr_u00AE_ = imageinputstream.readShort();
      this.spr_u2022_ = imageinputstream.readShort();
      this.spr_u203C_ = (int)Math.pow(2.0, this.spr_u2022_);
      this.spr_u2026_ = imageinputstream.readInt();
      this.spr_u2031_ = imageinputstream.readInt();
      this.spr_u00B6_ = imageinputstream.readInt();
      this.spr_u2018_ = imageinputstream.readInt();
      this.spr_u201D_ = imageinputstream.readInt();
      this.spr_u2019_ = imageinputstream.readInt();
   }

   public static short spr_u25A8__u00AC__uFEFF__u2014_/* $VF was: spr▨¬﻿— */(short i) {
      return (short)((i & 0xFF) << 8 | i >> 8 & 0xFF);
   }

   public sprheea spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprheea sprheea = new sprheea();
      sprheea.spr_u2022_ = this.spr_u2022_;
      sprheea.spr_u00AE_ = this.spr_u00AE_;
      sprheea.spr_u2019_ = this.spr_u2019_;
      sprheea.spr_u201D_ = this.spr_u201D_;
      sprheea.spr_u2026_ = this.spr_u2026_;
      sprheea.spr_u2031_ = this.spr_u2031_;
      sprheea.spr_u203C_ = this.spr_u203C_;
      sprheea.spr_u2020_ = this.spr_u2020_;
      sprheea.spr_u201C_ = this.spr_u201C_;
      sprheea.spr_u00A9_ = this.spr_u00A9_;
      sprheea.spr_u00B6_ = this.spr_u00B6_;
      sprheea.spr_u2018_ = this.spr_u2018_;
      return sprheea;
   }

   public sprheea() {
      this.spr_u00A9_ = 40;
      this.spr_u201C_ = 0;
      this.spr_u2020_ = 0;
      this.spr_u00AE_ = 1;
      this.spr_u2022_ = 0;
      this.spr_u203C_ = 0;
      this.spr_u2026_ = 0;
      this.spr_u2031_ = 0;
      this.spr_u00B6_ = 0;
      this.spr_u2018_ = 0;
      this.spr_u201D_ = 0;
      this.spr_u2019_ = 0;
   }
}
