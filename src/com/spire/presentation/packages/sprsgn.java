package com.spire.presentation.packages;


import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprhfn;
import com.spire.presentation.packages.spridn;
import com.spire.presentation.packages.sproen;
import com.spire.presentation.packages.sprrvm;
import com.spire.presentation.packages.sprxgf;
import java.io.IOException;

public class sprsgn extends spridn {
   private int spr_u2031_ = -1;

   public sprsgn(sprco[] asprco, sprco[] asprco1) {
      super(asprco, asprco1);
   }

   @Override
   public void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sproen.spr_u2031__u2503_/* $VF was: spr‱┃ */((boolean)i, 49);
      sprhfn sprhfn = sproen.spr_u00A9__u222B_/* $VF was: spr©∫ */();
      int j = this.spr_u203C_.length;
      if (this.spr_u2031_ < 0 && j <= 16) {
         int i1 = 0;
         sprxgf[] asprxgf1 = new sprxgf[j];
         boolean flag = true;
         sprxgf[] asprxgf = asprxgf1;

         int l;
         for (int k1 = l = 0; k1 < j; k1 = l) {
            sprxgf sprxgf = this.spr_u203C_[l].spr_u201C_/* $VF was: spr“ */().spr_u06E9__u201D_/* $VF was: spr۩” */();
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
            sprco sprco = this.spr_u203C_[k];
            k++;
            sprhfn.spr_u3180__u2501_/* $VF was: sprㆀ━ */(sprco.spr_u201C_/* $VF was: spr“ */(), true);
         }
      }
   }

   public sprsgn(boolean i, sprco[] asprco) {
      super((boolean)i, asprco);
   }

   public sprsgn(sprco sprco) {
      super(sprco);
   }

   @Override
   public sprxgf spr_u06E9__u201D_/* $VF was: spr۩” */() {
      return this;
   }

   public sprsgn() {
   }

   public sprsgn(sprrvm sprrvm) {
      super(sprrvm, false);
   }

   @Override
   public int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) throws IOException {
      return sproen.spr_u25A4__u2502_/* $VF was: spr▤│ */((boolean)i, this.spr_u250C__u2502_/* $VF was: spr┌│ */());
   }

   public sprsgn(sprco[] asprco) {
      super(asprco, false);
   }

   private /* synthetic */ int spr_u250C__u2502_() throws IOException {
        if (this.spr_u2031_ < 0) {
            int n;
            int n2 = this.spr_u203C_.length;
            int n3 = 0;
            int n4 = n = 0;
            while (n4 < n2) {
                sprxgf sprxgf2 = this.spr_u203C_[n].spr_u201C_().spr_u06E9__u201D_();
                n3 += sprxgf2.spr_u2578__u222E_(true);
                n4 = ++n;
            }
            this.spr_u2031_ = n3;
        }
        return this.spr_u2031_;
    }
}
