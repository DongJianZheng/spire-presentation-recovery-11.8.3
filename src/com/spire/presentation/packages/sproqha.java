package com.spire.presentation.packages;


import com.spire.presentation.packages.sprazy;
import com.spire.presentation.packages.sprqsha;
import com.spire.presentation.packages.sprvfha;
import com.spire.presentation.packages.sprxaea;
import com.spire.presentation.packages.sprzuha;
public class sproqha extends sprqsha {
   private sprvfha spr_u2046_ = sprvfha.spr_u201C_;
   private int spr_u2122_;
   private sprvfha spr_u2021_;
   private sprvfha spr_u2022_;
   private sprvfha spr_u00AE_ = new sprvfha("0");
   private sprvfha spr_u00A9_;
   private sprvfha spr_u2019_;
   private sprvfha spr_u00B6_;
   private byte[] spr_u201C_;
   private sprvfha[] spr_u2018_;
   private int spr_u2020_;
   private sprvfha spr_u2026_;
   private sprvfha spr_u203C_ = new sprvfha("0");
   private sprvfha spr_u201D_;
   private sprvfha spr_u2031_;

   @Override
   public byte[] spr_u2524__u215B_/* $VF was: spr┤⅛ */() {
      sproqha sproqha = this;
      this.spr_u2018__u21A1_/* $VF was: spr‘↡ */();
      sprvfha sprvfhax = sprvfha.spr_u2591__u21A0__uFEFF__u2014_/* $VF was: spr░↠﻿— */(this.spr_u00AE_, 3);
      sprvfha sprvfhax__local25_15 = this.spr_u203C_;
      this.spr_u244A_/* $VF was: spr⑊ */((byte)-128);

      while (sproqha.spr_u2020_ != 0) {
         sproqha = this;
         this.spr_u244A_/* $VF was: spr⑊ */((byte)0);
      }

      this.spr_u257A__u222C__uFEFF__u2014_/* $VF was: spr╺∬﻿— */(sprvfhax__local25_15, sprvfhax__local25_15);
      this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      byte[] abyte1 = new byte[48];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u322F__u20E0__u222B__uFEFF__u2014_/* $VF was: spr㈯⃠∫﻿— */(this.spr_u2022_, abyte, 0);
      this.spr_u322F__u20E0__u222B__uFEFF__u2014_/* $VF was: spr㈯⃠∫﻿— */(this.spr_u2021_, abyte, 8);
      this.spr_u322F__u20E0__u222B__uFEFF__u2014_/* $VF was: spr㈯⃠∫﻿— */(this.spr_u2026_, abyte, 16);
      this.spr_u322F__u20E0__u222B__uFEFF__u2014_/* $VF was: spr㈯⃠∫﻿— */(this.spr_u2019_, abyte, 24);
      this.spr_u322F__u20E0__u222B__uFEFF__u2014_/* $VF was: spr㈯⃠∫﻿— */(this.spr_u201D_, abyte, 32);
      this.spr_u322F__u20E0__u222B__uFEFF__u2014_/* $VF was: spr㈯⃠∫﻿— */(this.spr_u00A9_, abyte, 40);
      this.spr_u250A__u2018_/* $VF was: spr┊‘ */();
      return abyte;
   }

   @Override
   public void spr_u250A__u2018_/* $VF was: spr┊‘ */() {
      this.spr_u2122__u222B__uFEFF__u2014_/* $VF was: spr™∫﻿— */(true);
   }

   public sproqha() {
      byte[] abyte = new byte[8];
      boolean flag1 = true;
      this.spr_u201C_ = abyte;
      sprvfha[] asprvfha1 = new sprvfha[80];
      boolean flag = true;
      this.spr_u2018_ = asprvfha1;

      int i;
      for (int k = i = 0; k < 80; k = i) {
         sprvfha[] asprvfha = this.spr_u2018_;
         int j = i;
         sprvfha sprvfha = new sprvfha("0");
         i++;
         asprvfha[j] = sprvfha;
      }

      this.spr_u2122__u222B__uFEFF__u2014_/* $VF was: spr™∫﻿— */(false);
   }

