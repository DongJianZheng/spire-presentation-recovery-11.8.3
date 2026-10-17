package com.spire.presentation.packages;


import com.spire.presentation.packages.sprfrg;
import com.spire.presentation.packages.sprjah;
import com.spire.presentation.packages.sprmpd;
import com.spire.presentation.packages.sprmzo;
import com.spire.presentation.packages.sprpf;
import com.spire.presentation.packages.sprqm;
import com.spire.presentation.packages.sprtqg;
import com.spire.presentation.packages.sprvvg;
import com.spire.presentation.packages.sprzrg;
import java.io.IOException;
import java.io.OutputStream;

public class sprnwg implements sprpf, sprqm {
   private int spr_u201C_;
   private sprjah spr_u2018_;
   private int spr_u2020_;
   private OutputStream spr_u2031_;

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() throws IOException {
      if (this.spr_u2031_ != null) {
         if (this.spr_u2031_ != this.spr_u2018_) {
            this.spr_u2031_.close();
         }

         this.spr_u2031_ = null;
         this.spr_u2018_.spr_u2547__uFE34_/* $VF was: spr╇︴ */();
         this.spr_u2018_.flush();
         this.spr_u2018_ = null;
      }
   }

   public OutputStream spr_u233B__u232C_/* $VF was: spr⌻⌬ */(OutputStream outputstream, byte[] abyte) throws IOException, sprtqg {
      if (this.spr_u2031_ != null) {
         throw new IllegalStateException(sprmpd.spr_u2156__u201C_/* $VF was: spr⅖“ */("HAAA]E[K]\u0004NH]AN@V\u0004FJ\u000fK_AA\u0004\\PNPJ"));
      }

      this.spr_u2018_ = new sprjah(outputstream, 8, abyte);
      this.spr_u2509__u232C_/* $VF was: spr┉⌬ */();
      return new sprzrg(this.spr_u2031_, this);
   }

   public OutputStream spr_u252D__u21A0_/* $VF was: spr┭↠ */(OutputStream outputstream) throws IOException {
      if (this.spr_u2031_ != null) {
         throw new IllegalStateException(
            sprmzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u001dZ\u001dF\u0019@\u0017FXU\u0014F\u001dU\u001cMX]\u0016\u0014\u0017D\u001dZXG\fU\fQ")
         );
      }

      this.spr_u2018_ = new sprjah(outputstream, 8);
      this.spr_u2509__u232C_/* $VF was: spr┉⌬ */();
      return new sprzrg(this.spr_u2031_, this);
   }

   public sprnwg(int i) {
      this(i, -1);
   }

   public sprnwg(int i, int j) {
      switch (i) {
         case 0:
         case 1:
         case 2:
         case 3:
            if (j == -1 || j >= 0 && j <= 9) {
               this.spr_u201C_ = i;
               this.spr_u2020_ = j;
               return;
            } else {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, sprmzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u0016_\u0016[\u000fZXW\u0017Y\bF\u001dG\u000b]\u0017ZXX\u001dB\u001dXB\u0014"))
                     .append(j)
                     .toString()
               );
            }
         default:
            throw new IllegalArgumentException(sprmpd.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZJDJ@SA\u0004LKBT]A\\WFKA\u0004NHHK]M[LB"));
      }
   }

   private /* synthetic */ void spr_u2509__u232C_() throws IOException {
        sprnwg sprnwg2 = this;
        this.spr_u2018_.write(sprnwg2.spr_u201C_);
        switch (sprnwg2.spr_u201C_) {
            case 0: {
                this.spr_u2031_ = this.spr_u2018_;
                return;
            }
            case 1: {
                sprnwg sprnwg3 = this;
                this.spr_u2031_ = new sprfrg((OutputStream)sprnwg3.spr_u2018_, sprnwg3.spr_u2020_, true);
                return;
            }
            case 2: {
                sprnwg sprnwg4 = this;
                this.spr_u2031_ = new sprfrg((OutputStream)sprnwg4.spr_u2018_, sprnwg4.spr_u2020_, false);
                return;
            }
            case 3: {
                this.spr_u2031_ = new sprvvg((OutputStream)this.spr_u2018_);
                return;
            }
        }
        throw new IllegalStateException();
    }
}
