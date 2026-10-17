package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbfn;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprfvg;
import com.spire.presentation.packages.sprfwm;
import com.spire.presentation.packages.sprgbf;
import com.spire.presentation.packages.sprgzm;
import com.spire.presentation.packages.sprhfn;
import com.spire.presentation.packages.spridn;
import com.spire.presentation.packages.sproen;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sprrvm;
import com.spire.presentation.packages.sprrym;
import com.spire.presentation.packages.sprsgn;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprwwm;
import com.spire.presentation.packages.sprxgf;
import java.io.IOException;

public class sprfdn extends sprszm {
   private int spr_u2031_ = -1;

   public sprfdn(sprco[] asprco, boolean i) {
      super(asprco, (boolean)i);
   }

   public sprfdn(sprco[] asprco) {
      super(asprco);
   }

   @Override
   public sproug spr_u2595__u2501_/* $VF was: spr▕━ */() {
      return new sprfvg(sprfwm.spr_u322F__u20E0__u2501_/* $VF was: spr㈯⃠━ */(this.spr_u2042__u2503_/* $VF was: spr⁂┃ */()));
   }

   @Override
   public int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) throws IOException {
      return sproen.spr_u25A4__u2502_/* $VF was: spr▤│ */((boolean)i, this.spr_u250C__u2502_/* $VF was: spr┌│ */());
   }

   @Override
   public sprxgf spr_u06E9__u201D_/* $VF was: spr۩” */() {
      return this;
   }

   public sprfdn() {
   }

   public sprfdn(sprrvm sprrvm) {
      super(sprrvm);
   }

   @Override
   public void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sproen.spr_u2031__u2503_/* $VF was: spr‱┃ */((boolean)i, 48);
      sprhfn sprhfn = sproen.spr_u00A9__u222B_/* $VF was: spr©∫ */();
      int j = ((sprszm)this).spr_u2031_.length;
      if (this.spr_u2031_ < 0 && j <= 16) {
         int i1 = 0;
         sprxgf[] asprxgf1 = new sprxgf[j];
         boolean flag = true;
         sprxgf[] asprxgf = asprxgf1;

         int l;
         for (int k1 = l = 0; k1 < j; k1 = l) {
            sprxgf sprxgf = ((sprszm)this).spr_u2031_[l].spr_u201C_/* $VF was: spr“ */().spr_u06E9__u201D_/* $VF was: spr۩” */();
            asprxgf[l] = sprxgf;
            l++;
            i1 += sprxgf.spr_u2578__u222E_/* $VF was: spr╸∮ */(true);
         }

         this.spr_u2031_ = i1;
         int l1 = 0;
         sproen.spr_u2531__u2502_/* $VF was: spr┱│ */(i1);

         for (int j1 = 0; l1 < j; l1 = j1) {
            sprhfn.spr_u3180__u2501_/* $VF was: sprㆀ━ */(asprxgf[j1++], true);
         }
      } else {
         sproen.spr_u2531__u2502_/* $VF was: spr┱│ */(this.spr_u250C__u2502_/* $VF was: spr┌│ */());

         int k;
         for (int i2 = k = 0; i2 < j; i2 = k) {
            sprco sprco = ((sprszm)this).spr_u2031_[k];
            k++;
            sprhfn.spr_u3180__u2501_/* $VF was: sprㆀ━ */(sprco.spr_u201C_/* $VF was: spr“ */(), true);
         }
      }
   }

   @Override
   public sprgzm spr_uFE34__u2502_/* $VF was: spr︴│ */() {
      return new sprrym(this);
   }

   @Override
   public sprgbf spr_u00A7__u2502_/* $VF was: spr§│ */() {
      return new sprbfn(sprwwm.spr_u253A__u2502_/* $VF was: spr┺│ */(this.spr_u3181__u2502_/* $VF was: sprㆁ│ */()), false);
   }

   public sprfdn(sprco sprco) {
      super(sprco);
   }

   @Override
   public spridn spr_u2023__u2503_/* $VF was: spr‣┃ */() {
      return new sprsgn(false, this.spr_u3181__u2501_/* $VF was: sprㆁ━ */());
   }

   private int spr_u250C__u2502_() throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.sprfdn)(this)).spr_u2031_;
      if (recoveredValue0 >= 0) {
         int recoveredValue1 = ((com.spire.presentation.packages.sprfdn)(this)).spr_u2031_;
         return (int)(recoveredValue1);
      } else {
         com.spire.presentation.packages.sprco[] recoveredValue2 = ((com.spire.presentation.packages.sprszm)(this)).spr_u2031_;
         int recoveredValue3 = recoveredValue2.length;
         int recoveredValue4 = recoveredValue3;
         int recoveredValue5 = 0;
         int recoveredValue6 = 0;
         int recoveredValue7 = (int)(recoveredValue5);
         int recoveredValue8 = (int)(recoveredValue6);
         int recoveredValue9 = (int)(0);
         looprecoveredValue10: while (true) {
            if (recoveredValue9 >= recoveredValue4) {
               ((com.spire.presentation.packages.sprfdn)(this)).spr_u2031_ = recoveredValue7;
               int recoveredValue11 = ((com.spire.presentation.packages.sprfdn)(this)).spr_u2031_;
               return (int)(recoveredValue11);
            } else {
               com.spire.presentation.packages.sprco[] recoveredValue12 = ((com.spire.presentation.packages.sprszm)(this)).spr_u2031_;
               com.spire.presentation.packages.sprco recoveredValue13 = recoveredValue12[recoveredValue8];
               com.spire.presentation.packages.sprxgf recoveredValue14 = ((com.spire.presentation.packages.sprco)(recoveredValue13)).spr_u201C_();
               com.spire.presentation.packages.sprxgf recoveredValue15 = ((com.spire.presentation.packages.sprxgf)(recoveredValue14)).spr_u06E9__u201D_();
               com.spire.presentation.packages.sprxgf recoveredValue16 = recoveredValue15;
               int recoveredValue17 = recoveredValue8 + (1);
               int recoveredValue18 = ((com.spire.presentation.packages.sprxgf)(recoveredValue16)).spr_u2578__u222E_((boolean)(((1 & 1) != 0)));
               int recoveredValue19 = (recoveredValue7 + recoveredValue18);
               int recoveredValue20 = recoveredValue19;
               int recoveredValue21 = (int)(recoveredValue20);
               int recoveredValue22 = (int)(recoveredValue17);
               int recoveredValue23 = (int)(recoveredValue17);
               recoveredValue7 = recoveredValue21;
               recoveredValue8 = recoveredValue22;
               recoveredValue9 = recoveredValue23;
               continue looprecoveredValue10;
            }
         }
      }
   }
}
