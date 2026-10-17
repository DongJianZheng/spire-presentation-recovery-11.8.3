package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprrgb implements spry {
   private int spr_u00B6_;
   private static final String spr_u201C_ = "1.3.6.1.4.1.8301.3.1.3.4.1";
   private sprqeb spr_u2018_;
   private boolean spr_u2020_ = false;
   private int spr_u2026_;
   private SecureRandom spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   @Override
   public void spr_u250D_/* $VF was: spr┍ */(sprccb sprccb) {
      this.spr_u2510__u2046_/* $VF was: spr┐⁆ */(sprccb);
   }

   @Override
   public sprwnd spr_u2503_/* $VF was: spr┃ */() {
      return this.spr_u2504__u2046_/* $VF was: spr┄⁆ */();
   }


   private /* synthetic */ sprwnd spr_u2504__u2046_() {
           if (!this.spr_u2020_) {
               this.spr_u252F__u2046_();
           }
           sprrgb sprrgb2 = this;
           sprmpa sprmpa2 = new sprmpa(sprrgb2.spr_u2026_, sprrgb2.spr_u201D_);
           sprxta sprxta2 = new sprxta(sprmpa2, this.spr_u2031_, 'I', this.spr_u203C_);
           sprxta[] sprxtaArray = new sprspa(sprmpa2, sprxta2).spr_u251E__u2020_();
           sprjta sprjta2 = sprqra.spr_u2521__u2020_((sprmpa)sprmpa2, (sprxta)sprxta2);
           sprroa sprroa2 = sprqra.spr_u2554__u2021_((sprjta)sprjta2, (SecureRandom)this.spr_u203C_);
           sprjta sprjta3 = sprroa2.spr_u258B__u2020_();
           sprkqa sprkqa2 = sprroa2.spr_u2159__u2021_();
           sprjta sprjta4 = (sprjta)sprjta3.spr_u2557__u2046_();
           sprjta sprjta5 = sprjta4.spr_u3180__u2046_();
           int n = sprjta4.spr_u2546__u2046_();
           sprjta[] sprjtaArray = sprjta.spr_u224C__u2046_((int)n, (SecureRandom)this.spr_u203C_);
           sprrgb sprrgb3 = this;
           sprkqa sprkqa3 = new sprkqa(sprrgb3.spr_u00B6_, sprrgb3.spr_u203C_);
           sprjta sprjta6 = (sprjta)sprjtaArray[0].spr_u257F__u2046_((sprnra)sprjta5);
           sprjta6 = (sprjta)sprjta6.spr_u2590__u2020_(sprkqa3);
           sprrgb sprrgb4 = this;
           sprgeb sprgeb2 = new sprgeb(spr_u201C_, sprrgb4.spr_u00B6_, sprrgb4.spr_u2031_, sprjta6, this.spr_u2018_.spr_u25D1_());
           spruhb spruhb2 = new spruhb(spr_u201C_, this.spr_u00B6_, n, sprmpa2, sprxta2, sprjtaArray[1], sprkqa2, sprkqa3, sprjta2, sprxtaArray, this.spr_u2018_.spr_u25D1_());
           return new sprwnd((sprhgb)sprgeb2, (sprhgb)spruhb2);
       }


   private /* synthetic */ void spr_u252F__u2046_() {
           sprqeb sprqeb2 = new sprqeb(new SecureRandom(), new sprdcb());
           this.spr_u2510__u2046_((sprccb)sprqeb2);
       }


   private /* synthetic */ void spr_u2510__u2046_(sprccb arg0) {
           this.spr_u2018_ = (sprqeb)arg0;
           sprrgb sprrgb2 = this;
           sprrgb2.spr_u203C_ = new SecureRandom();
           sprrgb2.spr_u2026_ = this.spr_u2018_.spr_u25D1_().spr_u21AE__u2042_();
           sprrgb2.spr_u00B6_ = sprrgb2.spr_u2018_.spr_u25D1_().spr_u2444__u00AC_();
           sprrgb2.spr_u2031_ = sprrgb2.spr_u2018_.spr_u25D1_().spr_u2449__u2046_();
           this.spr_u201D_ = this.spr_u2018_.spr_u25D1_().spr_u2103__u2020_();
           this.spr_u2020_ = true;
       }
}
