package com.spire.presentation.packages;


import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.spridn;
import com.spire.presentation.packages.sproen;
import com.spire.presentation.packages.sprrica;
import com.spire.presentation.packages.sprrvm;
import com.spire.presentation.packages.sprubn;
import com.spire.presentation.packages.sprxgf;
import java.io.IOException;

public class sprocn extends spridn {
   private int spr_u2031_ = -1;

   @Override
   public sprxgf spr_u253C__u201D_/* $VF was: spr┼” */() {
      return this.spr_u201D_ != null ? this : super.spr_u253C__u201D_/* $VF was: spr┼” */();
   }

   @Override
   public int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) throws IOException {
      return sproen.spr_u25A4__u2502_/* $VF was: spr▤│ */((boolean)i, this.spr_u250C__u2502_/* $VF was: spr┌│ */());
   }

   public sprocn(sprco sprco) {
      super(sprco);
   }

   public sprocn(sprco[] asprco) {
      super(asprco, true);
   }

   @Override
   public void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sproen.spr_u2031__u2503_/* $VF was: spr‱┃ */((boolean)i, 49);
      sprubn sprubn = sproen.spr_u2582__u222B_/* $VF was: spr▂∫ */();
      int j = this.spr_u203C_.length;
      if (this.spr_u2031_ < 0 && j <= 16) {
         int i1 = 0;
         sprxgf[] asprxgf1 = new sprxgf[j];
         boolean flag = true;
         sprxgf[] asprxgf = asprxgf1;

         int l;
         for (int k1 = l = 0; k1 < j; k1 = l) {
            sprxgf sprxgfxx = this.spr_u203C_[l].spr_u201C_/* $VF was: spr“ */().spr_u253C__u201D_/* $VF was: spr┼” */();
            asprxgf[l] = sprxgfxx;
            l++;
            i1 += sprxgfxx.spr_u2578__u222E_/* $VF was: spr╸∮ */(true);
         }

         this.spr_u2031_ = i1;
         int l1 = 0;
         sproen.spr_u2531__u2502_/* $VF was: spr┱│ */(i1);

         for (int j1 = 0; l1 < j; l1 = j1) {
            sprxgf sprxgf = asprxgf[j1];
            j1++;
            sprxgf.spr_u25A2__u222D_/* $VF was: spr▢∭ */(sprubn, true);
         }
      } else {
         sproen.spr_u2531__u2502_/* $VF was: spr┱│ */(this.spr_u250C__u2502_/* $VF was: spr┌│ */());

         int k;
         for (int i2 = k = 0; i2 < j; i2 = k) {
            sprxgf sprxgfx = this.spr_u203C_[k].spr_u201C_/* $VF was: spr“ */().spr_u253C__u201D_/* $VF was: spr┼” */();
            k++;
            sprxgfx.spr_u25A2__u222D_/* $VF was: spr▢∭ */(sprubn, true);
         }
      }
   }

   public sprocn(boolean i, sprco[] asprco) {
      super(spr_u2551__u2502_/* $VF was: spr║│ */((boolean)i), asprco);
   }

   @Override
   public sprxgf spr_u06E9__u201D_/* $VF was: spr۩” */() {
      return this;
   }

   public sprocn() {
   }

   public static sprocn spr_u252D__u2502_/* $VF was: spr┭│ */(spridn spridn) {
      return (sprocn)spridn.spr_u253C__u201D_/* $VF was: spr┼” */();
   }

   public sprocn(sprrvm sprrvm) {
      super(sprrvm, true);
   }

   private /* synthetic */ int spr_u250C__u2502_() throws IOException {
        if (this.spr_u2031_ < 0) {
            int n;
            int n2 = this.spr_u203C_.length;
            int n3 = 0;
            int n4 = n = 0;
            while (n4 < n2) {
                sprxgf sprxgf2 = this.spr_u203C_[n].spr_u201C_().spr_u253C__u201D_();
                n3 += sprxgf2.spr_u2578__u222E_(true);
                n4 = ++n;
            }
            this.spr_u2031_ = n3;
        }
        return this.spr_u2031_;
    }

   private static boolean spr_u2551__u2502_(boolean arg0) {
      if (!((arg0 ? 1 : 0) != 0)) {
         java.lang.IllegalStateException recoveredValue3 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprrica.spr_u2156__u201C_((java.lang.String)(("\u0019G/q8V}G1G0G3V.\u0002.J2W1F}C1U<[.\u0002?G}K3\u0002.M/V8F}M/F8P"))))));
         throw recoveredValue3;
      }
      return arg0;
   }
}
