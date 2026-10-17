package com.spire.presentation.packages;


import com.spire.presentation.packages.sprhtha;
import com.spire.presentation.packages.sprlya;
import com.spire.presentation.packages.sprvfha;
import com.spire.presentation.packages.sprztf;
import com.spire.presentation.packages.sprzuha;
public class sprcaia extends sprhtha {
   private sprvfha spr_u2046_;
   private sprvfha spr_u2122_;
   private sprvfha spr_u2021_;
   private sprvfha spr_u2022_;
   private sprvfha[] spr_u00AE_;
   private int spr_u00A9_;
   private sprvfha spr_u2019_;
   private byte[] spr_u00B6_;
   private sprvfha spr_u201C_;
   private sprvfha spr_u2018_;
   private int spr_u2020_;
   private sprvfha spr_u2026_;
   private sprvfha spr_u203C_;
   private sprvfha spr_u201D_;
   private sprvfha spr_u2031_;

   @Override
   public void spr_u2504__u215C_/* $VF was: spr┄⅜ */(byte[] abyte, int i, int j) {
      sprcaia sprcaia = this;

      while (sprcaia.spr_u2020_ != 0 && j > 0) {
         sprcaia = this;
         this.spr_u244A_/* $VF was: spr⑊ */(abyte[i++]);
         j--;
      }

      for (int k = j; k > this.spr_u00B6_.length; k = j) {
         this.spr_u2588__u06E9_/* $VF was: spr█۩ */(abyte, i);
         i += this.spr_u00B6_.length;
         j -= this.spr_u00B6_.length;
         this.spr_u2122_ = sprvfha.spr_u252C__u21AE__uFEFF__u2014_/* $VF was: spr┬↮﻿— */(this.spr_u2122_, new sprvfha(String.valueOf(this.spr_u00B6_.length)));
      }

      for (int l = j; l > 0; l = --j) {
         this.spr_u244A_/* $VF was: spr⑊ */(abyte[i++]);
      }
   }

   @Override
   public byte[] spr_u2524__u215B_/* $VF was: spr┤⅛ */() {
      sprcaia sprcaia = this;
      this.spr_u2018__u21A1_/* $VF was: spr‘↡ */();
      sprvfha sprvfhax = sprvfha.spr_u2591__u21A0__uFEFF__u2014_/* $VF was: spr░↠﻿— */(this.spr_u2122_, 3);
      sprvfha sprvfhax__local47_15 = this.spr_u2021_;
      this.spr_u244A_/* $VF was: spr⑊ */((byte)-128);

      while (sprcaia.spr_u2020_ != 0) {
         sprcaia = this;
         this.spr_u244A_/* $VF was: spr⑊ */((byte)0);
      }

      this.spr_u257A__u222C__uFEFF__u2014_/* $VF was: spr╺∬﻿— */(sprvfhax__local47_15, sprvfhax__local47_15);
      this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      byte[] abyte1 = new byte[64];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u322F__u20E0__u222B__uFEFF__u2014_/* $VF was: spr㈯⃠∫﻿— */(this.spr_u203C_, abyte, 0);
      this.spr_u322F__u20E0__u222B__uFEFF__u2014_/* $VF was: spr㈯⃠∫﻿— */(this.spr_u2018_, abyte, 8);
      this.spr_u322F__u20E0__u222B__uFEFF__u2014_/* $VF was: spr㈯⃠∫﻿— */(this.spr_u2022_, abyte, 16);
      this.spr_u322F__u20E0__u222B__uFEFF__u2014_/* $VF was: spr㈯⃠∫﻿— */(this.spr_u2026_, abyte, 24);
      this.spr_u322F__u20E0__u222B__uFEFF__u2014_/* $VF was: spr㈯⃠∫﻿— */(this.spr_u2031_, abyte, 32);
      this.spr_u322F__u20E0__u222B__uFEFF__u2014_/* $VF was: spr㈯⃠∫﻿— */(this.spr_u2019_, abyte, 40);
      this.spr_u322F__u20E0__u222B__uFEFF__u2014_/* $VF was: spr㈯⃠∫﻿— */(this.spr_u201C_, abyte, 48);
      this.spr_u322F__u20E0__u222B__uFEFF__u2014_/* $VF was: spr㈯⃠∫﻿— */(this.spr_u2046_, abyte, 56);
      this.spr_u250A__u2018_/* $VF was: spr┊‘ */();
      return abyte;
   }