   @Override
   public void spr_u2504__u215C_/* $VF was: spr┄⅜ */(byte[] abyte, int i, int j) {
      sproqha sproqha = this;

      while (sproqha.spr_u2020_ != 0 && j > 0) {
         sproqha = this;
         this.spr_u244A_/* $VF was: spr⑊ */(abyte[i++]);
         j--;
      }

      for (int k = j; k > this.spr_u201C_.length; k = j) {
         this.spr_u2588__u06E9_/* $VF was: spr█۩ */(abyte, i);
         i += this.spr_u201C_.length;
         j -= this.spr_u201C_.length;
         this.spr_u00AE_ = sprvfha.spr_u252C__u21AE__uFEFF__u2014_/* $VF was: spr┬↮﻿— */(this.spr_u00AE_, new sprvfha(String.valueOf(this.spr_u201C_.length)));
      }

      for (int l = j; l > 0; l = --j) {
         this.spr_u244A_/* $VF was: spr⑊ */(abyte[i++]);
      }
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
      this.spr_u201C_[this.spr_u2020_++] = (byte)arg0;
      if (this.spr_u2020_ == this.spr_u201C_.length) {
         this.spr_u2588__u06E9_(this.spr_u201C_, 0);
         this.spr_u2020_ = 0;
      }

      this.spr_u00AE_ = sprvfha.spr_u2155__u21AE__uFEFF__u2014_(this.spr_u00AE_);
   }

   private /* synthetic */ void spr_u2122__u222B__uFEFF__u2014_(boolean bl) {
        sproqha sproqha2 = this;
        sproqha sproqha3 = this;
        sproqha2.spr_u2022_ = new sprvfha(sprxaea.spr_u2156__u201C_((String)"FU\u0015O\u0014OOICI\u0015\u001cF\u0018OH\u0012\u0015:"));
        sproqha3.spr_u2021_ = new sprvfha(sprazy.spr_u2156__u201C_((String)"hdn.a}j%j}k*o\u007f<)h+\u0014"));
        sproqha2.spr_u2026_ = new sprvfha(sprxaea.spr_u2156__u201C_((String)"FUO\u001cC\u0014F\u001cCLE\u001dA\u001d\u0012IG\u001a:"));
        sproqha2.spr_u2019_ = new sprvfha(sprazy.spr_u2156__u201C_((String)"hdi)jz=\u007f<$>+hym%k%\u0014"));
        sproqha2.spr_u201D_ = new sprvfha(sprxaea.spr_u2156__u201C_((String)"FU@\u001aE\u001eD\u001b@\u001a\u0010K\u0015\u001dFOE\u001c:"));
        sproqha2.spr_u00A9_ = new sprvfha(sprazy.spr_u2156__u201C_((String)"hd`y:(l}`+n$m$i)i-\u0014"));
        sproqha2.spr_u2031_ = new sprvfha(sprxaea.spr_u2156__u201C_((String)"FU\u0012OFNDHFI@\u0019\u0010\u0014NK\u0017\u001a:"));
        sproqha2.spr_u00B6_ = new sprvfha(sprazy.spr_u2156__u201C_((String)"hdl+:)l$ix:y>}lz9(\u0014"));
        if (bl) {
            int n;
            sproqha sproqha4 = this;
            sproqha4.spr_u00AE_ = new sprvfha("0");
            sproqha4.spr_u203C_ = new sprvfha("0");
            sproqha4.spr_u2020_ = 0;
            int n2 = n = 0;
            while (n2 < this.spr_u201C_.length) {
                this.spr_u201C_[n++] = 0;
                n2 = n;
            }
            this.spr_u2122_ = 0;
            int n3 = n = 0;
            while (n3 != this.spr_u2018_.length) {
                this.spr_u2018_[n++] = new sprvfha("0");
                n3 = n;
            }
        }
    }

