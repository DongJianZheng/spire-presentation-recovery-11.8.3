package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class sprkmea extends sprdeea {
   public static final String spr_uFE3B_ = "iTXt";
   private boolean spr_u203B_ = false;
   private int spr_u00A7_;
   private String spr_u2046_ = "";
   private String spr_u2122_ = "";

   public String spr_u2527__u2013__uFEFF__u2014_/* $VF was: spr┧–﻿— */() {
      return this.spr_u2046_;
   }

   public sprkmea(sprndea sprndea) {
      super("iTXt", sprndea);
   }

   public String spr_u258A__u2013__uFEFF__u2014_/* $VF was: spr▊–﻿— */() {
      return this.spr_u2122_;
   }

   public void spr_u2528__u2013__uFEFF__u2014_/* $VF was: spr┨–﻿— */(String s) {
      this.spr_u2046_ = s;
   }

   public void spr_u00AC__u2013__uFEFF__u2014_/* $VF was: spr¬–﻿— */(String s) {
      this.spr_u2122_ = s;
   }

   @Override
   public void spr_u203C__u2013__uFEFF__u2014_/* $VF was: spr‼–﻿— */(sprwkea sprwkea) {
      sprkmea sprkmeax;
      sprkmea sprkmeax__local36_15 = sprkmeax = (sprkmea)sprwkea;
      this.spr_u00B6_ = sprkmeax__local36_15.spr_u00B6_;
      this.spr_u201C_ = sprkmeax__local36_15.spr_u201C_;
      this.spr_u203B_ = sprkmeax__local36_15.spr_u203B_;
      this.spr_u2046_ = sprkmeax__local36_15.spr_u2046_;
      this.spr_u2122_ = sprkmeax__local36_15.spr_u2122_;
   }

   public void spr_u322D__u20DF__u25A1_/* $VF was: spr㈭⃟□ */(boolean i) {
      this.spr_u203B_ = (boolean)i;
   }

   public int spr_u250B__u2502_/* $VF was: spr┋│ */() {
      return this.spr_u00A7_;
   }

   @Override
   public sprpfea spr_u2121__u2013__uFEFF__u2014_/* $VF was: spr℡–﻿— */() {
      if (this.spr_u00B6_.isEmpty()) {
         throw new sprseea(sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */("6'\u001a6B!\n7\f)B)\u0007;B/\u00171\u0016b\u0000'B,\r,B'\u000f2\u0016;"));
      }

      try {
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         bytearrayoutputstream.write(sprafea.spr_u2030__u2013__uFEFF__u2014_/* $VF was: spr‰–﻿— */(this.spr_u00B6_));
         bytearrayoutputstream.write(0);
         bytearrayoutputstream.write(this.spr_u203B_ ? 1 : 0);
         bytearrayoutputstream.write(0);
         bytearrayoutputstream.write(sprafea.spr_u2030__u2013__uFEFF__u2014_/* $VF was: spr‰–﻿— */(this.spr_u2046_));
         bytearrayoutputstream.write(0);
         bytearrayoutputstream.write(sprafea.spr_u322F__u20E0__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr㈯⃠﻿—﻿— */(this.spr_u2122_));
         bytearrayoutputstream.write(0);
         byte[] abyte = sprafea.spr_u322F__u20E0__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr㈯⃠﻿—﻿— */(this.spr_u201C_);
         if (this.spr_u203B_) {
            abyte = sprafea.spr_u25A0__u2013__uFEFF__u2014_/* $VF was: spr■–﻿— */(abyte, true);
         }

         bytearrayoutputstream.write(abyte);
         byte[] abyte1 = bytearrayoutputstream.toByteArray();
         bytearrayoutputstream.close();
         sprpfea sprpfea;
         (sprpfea = this.spr_u2594__u2013__uFEFF__u2014_/* $VF was: spr▔–﻿— */(abyte1.length, false)).spr_u2031_ = abyte1;
         return sprpfea;
      } catch (IOException ioexception) {
         throw new sprseea(ioexception);
      }
   }

   public boolean spr_u2517__u203C_/* $VF was: spr┗‼ */() {
      return this.spr_u203B_;
   }

   @Override
   public void spr_u253A__u2013__uFEFF__u2014_/* $VF was: spr┺–﻿— */(sprpfea sprpfea) {
      int l;
      int i = 0;
      int[] aint1 = new int[3];
      boolean flag = true;
      int[] aint = aint1;
      int j;
      int k = j = 0;

      while (true) {
         if (k >= sprpfea.spr_u2031_.length) {
            l = i;
            break;
         }

         if (sprpfea.spr_u2031_[j] == 0) {
            aint[i++] = j;
            if (i == 1) {
               j += 2;
            }

            if (i == 3) {
               l = i;
               break;
            }
         }

         k = ++j;
      }

      if (l != 3) {
         throw new sprseea(sprolo.spr_u2156__u201C_/* $VF was: spr⅖“ */("$X\u0002\u0019\u0000V\u0014T\u0003]Fi\b^%Q\u0013W\rp2a2\u0019\u0005Q\u0013W\r"));
      }

      this.spr_u00B6_ = sprafea.spr_u25A7__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▧﻿—﻿— */(sprpfea.spr_u2031_, 0, aint[0]);
      j = aint[0] + 1;
      this.spr_u203B_ = sprpfea.spr_u2031_[j] != 0;
      this.spr_u00A7_ = sprpfea.spr_u2031_[++j];
      if (this.spr_u203B_ && this.spr_u00A7_ != 0) {
         throw new sprseea(
            sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0000\u0003&B$\r0\u000f'\u0006b2,\u0005\u0001\n7\f)+\u0016:\u0016B!\n7\f)BoB \u0003&B!\r/\u00120\u00071\u0011+\r,B/\u00076\n-\u0006b"
            )
         );
      }

      this.spr_u2046_ = spriiea.spr_u201D_.spr_u252C__u215B_/* $VF was: spr┬⅛ */(sprpfea.spr_u2031_, j, aint[1] - j);
      this.spr_u2122_ = spriiea.spr_u2031_.spr_u252C__u215B_/* $VF was: spr┬⅛ */(sprpfea.spr_u2031_, aint[1] + 1, aint[2] - aint[1] - 1);
      j = aint[2] + 1;
      if (this.spr_u203B_) {
         byte[] abyte = sprafea.spr_u2042__u2013__uFEFF__u2014_/* $VF was: spr⁂–﻿— */(sprpfea.spr_u2031_, j, sprpfea.spr_u2031_.length - j, false);
         this.spr_u201C_ = sprafea.spr_u215D__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅝﻿—﻿— */(abyte);
      } else {
         this.spr_u201C_ = sprafea.spr_u2594__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▔﻿—﻿— */(sprpfea.spr_u2031_, j, sprpfea.spr_u2031_.length - j);
      }
   }
}
