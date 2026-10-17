package com.spire.presentation.packages;

public class sprunda extends spraqda {
   private sprsria spr_u201D_;
   private int spr_u2031_;

   

   public boolean spr_u2581__u215D_/* $VF was: spr▁⅝ */() {
      switch (this.spr_u2031_) {
         case -2146762487:
         case -2146762486:

            return true;
         default:
            return false;
      }
   }

   @Override
   public boolean spr_u232B__u215D_/* $VF was: spr⌫⅝ */(sprezha sprezha, int[] aint) {
      boolean flag = aint.length > 0;
      this.spr_u2031_ = flag ? aint[0] : 0;
      if (sprjoia.spr_uFE3C__u222C__uFEFF__u2014_/* $VF was: spr︼∬﻿— */() != null) {
         sprcsia sprcsia = this.spr_u201D_.spr_u2013__u201D_/* $VF was: spr–” */();
         if (!sprjoia.spr_uFE3C__u222C__uFEFF__u2014_/* $VF was: spr︼∬﻿— */().spr_u2021__u201C_/* $VF was: spr‡“ */(sprcsia, sprezha, this.spr_u201D_, this.spr_u2031_)) {
            return false;
         }

         flag = true;
      }

      if (this.spr_u2516__u215C_/* $VF was: spr┖⅜ */()) {
         return flag;
      }

      sprmyja sprmyja;
      if ((sprmyja = sprjoia.spr_u252F__u224C__uFEFF__u2014_/* $VF was: spr┯≌﻿— */()) != null) {
         byte b0 = 0;
         int[] aint1 = aint;
         int i = aint.length;

         int j;
         for (int l = j = 0; l < i; l = ++j) {
            int k;
            if ((k = aint1[j]) == -2146762490) {
               b0 |= 1;
            } else if (k == -2146762481) {
               b0 |= 2;
            } else {
               b0 |= 4;
            }
         }

         spritha spritha = new spritha(sprezha.spr_u00AC__u222D__uFEFF__u2014_/* $VF was: spr¬∭﻿— */());
         sprpuha sprpuha;
         if (!(sprpuha = new sprpuha()).spr_u2156__u222B__uFEFF__u2014_/* $VF was: spr⅖∫﻿— */(spritha)) {
            b0 |= 4;
         }

         return sprmyja.spr_u2121__u2447__uFEFF__u2014_/* $VF was: spr℡⑇﻿— */(this.spr_u201D_, spritha, sprpuha, b0);
      } else {
         return flag;
      }
   }


   public sprunda(com.spire.presentation.packages.spreen arg0, com.spire.presentation.packages.sprnqha arg1, com.spire.presentation.packages.sprsria arg2, byte[] arg3) {
      com.spire.presentation.packages.sprspga recoveredValue0 = ((com.spire.presentation.packages.sprsria)(arg2)).spr_u233E__u2534_();
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprspga)(recoveredValue0)).spr_u250E__u215D_();
      int recoveredValue2 = com.spire.presentation.packages.sprjoia.spr_u2510__u215C_();
      super((com.spire.presentation.packages.spreen)(arg0), (java.lang.String)(recoveredValue1), (boolean)(((0 & 1) != 0)), (int)(recoveredValue2), (com.spire.presentation.packages.sprnqha)(arg1));
      this.spr_u201D_ = arg2;
      this.spr_u2031_ = 0;
      if (arg3 == null) {
         boolean recoveredValue3 = com.spire.presentation.packages.sprjoia.spr_u2594__u224C__uFEFF__u2014_();
         super.spr_u251A__u215B_((boolean)(recoveredValue3));
         com.spire.presentation.packages.sprlyq recoveredValue4 = ((com.spire.presentation.packages.spraqda)(this)).spr_u2031_;
         com.spire.presentation.packages.sprjpda recoveredValue6 = new com.spire.presentation.packages.sprjpda((com.spire.presentation.packages.sprunda)(this));
         ((com.spire.presentation.packages.sprlyq)(recoveredValue4)).spr_u3181__u252C_((com.spire.presentation.packages.sprjdn)(recoveredValue6));
         com.spire.presentation.packages.sprlyq recoveredValue7 = ((com.spire.presentation.packages.spraqda)(this)).spr_u2026_;
         com.spire.presentation.packages.sprsjda recoveredValue9 = new com.spire.presentation.packages.sprsjda((com.spire.presentation.packages.sprunda)(this));
         ((com.spire.presentation.packages.sprlyq)(recoveredValue7)).spr_u3181__u252C_((com.spire.presentation.packages.sprjdn)(recoveredValue9));
         return;
      } else {
         com.spire.presentation.packages.spreen recoveredValue10 = ((com.spire.presentation.packages.sprunda)(this)).spr_u2555__u215D_();
         int recoveredValue11 = arg3.length;
         ((com.spire.presentation.packages.spreen)(recoveredValue10)).spr_u215F__u00A9_((byte[])(arg3), (int)(0), (int)(recoveredValue11));
         boolean recoveredValue12 = com.spire.presentation.packages.sprjoia.spr_u2594__u224C__uFEFF__u2014_();
         super.spr_u251A__u215B_((boolean)(recoveredValue12));
         com.spire.presentation.packages.sprlyq recoveredValue13 = ((com.spire.presentation.packages.spraqda)(this)).spr_u2031_;
         com.spire.presentation.packages.sprjpda recoveredValue15 = new com.spire.presentation.packages.sprjpda((com.spire.presentation.packages.sprunda)(this));
         ((com.spire.presentation.packages.sprlyq)(recoveredValue13)).spr_u3181__u252C_((com.spire.presentation.packages.sprjdn)(recoveredValue15));
         com.spire.presentation.packages.sprlyq recoveredValue16 = ((com.spire.presentation.packages.spraqda)(this)).spr_u2026_;
         com.spire.presentation.packages.sprsjda recoveredValue18 = new com.spire.presentation.packages.sprsjda((com.spire.presentation.packages.sprunda)(this));
         ((com.spire.presentation.packages.sprlyq)(recoveredValue16)).spr_u3181__u252C_((com.spire.presentation.packages.sprjdn)(recoveredValue18));
         return;
      }
   }
}
