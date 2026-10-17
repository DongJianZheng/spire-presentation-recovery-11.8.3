package com.spire.presentation.packages;

import java.util.Iterator;

public class spragfa extends sprjkfa {
   private final spridfa[] spr_u2026_;
   private final spridfa[] spr_u203C_;
   private sprsifa spr_u201D_ = new sprsifa();
   private int spr_u2031_;

   public spragfa(sprjjfa sprjjfa) {
      super(sprjjfa);
      this.spr_u2018_ = sprjjfa;
      spridfa[] aspridfa = new spridfa[10];
      boolean flag = true;
      this.spr_u2026_ = aspridfa;
      aspridfa = new spridfa[10];
      flag = true;
      this.spr_u203C_ = aspridfa;
      this.spr_u2031_ = this.spr_u2018_.spr_u2122__u2018__uFEFF__u2014_/* $VF was: spr™‘﻿— */();
      this.spr_u201D_ = new sprsifa();
   }

   @Override
   public boolean spr_u252F__u00B6__uFEFF__u2014_/* $VF was: spr┯¶﻿— */(spracfa spracfa) {
      sprucfa[] asprucfa = spracfa.spr_u2476__u2516_/* $VF was: spr⑶┖ */();
      if (this.spr_u2018_.spr_u2122__u2018__uFEFF__u2014_/* $VF was: spr™‘﻿— */() != 0 && this.spr_u2031_ == 0) {
         this.spr_u2328__u00B6__uFEFF__u2014_/* $VF was: spr⌨¶﻿— */();
      }

      int i;
      for (int j1 = i = 0; j1 < this.spr_u2018_.spr_u2581__u00B6__uFEFF__u2014_/* $VF was: spr▁¶﻿— */().spr_u00A9__u00B6__uFEFF__u2014_/* $VF was: spr©¶﻿— */(); j1 = ++i) {
         asprucfa[i] = new sprucfa();
         int j = 0;
         int[] aint1 = new int[1];
         boolean flag4 = true;
         aint1[0] = j;
         int[] aint = aint1;
         sprsifa[] asprsifa1 = new sprsifa[1];
         flag4 = true;
         asprsifa1[0] = this.spr_u201D_;
         sprsifa[] asprsifa = asprsifa1;
         boolean flag = !this.spr_u233C__u00B6__uFEFF__u2014_/* $VF was: spr⌼¶﻿— */(this.spr_u2026_[i], aint, asprsifa);
         j = aint[0];
         asprsifa[0].spr_u246B__u00B6__uFEFF__u2014_/* $VF was: spr⑫¶﻿— */(this.spr_u201D_);
         if (flag) {
            return false;
         }

         if (j != 0) {
            asprsifa[0] = this.spr_u201D_;
            boolean flag1 = !this.spr_u2542__u00B6__uFEFF__u2014_/* $VF was: spr╂¶﻿— */(j, asprsifa);
            asprsifa[0].spr_u246B__u00B6__uFEFF__u2014_/* $VF was: spr⑫¶﻿— */(this.spr_u201D_);
            if (flag1) {
               return false;
            }

            asprsifa[0] = this.spr_u201D_;
            int k = spr_u253B__u00A7__uFEFF__u2014_/* $VF was: spr┻§﻿— */(j, asprsifa);
            asprsifa[0].spr_u246B__u00B6__uFEFF__u2014_/* $VF was: spr⑫¶﻿— */(this.spr_u201D_);
            j = spr_u2120__u00A7__uFEFF__u2014_/* $VF was: spr℠§﻿— */(k, j);
         }

         j += this.spr_u201C_[this.spr_u2018_.spr_u2581__u00B6__uFEFF__u2014_/* $VF was: spr▁¶﻿— */().spr_uFE34__u00B6__uFEFF__u2014_/* $VF was: spr︴¶﻿— */()[i]];
         j1 = 1;
         this.spr_u201C_[this.spr_u2018_.spr_u2581__u00B6__uFEFF__u2014_/* $VF was: spr▁¶﻿— */().spr_uFE34__u00B6__uFEFF__u2014_/* $VF was: spr︴¶﻿— */()[i]] = j;
         asprucfa[i].spr_u2534__u00AE_/* $VF was: spr┴® */()[0] = (short)j;

         for (int i1 = 1; j1 < sprnafa.spr_u2031_; j1 = ++i1) {
            aint[0] = j;
            asprsifa[0] = this.spr_u201D_;
            boolean flag3 = !this.spr_u233C__u00B6__uFEFF__u2014_/* $VF was: spr⌼¶﻿— */(this.spr_u203C_[i], aint, asprsifa);
            j = aint[0];
            asprsifa[0].spr_u246B__u00B6__uFEFF__u2014_/* $VF was: spr⑫¶﻿— */(this.spr_u201D_);
            if (flag3) {
               return false;
            }

            int l = j >> 4;
            if ((j = j & 15) != 0) {
               i1 += l;
               asprsifa[0] = this.spr_u201D_;
               boolean flag2 = !this.spr_u2542__u00B6__uFEFF__u2014_/* $VF was: spr╂¶﻿— */(j, asprsifa);
               asprsifa[0].spr_u246B__u00B6__uFEFF__u2014_/* $VF was: spr⑫¶﻿— */(this.spr_u201D_);
               if (flag2) {
                  return false;
               }

               asprsifa[0] = this.spr_u201D_;
               l = spr_u253B__u00A7__uFEFF__u2014_/* $VF was: spr┻§﻿— */(j, asprsifa);
               asprsifa[0].spr_u246B__u00B6__uFEFF__u2014_/* $VF was: spr⑫¶﻿— */(this.spr_u201D_);
               j = spr_u2120__u00A7__uFEFF__u2014_/* $VF was: spr℠§﻿— */(l, j);
               asprucfa[i].spr_u2534__u00AE_/* $VF was: spr┴® */()[spriffa.spr_u201D_[i1]] = (short)j;
            } else {
               if (l != 15) {
                  break;
               }

               i1 += 15;
            }
         }
      }

      spracfa.spr_u00A7__u2026__uFEFF__u2014_/* $VF was: spr§…﻿— */(asprucfa);
      this.spr_u2031_--;
      return true;
   }

