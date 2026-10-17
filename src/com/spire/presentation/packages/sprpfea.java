package com.spire.presentation.packages;

import java.util.zip.CRC32;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import javax.imageio.stream.ImageOutputStream;

public class sprpfea {
   public final byte[] spr_u2026_;
   public final int spr_u203C_;
   private int spr_u201D_;
   public byte[] spr_u2031_;

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, spryae.spr_u2156__u201C_/* $VF was: spr⅖“ */("!177)0&d"))
         .append(sprafea.spr_u257A__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╺﻿—﻿— */(this.spr_u2026_))
         .append(sprkqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("**o(7"))
         .append(this.spr_u203C_)
         .toString();
   }

   public ByteArrayInputStream spr_u215A__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅚﻿—﻿— */() {
      return new ByteArrayInputStream(this.spr_u2031_);
   }

   public void spr_u2447__u2013__uFEFF__u2014_/* $VF was: spr⑇–﻿— */(ImageOutputStream imageoutputstream) {
      if (this.spr_u2026_.length != 4) {
         throw new sprvhea(
            new StringBuilder()
               .insert(0, spryae.spr_u2156__u201C_/* $VF was: spr⅖“ */(";#=b:*,,2+=b\u0002"))
               .append(sprafea.spr_u257A__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╺﻿—﻿— */(this.spr_u2026_))
               .append("]")
               .toString()
         );
      }

      this.spr_u201D_ = this.spr_u244A__u2013__uFEFF__u2014_/* $VF was: spr⑊–﻿— */();
      spriiea.spr_u250C__u2013__uFEFF__u2014_/* $VF was: spr┌–﻿— */(imageoutputstream, this.spr_u203C_);
      spriiea.spr_u25D0__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr◐﻿—﻿— */(imageoutputstream, this.spr_u2026_);
      if (this.spr_u203C_ > 0) {
         spriiea.spr_u2535__u2013__uFEFF__u2014_/* $VF was: spr┵–﻿— */(imageoutputstream, this.spr_u2031_, 0, this.spr_u203C_);
      }

      spriiea.spr_u250C__u2013__uFEFF__u2014_/* $VF was: spr┌–﻿— */(imageoutputstream, this.spr_u201D_);
   }

   public int spr_u2524__u2013__uFEFF__u2014_/* $VF was: spr┤–﻿— */(InputStream inputstream, boolean i) {
      spriiea.spr_u322B__u20E1__u2013__uFEFF__u2014_/* $VF was: spr㈫⃡–﻿— */(inputstream, this.spr_u2031_, 0, this.spr_u203C_);
      this.spr_u201D_ = spriiea.spr_u322C__u20DD__u2013__uFEFF__u2014_/* $VF was: spr㈬⃝–﻿— */(inputstream);
      int j;
      if (i
         && System.getProperty(sprkqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("e5$(k+o"))
               .toUpperCase()
               .indexOf(spryae.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e\u000b\u0017\u0006\u0016\u0015\n"))
            != -1
         && (j = this.spr_u244A__u2013__uFEFF__u2014_/* $VF was: spr⑊–﻿— */()) != this.spr_u201D_) {
         throw new sprqdea(
            new StringBuilder()
               .insert(0, sprkqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("i.\u007f(a|*"))
               .append(this)
               .append(spryae.spr_u2156__u201C_/* $VF was: spr⅖“ */("b:0:b:#5!d"))
               .append(j)
               .append(sprkqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("fx#k\"7"))
               .append(this.spr_u201D_)
               .toString()
         );
      } else {
         return this.spr_u203C_ + 4;
      }
   }

   public sprpfea(int i, byte[] abyte, boolean j) {
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      this.spr_u2026_ = abyte1;
      this.spr_u2031_ = null;
      this.spr_u201D_ = 0;
      this.spr_u203C_ = i;
      System.arraycopy(abyte, 0, this.spr_u2026_, 0, 4);
      if (j) {
         this.spr_u2026__u2013__uFEFF__u2014_/* $VF was: spr…–﻿— */();
      }
   }

   private int spr_u244A__u2013__uFEFF__u2014_() {
      CRC32 var1;
      CRC32 var10001 = var1 = spriiea.spr_u2536__u2539_();
      var1.reset();
      var10001.update(this.spr_u2026_, 0, 4);
      if (this.spr_u203C_ > 0) {
         var1.update(this.spr_u2031_, 0, this.spr_u203C_);
      }

      return (int)var1.getValue();
   }

   private void spr_u2026__u2013__uFEFF__u2014_() {
      byte[] recoveredValue0 = this.spr_u2031_;
      if (recoveredValue0 == null) {
         int recoveredValue1 = this.spr_u203C_;
         byte[] recoveredValue2 = new byte[recoveredValue1];
         this.spr_u2031_ = recoveredValue2;
         return;
      } else {
         byte[] recoveredValue3 = this.spr_u2031_;
         int recoveredValue4 = recoveredValue3.length;
         int recoveredValue5 = this.spr_u203C_;
         if (recoveredValue4 >= recoveredValue5) {
            return;
         } else {
            int recoveredValue6 = this.spr_u203C_;
            byte[] recoveredValue7 = new byte[recoveredValue6];
            this.spr_u2031_ = recoveredValue7;
            return;
         }
      }
   }
}
