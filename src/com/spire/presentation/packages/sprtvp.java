package com.spire.presentation.packages;

@sprtea
public class sprtvp {
   private static int[] spr_u2020_;
   private static int spr_u2026_;
   private int[] spr_u203C_;
   private int spr_u201D_;
   private static final int spr_u2031_ = 4;

   public void spr_u2247__u2522_/* $VF was: spr≇┢ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprjgga.spr_u250B__u2042__uFEFF__u2014_/* $VF was: spr┋⁂﻿— */(this.spr_u203C_, i, j);
   }

   public int spr_u2156__u2529_/* $VF was: spr⅖┩ */(int i) {
      return this.spr_u25A4__u2529_/* $VF was: spr▤┩ */(i, 0);
   }

   public sprtvp() {
      this.spr_u203C_ = spr_u2020_;
   }

   public sprtvp spr_u2327__u2510_/* $VF was: spr⌧┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprtvp sprtvp = new sprtvp(j);
      System.arraycopy(this.spr_u203C_, i, sprtvp.spr_u203C_, 0, j);
      sprtvp.spr_u201D_ = j;
      return sprtvp;
   }

   public sprtvp(int[] aint) {
      this(aint, true);
   }

   @Override
   public boolean equals(Object object) {
      if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(null, object)) {
         return false;
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this, object)) {
         return true;
      } else {
         return object.getClass() != sprtvp.class ? false : this.spr_u2584__u2529_/* $VF was: spr▄┩ */((sprtvp)object);
      }
   }

   public void spr_u2516__u2522_/* $VF was: spr┖┢ */(int[] aint) {
      this.spr_u2102__u2529_/* $VF was: sprℂ┩ */(aint, 0);
   }

   public void spr_u258D__u2510_/* $VF was: spr▍┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprjgga.spr_u232B__u203B__uFEFF__u2014_/* $VF was: spr⌫※﻿— */(this.spr_u203C_, i, j);
   }

   public int spr_u251A__u2522_/* $VF was: spr┚┢ */(int i, int j, int k) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(j, k);
      return sprjgga.spr_u2585__u2042__uFEFF__u2014_/* $VF was: spr▅⁂﻿— */(this.spr_u203C_, i, j, k);
   }

   public int spr_u25A4__u2529_/* $VF was: spr▤┩ */(int i, int j) {
      return this.spr_u251A__u2522_/* $VF was: spr┚┢ */(i, j, this.spr_u201D_ - j);
   }

   public void spr_u2510__u2521_/* $VF was: spr┐┡ */() {
      int i = (int)(this.spr_u203C_.length * 0.9);
      if (this.spr_u201D_ < i) {
         this.spr_u233E__u2507_/* $VF was: spr⌾┇ */(this.spr_u201D_);
      }
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u201D_--;
      if (i < this.spr_u201D_) {
         System.arraycopy(this.spr_u203C_, i + 1, this.spr_u203C_, i, this.spr_u201D_ - i);
      }

      this.spr_u203C_[this.spr_u201D_] = spr_u2026_;
   }

   public void spr_u322E__u20DE__u2522_/* $VF was: spr㈮⃞┢ */(int i, int[] aint) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(aint, "array");
      this.spr_u258B__u2529_/* $VF was: spr▋┩ */(i, aint, aint.length);
   }

   public int spr_u2534_/* $VF was: spr┴ */(int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      return this.spr_u203C_[i];
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u203C_.length;
   }

   public boolean spr_u2534__u2522_/* $VF was: spr┴┢ */(int i) {
      return this.spr_u201D_ == 0 ? false : this.spr_u2156__u2529_/* $VF was: spr⅖┩ */(i) >= 0;
   }

   public int spr_u3028__u2529_/* $VF was: spr〨┩ */(int i) {
      return this.spr_u25A5__u2522_/* $VF was: spr▥┢ */(i, this.spr_u201D_ - 1);
   }

   public int spr_u2591__u2529_/* $VF was: spr░┩ */(int i, int j, int k) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      return sprkpp.spr_u257A__u252B_/* $VF was: spr╺┫ */(this.spr_u203C_, i, j, k);
   }

   @Override
   public String toString() {
      StringBuilder stringbuilder = new StringBuilder();

      int i;
      for (int j = i = 0; j < this.spr_u201D_; j = i) {
         if (i != 0) {
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, " ");
         }

         stringbuilder.append(this.spr_u203C_[i++]);
      }

      return stringbuilder.toString();
   }

   @Override
   public int hashCode() {
      return super.hashCode();
   }

   public void spr_u2023__u2522_/* $VF was: spr‣┢ */(int[] aint) {
      this.spr_u322E__u20DE__u2522_/* $VF was: spr㈮⃞┢ */(this.spr_u201D_, aint);
   }

   public void spr_u25A4__u2444_/* $VF was: spr▤⑄ */() {
      this.spr_u258D__u2510_/* $VF was: spr▍┐ */(0, this.spr_u201D_);
   }

   public void spr_u2102__u2529_/* $VF was: sprℂ┩ */(int[] aint, int i) {
      System.arraycopy(this.spr_u203C_, 0, aint, i, this.spr_u201D_);
   }

   public void spr_u2593__u2522_/* $VF was: spr▓┢ */(sprtvp sprtvp) {
      this.spr_u2440__u2522_/* $VF was: spr⑀┢ */(this.spr_u201D_, sprtvp);
   }

   public sprtvp(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, spreno.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u0005\u0017\u0005\u0004\r\u0013\u001d"));
      int[] aint = new int[i];
      boolean flag = true;
      this.spr_u203C_ = aint;
   }

   public void spr_u2582__u2529_/* $VF was: spr▂┩ */(int i, int j) {
      this.spr_u25A0__u2521_/* $VF was: spr■┡ */(i);
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u201D_ + 1);
      if (i < this.spr_u201D_) {
         System.arraycopy(this.spr_u203C_, i, this.spr_u203C_, i + 1, this.spr_u201D_ - i);
      }

      this.spr_u203C_[i] = j;
      this.spr_u201D_++;
   }

   public static sprtvp spr_u2022__u2521_/* $VF was: spr•┡ */() {
      return new sprtvp(16);
   }

   public void spr_u2440__u2522_/* $VF was: spr⑀┢ */(int i, sprtvp sprtvp) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprtvp, "list");
      this.spr_u258B__u2529_/* $VF was: spr▋┩ */(i, sprtvp.spr_u203C_, sprtvp.spr_u201D_);
   }

   public boolean spr_u258B__u2514_/* $VF was: spr▋└ */(int i) {
      int j;
      if ((j = this.spr_u2156__u2529_/* $VF was: spr⅖┩ */(i)) >= 0) {
         this.spr_u233B__u00A9_/* $VF was: spr⌻© */(j);
         return true;
      } else {
         return false;
      }
   }

   @sprtea
   public boolean spr_u2584__u2529_/* $VF was: spr▄┩ */(sprtvp sprtvp) {
      if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(null, sprtvp)) {
         return false;
      }

      if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this, sprtvp)) {
         return true;
      }

      if (this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() != sprtvp.spr_u2593__u00AC_/* $VF was: spr▓¬ */()) {
         return false;
      }

      int i;
      for (int j = i = 0; j < this.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = ++i) {
         if (this.spr_u2534_/* $VF was: spr┴ */(i) != sprtvp.spr_u2534_/* $VF was: spr┴ */(i)) {
            return false;
         }
      }

      return true;
   }

   static {
      int[] aint = new int[0];
      boolean flag = true;
      spr_u2020_ = aint;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u201D_;
   }

   public void spr_u21C7__u2522_/* $VF was: spr⇇┢ */(int i, int j) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u203C_[i] = j;
   }

   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      if (i != this.spr_u203C_.length) {
         sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, "value");
         if (i < this.spr_u201D_) {
            throw new IllegalArgumentException(
               spreno.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "3\f\u0002D\u0014\u0014\u0002\u0007\u000e\u0002\u000e\u0001\u0003D\u0004\u0005\u0017\u0005\u0004\r\u0013\u001dG\r\u0014D\u000b\u0001\u0014\u0017G\u0010\u000f\u0005\tD\u0013\f\u0002D\u0004\u0011\u0015\u0016\u0002\n\u0013D\u0014\r\u001d\u0001Iim4\u0006\u0016\u0006\t\u0002\u0010\u0002\u0016G\n\u0006\t\u0002^G\u0012\u0006\b\u0012\u0001"
               )
            );
         }

         if (i > 0) {
            int[] aint1 = new int[i];
            boolean flag = true;
            int[] aint = aint1;
            if (this.spr_u201D_ > 0) {
               System.arraycopy(this.spr_u203C_, 0, aint, 0, this.spr_u201D_);
            }

            this.spr_u203C_ = aint;
         } else {
            this.spr_u203C_ = spr_u2020_;
         }
      }
   }

   public void spr_u2500__u222B_/* $VF was: spr─∫ */() {
      this.spr_u2247__u2522_/* $VF was: spr≇┢ */(0, this.spr_u201D_);
   }

   public int spr_u203B__u2522_/* $VF was: spr※┢ */(int i) {
      return this.spr_u2591__u2529_/* $VF was: spr░┩ */(0, this.spr_u201D_, i);
   }

   public int spr_u2026__u2522_/* $VF was: spr…┢ */(int i, int j, int k) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(j);
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(this.spr_u201D_ - 1 - j, k);
      return sprjgga.spr_u2153__u2042__uFEFF__u2014_/* $VF was: spr⅓⁂﻿— */(this.spr_u203C_, i, j, k);
   }

   public int spr_u25A5__u2522_/* $VF was: spr▥┢ */(int i, int j) {
      return this.spr_u2026__u2522_/* $VF was: spr…┢ */(i, j, j + 1);
   }

   public sprtvp(int[] aint, boolean i) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(aint, "array");
      this.spr_u201D_ = aint.length;
      if (i) {
         int[] aint1 = new int[this.spr_u201D_];
         boolean flag = true;
         this.spr_u203C_ = aint1;
         System.arraycopy(aint, 0, this.spr_u203C_, 0, aint.length);
      } else {
         this.spr_u203C_ = aint;
      }
   }

   public sprtvp(sprtvp sprtvp) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprtvp, "list");
      this.spr_u203C_ = sprtvp.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      this.spr_u201D_ = sprtvp.spr_u201D_;
   }

   public void spr_u232D__u2522_/* $VF was: spr⌭┢ */(int i, int[] aint, int j, int k) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, k);
      System.arraycopy(this.spr_u203C_, i, aint, j, k);
   }

   public void spr_u2554__u00B6_/* $VF was: spr╔¶ */(int i) {
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u201D_ + 1);
      this.spr_u203C_[this.spr_u201D_++] = i;
   }

   public void spr_u2523__u2510_/* $VF was: spr┣┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      if (j != 0) {
         this.spr_u201D_ -= j;
         if (i < this.spr_u201D_) {
            System.arraycopy(this.spr_u203C_, i + j, this.spr_u203C_, i, this.spr_u201D_ - i);
         }

         sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u203C_, this.spr_u201D_, j);
      }
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      sprjgga.spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(this.spr_u203C_, 0, this.spr_u201D_);
      this.spr_u201D_ = 0;
   }

   public int[] spr_u2584__u222B_/* $VF was: spr▄∫ */() {
      int[] aint1 = new int[this.spr_u201D_];
      boolean flag = true;
      int[] aint = aint1;
      System.arraycopy(this.spr_u203C_, 0, aint, 0, this.spr_u201D_);
      return aint;
   }

   
       private /* synthetic */ void spr_u00B6__u2529_(int arg0, int arg1) {
           sprpop.spr_u25A9__u2523_((int)arg0, (String)"index");
           sprpop.spr_u25A9__u2523_((int)arg1, (String)"count");
           if (arg0 + arg1 > this.spr_u201D_) {
               throw new IllegalArgumentException(sprkrl.spr_u2156__u201C_((String)"\u0014:%r';67.r)<$78r/ o3.6`1/'.&`!07#;&+`3.r)<63,;$r/4&!%&`>%<'&(|"));
           }
       }
   private void spr_u2515__u2521_(int index) { sprpop.spr_u232B__u252B_(index, 0, this.spr_u201D_ - 1, "index"); }

   private void spr_u258B__u2529_(int arg0, int[] arg1, int arg2) {
      this.spr_u25A0__u2521_(arg0);
      if (arg2 != 0) {
         this.spr_u2031__u2510_(this.spr_u201D_ + arg2);
         if (arg0 < this.spr_u201D_) {
            System.arraycopy(this.spr_u203C_, arg0, this.spr_u203C_, arg0 + arg2, this.spr_u201D_ - arg0);
         }

         sprtvp var10000;
         if (this.spr_u203C_ == arg1) {
            System.arraycopy(this.spr_u203C_, 0, this.spr_u203C_, arg0, arg0);
            int var10002 = arg0 + arg2;
            var10000 = this;
            System.arraycopy(this.spr_u203C_, var10002, this.spr_u203C_, arg0 * 2, this.spr_u201D_ - arg0);
         } else {
            System.arraycopy(arg1, 0, this.spr_u203C_, arg0, arg2);
            var10000 = this;
         }

         var10000.spr_u201D_ += arg2;
      }
   }

   private void spr_u2031__u2510_(int arg0) {
      if (this.spr_u203C_.length < arg0) {
         int var2 = this.spr_u203C_.length == 0 ? 4 : this.spr_u203C_.length * 2;
         if (var2 < arg0) {
            var2 = arg0;
         }

         this.spr_u233E__u2507_(var2);
      }
   }

   private void spr_u25A0__u2521_(int arg0) {
      sprpop.spr_u232B__u252B_(arg0, 0, this.spr_u201D_, "index");
   }
}
