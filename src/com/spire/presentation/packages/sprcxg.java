package com.spire.presentation.packages;


import com.spire.presentation.packages.spraxg;
import com.spire.presentation.packages.sprbg;
import com.spire.presentation.packages.sprdoe;
import com.spire.presentation.packages.sprhxg;
import com.spire.presentation.packages.sprjxq;
import com.spire.presentation.packages.sprkah;
import com.spire.presentation.packages.sprmam;
import com.spire.presentation.packages.sproam;
import com.spire.presentation.packages.sprojm;
import com.spire.presentation.packages.sprtqg;
import com.spire.presentation.packages.sprvh;
import com.spire.presentation.packages.sprvub;
import com.spire.presentation.packages.sprvug;
import com.spire.presentation.packages.sprwhm;
import com.spire.presentation.packages.sprxam;
import java.io.EOFException;
import java.io.InputStream;

public class sprcxg extends sprkah {
   public InputStream spr_u2153__u232B_/* $VF was: spr⅓⌫ */(sprvh sprvh, spraxg spraxg) throws sprtqg {
      if (this.spr_u2031_ instanceof sprojm) {
         sprojm sprojm;
         if ((sprojm = (sprojm)this.spr_u2031_).spr_u250F_/* $VF was: spr┏ */() != spraxg.spr_u250F_/* $VF was: spr┏ */()) {
            throw new sprtqg(
               sprjxq.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u001c5\n/\u0016(Y-\u001c?Y'\u0017\"Y\u0007<\u0007=f\u0018*\u001e)\u000b/\r.\u0014f\u0014/\n+\u00182\u001a.")
            );
         }

         sprbg sprbg = sprvh.spr_u2579__u2013_/* $VF was: spr╹– */(sprojm, spraxg);
         sprmam sprmam = this.spr_u2031_.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */();
         return new sprmam(sprbg.spr_u2508_/* $VF was: spr┈ */(sprmam));
      } else if (this.spr_u2031_ instanceof sproam) {
         sproam sproam;
         if ((sproam = (sproam)this.spr_u2031_).spr_u201D_/* $VF was: spr” */() == 1) {
            sprbg sprbgx = sprvh.spr_u233C__u00AC_/* $VF was: spr⌼¬ */(true, spraxg.spr_u250F_/* $VF was: spr┏ */(), spraxg.spr_u2447_/* $VF was: spr⑇ */());
            return this.spr_u2544__u232B_/* $VF was: spr╄⌫ */(true, sprbgx);
         } else if (sproam.spr_u201D_/* $VF was: spr” */() == 2) {
            sprbg sprbgxx = sprvh.spr_u2593__u2013_/* $VF was: spr▓– */(sproam, spraxg);
            return new sprmam(sprbgxx.spr_u2508_/* $VF was: spr┈ */(this.spr_u2031_.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */()));
         } else {
            throw new sprwhm(
               new StringBuilder()
                  .insert(
                     0, sprvub.spr_u2156__u201C_/* $VF was: spr⅖“ */(">?\u0018$\u001b!\u0004#\u001f4\u000fq8\u0014\"\u0001/q\u001b0\b:\u000e%K'\u000e#\u00188\u0004?Qq")
                  )
                  .append(sproam.spr_u201D_/* $VF was: spr” */())
                  .toString()
            );
         }
      } else {
         sprbg sprbgxxx = sprvh.spr_u233C__u00AC_/* $VF was: spr⌼¬ */(false, spraxg.spr_u250F_/* $VF was: spr┏ */(), spraxg.spr_u2447_/* $VF was: spr⑇ */());
         return this.spr_u2544__u232B_/* $VF was: spr╄⌫ */(false, sprbgxxx);
      }
   }

   public sprcxg(sprxam sprxam) {
      super(sprxam);
   }

   private /* synthetic */ InputStream spr_u2544__u232B_(boolean arg0, sprbg arg1) throws sprtqg {
        try {
            boolean bl;
            int n;
            int n2;
            sprmam sprmam2 = this.spr_u2031_.spr_u2530__uFEFF__u2014_();
            sprmam2.mark(arg1.spr_u257C_() + 2);
            sprcxg sprcxg2 = this;
            this.spr_u201D_ = new sprmam(arg1.spr_u2508_((InputStream)sprmam2));
            if (arg0) {
                sprcxg sprcxg3 = this;
                sprcxg3.spr_u203C_ = new sprhxg(this.spr_u201D_);
                sprcxg3.spr_u2026_ = arg1.spr_u2153__uFEFF__u2014_();
                sprcxg sprcxg4 = this;
                sprcxg3.spr_u201D_ = new sprdoe((InputStream)sprcxg4.spr_u203C_, sprcxg4.spr_u2026_.spr_u233C_());
            }
            byte[] byArray = new byte[arg1.spr_u257C_()];
            int n3 = n2 = 0;
            while (n3 != byArray.length) {
                n = this.spr_u201D_.read();
                if (n < 0) {
                    throw new EOFException(sprjxq.spr_u2156__u201C_((String)"3\u0017#\u00016\u001c%\r#\u001df\u001c(\u001df\u0016 Y5\r4\u001c'\u0014h"));
                }
                byArray[n2++] = (byte)n;
                n3 = n2;
            }
            sprcxg sprcxg5 = this;
            n2 = sprcxg5.spr_u201D_.read();
            n = sprcxg5.spr_u201D_.read();
            if (n2 < 0 || n < 0) {
                throw new EOFException(sprvub.spr_u2156__u201C_((String)"$\u00054\u0013!\u000e2\u001f4\u000fq\u000e?\u000fq\u00047K\"\u001f#\u000e0\u0006\u007f"));
            }
            boolean bl2 = byArray[byArray.length - 2] == (byte)n2 && byArray[byArray.length - 1] == (byte)n;
            boolean bl3 = bl = n2 == 0 && n == 0;
            if (!bl2 && !bl) {
                sprmam2.reset();
                throw new sprvug(sprjxq.spr_u2156__u201C_((String)"\u001d'\r'Y%\u0011#\u001a-Y \u0018/\u0015#\u001dh"));
            }
            return this.spr_u201D_;
        }
        catch (sprtqg sprtqg2) {
            throw sprtqg2;
        }
        catch (Exception exception) {
            throw new sprtqg(sprvub.spr_u2156__u201C_((String)"\u0014\u00132\u000e!\u001f8\u0004?K2\u00194\n%\u0002?\fq\b8\u001b9\u000e#"), exception);
        }
    }
}