   @Override
   public void spr_u250A__u2018_/* $VF was: spr┊‘ */() {
      this.spr_u2122__u222B__uFEFF__u2014_/* $VF was: spr™∫﻿— */(true);
   }

   public sprcaia() {
      this.spr_u201D_ = sprvfha.spr_u201C_;
      this.spr_u2122_ = new sprvfha("0");
      this.spr_u2021_ = new sprvfha("0");
      byte[] abyte = new byte[8];
      boolean flag1 = true;
      this.spr_u00B6_ = abyte;
      sprvfha[] asprvfha1 = new sprvfha[80];
      boolean flag = true;
      this.spr_u00AE_ = asprvfha1;

      int i;
      for (int k = i = 0; k < 80; k = i) {
         sprvfha[] asprvfha = this.spr_u00AE_;
         int j = i;
         sprvfha sprvfha = new sprvfha("0");
         i++;
         asprvfha[j] = sprvfha;
      }

      this.spr_u2122__u222B__uFEFF__u2014_/* $VF was: spr™∫﻿— */(false);
   }

   private void spr_u322F__u20E0__u222B__uFEFF__u2014_(sprvfha arg0, byte[] arg1, int arg2) {
      arg1[arg2] = sprvfha.spr_u2555__u21A0__uFEFF__u2014_(arg0, 56).byteValue();
      arg1[arg2 + 1] = sprvfha.spr_u2555__u21A0__uFEFF__u2014_(arg0, 48).byteValue();
      arg1[arg2 + 2] = sprvfha.spr_u2555__u21A0__uFEFF__u2014_(arg0, 40).byteValue();
      arg1[arg2 + 3] = sprvfha.spr_u2555__u21A0__uFEFF__u2014_(arg0, 32).byteValue();
      arg1[arg2 + 4] = sprvfha.spr_u2555__u21A0__uFEFF__u2014_(arg0, 24).byteValue();
      arg1[arg2 + 5] = sprvfha.spr_u2555__u21A0__uFEFF__u2014_(arg0, 16).byteValue();
      arg1[arg2 + 6] = sprvfha.spr_u2555__u21A0__uFEFF__u2014_(arg0, 8).byteValue();
      arg1[arg2 + 7] = arg0.byteValue();
   }

   private void spr_u244A_(byte arg0) {
      this.spr_u00B6_[this.spr_u2020_++] = (byte)arg0;
      if (this.spr_u2020_ == this.spr_u00B6_.length) {
         this.spr_u2588__u06E9_(this.spr_u00B6_, 0);
         this.spr_u2020_ = 0;
      }

      this.spr_u2122_ = sprvfha.spr_u2155__u21AE__uFEFF__u2014_(this.spr_u2122_);
   }

