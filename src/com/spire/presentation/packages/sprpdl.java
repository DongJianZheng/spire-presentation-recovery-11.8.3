package com.spire.presentation.packages;

public class sprpdl implements sprts {
   private int spr_u2026_;
   private byte[] spr_u203C_;
   private sprgf spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public sprgf spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2590__u2013_/* $VF was: spr▐– */(sprut sprut) {
      if (sprut instanceof sprook) {
         sprook sprookx;
         sprook sprookx__local18_17 = sprookx = (sprook)sprut;
         this.spr_u2031_ = sprookx__local18_17.spr_u2339__uFE3B_/* $VF was: spr⌹︻ */();
         this.spr_u203C_ = sprookx__local18_17.spr_u252A_/* $VF was: spr┪ */();
      } else if (sprut instanceof sprczk) {
         sprczk sprczk = (sprczk)sprut;
         this.spr_u2031_ = sprczk.spr_u222E__u2031_/* $VF was: spr∮‱ */();
         this.spr_u203C_ = null;
      } else {
         throw new IllegalArgumentException(sprsxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("tny\nOKMKROKOMY\u001fXZ[JCMO[\nYEM\nXOQOMKKEM"));
      }
   }

   @Override
   public int spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(byte[] abyte, int i, int j) throws sprddl, IllegalArgumentException {
      if (abyte.length - j < i) {
         throw new sprwjl(sprsno.spr_u2156__u201C_/* $VF was: spr⅖“ */("]_FZG^\u0012HGLTO@\nFE]\nAGSF^"));
      }

      long k = j;
      int l = this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      if (k > 8589934591L) {
         throw new IllegalArgumentException(sprsxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("P_KZJ^\u001fFZDX^W\nKEP\nSKMMZ"));
      }

      int i1 = (int)((k + l - 1L) / l);
      byte[] abyte4 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte4;
      abyte4 = new byte[4];
      flag = true;
      byte[] abyte2 = abyte4;
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2026_, abyte2, 0);
      int j1 = this.spr_u2026_ & -256;

      int k1;
      for (int l1 = k1 = 0; l1 < i1; l1 = ++k1) {
         this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
         this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2031_, 0, this.spr_u2031_.length);
         if (this.spr_u203C_ != null) {
            this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u203C_, 0, this.spr_u203C_.length);
         }

         this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
         byte[] abyte3;
         if (j > l) {
            abyte3 = abyte2;
            System.arraycopy(abyte1, 0, abyte, i, l);
            i += l;
            j -= l;
         } else {
            System.arraycopy(abyte1, 0, abyte, i, j);
            abyte3 = abyte2;
         }

         if (++abyte3[3] == 0) {
            j1 += 256;
            sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(j1, abyte2, 0);
         }
      }

      this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
      return (int)k;
   }

   public sprpdl(int i, sprgf sprgf) {
      this.spr_u2026_ = i;
      this.spr_u201D_ = sprgf;
   }
}
