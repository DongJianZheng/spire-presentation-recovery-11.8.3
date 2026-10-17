package com.spire.presentation.packages;


import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprcsl;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprgt;
import com.spire.presentation.packages.sprhjg;
import com.spire.presentation.packages.sprij;
import com.spire.presentation.packages.sprisda;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sprlzz;
import com.spire.presentation.packages.sprns;
import com.spire.presentation.packages.sprpen;
import com.spire.presentation.packages.sprpp;
import com.spire.presentation.packages.sprsf;
import com.spire.presentation.packages.sprtlm;
import com.spire.presentation.packages.sprwy;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprzol;
import java.security.SecureRandom;

public class sprsol implements sprij {
   private int spr_u00B6_ ;
   private sprtlm spr_u201C_;
   private sprddm spr_u2018_;
   private int spr_u2020_;
   private SecureRandom spr_u2026_;
   private int spr_u203C_;
   private sprddm spr_u201D_;
   private sprpp spr_u2031_;

   

   public sprsol spr_u2517__u2042_/* $VF was: spr┗⁂ */(int i) {
      if (i < 100) {
         throw new IllegalArgumentException(sprisda.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\r+\u000b/\r'\u0016 Y-\u0016;\u0017:Y#\f=\rn\u001b+Y/\rn\u0015+\u0018=\rnH~I"));
      }

      this.spr_uFEFF__u2014__u21C7_/* $VF was: spr﻿—⇇ */(i);
      this.spr_u203C_ = i;
      return this;
   }

   public sprsol spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u2026_ = securerandom;
      return this;
   }

   public sprsol spr_u2515__u2476_/* $VF was: spr┕⑶ */(sprtlm sprtlm) {
      this.spr_uFEFF__u2014__u21C7_/* $VF was: spr﻿—⇇ */(sprtlm.spr_u25A7__u2030_/* $VF was: spr▧‰ */().spr_u2122__u232E_/* $VF was: spr™⌮ */());
      this.spr_u201C_ = sprtlm;
      return this;
   }

   public sprsol spr_u215D__u21AE_/* $VF was: spr⅝↮ */(int i) {
      if (i < 8) {
         throw new IllegalArgumentException(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("SeLp\u0000hEjGpH$MqSp\u0000fE$Ap\u0000hEeSp\u0000<\u0000fYpEw"));
      }

      this.spr_u00B6_ = i;
      return this;
   }

   

   public sprsf spr_u2513_/* $VF was: spr┓ */(char[] achar) throws sprcsl {
      if (this.spr_u201C_ != null) {
         return this.spr_u222E__u2500_/* $VF was: spr∮─ */(this.spr_u201C_, achar);
      }

      byte[] abyte1 = new byte[this.spr_u00B6_];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (this.spr_u2026_ == null) {
         this.spr_u2026_ = new SecureRandom();
      }

      this.spr_u2026_.nextBytes(abyte);
      return this.spr_u222E__u2500_/* $VF was: spr∮─ */(new sprtlm(abyte, this.spr_u2018_, this.spr_u203C_, this.spr_u201D_), achar);
   }

   @Override
   public sprsf spr_u2154__uFEFF__u2014_/* $VF was: spr⅔﻿— */(sprddm sprddm, char[] achar) throws sprhjg {
      if (!sprwy.spr_u00A7_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprddm.spr_u250F_/* $VF was: spr┏ */())) {
         throw new sprhjg(
            sprisda.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\u000b!\r+\u001a:\u0010!\u0017n\u0018\"\u001e!\u000b'\r&\u0014n\u0017!\rn\u0014/\u001an\u001b/\n+\u001d")
         );
      }

      this.spr_u2515__u2476_/* $VF was: spr┕⑶ */(sprtlm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprddm.spr_u25D1_/* $VF was: spr◑ */()));

      try {
         return this.spr_u2513_/* $VF was: spr┓ */(achar);
      } catch (sprcsl sprcsl) {
         throw new sprhjg(sprcsl.getMessage(), sprcsl.getCause());
      }
   }

   private /* synthetic */ void spr_uFEFF__u2014__u21C7_(int arg0) {
        if (this.spr_u2020_ > 0 && arg0 > this.spr_u2020_) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprisda.spr_u2156__u201C_((String)"\u0010:\u001c<\u0018:\u0010!\u0017n\u001a!\f \rn\u001c6\u001a+\u001c*\nn\u0015'\u0014'\rnQ")).append(arg0).append(sprlzz.spr_u2156__u201C_((String)"$\u001e$")).append(this.spr_u2020_).append(")").toString());
        }
    }

   private /* synthetic */ sprsf spr_u222E__u2500_(sprtlm arg0, char[] arg1) throws sprcsl {
        byte[] byArray = sprkoe.spr_u25A8__u201D_((char[])arg1);
        byte[] byArray2 = arg0.spr_u2501__u2031_().spr_u222D__u21C6_();
        byte[] byArray3 = new byte[byArray.length + byArray2.length];
        System.arraycopy(byArray, 0, byArray3, 0, byArray.length);
        System.arraycopy(byArray2, 0, byArray3, byArray.length, byArray2.length);
        sprtlm sprtlm2 = arg0;
        this.spr_u2031_.spr_u25A4__u2013_(arg0.spr_u246B__u222B_(), sprtlm2.spr_u2444_());
        int n = sprtlm2.spr_u25A7__u2030_().spr_u2122__u232E_();
        do {
            byArray3 = this.spr_u2031_.spr_u2591__uFEFF__u2014_(byArray3);
        } while (--n > 0);
        byte[] byArray4 = byArray3;
        return new sprzol(this, arg0, byArray4);
    }

   public static com.spire.presentation.packages.sprpp spr_u203B__u2476_(com.spire.presentation.packages.sprsol arg0) {
      com.spire.presentation.packages.sprpp recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }


   public sprsol(com.spire.presentation.packages.sprpp arg0) {
      com.spire.presentation.packages.sprddm recoveredValue2 = new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprgt.spr_u2020_)));
      com.spire.presentation.packages.sprddm recoveredValue6 = new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprns.spr_u2031_)), (com.spire.presentation.packages.sprco)((com.spire.presentation.packages.sprpen.spr_u2031_)));
      this((com.spire.presentation.packages.sprddm)(recoveredValue2), (int)(1000), (com.spire.presentation.packages.sprddm)(recoveredValue6), (com.spire.presentation.packages.sprpp)(arg0));
      return;
   }

   public sprsol(com.spire.presentation.packages.sprpp arg0, int arg1) {
      super();
      this.spr_u00B6_ = 20;
      this.spr_u2020_ = arg1;
      this.spr_u2031_ = arg0;
      return;
   }

   private sprsol(com.spire.presentation.packages.sprddm arg0, int arg1, com.spire.presentation.packages.sprddm arg2, com.spire.presentation.packages.sprpp arg3) {
      super();
      this.spr_u00B6_ = 20;
      this.spr_u2018_ = arg0;
      this.spr_u203C_ = arg1;
      this.spr_u201D_ = arg2;
      this.spr_u2031_ = arg3;
      return;
   }
}