   private /* synthetic */ void spr_u2588__u06E9_(byte[] arg0, int arg1) {
        this.spr_u2018_[this.spr_u2122_++] = sprvfha.spr_u2582__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u2582__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u2582__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2591__u21A0__uFEFF__u2014_((sprvfha)new sprvfha(String.valueOf(arg0[arg1] & 0xFF)), (int)56), (sprvfha)this.spr_u2046_), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2591__u21A0__uFEFF__u2014_((sprvfha)new sprvfha(String.valueOf(arg0[arg1 + 1] & 0xFF)), (int)48), (sprvfha)this.spr_u2046_)), (sprvfha)sprvfha.spr_u2582__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2591__u21A0__uFEFF__u2014_((sprvfha)new sprvfha(String.valueOf(arg0[arg1 + 2] & 0xFF)), (int)40), (sprvfha)this.spr_u2046_), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2591__u21A0__uFEFF__u2014_((sprvfha)new sprvfha(String.valueOf(arg0[arg1 + 3] & 0xFF)), (int)32), (sprvfha)this.spr_u2046_))), (sprvfha)sprvfha.spr_u2582__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u2582__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2591__u21A0__uFEFF__u2014_((sprvfha)new sprvfha(String.valueOf(arg0[arg1 + 4] & 0xFF)), (int)24), (sprvfha)this.spr_u2046_), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2591__u21A0__uFEFF__u2014_((sprvfha)new sprvfha(String.valueOf(arg0[arg1 + 5] & 0xFF)), (int)16), (sprvfha)this.spr_u2046_)), (sprvfha)sprvfha.spr_u2582__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2591__u21A0__uFEFF__u2014_((sprvfha)new sprvfha(String.valueOf(arg0[arg1 + 6] & 0xFF)), (int)8), (sprvfha)this.spr_u2046_), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)new sprvfha(String.valueOf(arg0[arg1 + 7] & 0xFF)), (sprvfha)this.spr_u2046_))));
        if (this.spr_u2122_ == 16) {
            this.spr_u2588__uFE3C_();
        }
    }

   private /* synthetic */ void spr_u2588__uFE3C_() {
        sprvfha sprvfha2;
        sprvfha sprvfha3;
        int n;
        sproqha sproqha2 = this;
        sprvfha[] sprvfhaArray = sproqha2.spr_u2018_;
        sprvfha[] sprvfhaArray2 = sprzuha.spr_u2031_;
        sproqha2.spr_u2018__u21A1_();
        int n2 = n = 16;
        while (n2 <= 79) {
            sprvfha3 = sprvfhaArray[n - 15];
            sprvfha3 = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2546__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u2546__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u2582__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u2555__u21A0__uFEFF__u2014_((sprvfha)sprvfha3, (int)1), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2591__u21A0__uFEFF__u2014_((sprvfha)sprvfha3, (int)63), (sprvfha)this.spr_u2046_)), (sprvfha)sprvfha.spr_u2582__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u2555__u21A0__uFEFF__u2014_((sprvfha)sprvfha3, (int)8), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2591__u21A0__uFEFF__u2014_((sprvfha)sprvfha3, (int)56), (sprvfha)this.spr_u2046_))), (sprvfha)sprvfha.spr_u2555__u21A0__uFEFF__u2014_((sprvfha)sprvfha3, (int)7)), (sprvfha)this.spr_u2046_);
            sprvfha2 = sprvfhaArray[n - 2];
            sprvfha2 = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2546__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u2546__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u2582__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u2555__u21A0__uFEFF__u2014_((sprvfha)sprvfha2, (int)19), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2591__u21A0__uFEFF__u2014_((sprvfha)sprvfha2, (int)45), (sprvfha)this.spr_u2046_)), (sprvfha)sprvfha.spr_u2582__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u2555__u21A0__uFEFF__u2014_((sprvfha)sprvfha2, (int)61), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2591__u21A0__uFEFF__u2014_((sprvfha)sprvfha2, (int)3), (sprvfha)this.spr_u2046_))), (sprvfha)sprvfha.spr_u2555__u21A0__uFEFF__u2014_((sprvfha)sprvfha2, (int)6)), (sprvfha)this.spr_u2046_);
            sprvfhaArray[++n] = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprvfha2, (sprvfha)sprvfhaArray[n - 7]), (sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprvfha3, (sprvfha)sprvfhaArray[n - 16])), (sprvfha)this.spr_u2046_);
            n2 = n;
        }
        sproqha sproqha3 = this;
        sprvfha3 = sproqha3.spr_u2022_;
        sprvfha2 = sproqha3.spr_u2021_;
        sprvfha sprvfha4 = sproqha3.spr_u2026_;
        sprvfha sprvfha5 = sproqha3.spr_u2019_;
        sprvfha sprvfha6 = sproqha3.spr_u201D_;
        sprvfha sprvfha7 = sproqha3.spr_u00A9_;
        sprvfha sprvfha8 = sproqha3.spr_u2031_;
        sprvfha sprvfha9 = sproqha3.spr_u00B6_;
        int n3 = n = 0;
        while (n3 <= 79) {
            sprvfha sprvfha10 = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2546__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u2546__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u2582__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u2555__u21A0__uFEFF__u2014_((sprvfha)sprvfha6, (int)14), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2591__u21A0__uFEFF__u2014_((sprvfha)sprvfha6, (int)50), (sprvfha)this.spr_u2046_)), (sprvfha)sprvfha.spr_u2582__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u2555__u21A0__uFEFF__u2014_((sprvfha)sprvfha6, (int)18), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2591__u21A0__uFEFF__u2014_((sprvfha)sprvfha6, (int)46), (sprvfha)this.spr_u2046_))), (sprvfha)sprvfha.spr_u2582__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u2555__u21A0__uFEFF__u2014_((sprvfha)sprvfha6, (int)41), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2591__u21A0__uFEFF__u2014_((sprvfha)sprvfha6, (int)23), (sprvfha)this.spr_u2046_))), (sprvfha)this.spr_u2046_);
            sprvfha10 = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprvfha10, (sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprvfha9, (sprvfha)sprvfha.spr_u2546__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha6, (sprvfha)this.spr_u2046_), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha7, (sprvfha)this.spr_u2046_)), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2546__u21A0__uFEFF__u2014_((sprvfha)sprvfha6, (sprvfha)this.spr_u2046_), (sprvfha)sprvfha8))), (sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfhaArray2[n], (sprvfha)this.spr_u2046_), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfhaArray[n], (sprvfha)this.spr_u2046_)))), (sprvfha)this.spr_u2046_);
            sprvfha sprvfha11 = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2546__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u2546__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u2582__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u2555__u21A0__uFEFF__u2014_((sprvfha)sprvfha3, (int)28), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2591__u21A0__uFEFF__u2014_((sprvfha)sprvfha3, (int)36), (sprvfha)this.spr_u2046_)), (sprvfha)sprvfha.spr_u2582__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u2555__u21A0__uFEFF__u2014_((sprvfha)sprvfha3, (int)34), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2591__u21A0__uFEFF__u2014_((sprvfha)sprvfha3, (int)30), (sprvfha)this.spr_u2046_))), (sprvfha)sprvfha.spr_u2582__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u2555__u21A0__uFEFF__u2014_((sprvfha)sprvfha3, (int)39), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u2591__u21A0__uFEFF__u2014_((sprvfha)sprvfha3, (int)25), (sprvfha)this.spr_u2046_))), (sprvfha)this.spr_u2046_);
            sprvfha11 = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprvfha11, (sprvfha)sprvfha.spr_u2546__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u2546__u21A0__uFEFF__u2014_((sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha3, (sprvfha)this.spr_u2046_), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha2, (sprvfha)this.spr_u2046_)), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha3, (sprvfha)this.spr_u2046_), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha4, (sprvfha)this.spr_u2046_))), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha2, (sprvfha)this.spr_u2046_), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha4, (sprvfha)this.spr_u2046_)))), (sprvfha)this.spr_u2046_);
            sprvfha9 = sprvfha8;
            sprvfha8 = sprvfha7;
            sprvfha6 = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha5, (sprvfha)this.spr_u2046_), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha10, (sprvfha)this.spr_u2046_)), (sprvfha)this.spr_u2046_);
            sprvfha5 = sprvfha4;
            sprvfha4 = sprvfha2;
            sprvfha2 = sprvfha3;
            sprvfha3 = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha10, (sprvfha)this.spr_u2046_), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha11, (sprvfha)this.spr_u2046_)), (sprvfha)this.spr_u2046_);
            n3 = ++n;
        }
        sproqha sproqha4 = this;
        sproqha sproqha5 = this;
        sproqha sproqha6 = this;
        this.spr_u2022_ = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha3, (sprvfha)this.spr_u2046_), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sproqha6.spr_u2022_, (sprvfha)sproqha6.spr_u2046_)), (sprvfha)this.spr_u2046_);
        sproqha sproqha7 = this;
        this.spr_u2021_ = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha2, (sprvfha)this.spr_u2046_), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sproqha7.spr_u2021_, (sprvfha)sproqha7.spr_u2046_)), (sprvfha)this.spr_u2046_);
        sproqha sproqha8 = this;
        sproqha5.spr_u2026_ = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha4, (sprvfha)sproqha5.spr_u2046_), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sproqha8.spr_u2026_, (sprvfha)sproqha8.spr_u2046_)), (sprvfha)this.spr_u2046_);
        sproqha sproqha9 = this;
        this.spr_u2019_ = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha5, (sprvfha)sproqha5.spr_u2046_), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sproqha9.spr_u2019_, (sprvfha)sproqha9.spr_u2046_)), (sprvfha)this.spr_u2046_);
        sproqha sproqha10 = this;
        this.spr_u201D_ = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha6, (sprvfha)this.spr_u2046_), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sproqha10.spr_u201D_, (sprvfha)sproqha10.spr_u2046_)), (sprvfha)this.spr_u2046_);
        sproqha sproqha11 = this;
        sproqha4.spr_u00A9_ = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha7, (sprvfha)sproqha4.spr_u2046_), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sproqha11.spr_u00A9_, (sprvfha)sproqha11.spr_u2046_)), (sprvfha)this.spr_u2046_);
        sproqha sproqha12 = this;
        this.spr_u2031_ = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha8, (sprvfha)sproqha4.spr_u2046_), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sproqha12.spr_u2031_, (sprvfha)sproqha12.spr_u2046_)), (sprvfha)this.spr_u2046_);
        sproqha sproqha13 = this;
        this.spr_u00B6_ = sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u252C__u21AE__uFEFF__u2014_((sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sprvfha9, (sprvfha)this.spr_u2046_), (sprvfha)sprvfha.spr_u233A__u21AE__uFEFF__u2014_((sprvfha)sproqha13.spr_u00B6_, (sprvfha)sproqha13.spr_u2046_)), (sprvfha)this.spr_u2046_);
        this.spr_u2122_ = 0;
        int n4 = n = 0;
        while (n4 != sprvfhaArray.length) {
            sprvfhaArray[n++] = new sprvfha("0");
            n4 = n;
        }
    }

   private void spr_u257A__u222C__uFEFF__u2014_(com.spire.presentation.packages.sprvfha arg0, com.spire.presentation.packages.sprvfha arg1) {
      int recoveredValue0 = this.spr_u2122_;
      if (recoveredValue0 <= 14) {
         com.spire.presentation.packages.sprvfha[] recoveredValue1 = this.spr_u2018_;
         ((java.lang.Object[])(recoveredValue1))[14] = arg1;
         com.spire.presentation.packages.sprvfha[] recoveredValue2 = this.spr_u2018_;
         ((java.lang.Object[])(recoveredValue2))[15] = arg0;
         return;
      } else {
         this.spr_u2588__uFE3C_();
         com.spire.presentation.packages.sprvfha[] recoveredValue3 = this.spr_u2018_;
         ((java.lang.Object[])(recoveredValue3))[14] = arg1;
         com.spire.presentation.packages.sprvfha[] recoveredValue4 = this.spr_u2018_;
         ((java.lang.Object[])(recoveredValue4))[15] = arg0;
         return;
      }
   }

   private void spr_u2018__u21A1_() {
      com.spire.presentation.packages.sprvfha recoveredValue0 = ((com.spire.presentation.packages.sproqha)(this)).spr_u00AE_;
      com.spire.presentation.packages.sprvfha recoveredValue4 = new com.spire.presentation.packages.sprvfha((java.lang.String)((com.spire.presentation.packages.sprxaea.spr_u2156__u201C_((java.lang.String)(("FUGK\u0010K\u0010K\u0010K\u0010K\u0010K\u0010K\u0010K:"))))));
      boolean recoveredValue5 = com.spire.presentation.packages.sprvfha.spr_u2121__u21AE__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue0), (com.spire.presentation.packages.sprvfha)(recoveredValue4));
      if ((recoveredValue5 ? 1 : 0) == 0) {
         return;
      } else {
         com.spire.presentation.packages.sprvfha recoveredValue6 = ((com.spire.presentation.packages.sproqha)(this)).spr_u203C_;
         com.spire.presentation.packages.sprvfha recoveredValue7 = ((com.spire.presentation.packages.sproqha)(this)).spr_u00AE_;
         com.spire.presentation.packages.sprvfha recoveredValue8 = com.spire.presentation.packages.sprvfha.spr_u2555__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue7), (int)(61));
         com.spire.presentation.packages.sprvfha recoveredValue9 = com.spire.presentation.packages.sprvfha.spr_u252C__u21AE__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue6), (com.spire.presentation.packages.sprvfha)(recoveredValue8));
         ((com.spire.presentation.packages.sproqha)(this)).spr_u203C_ = recoveredValue9;
         com.spire.presentation.packages.sprvfha recoveredValue10 = ((com.spire.presentation.packages.sproqha)(this)).spr_u00AE_;
         com.spire.presentation.packages.sprvfha recoveredValue14 = new com.spire.presentation.packages.sprvfha((java.lang.String)((com.spire.presentation.packages.sprazy.spr_u2156__u201C_((java.lang.String)(("hdiz>z>z>z>z>z>z>z\u0014"))))));
         com.spire.presentation.packages.sprvfha recoveredValue15 = com.spire.presentation.packages.sprvfha.spr_u233A__u21AE__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue10), (com.spire.presentation.packages.sprvfha)(recoveredValue14));
         ((com.spire.presentation.packages.sproqha)(this)).spr_u00AE_ = recoveredValue15;
         return;
      }
   }
}
