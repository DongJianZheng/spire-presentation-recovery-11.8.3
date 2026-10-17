package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.sprbrz;
import com.spire.presentation.packages.sprdh;
import com.spire.presentation.packages.sprgse;
import com.spire.presentation.packages.sprha;
import com.spire.presentation.packages.sprije;
import com.spire.presentation.packages.sprkk;
import com.spire.presentation.packages.sprnd;
import com.spire.presentation.packages.sprokp;
import com.spire.presentation.packages.sprume;
import com.spire.presentation.packages.sprywa;
import com.spire.presentation.packages.sprzod;
import com.spire.presentation.packages.sprzwd;
import java.security.SecureRandom;

public class sprsxd {
   private sprije spr_u00B6_;
   private SecureRandom spr_u201C_;
   private int spr_u2018_;
   private int spr_u2020_ ;
   private int spr_u2026_;
   private sprgse spr_u203C_;
   private sprije spr_u201D_;
   private sprkk spr_u2031_;

   public sprsxd spr_u251C__u21AE_/* $VF was: spr├↮ */(sprgse sprgse) {
      this.spr_uFEFF__u2014__u21C7_/* $VF was: spr﻿—⇇ */(sprgse.spr_u25A7__u2030_/* $VF was: spr▧‰ */().spr_u2540_/* $VF was: spr╀ */().intValue());
      this.spr_u203C_ = sprgse;
      return this;
   }

   public sprsxd spr_u2517__u2042_/* $VF was: spr┗⁂ */(int i) {
      if (i < 100) {
         throw new IllegalArgumentException(
            sprbrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005O\tI\rO\u0005T\u0002\u001b\u000fT\u0019U\u0018\u001b\u0001N\u001fOLY\t\u001b\rOLW\tZ\u001fOL\n\\\u000b")
         );
      }

      this.spr_uFEFF__u2014__u21C7_/* $VF was: spr﻿—⇇ */(i);
      this.spr_u2026_ = i;
      return this;
   }

   public sprsxd spr_u215D__u21AE_/* $VF was: spr⅝↮ */(int i) {
      if (i < 8) {
         throw new IllegalArgumentException(sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("g<x)41q3s)|}y(g)4?q}u)41q<g)4e4?m)q."));
      }

      this.spr_u2020_ = i;
      return this;
   }

   

   

   public sprha spr_u2513_/* $VF was: spr┓ */(char[] achar) throws sprzod {
      if (this.spr_u203C_ != null) {
         return this.spr_uFE34__u21C7_/* $VF was: spr︴⇇ */(this.spr_u203C_, achar);
      }

      byte[] abyte1 = new byte[this.spr_u2020_];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (this.spr_u201C_ == null) {
         this.spr_u201C_ = new SecureRandom();
      }

      this.spr_u201C_.nextBytes(abyte);
      return this.spr_uFE34__u21C7_/* $VF was: spr︴⇇ */(new sprgse(abyte, this.spr_u00B6_, this.spr_u2026_, this.spr_u201D_), achar);
   }

   public sprsxd spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u201C_ = securerandom;
      return this;
   }

   private /* synthetic */ void spr_uFEFF__u2014__u21C7_(int arg0) {
        if (this.spr_u2018_ > 0 && arg0 > this.spr_u2018_) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprbrz.spr_u2156__u201C_((String)"R\u0018^\u001eZ\u0018R\u0003ULX\u0003N\u0002OL^\u0014X\t^\bHLW\u0005V\u0005OL\u0013")).append(arg0).append(sprokp.spr_u2156__u201C_((String)"}*}")).append(this.spr_u2018_).append(")").toString());
        }
    }

   private /* synthetic */ sprha spr_uFE34__u21C7_(sprgse arg0, char[] arg1) throws sprzod {
        byte[] byArray = sprywa.spr_u25A8__u201D_((char[])arg1);
        byte[] byArray2 = arg0.spr_u2501__u2031_().spr_u222D__u21C6_();
        byte[] byArray3 = new byte[byArray.length + byArray2.length];
        System.arraycopy(byArray, 0, byArray3, 0, byArray.length);
        System.arraycopy(byArray2, 0, byArray3, byArray.length, byArray2.length);
        sprgse sprgse2 = arg0;
        this.spr_u2031_.spr_u244A__uFEFF__u2014_(arg0.spr_u246B__u222B_(), sprgse2.spr_u2444_());
        int n = sprgse2.spr_u25A7__u2030_().spr_u2540_().intValue();
        do {
            byArray3 = this.spr_u2031_.spr_u2591__uFEFF__u2014_(byArray3);
        } while (--n > 0);
        byte[] byArray4 = byArray3;
        return new sprzwd(this, arg0, byArray4);
    }

   public static com.spire.presentation.packages.sprkk spr_u2018__u21AE_(com.spire.presentation.packages.sprsxd arg0) {
      com.spire.presentation.packages.sprkk recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }


   private sprsxd(com.spire.presentation.packages.sprije arg0, int arg1, com.spire.presentation.packages.sprije arg2, com.spire.presentation.packages.sprkk arg3) {
      super();
      this.spr_u2020_ = 20;
      this.spr_u00B6_ = arg0;
      this.spr_u2026_ = arg1;
      this.spr_u201D_ = arg2;
      this.spr_u2031_ = arg3;
      return;
   }

   public sprsxd(com.spire.presentation.packages.sprkk arg0, int arg1) {
      super();
      this.spr_u2020_ = 20;
      this.spr_u2018_ = arg1;
      this.spr_u2031_ = arg0;
      return;
   }

   public sprsxd(com.spire.presentation.packages.sprkk arg0) {
      com.spire.presentation.packages.sprije recoveredValue2 = new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprdh.spr_u00A9_)));
      com.spire.presentation.packages.sprije recoveredValue6 = new com.spire.presentation.packages.sprije((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprnd.spr_u2020_)), (com.spire.presentation.packages.spra)((com.spire.presentation.packages.sprume.spr_u201D_)));
      this((com.spire.presentation.packages.sprije)(recoveredValue2), (int)(1000), (com.spire.presentation.packages.sprije)(recoveredValue6), (com.spire.presentation.packages.sprkk)(arg0));
      return;
   }
}
