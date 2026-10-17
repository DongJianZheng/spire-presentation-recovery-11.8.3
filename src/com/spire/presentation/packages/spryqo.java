package com.spire.presentation.packages;


import com.spire.presentation.packages.spralo;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.sprfgja;
import com.spire.presentation.packages.sproup;
import com.spire.presentation.packages.sprrica;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprtzja;
import com.spire.presentation.packages.sprzto;
@sprtea
public class spryqo extends sprzto {
   private sprfgja spr_u2031_;

   public void spr_u258E__u251A_/* $VF was: spr▎┚ */(int i, int j) {
      if (j != 0) {
         if (j >= 0 && j <= 31) {
            byte[] abyte = sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */(i);
            int k = (j - 1) / 8;
            int l = j - k * 8;
            this.spr_u201D__u2517_/* $VF was: spr”┗ */(abyte[k], l);

            for (int i1 = --k; i1 >= 0; i1 = --k) {
               this.spr_u201D__u2517_/* $VF was: spr”┗ */(abyte[k], 8);
            }
         } else {
            throw new IllegalArgumentException(sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("r<P<O8V8P}L<O8\u0018}L(O?G/m;`4V.d/M0p4E5V"));
         }
      }
   }

   public void spr_u201D__u2517_/* $VF was: spr”┗ */(byte i, int j) {
      if (j != 0) {
         if (j >= 0 && j <= 8) {
            int k = 1 << j - 1;

            int l;
            for (int i1 = l = 0; i1 < j; i1 = l) {
               boolean flag = (i & 0xFF & k) != 0;
               this.spr_u2504__u250D_/* $VF was: spr┄┍ */(flag);
               l++;
               k >>= 1;
            }
         } else {
            throw new IllegalArgumentException(
               spralo.spr_u2156__u201C_/* $VF was: spr⅖“ */("9R\u001bR\u0004V\u001dV\u001b\u0013\u0007R\u0004VS\u0013\u0007F\u0004Q\fA&U+Z\u001d@/A\u0006^;Z\u000e[\u001d")
            );
         }
      }
   }

   @sprtea
   public spryqo(spreen spreen, boolean i) {
      super((boolean)i);
      this.spr_u2031_ = new sprfgja(spreen);
   }

   public void spr_u2504__u250D_/* $VF was: spr┄┍ */(boolean i) {
      this.spr_u222B__u2517_/* $VF was: spr∫┗ */((boolean)i);
      this.spr_u203C_++;
      if (this.spr_u203C_ >= 8) {
         this.spr_u2526__u2517_/* $VF was: spr┦┗ */();
         this.spr_u258A__u2517_/* $VF was: spr▊┗ */();
      }
   }

   @sprtea
   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
      if (this.spr_u203C_ >= 1) {
         this.spr_u2526__u2517_/* $VF was: spr┦┗ */();
      }
   }

   private /* synthetic */ void spr_u2526__u2517_() {
        spryqo spryqo2 = this;
        this.spr_u2031_.spr_u00AE__u2503_(spryqo2.spr_u201D_);
        spryqo2.spr_u2031_.spr_u222D__u00AE_();
    }

   private void spr_u222B__u2517_(boolean arg0) {
      byte recoveredValue0 = ((com.spire.presentation.packages.sprzto)(this)).spr_u201D_;
      int recoveredValue1 = (recoveredValue0 & 255);
      byte recoveredValue2 = ((com.spire.presentation.packages.spryqo)(this)).spr_u203C__u2517_();
      int recoveredValue3 = (recoveredValue2 & 255);
      int recoveredValue4 = com.spire.presentation.packages.sproup.spr_u3028__u2523_((int)(recoveredValue1), (int)(recoveredValue3), (boolean)(arg0));
      byte recoveredValue5 = (byte)(recoveredValue4);
      ((com.spire.presentation.packages.sprzto)(this)).spr_u201D_ = recoveredValue5;
      return;
   }
}
