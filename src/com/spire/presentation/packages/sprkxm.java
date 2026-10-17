package com.spire.presentation.packages;


import com.spire.presentation.packages.sprjfn;
import com.spire.presentation.packages.sprjuaa;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sproen;
import com.spire.presentation.packages.sprwvj;
import com.spire.presentation.packages.sprxgf;
import java.io.IOException;
import java.util.Date;

public class sprkxm extends sprjfn {
   public sprkxm(Date date) {
      super(date);
   }

   @Override
   public void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sproen.spr_u2510__u2502_/* $VF was: spr┐│ */((boolean)i, 24, this.spr_u2121__u2501_/* $VF was: spr℡━ */());
   }

   public sprkxm(byte[] abyte) {
      super(abyte);
   }

   @Override
   public int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) {
      return sproen.spr_u25A4__u2502_/* $VF was: spr▤│ */((boolean)i, this.spr_u2121__u2501_/* $VF was: spr℡━ */().length);
   }

   @Override
   public sprxgf spr_u253C__u201D_/* $VF was: spr┼” */() {
      return this;
   }

   public sprkxm(String s) {
      super(s);
   }

   @Override
   public sprxgf spr_u06E9__u201D_/* $VF was: spr۩” */() {
      return this;
   }

   private /* synthetic */ byte[] spr_u2121__u2501_() {
        sprkxm sprkxm2 = this;
        if (sprkxm2.spr_u201D_[sprkxm2.spr_u201D_.length - 1] == 90) {
            if (!this.spr_u250A__u2502_()) {
                byte[] byArray = new byte[this.spr_u201D_.length + 4];
                System.arraycopy(this.spr_u201D_, 0, byArray, 0, this.spr_u201D_.length - 1);
                System.arraycopy(sprkoe.spr_u215D__u201D_((String)sprwvj.spr_u2156__u201C_((String)"_|_|5")), 0, byArray, this.spr_u201D_.length - 1, 5);
                return byArray;
            }
            if (!this.spr_u258B__u2502_()) {
                byte[] byArray = new byte[this.spr_u201D_.length + 2];
                System.arraycopy(this.spr_u201D_, 0, byArray, 0, this.spr_u201D_.length - 1);
                System.arraycopy(sprkoe.spr_u215D__u201D_((String)sprjuaa.spr_u2156__u201C_((String)"rC\u0018")), 0, byArray, this.spr_u201D_.length - 1, 3);
                return byArray;
            }
            if (this.spr_u2540__u222B_()) {
                byte[] byArray;
                int n;
                int n2 = n = this.spr_u201D_.length - 2;
                while (n2 > 0 && this.spr_u201D_[n] == 48) {
                    n2 = --n;
                }
                if (this.spr_u201D_[n] == 46) {
                    byte[] byArray2;
                    byte[] byArray3 = byArray2 = new byte[n + 1];
                    System.arraycopy(this.spr_u201D_, 0, byArray3, 0, n);
                    byArray3[n] = 90;
                    return byArray2;
                }
                byte[] byArray4 = byArray = new byte[n + 2];
                System.arraycopy(this.spr_u201D_, 0, byArray4, 0, n + 1);
                byArray4[n + 1] = 90;
                return byArray;
            }
            return this.spr_u201D_;
        }
        return this.spr_u201D_;
    }
}
