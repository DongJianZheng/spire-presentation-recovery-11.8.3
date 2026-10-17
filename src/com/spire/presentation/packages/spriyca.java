package com.spire.presentation.packages;


import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprff;
import com.spire.presentation.packages.sprjkd;
import com.spire.presentation.packages.sprnjd;
import com.spire.presentation.packages.sprosq;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprwjaa;
public class spriyca implements sprff {
   private byte[] spr_u00A9_;
   private final int spr_u2019_;
   private int spr_u00B6_;
   private boolean spr_u201C_ = true;
   private final sprff spr_u2018_;
   private byte[] spr_u2020_;
   private int spr_u2026_;
   private byte[] spr_u203C_;
   private static final int spr_u201D_ = 16843012;
   private static final int spr_u2031_ = 16843009;

   public sprff spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      this.spr_u201C_ = true;
      this.spr_u00B6_ = 0;
      this.spr_u2026_ = 0;
      if (spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprt, sprnjd.class)) {
         sprnjd sprnjd;
         byte[] abyte;
         if ((abyte = (sprnjd = (sprnjd)sprt).spr_u252A_/* $VF was: spr┪ */()).length < this.spr_u203C_.length) {
            sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u203C_), this.spr_u203C_.length - abyte.length, abyte.length
            );

            int j;
            for (int k = j = 0; k < this.spr_u203C_.length - abyte.length; k = j) {
               this.spr_u203C_[j++] = 0;
            }
         } else {
            sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u203C_), 0, this.spr_u203C_.length
            );
         }

         sprt = sprnjd.spr_u25D1_/* $VF was: spr◑ */();
      }

      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2018_.spr_u2510_/* $VF was: spr┐ */(true, sprt);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = this.spr_u2018_.spr_u2589_/* $VF was: spr▉ */();
      astring[1] = sprosq.spr_u2156__u201C_/* $VF was: spr⅖“ */("-:A)P");
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2019_;
   }

   public spriyca(sprff sprff) {
      this.spr_u2018_ = sprff;
      this.spr_u2019_ = sprff.spr_u257C_/* $VF was: spr╼ */();
      if (this.spr_u2019_ != 8) {
         throw new sprquha(sprwjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("$D7UCh\rk\u001a'\u0005h\u0011'U3Ce\nsCe\u000fh\u0000lCd\nw\u000bb\u0011t"));
      }

      byte[] abyte2 = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag2 = true;
      this.spr_u203C_ = abyte2;
      byte[] abyte1 = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag1 = true;
      this.spr_u00A9_ = abyte1;
      byte[] abyte = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      this.spr_u2020_ = abyte;
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) {
      if (i + this.spr_u2019_ > abyte.length) {
         throw new sprjkd(sprosq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014l\rw\t\"\u001fw\u001bd\u0018p]v\u0012m]q\u0015m\u000fv"));
      }

      if (j + this.spr_u2019_ > abyte1.length) {
         throw new sprjkd(sprwjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u0016s\u0013r\u0017'\u0001r\u0005a\u0006uCs\fhCt\u000bh\u0011s"));
      }

      if (this.spr_u201C_) {
         this.spr_u201C_ = false;
         this.spr_u2018_.spr_u2543_/* $VF was: spr╃ */(this.spr_u00A9_, 0, this.spr_u2020_, 0);
         this.spr_u00B6_ = this.spr_u258C__uFE3B_/* $VF was: spr▌︻ */(this.spr_u2020_, 0);
         this.spr_u2026_ = this.spr_u258C__uFE3B_/* $VF was: spr▌︻ */(this.spr_u2020_, 4);
      }

      this.spr_u00B6_ += 16843009;
      this.spr_u2026_ += 16843012;
      this.spr_u2517__uFE3C_/* $VF was: spr┗︼ */(this.spr_u00B6_, this.spr_u00A9_, 0);
      this.spr_u2517__uFE3C_/* $VF was: spr┗︼ */(this.spr_u2026_, this.spr_u00A9_, 4);
      this.spr_u2018_.spr_u2543_/* $VF was: spr╃ */(this.spr_u00A9_, 0, this.spr_u2020_, 0);
      int k = 0;

      for (int l = k; l < this.spr_u2019_; l = k) {
         int i1 = j + k;
         byte b0 = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2020_[k], 6) ^ spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[i + k], 6), 9);
         k++;
         abyte1[i1] = b0;
      }

      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u00A9_), this.spr_u2019_, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u00A9_), 0, this.spr_u00A9_.length - this.spr_u2019_
      );
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u00A9_), this.spr_u00A9_.length - this.spr_u2019_, this.spr_u2019_
      );
      return this.spr_u2019_;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u203C_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u00A9_), 0, this.spr_u203C_.length);
      this.spr_u2018_.spr_u2504_/* $VF was: spr┄ */();
   }

   public boolean spr_u2159__u215A_/* $VF was: spr⅙⅚ */() {
      return true;
   }



       private /* synthetic */ int spr_u258C__uFE3B_(byte[] arg0, int arg1) {
        return spresca.spr_u232E__u2158_(spresca.spr_u250C__u2158_(spresca.spr_u232E__u2158_(arg0[arg1 + 3], 6) << 24, 9) & 0xFF000000L, 10) + (spresca.spr_u232E__u2158_(arg0[arg1 + 2], 6) << 16 & 0xFF0000) + (spresca.spr_u232E__u2158_(arg0[arg1 + 1], 6) << 8 & 0xFF00) + (spresca.spr_u232E__u2158_(arg0[arg1], 6) & 0xFF);
    }

   private void spr_u2517__uFE3C_(int arg0, byte[] arg1, int arg2) {
      int recoveredValue0 = (arg2 + 3);
      int recoveredValue1 = (arg0 >> 24);
      java.lang.Integer recoveredValue2 = java.lang.Integer.valueOf((int)(recoveredValue1));
      byte recoveredValue3 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue2), (int)(9));
      arg1[recoveredValue0] = recoveredValue3;
      int recoveredValue5 = (arg2 + 2);
      int recoveredValue6 = (arg0 >> 16);
      java.lang.Integer recoveredValue7 = java.lang.Integer.valueOf((int)(recoveredValue6));
      byte recoveredValue8 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue7), (int)(9));
      arg1[recoveredValue5] = recoveredValue8;
      int recoveredValue10 = (arg2 + 1);
      int recoveredValue11 = (arg0 >> 8);
      java.lang.Integer recoveredValue12 = java.lang.Integer.valueOf((int)(recoveredValue11));
      byte recoveredValue13 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue12), (int)(9));
      arg1[recoveredValue10] = recoveredValue13;
      java.lang.Integer recoveredValue15 = java.lang.Integer.valueOf((int)(arg0));
      byte recoveredValue16 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue15), (int)(9));
      arg1[arg2] = recoveredValue16;
      return;
   }
}