   @Override
   public void spr_u2512__u00A7__uFEFF__u2014_/* $VF was: spr┒§﻿— */() {
      int i;
      for (int k = i = 0; k < this.spr_u2018_.spr_u2581__u00B6__uFEFF__u2014_/* $VF was: spr▁¶﻿— */().spr_u00A9__u00B6__uFEFF__u2014_/* $VF was: spr©¶﻿— */(); k = ++i) {
         int j = this.spr_u244A__u00A7__uFEFF__u2014_/* $VF was: spr⑊§﻿— */().spr_u2581__u00B6__uFEFF__u2014_/* $VF was: spr▁¶﻿— */().spr_uFE34__u00B6__uFEFF__u2014_/* $VF was: spr︴¶﻿— */()[i];
         sprgffa sprgffa = this.spr_u2018_.spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u2026__u2026__uFEFF__u2014_/* $VF was: spr……﻿— */()[j];
         Iterator iterator = this.spr_u2018_.spr_u2122__u00AE__uFEFF__u2014_/* $VF was: spr™®﻿— */().spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator();

         while (iterator.hasNext()) {
            spridfa spridfa;
            if (((spridfa = (spridfa)iterator.next()).spr_u2109__u00B6__uFEFF__u2014_/* $VF was: spr℉¶﻿— */() & 255) == 1) {
               if ((spridfa.spr_u00B6__u250D_/* $VF was: spr¶┍ */() & 255) == (sprgffa.spr_u251B__u2026__uFEFF__u2014_/* $VF was: spr┛…﻿— */() & 255)) {
                  this.spr_u203C_[i] = spridfa;
               }
            } else if ((spridfa.spr_u00B6__u250D_/* $VF was: spr¶┍ */() & 255) == (sprgffa.spr_u224C__u2026__uFEFF__u2014_/* $VF was: spr≌…﻿— */() & 255)) {
               this.spr_u2026_[i] = spridfa;
            }
         }
      }

      this.spr_u2031_ = this.spr_u2018_.spr_u2122__u2018__uFEFF__u2014_/* $VF was: spr™‘﻿— */();
      this.spr_u201D_ = new sprsifa();
   }

   private void spr_u2328__u00B6__uFEFF__u2014_() {
      com.spire.presentation.packages.sprsifa recoveredValue0 = ((com.spire.presentation.packages.spragfa)(this)).spr_u201D_;
      ((com.spire.presentation.packages.sprsifa)(recoveredValue0)).spr_u201D_ = 0;
      com.spire.presentation.packages.sprjjfa recoveredValue1 = ((com.spire.presentation.packages.sprjkfa)(this)).spr_u2018_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprjjfa)(recoveredValue1)).spr_u2122__u2018__uFEFF__u2014_();
      ((com.spire.presentation.packages.spragfa)(this)).spr_u2031_ = recoveredValue2;
      com.spire.presentation.packages.spregfa recoveredValue3 = ((com.spire.presentation.packages.sprjkfa)(this)).spr_u2031_;
      byte recoveredValue4 = ((com.spire.presentation.packages.spregfa)(recoveredValue3)).spr_u232B__u00B6__uFEFF__u2014_();
      byte recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (recoveredValue4 & 255);
      if (recoveredValue6 < 208) {
         com.spire.presentation.packages.sprcqq recoveredValue10 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.spriko.spr_u2156__u201C_((java.lang.String)(("`I_FENM\u0007CWL@\tJHUBB["))))));
         throw recoveredValue10;
      } else {
         int recoveredValue11 = (recoveredValue5 & 255);
         if (!(recoveredValue11 <= 215)) {
            com.spire.presentation.packages.sprcqq recoveredValue15 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.spriko.spr_u2156__u201C_((java.lang.String)(("`I_FENM\u0007CWL@\tJHUBB["))))));
            throw recoveredValue15;
         }
         int recoveredValue16 = 0;
         int recoveredValue17 = (int)(recoveredValue16);
         int recoveredValue18 = (int)(0);
         looprecoveredValue19: while (true) {
            int[] recoveredValue20 = ((com.spire.presentation.packages.sprjkfa)(this)).spr_u201C_;
            int recoveredValue21 = recoveredValue20.length;
            if (recoveredValue18 >= recoveredValue21) {
               return;
            } else {
               int[] recoveredValue22 = ((com.spire.presentation.packages.sprjkfa)(this)).spr_u201C_;
               int recoveredValue23 = recoveredValue17 + (1);
               recoveredValue22[recoveredValue17] = 0;
               int recoveredValue24 = (int)(recoveredValue23);
               int recoveredValue25 = (int)(recoveredValue23);
               recoveredValue17 = recoveredValue24;
               recoveredValue18 = recoveredValue25;
               continue looprecoveredValue19;
            }
         }
      }
   }
}