   private /* synthetic */ void spr_u2588__u06E9_(byte[] arg0, int arg1) {
        this.spr_u00AE_[this.spr_u00A9_++] = sprvfha.spr_u2582__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u2582__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u2582__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2591__u21A0__uFEFF__u2014_((sprvfha)new sprvfha(String.valueOf(arg0[arg1] & 0xFF)), (int)56), (sprvfha)this.spr_u201D_), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2591__u21A0__uFEFF__u2014_((sprvfha)new sprvfha(String.valueOf(arg0[arg1 + 1] & 0xFF)), (int)48), (sprvfha)this.spr_u201D_)), (sprvfha)sprvfha.spr_u2582__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2591__u21A0__uFEFF__u2014_((sprvfha)new sprvfha(String.valueOf(arg0[arg1 + 2] & 0xFF)), (int)40), (sprvfha)this.spr_u201D_), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2591__u21A0__uFEFF__u2014_((sprvfha)new sprvfha(String.valueOf(arg0[arg1 + 3] & 0xFF)), (int)32), (sprvfha)this.spr_u201D_))), (sprvfha)sprvfha.spr_u2582__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u2582__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2591__u21A0__uFEFF__u2014_((sprvfha)new sprvfha(String.valueOf(arg0[arg1 + 4] & 0xFF)), (int)24), (sprvfha)this.spr_u201D_), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2591__u21A0__uFEFF__u2014_((sprvfha)new sprvfha(String.valueOf(arg0[arg1 + 5] & 0xFF)), (int)16), (sprvfha)this.spr_u201D_)), (sprvfha)sprvfha.spr_u2582__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2591__u21A0__uFEFF__u2014_((sprvfha)new sprvfha(String.valueOf(arg0[arg1 + 6] & 0xFF)), (int)8), (sprvfha)this.spr_u201D_), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)new sprvfha(String.valueOf(arg0[arg1 + 7] & 0xFF)), (sprvfha)this.spr_u201D_))));
        if (this.spr_u00A9_ == 16) {
            this.spr_u2588__uFE3C_();
        }
    }

   private /* synthetic */ void spr_u2122__u222B__uFEFF__u2014_(boolean bl) {
        sprcaia sprcaia2 = this;
        sprcaia sprcaia3 = this;
        sprcaia2.spr_u203C_ = new sprvfha(sprlya.spr_u2156__u201C_((String)"\u0004~\u0002g\u0004?Q0\u00021R5VeW?\u0004>x"));
        sprcaia3.spr_u2018_ = new sprvfha(sprztf.spr_u2156__u201C_((String)"W\u001c\u0005\u0006QS\u0006\u0001_Q_P\u0004\u0005\u0006ST\u0006+"));
        sprcaia2.spr_u2022_ = new sprvfha(sprlya.spr_u2156__u201C_((String)"\u0004~\u0007e\u0002cR5\u00034Rc\r2R>\u0006dx"));
        sprcaia2.spr_u2026_ = new sprvfha(sprztf.spr_u2156__u201C_((String)"W\u001c\u0006QS\u0002\u0001QT\u0005R\u0002V\u0000TR\u0001U+"));
        sprcaia2.spr_u2031_ = new sprvfha(sprlya.spr_u2156__u201C_((String)"\u0004~\u00017\u0004c\u00014\u0003`UbQ0\f4P7x"));
        sprcaia2.spr_u2019_ = new sprvfha(sprztf.spr_u2156__u201C_((String)"W\u001c^\u0006WQQ\\_\u0007U\u0006T\u0001Q\u0007V\u0002+"));
        sprcaia2.spr_u201C_ = new sprvfha(sprlya.spr_u2156__u201C_((String)"\u0004~\u0005`\f5P?UdRd\u00007Vb\u0002dx"));
        sprcaia2.spr_u2046_ = new sprvfha(sprztf.spr_u2156__u201C_((String)"W\u001cR\u0006\u0002T\u0004\u0000V]VWP\u0001UUP]+"));
        if (bl) {
            int n;
            sprcaia sprcaia4 = this;
            sprcaia4.spr_u2122_ = new sprvfha("0");
            sprcaia4.spr_u2021_ = new sprvfha("0");
            sprcaia4.spr_u2020_ = 0;
            int n2 = n = 0;
            while (n2 < this.spr_u00B6_.length) {
                this.spr_u00B6_[n++] = 0;
                n2 = n;
            }
            this.spr_u00A9_ = 0;
            int n3 = n = 0;
            while (n3 != this.spr_u00AE_.length) {
                this.spr_u00AE_[n++] = new sprvfha("0");
                n3 = n;
            }
        }
    }

   private /* synthetic */ void spr_u2588__uFE3C_() {
        int n;
        int n2;
        this.spr_u2018__u21A1_();
        int n3 = n2 = 16;
        while (n3 <= 79) {
            sprcaia sprcaia2 = this;
            int n4 = n2;
            sprcaia sprcaia3 = this;
            sprvfha sprvfha2 = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprcaia2.spr_u25D0__u222C__uFEFF__u2014_(sprcaia2.spr_u00AE_[n4 - 2]), (sprvfha)this.spr_u00AE_[n2 - 7]), (sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprcaia3.spr_u201C__u222C__uFEFF__u2014_(sprcaia3.spr_u00AE_[n2 - 15]), (sprvfha)this.spr_u00AE_[n2 - 16])), (sprvfha)this.spr_u201D_);
            this.spr_u00AE_[n4] = sprvfha2;
            n3 = ++n2;
        }
        sprcaia sprcaia4 = this;
        sprvfha sprvfha3 = sprcaia4.spr_u203C_;
        sprvfha sprvfha4 = sprcaia4.spr_u2018_;
        sprvfha sprvfha5 = sprcaia4.spr_u2022_;
        sprvfha sprvfha6 = sprcaia4.spr_u2026_;
        sprvfha sprvfha7 = sprcaia4.spr_u2031_;
        sprvfha sprvfha8 = sprcaia4.spr_u2019_;
        sprvfha sprvfha9 = sprcaia4.spr_u201C_;
        sprvfha sprvfha10 = sprcaia4.spr_u2046_;
        int n5 = n = 0;
        while (n5 <= 79) {
            sprvfha sprvfha11 = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprvfha10, (sprvfha)this.spr_u06E9__u222D__uFEFF__u2014_(sprvfha7)), (sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)this.spr_u224B__u222D__uFEFF__u2014_(sprvfha7, sprvfha8, sprvfha9), (sprvfha)sprzuha.spr_u2031_[n])), (sprvfha)this.spr_u00AE_[n]), (sprvfha)this.spr_u201D_);
            sprvfha sprvfha12 = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)this.spr_u253E__u222C__uFEFF__u2014_(sprvfha3), (sprvfha)this.spr_u2514__u222C__uFEFF__u2014_(sprvfha3, sprvfha4, sprvfha5)), (sprvfha)this.spr_u201D_);
            sprvfha10 = sprvfha9;
            sprvfha9 = sprvfha8;
            sprvfha8 = sprvfha7;
            sprvfha7 = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprvfha6, (sprvfha)sprvfha11), (sprvfha)this.spr_u201D_);
            sprvfha6 = sprvfha5;
            sprvfha5 = sprvfha4;
            sprvfha4 = sprvfha3;
            sprvfha3 = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprvfha11, (sprvfha)sprvfha12), (sprvfha)this.spr_u201D_);
            n5 = ++n;
        }
        sprcaia sprcaia5 = this;
        sprcaia sprcaia6 = this;
        sprcaia5.spr_u203C_ = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprcaia5.spr_u203C_, (sprvfha)sprvfha3), (sprvfha)sprcaia6.spr_u201D_);
        sprcaia5.spr_u2018_ = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprcaia6.spr_u2018_, (sprvfha)sprvfha4), (sprvfha)this.spr_u201D_);
        sprcaia5.spr_u2022_ = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprcaia5.spr_u2022_, (sprvfha)sprvfha5), (sprvfha)this.spr_u201D_);
        sprcaia5.spr_u2026_ = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprcaia5.spr_u2026_, (sprvfha)sprvfha6), (sprvfha)this.spr_u201D_);
        sprcaia5.spr_u2031_ = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprcaia5.spr_u2031_, (sprvfha)sprvfha7), (sprvfha)this.spr_u201D_);
        sprcaia5.spr_u2019_ = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprcaia5.spr_u2019_, (sprvfha)sprvfha8), (sprvfha)this.spr_u201D_);
        sprcaia5.spr_u201C_ = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprcaia5.spr_u201C_, (sprvfha)sprvfha9), (sprvfha)this.spr_u201D_);
        sprcaia5.spr_u2046_ = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprcaia5.spr_u2046_, (sprvfha)sprvfha10), (sprvfha)this.spr_u201D_);
        this.spr_u00A9_ = 0;
        int n6 = n = 0;
        while (n6 != this.spr_u00AE_.length) {
            this.spr_u00AE_[n++] = new sprvfha("0");
            n6 = n;
        }
    }

   private /* synthetic */ void spr_u2018__u21A1_() {
        if (sprvfha.spr_u2121__u21AE__uFEFF__u2014_((sprvfha)this.spr_u2122_, (sprvfha)new sprvfha(sprlya.spr_u2156__u201C_((String)"\u0004~\u0005`R`R`R`R`R`R`R`x")))) {
            sprcaia sprcaia2 = this;
            this.spr_u2021_ = sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)this.spr_u2021_, (sprvfha)sprvfha.spr_u2555__u21A0__uFEFF__u2014_((sprvfha)sprcaia2.spr_u2122_, (int)61));
            this.spr_u2122_ = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprcaia2.spr_u2122_, (sprvfha)new sprvfha(sprztf.spr_u2156__u201C_((String)"W\u001cV\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002+")));
        }
    }

   private com.spire.presentation.packages.sprvfha spr_u06E9__u222D__uFEFF__u2014_(com.spire.presentation.packages.sprvfha arg0) {
      com.spire.presentation.packages.sprvfha recoveredValue0 = this.spr_u215C__u222C__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(arg0), (int)(14));
      com.spire.presentation.packages.sprvfha recoveredValue1 = this.spr_u215C__u222C__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(arg0), (int)(18));
      com.spire.presentation.packages.sprvfha recoveredValue2 = com.spire.presentation.packages.sprvfha.spr_u2546__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue0), (com.spire.presentation.packages.sprvfha)(recoveredValue1));
      com.spire.presentation.packages.sprvfha recoveredValue3 = this.spr_u215C__u222C__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(arg0), (int)(41));
      com.spire.presentation.packages.sprvfha recoveredValue4 = com.spire.presentation.packages.sprvfha.spr_u2546__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue2), (com.spire.presentation.packages.sprvfha)(recoveredValue3));
      return recoveredValue4;
   }

   private com.spire.presentation.packages.sprvfha spr_u253E__u222C__uFEFF__u2014_(com.spire.presentation.packages.sprvfha arg0) {
      com.spire.presentation.packages.sprvfha recoveredValue0 = this.spr_u215C__u222C__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(arg0), (int)(28));
      com.spire.presentation.packages.sprvfha recoveredValue1 = this.spr_u215C__u222C__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(arg0), (int)(34));
      com.spire.presentation.packages.sprvfha recoveredValue2 = com.spire.presentation.packages.sprvfha.spr_u2546__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue0), (com.spire.presentation.packages.sprvfha)(recoveredValue1));
      com.spire.presentation.packages.sprvfha recoveredValue3 = this.spr_u215C__u222C__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(arg0), (int)(39));
      com.spire.presentation.packages.sprvfha recoveredValue4 = com.spire.presentation.packages.sprvfha.spr_u2546__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue2), (com.spire.presentation.packages.sprvfha)(recoveredValue3));
      return recoveredValue4;
   }

   private com.spire.presentation.packages.sprvfha spr_u2514__u222C__uFEFF__u2014_(com.spire.presentation.packages.sprvfha arg0, com.spire.presentation.packages.sprvfha arg1, com.spire.presentation.packages.sprvfha arg2) {
      com.spire.presentation.packages.sprvfha recoveredValue0 = com.spire.presentation.packages.sprvfha.spr_u233A__u21AE__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(arg0), (com.spire.presentation.packages.sprvfha)(arg1));
      com.spire.presentation.packages.sprvfha recoveredValue1 = com.spire.presentation.packages.sprvfha.spr_u233A__u21AE__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(arg0), (com.spire.presentation.packages.sprvfha)(arg2));
      com.spire.presentation.packages.sprvfha recoveredValue2 = com.spire.presentation.packages.sprvfha.spr_u2546__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue0), (com.spire.presentation.packages.sprvfha)(recoveredValue1));
      com.spire.presentation.packages.sprvfha recoveredValue3 = com.spire.presentation.packages.sprvfha.spr_u233A__u21AE__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(arg1), (com.spire.presentation.packages.sprvfha)(arg2));
      com.spire.presentation.packages.sprvfha recoveredValue4 = com.spire.presentation.packages.sprvfha.spr_u2546__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue2), (com.spire.presentation.packages.sprvfha)(recoveredValue3));
      return recoveredValue4;
   }

   private com.spire.presentation.packages.sprvfha spr_u25D0__u222C__uFEFF__u2014_(com.spire.presentation.packages.sprvfha arg0) {
      com.spire.presentation.packages.sprvfha recoveredValue0 = this.spr_u215C__u222C__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(arg0), (int)(19));
      com.spire.presentation.packages.sprvfha recoveredValue1 = this.spr_u215C__u222C__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(arg0), (int)(61));
      com.spire.presentation.packages.sprvfha recoveredValue2 = com.spire.presentation.packages.sprvfha.spr_u2546__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue0), (com.spire.presentation.packages.sprvfha)(recoveredValue1));
      com.spire.presentation.packages.sprvfha recoveredValue3 = com.spire.presentation.packages.sprvfha.spr_u2555__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(arg0), (int)(6));
      com.spire.presentation.packages.sprvfha recoveredValue4 = com.spire.presentation.packages.sprvfha.spr_u2546__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue2), (com.spire.presentation.packages.sprvfha)(recoveredValue3));
      return recoveredValue4;
   }

   private com.spire.presentation.packages.sprvfha spr_u201C__u222C__uFEFF__u2014_(com.spire.presentation.packages.sprvfha arg0) {
      com.spire.presentation.packages.sprvfha recoveredValue0 = this.spr_u215C__u222C__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(arg0), (int)(1));
      com.spire.presentation.packages.sprvfha recoveredValue1 = this.spr_u215C__u222C__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(arg0), (int)(8));
      com.spire.presentation.packages.sprvfha recoveredValue2 = com.spire.presentation.packages.sprvfha.spr_u2546__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue0), (com.spire.presentation.packages.sprvfha)(recoveredValue1));
      com.spire.presentation.packages.sprvfha recoveredValue3 = com.spire.presentation.packages.sprvfha.spr_u2555__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(arg0), (int)(7));
      com.spire.presentation.packages.sprvfha recoveredValue4 = com.spire.presentation.packages.sprvfha.spr_u2546__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue2), (com.spire.presentation.packages.sprvfha)(recoveredValue3));
      return recoveredValue4;
   }

   private com.spire.presentation.packages.sprvfha spr_u224B__u222D__uFEFF__u2014_(com.spire.presentation.packages.sprvfha arg0, com.spire.presentation.packages.sprvfha arg1, com.spire.presentation.packages.sprvfha arg2) {
      com.spire.presentation.packages.sprvfha recoveredValue0 = com.spire.presentation.packages.sprvfha.spr_u233A__u21AE__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(arg0), (com.spire.presentation.packages.sprvfha)(arg1));
      com.spire.presentation.packages.sprvfha recoveredValue1 = this.spr_u201D_;
      com.spire.presentation.packages.sprvfha recoveredValue2 = com.spire.presentation.packages.sprvfha.spr_u2546__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(arg0), (com.spire.presentation.packages.sprvfha)(recoveredValue1));
      com.spire.presentation.packages.sprvfha recoveredValue3 = com.spire.presentation.packages.sprvfha.spr_u233A__u21AE__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue2), (com.spire.presentation.packages.sprvfha)(arg2));
      com.spire.presentation.packages.sprvfha recoveredValue4 = com.spire.presentation.packages.sprvfha.spr_u2546__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue0), (com.spire.presentation.packages.sprvfha)(recoveredValue3));
      return recoveredValue4;
   }

   private com.spire.presentation.packages.sprvfha spr_u215C__u222C__uFEFF__u2014_(com.spire.presentation.packages.sprvfha arg0, int arg1) {
      com.spire.presentation.packages.sprvfha recoveredValue0 = com.spire.presentation.packages.sprvfha.spr_u2555__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(arg0), (int)(arg1));
      int recoveredValue1 = (64 - arg1);
      com.spire.presentation.packages.sprvfha recoveredValue2 = com.spire.presentation.packages.sprvfha.spr_u2591__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(arg0), (int)(recoveredValue1));
      com.spire.presentation.packages.sprvfha recoveredValue3 = com.spire.presentation.packages.sprvfha.spr_u2582__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue0), (com.spire.presentation.packages.sprvfha)(recoveredValue2));
      com.spire.presentation.packages.sprvfha recoveredValue4 = this.spr_u201D_;
      com.spire.presentation.packages.sprvfha recoveredValue5 = com.spire.presentation.packages.sprvfha.spr_u233A__u21AE__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue3), (com.spire.presentation.packages.sprvfha)(recoveredValue4));
      return (com.spire.presentation.packages.sprvfha)(recoveredValue5);
   }

   private void spr_u257A__u222C__uFEFF__u2014_(com.spire.presentation.packages.sprvfha arg0, com.spire.presentation.packages.sprvfha arg1) {
      int recoveredValue0 = this.spr_u00A9_;
      if (recoveredValue0 <= 14) {
         com.spire.presentation.packages.sprvfha[] recoveredValue1 = this.spr_u00AE_;
         ((java.lang.Object[])(recoveredValue1))[14] = arg1;
         com.spire.presentation.packages.sprvfha[] recoveredValue2 = this.spr_u00AE_;
         ((java.lang.Object[])(recoveredValue2))[15] = arg0;
         return;
      } else {
         this.spr_u2588__uFE3C_();
         com.spire.presentation.packages.sprvfha[] recoveredValue3 = this.spr_u00AE_;
         ((java.lang.Object[])(recoveredValue3))[14] = arg1;
         com.spire.presentation.packages.sprvfha[] recoveredValue4 = this.spr_u00AE_;
         ((java.lang.Object[])(recoveredValue4))[15] = arg0;
         return;
      }
   }
}
