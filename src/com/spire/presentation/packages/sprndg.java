package com.spire.presentation.packages;


import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprqag;
import com.spire.presentation.packages.sprsyf;
import com.spire.presentation.packages.sprudg;
public class sprndg {
   public byte[][] spr_u2026_;
   private sprqag spr_u203C_;
   public int spr_u201D_;
   public int spr_u2031_;

   public sprndg(sprqag sprqag) {
      this.spr_u203C_ = sprqag;
      this.spr_u2026_ = new byte[sprqag.spr_u2023_][2 * sprqag.spr_u00AE_];
      this.spr_u2031_ = 0;
      this.spr_u201D_ = sprqag.spr_u2023_;
   }

   public void spr_u246B__u2242_/* $VF was: spr⑫≂ */(byte[] abyte) {
      int i = this.spr_u203C_.spr_u2023_ - 1;
      int j = 0;
      int k = this.spr_u203C_.spr_uFEFF__u2014_;

      int l;
      int i1;
      for (int k1 = l = 0; k1 < this.spr_u203C_.spr_u233B_; k1 = ++l) {
         for (int j1 = i1 = 0; j1 < k; j1 = i1) {
            sprudg.spr_u2541__u2243_/* $VF was: spr╁≃ */(this.spr_u2026_[i], k + k * 2 * l + i1, sprudg.spr_u215F__u2021_/* $VF was: spr⅟‡ */(abyte, j));
            i1++;
            j++;
         }
      }
   }

   public int spr_u2514__u2243_/* $VF was: spr└≃ */() {
      int i = 0;
      int j = this.spr_u2031_ >>> 3;
      int k = this.spr_u2031_ & 7 ^ 7;
      int l = 1 << k;
      int i1;
      i = (i1 = i | (this.spr_u2026_[0][j] & l) << 7)
         | (this.spr_u2026_[1][j] & l) << 6
         | (this.spr_u2026_[2][j] & l) << 5
         | (this.spr_u2026_[3][j] & l) << 4
         | (this.spr_u2026_[4][j] & l) << 3
         | (this.spr_u2026_[5][j] & l) << 2
         | (this.spr_u2026_[6][j] & l) << 1
         | (this.spr_u2026_[7][j] & l) << 0
         | (this.spr_u2026_[8][j] & l) << 15
         | (this.spr_u2026_[9][j] & l) << 14
         | (this.spr_u2026_[10][j] & l) << 13
         | (this.spr_u2026_[11][j] & l) << 12
         | (this.spr_u2026_[12][j] & l) << 11
         | (this.spr_u2026_[13][j] & l) << 10
         | (this.spr_u2026_[14][j] & l) << 9
         | (this.spr_u2026_[15][j] & l) << 8;
      this.spr_u2031_++;
      return i >>> k;
   }

   public void spr_u2500__u2243_/* $VF was: spr─≃ */(byte[] abyte) {
      int[] aint5 = new int[16];
      boolean flag = true;
      int[] aint = aint5;
      aint5 = new int[16];
      flag = true;
      int[] aint1 = aint5;
      aint5 = new int[16];
      flag = true;
      int[] aint2 = aint5;
      aint5 = new int[16];
      flag = true;
      int[] aint3 = aint5;
      aint5 = new int[16];
      flag = true;
      int[] aint4 = aint5;
      aint5[this.spr_u203C_.spr_u00AC_ - 1] = 0;
      this.spr_u253E__u2243_/* $VF was: spr┾≃ */(aint4, this.spr_u203C_.spr_uFEFF__u2014_);
      sprsyf sprsyf = this.spr_u203C_.spr_u232B_.spr_u2030__u224B_/* $VF was: spr‰≋ */(this.spr_u203C_);
      this.spr_u203C_.spr_u3181__u2243_/* $VF was: sprㆁ≃ */(aint3, aint4, sprsyf.spr_u2534__u00AE_/* $VF was: spr┴® */(), sprsyf.spr_u2155__u224B_/* $VF was: spr⅕≋ */());
      if (abyte != null) {
         sprpxe.spr_u258C__u222C_/* $VF was: spr▌∬ */(aint3, 0, this.spr_u203C_.spr_u00AC_, abyte, 0);
      }

      int i;
      for (int j = i = this.spr_u203C_.spr_u233B_; j > 0; j = i) {
         sprsyf = this.spr_u203C_.spr_u232B_.spr_u2327__u224B_/* $VF was: spr⌧≋ */(this.spr_u203C_, i);
         this.spr_u203C_.spr_u3181__u2243_/* $VF was: sprㆁ≃ */(aint, aint3, sprsyf.spr_u2534__u00AE_/* $VF was: spr┴® */(), sprsyf.spr_u2155__u224B_/* $VF was: spr⅕≋ */());
         this.spr_u203C_.spr_u253C__u224B_/* $VF was: spr┼≋ */(aint1, aint1, aint, 0);
         sprsyf = this.spr_u203C_.spr_u232B_.spr_u2153__u2243_/* $VF was: spr⅓≃ */(this.spr_u203C_, i - 1);
         this.spr_u203C_.spr_u3181__u2243_/* $VF was: sprㆁ≃ */(aint2, aint1, sprsyf.spr_u2534__u00AE_/* $VF was: spr┴® */(), sprsyf.spr_u2155__u224B_/* $VF was: spr⅕≋ */());
         sprndg sprndg;
         if (i == 1) {
            System.arraycopy(aint4, 0, aint1, 0, aint4.length);
            sprndg = this;
         } else {
            sprndg = this;
            this.spr_u2031_ = this.spr_u203C_.spr_uFEFF__u2014_ * 2 * (i - 1);
            this.spr_u253E__u2243_/* $VF was: spr┾≃ */(aint1, this.spr_u203C_.spr_uFEFF__u2014_);
         }

         sprndg.spr_u2031_ = this.spr_u203C_.spr_uFEFF__u2014_ * 2 * (i - 1) + this.spr_u203C_.spr_uFEFF__u2014_;
         i--;
         this.spr_u203C_.spr_u257D__u2243_/* $VF was: spr╽≃ */(aint1, aint2, this);
      }

      this.spr_u2031_ = 0;
   }

   private /* synthetic */ void spr_u253E__u2243_(int[] arg0, int arg1) {
        int n;
        int n2 = n = 0;
        while (n2 < arg1) {
            sprudg.spr_u2446__u2243_((int[])arg0, (int)n++, (int)sprudg.spr_u2046__u2243_((int)this.spr_u2514__u2243_()));
            n2 = n;
        }
    }
}
