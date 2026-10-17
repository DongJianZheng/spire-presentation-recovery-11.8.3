package com.spire.presentation.packages;


import com.spire.presentation.packages.sprak;
import com.spire.presentation.packages.sprcf;
import com.spire.presentation.packages.sprcog;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprdsm;
import com.spire.presentation.packages.spret;
import com.spire.presentation.packages.sprfvg;
import com.spire.presentation.packages.sprhjg;
import com.spire.presentation.packages.sprjj;
import com.spire.presentation.packages.sprjvl;
import com.spire.presentation.packages.sprjwl;
import com.spire.presentation.packages.sprlj;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sprtpl;
import com.spire.presentation.packages.sprve;
import com.spire.presentation.packages.sprxmm;
import com.spire.presentation.packages.sprxxl;
public class spruwl {
   private sprddm spr_u201C_;
   private boolean spr_u2018_;
   private final sprve spr_u2020_ = new sprcog();
   private sprak spr_u2026_;
   private sprak spr_u203C_;
   private sprlj spr_u201D_;
   private spret spr_u2031_;

   public spruwl spr_u252F__u246B_/* $VF was: spr┯⑫ */(sprak sprak) {
      this.spr_u203C_ = sprak;
      return this;
   }

   public spruwl spr_u250C__u246B_/* $VF was: spr┌⑫ */(sprak sprak) {
      this.spr_u2026_ = sprak;
      return this;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l = 4 << 4;
      int i1 = 4 << 3 ^ 1;
      int k1 = s.length();
      char[] achar1 = new char[k1];
      boolean flag = true;
      int j;
      int j1 = j = k1 - 1;
      char[] achar = achar1;
      byte b0 = 3;
      l = j1;
      int i = i1;

      while (l >= 0) {
         i1 = j;
         int k = s.charAt(j);
         j--;
         achar[i1] = (char)(k ^ i);
         if (j < 0) {
            break;
         }

         k = j--;
         achar[k] = (char)(s.charAt(k) ^ b0);
         l = j;
      }

      return new String(achar);
   }

   public sprxxl spr_u203C__u246B_/* $VF was: spr‼⑫ */(sprcf sprcf, byte[] abyte) throws sprhjg {
      sprxmm sprxmm = new sprxmm(new sprfvg(abyte));
      return this.spr_u2514__u246B_/* $VF was: spr└⑫ */(sprcf, sprxmm);
   }

   public spruwl(sprlj sprlj, spret spret) {
      this.spr_u201D_ = sprlj;
      this.spr_u2031_ = spret;
   }

   public spruwl spr_u2536__u21A1_/* $VF was: spr┶↡ */(boolean i) {
      this.spr_u2018_ = (boolean)i;
      return this;
   }

   public spruwl(sprlj sprlj) {
      this(sprlj, new sprjwl());
   }

   public spruwl spr_u2521__u246B_/* $VF was: spr┡⑫ */(sprddm sprddm) {
      this.spr_u201C_ = sprddm;
      return this;
   }

   public sprxxl spr_u258D__u244A_/* $VF was: spr▍⑊ */(sprcf sprcf, sprtpl sprtpl) throws sprhjg {
      sprxmm sprxmm = new sprxmm(new sprdsm(sprtpl.spr_u2509__u201D_/* $VF was: spr┉” */()));
      sprxxl sprxxl = this.spr_u2514__u246B_/* $VF was: spr└⑫ */(sprcf, sprxmm);
      sprxxl.spr_u2590__u244A_/* $VF was: spr▐⑊ */(sprtpl);
      return sprxxl;
   }

   private /* synthetic */ sprxxl spr_u2514__u246B_(sprcf arg0, sprxmm arg1) throws sprhjg {
        sprjj sprjj2;
        spruwl spruwl2;
        if (this.spr_u201C_ != null) {
            spruwl spruwl3 = this;
            spruwl2 = spruwl3;
            sprjj2 = this.spr_u201D_.spr_u2013__u00AC_(spruwl3.spr_u201C_);
        } else {
            spruwl spruwl4 = this;
            spruwl2 = spruwl4;
            sprjj2 = spruwl4.spr_u201D_.spr_u2013__u00AC_(spruwl4.spr_u2020_.spr_u2588__u2013_(arg0.spr_u250C_()));
        }
        if (spruwl2.spr_u2018_) {
            return new sprxxl(arg1, arg0, sprjj2.spr_u250C_(), this.spr_u2031_);
        }
        if (this.spr_u2026_ != null || this.spr_u203C_ != null) {
            if (this.spr_u2026_ == null) {
                spruwl spruwl5 = this;
                spruwl5.spr_u2026_ = new sprjvl();
            }
            spruwl spruwl6 = this;
            return new sprxxl(arg1, arg0, sprjj2, spruwl6.spr_u2031_, spruwl6.spr_u2026_, this.spr_u203C_);
        }
        return new sprxxl(arg1, arg0, sprjj2, this.spr_u2031_, (sprak)new sprjvl(), null);
    }
}
