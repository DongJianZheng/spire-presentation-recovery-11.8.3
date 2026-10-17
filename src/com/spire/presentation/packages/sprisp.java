package com.spire.presentation.packages;


import com.spire.presentation.packages.spreip;
import com.spire.presentation.packages.sprgeja;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.spryio;
@sprtea
public class sprisp {
   private static sprgeja[] spr_u2020_;
   private static sprgeja spr_u2026_;
   private int spr_u203C_;
   private sprgeja[] spr_u201D_;
   private static final int spr_u2031_ = 4;

   @Override
   public String toString() {
      StringBuilder stringbuilder = new StringBuilder();

      int i;
      for (int j = i = 0; j < this.spr_u203C_; j = i) {
         if (i != 0) {
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, " ");
         }

         sprghha.spr_u201C__u21C6__uFEFF__u2014_/* $VF was: spr“⇆﻿— */(stringbuilder, this.spr_u201D_[i++]);
      }

      return stringbuilder.toString();
   }

   public sprisp spr_u2327__u2510_/* $VF was: spr⌧┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprisp sprisp = new sprisp(j);
      System.arraycopy(this.spr_u201D_, i, sprisp.spr_u201D_, 0, j);
      sprisp.spr_u203C_ = j;
      return sprisp;
   }

   public void spr_u322B__u20E1__u2521_/* $VF was: spr㈫⃡┡ */(sprgeja[] asprgeja) {
      this.spr_u250A__u2521_/* $VF was: spr┊┡ */(asprgeja, 0);
   }

   public int spr_u2520__u2529_/* $VF was: spr┠┩ */(sprgeja sprgeja) {
      return this.spr_u251A__u2521_/* $VF was: spr┚┡ */(sprgeja, this.spr_u203C_ - 1);
   }

   public void spr_u2020__u2529_/* $VF was: spr†┩ */(int i, sprisp sprisp) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprisp, "list");
      this.spr_u25D0__u2521_/* $VF was: spr◐┡ */(i, sprisp.spr_u201D_, sprisp.spr_u203C_);
   }

   public sprisp(sprgeja[] asprgeja) {
      this(asprgeja, true);
   }

   public boolean spr_u3004__u2521_/* $VF was: spr〄┡ */(sprgeja sprgeja) {
      return this.spr_u203C_ == 0 ? false : this.spr_u2159__u2521_/* $VF was: spr⅙┡ */(sprgeja) >= 0;
   }

   public void spr_u258D__u2510_/* $VF was: spr▍┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprjgga.spr_u222F__u203B__uFEFF__u2014_/* $VF was: spr∯※﻿— */(this.spr_u201D_, i, j);
   }

   public void spr_u2523__u2510_/* $VF was: spr┣┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      if (j != 0) {
         this.spr_u203C_ -= j;
         if (i < this.spr_u203C_) {
            System.arraycopy(this.spr_u201D_, i + j, this.spr_u201D_, i, this.spr_u203C_ - i);
         }

         sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u201D_, this.spr_u203C_, j);
      }
   }

   public void spr_u25A4__u2444_/* $VF was: spr▤⑄ */() {
      this.spr_u258D__u2510_/* $VF was: spr▍┐ */(0, this.spr_u203C_);
   }

   public static sprisp spr_u2022__u2521_/* $VF was: spr•┡ */() {
      return new sprisp(16);
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u201D_.length;
   }

   public sprisp() {
      this.spr_u201D_ = spr_u2020_;
   }

   public sprgeja spr_u2534_/* $VF was: spr┴ */(int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      return this.spr_u201D_[i];
   }

   public int spr_u2159__u2521_/* $VF was: spr⅙┡ */(sprgeja sprgeja) {
      return this.spr_uFE3C__u2529_/* $VF was: spr︼┩ */(sprgeja, 0);
   }

   public boolean spr_u2476__u2529_/* $VF was: spr⑶┩ */(sprgeja sprgeja) {
      int i;
      if ((i = this.spr_u2159__u2521_/* $VF was: spr⅙┡ */(sprgeja)) >= 0) {
         this.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
         return true;
      } else {
         return false;
      }
   }

   public void spr_u2155__u2521_/* $VF was: spr⅕┡ */(sprisp sprisp) {
      this.spr_u2020__u2529_/* $VF was: spr†┩ */(this.spr_u203C_, sprisp);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u203C_;
   }

   public void spr_u2519__u2529_/* $VF was: spr┙┩ */(int i, sprgeja[] asprgeja, int j, int k) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, k);
      System.arraycopy(this.spr_u201D_, i, asprgeja, j, k);
   }

   public int spr_u2583__u2521_/* $VF was: spr▃┡ */(sprgeja sprgeja, int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      return sprjgga.spr_u25D0__u2042__uFEFF__u2014_/* $VF was: spr◐⁂﻿— */(this.spr_u201D_, sprgeja, i, j);
   }

   public void spr_u2510__u2521_/* $VF was: spr┐┡ */() {
      int i = (int)(this.spr_u201D_.length * 0.9);
      if (this.spr_u203C_ < i) {
         this.spr_u233E__u2507_/* $VF was: spr⌾┇ */(this.spr_u203C_);
      }
   }

   public int spr_uFE3C__u2529_/* $VF was: spr︼┩ */(sprgeja sprgeja, int i) {
      return this.spr_u2583__u2521_/* $VF was: spr▃┡ */(sprgeja, i, this.spr_u203C_ - i);
   }

   public sprisp(sprisp sprisp) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprisp, "list");
      this.spr_u201D_ = sprisp.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      this.spr_u203C_ = sprisp.spr_u203C_;
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u203C_--;
      if (i < this.spr_u203C_) {
         System.arraycopy(this.spr_u201D_, i + 1, this.spr_u201D_, i, this.spr_u203C_ - i);
      }

      this.spr_u201D_[this.spr_u203C_] = spr_u2026_;
   }

   public sprisp(sprgeja[] asprgeja, boolean i) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(asprgeja, "array");
      this.spr_u203C_ = asprgeja.length;
      if (i) {
         sprgeja[] asprgeja1 = new sprgeja[this.spr_u203C_];
         boolean flag = true;
         this.spr_u201D_ = asprgeja1;
         System.arraycopy(asprgeja, 0, this.spr_u201D_, 0, asprgeja.length);
      } else {
         this.spr_u201D_ = asprgeja;
      }
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u201D_, 0, this.spr_u203C_);
      this.spr_u203C_ = 0;
   }

   public sprisp(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, spryio.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0012S\u0012@\u001aW\n"));
      sprgeja[] asprgeja = new sprgeja[i];
      boolean flag = true;
      this.spr_u201D_ = asprgeja;
   }

   public void spr_u21A0__u2521_/* $VF was: spr↠┡ */(int i, sprgeja[] asprgeja) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(asprgeja, "array");
      this.spr_u25D0__u2521_/* $VF was: spr◐┡ */(i, asprgeja, asprgeja.length);
   }

   public void spr_u2013__u2529_/* $VF was: spr–┩ */(int i, sprgeja sprgeja) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u201D_[i] = sprgeja;
   }

   public int spr_u2021__u2529_/* $VF was: spr‡┩ */(sprgeja sprgeja, int i, int j) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(this.spr_u203C_ - 1 - i, j);
      return sprjgga.spr_u2030__u2042__uFEFF__u2014_/* $VF was: spr‰⁂﻿— */(this.spr_u201D_, sprgeja, i, j);
   }

   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      if (i != this.spr_u201D_.length) {
         sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, "value");
         if (i < this.spr_u203C_) {
            throw new IllegalArgumentException(
               spreip.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "@Iq\u0001gQqB}G}Dp\u0001w@d@wH`X4Hg\u0001xDgR4U|@z\u0001`Iq\u0001wTfSqO`\u0001gHnD:,\u001equSuLqUqS4OuLq\u001b4WuMaD"
               )
            );
         }

         if (i > 0) {
            sprgeja[] asprgeja1 = new sprgeja[i];
            boolean flag = true;
            sprgeja[] asprgeja = asprgeja1;
            if (this.spr_u203C_ > 0) {
               System.arraycopy(this.spr_u201D_, 0, asprgeja, 0, this.spr_u203C_);
            }

            this.spr_u201D_ = asprgeja;
         } else {
            this.spr_u201D_ = spr_u2020_;
         }
      }
   }

   static {
      sprgeja[] asprgeja = new sprgeja[0];
      boolean flag = true;
      spr_u2020_ = asprgeja;
   }

   public void spr_u2326__u2529_/* $VF was: spr⌦┩ */(int i, sprgeja sprgeja) {
      this.spr_u25A0__u2521_/* $VF was: spr■┡ */(i);
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u203C_ + 1);
      if (i < this.spr_u203C_) {
         System.arraycopy(this.spr_u201D_, i, this.spr_u201D_, i + 1, this.spr_u203C_ - i);
      }

      this.spr_u201D_[i] = sprgeja;
      this.spr_u203C_++;
   }

   public void spr_u250A__u2521_/* $VF was: spr┊┡ */(sprgeja[] asprgeja, int i) {
      System.arraycopy(this.spr_u201D_, 0, asprgeja, i, this.spr_u203C_);
   }

   public void spr_u253F__u2521_/* $VF was: spr┿┡ */(sprgeja sprgeja) {
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u203C_ + 1);
      this.spr_u201D_[this.spr_u203C_++] = sprgeja;
   }

   public sprgeja[] spr_u2584__u222B_/* $VF was: spr▄∫ */() {
      sprgeja[] asprgeja1 = new sprgeja[this.spr_u203C_];
      boolean flag = true;
      sprgeja[] asprgeja = asprgeja1;
      System.arraycopy(this.spr_u201D_, 0, asprgeja, 0, this.spr_u203C_);
      return asprgeja;
   }

   public int spr_u251A__u2521_/* $VF was: spr┚┡ */(sprgeja sprgeja, int i) {
      return this.spr_u2021__u2529_/* $VF was: spr‡┩ */(sprgeja, i, i + 1);
   }

   public void spr_u2506__u2521_/* $VF was: spr┆┡ */(sprgeja[] asprgeja) {
      this.spr_u21A0__u2521_/* $VF was: spr↠┡ */(this.spr_u203C_, asprgeja);
   }

   
       private /* synthetic */ void spr_u00B6__u2529_(int arg0, int arg1) {
           sprpop.spr_u25A9__u2523_((int)arg0, (String)"index");
           sprpop.spr_u25A9__u2523_((int)arg1, (String)"count");
           if (arg0 + arg1 > this.spr_u203C_) {
               throw new IllegalArgumentException(spryio.spr_u2156__u201C_((String)"w\u001bFSD\u001aU\u0016MSJ\u001dG\u0016[SL\u0001\f\u0012M\u0017\u0003\u0010L\u0006M\u0007\u0003\u0000S\u0016@\u001aE\n\u0003\u0012MSJ\u001dU\u0012O\u001aGSL\u0015E\u0000F\u0007\u0003\u001fF\u001dD\u0007K]"));
           }
       }
   private void spr_u2515__u2521_(int index) { sprpop.spr_u232B__u252B_(index, 0, this.spr_u203C_ - 1, "index"); }

   private void spr_u25D0__u2521_(int arg0, sprgeja[] arg1, int arg2) {
      this.spr_u25A0__u2521_(arg0);
      if (arg2 != 0) {
         this.spr_u2031__u2510_(this.spr_u203C_ + arg2);
         if (arg0 < this.spr_u203C_) {
            System.arraycopy(this.spr_u201D_, arg0, this.spr_u201D_, arg0 + arg2, this.spr_u203C_ - arg0);
         }

         sprisp var10000;
         if (this.spr_u201D_ == arg1) {
            System.arraycopy(this.spr_u201D_, 0, this.spr_u201D_, arg0, arg0);
            int var10002 = arg0 + arg2;
            var10000 = this;
            System.arraycopy(this.spr_u201D_, var10002, this.spr_u201D_, arg0 * 2, this.spr_u203C_ - arg0);
         } else {
            System.arraycopy(arg1, 0, this.spr_u201D_, arg0, arg2);
            var10000 = this;
         }

         var10000.spr_u203C_ += arg2;
      }
   }

   private void spr_u2031__u2510_(int arg0) {
      if (this.spr_u201D_.length < arg0) {
         int var2 = this.spr_u201D_.length == 0 ? 4 : this.spr_u201D_.length * 2;
         if (var2 < arg0) {
            var2 = arg0;
         }

         this.spr_u233E__u2507_(var2);
      }
   }

   private /* synthetic */ void spr_u25A0__u2521_(int arg0) {
        sprpop.spr_u232B__u252B_((int)arg0, (int)0, (int)this.spr_u203C_, (String)"index");
    }
}
