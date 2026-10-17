package com.spire.presentation.packages;


import com.spire.presentation.packages.sprgad;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprpeja;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprwqc;
@sprtea
public class sprsvp {
   private int spr_u2020_;
   private static sprpeja spr_u2026_;
   private sprpeja[] spr_u203C_;
   private static sprpeja[] spr_u201D_;
   private static final int spr_u2031_ = 4;

   public void spr_u251C__u2521_/* $VF was: spr├┡ */(sprsvp sprsvp) {
      this.spr_u201D__u2529_/* $VF was: spr”┩ */(this.spr_u2020_, sprsvp);
   }

   @Override
   public String toString() {
      StringBuilder stringbuilder = new StringBuilder();

      int i;
      for (int j = i = 0; j < this.spr_u2020_; j = i) {
         if (i != 0) {
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, " ");
         }

         sprghha.spr_u201C__u21C6__uFEFF__u2014_/* $VF was: spr“⇆﻿— */(stringbuilder, this.spr_u203C_[i++]);
      }

      return stringbuilder.toString();
   }

   public void spr_u25A2__u2521_/* $VF was: spr▢┡ */(sprpeja[] asprpeja) {
      this.spr_u3180__u2521_/* $VF was: sprㆀ┡ */(asprpeja, 0);
   }

   public int spr_u2156__u2521_/* $VF was: spr⅖┡ */(sprpeja sprpeja, int i) {
      return this.spr_u232B__u2529_/* $VF was: spr⌫┩ */(sprpeja, i, this.spr_u2020_ - i);
   }

   public void spr_u25CD__u2521_/* $VF was: spr◍┡ */(int i, sprpeja[] asprpeja, int j, int k) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, k);
      System.arraycopy(this.spr_u203C_, i, asprpeja, j, k);
   }

   public void spr_u3180__u2521_/* $VF was: sprㆀ┡ */(sprpeja[] asprpeja, int i) {
      System.arraycopy(this.spr_u203C_, 0, asprpeja, i, this.spr_u2020_);
   }

   public int spr_u2526__u2521_/* $VF was: spr┦┡ */(sprpeja sprpeja) {
      return this.spr_u222F__u2529_/* $VF was: spr∯┩ */(sprpeja, this.spr_u2020_ - 1);
   }

   public void spr_u258D__u2510_/* $VF was: spr▍┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprjgga.spr_u222F__u203B__uFEFF__u2014_/* $VF was: spr∯※﻿— */(this.spr_u203C_, i, j);
   }

   public sprsvp spr_u2327__u2510_/* $VF was: spr⌧┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      sprsvp sprsvp = new sprsvp(j);
      System.arraycopy(this.spr_u203C_, i, sprsvp.spr_u203C_, 0, j);
      sprsvp.spr_u2020_ = j;
      return sprsvp;
   }

   public void spr_u222E__u2529_/* $VF was: spr∮┩ */(int i, sprpeja sprpeja) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u203C_[i] = sprpeja;
   }

   public void spr_u25A7__u2521_/* $VF was: spr▧┡ */(sprpeja sprpeja) {
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u2020_ + 1);
      this.spr_u203C_[this.spr_u2020_++] = sprpeja;
   }

   public sprsvp(sprpeja[] asprpeja) {
      this(asprpeja, true);
   }

   public boolean spr_u2157__u2521_/* $VF was: spr⅗┡ */(sprpeja sprpeja) {
      return this.spr_u2020_ == 0 ? false : this.spr_u2517__u2529_/* $VF was: spr┗┩ */(sprpeja) >= 0;
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u203C_.length;
   }

   public boolean spr_u2522__u2529_/* $VF was: spr┢┩ */(sprpeja sprpeja) {
      int i;
      if ((i = this.spr_u2517__u2529_/* $VF was: spr┗┩ */(sprpeja)) >= 0) {
         this.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
         return true;
      } else {
         return false;
      }
   }
   private void spr_u2031__u2510_(int minimumCapacity) {
      if (this.spr_u203C_.length >= minimumCapacity) {
         return;
      }
      int newCapacity = this.spr_u203C_.length == 0 ? 4 : this.spr_u203C_.length * 2;
      if (newCapacity < minimumCapacity) {
         newCapacity = minimumCapacity;
      }
      this.spr_u233E__u2507_(newCapacity);
   }


   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      if (i != this.spr_u203C_.length) {
         sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, "value");
         if (i < this.spr_u2020_) {
            throw new IllegalArgumentException(
               sprgad.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  ">Z\u000f\u0012\u0019B\u000fQ\u0003T\u0003W\u000e\u0012\tS\u001aS\t[\u001eKJ[\u0019\u0012\u0006W\u0019AJF\u0002S\u0004\u0012\u001eZ\u000f\u0012\tG\u0018@\u000f\\\u001e\u0012\u0019[\u0010WD?`b\u000b@\u000b_\u000fF\u000f@J\\\u000b_\u000f\bJD\u000b^\u001fW"
               )
            );
         }

         if (i > 0) {
            sprpeja[] asprpeja1 = new sprpeja[i];
            boolean flag = true;
            sprpeja[] asprpeja = asprpeja1;
            if (this.spr_u2020_ > 0) {
               System.arraycopy(this.spr_u203C_, 0, asprpeja, 0, this.spr_u2020_);
            }

            this.spr_u203C_ = asprpeja;
         } else {
            this.spr_u203C_ = spr_u201D_;
         }
      }
   }

   public sprsvp(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("JgYgJo]\u007f"));
      sprpeja[] asprpeja = new sprpeja[i];
      boolean flag = true;
      this.spr_u203C_ = asprpeja;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u203C_, 0, this.spr_u2020_);
      this.spr_u2020_ = 0;
   }

   public void spr_u2523__u2510_/* $VF was: spr┣┐ */(int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      if (j != 0) {
         this.spr_u2020_ -= j;
         if (i < this.spr_u2020_) {
            System.arraycopy(this.spr_u203C_, i + j, this.spr_u203C_, i, this.spr_u2020_ - i);
         }

         sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u203C_, this.spr_u2020_, j);
      }
   }

   public void spr_u21AE__u2529_/* $VF was: spr↮┩ */(int i, sprpeja sprpeja) {
      this.spr_u25A0__u2521_/* $VF was: spr■┡ */(i);
      this.spr_u2031__u2510_/* $VF was: spr‱┐ */(this.spr_u2020_ + 1);
      if (i < this.spr_u2020_) {
         System.arraycopy(this.spr_u203C_, i, this.spr_u203C_, i + 1, this.spr_u2020_ - i);
      }

      this.spr_u203C_[i] = sprpeja;
      this.spr_u2020_++;
   }

   public void spr_u25A4__u2444_/* $VF was: spr▤⑄ */() {
      this.spr_u258D__u2510_/* $VF was: spr▍┐ */(0, this.spr_u2020_);
   }

   public int spr_u222F__u2529_/* $VF was: spr∯┩ */(sprpeja sprpeja, int i) {
      return this.spr_u2103__u2521_/* $VF was: spr℃┡ */(sprpeja, i, i + 1);
   }

   public sprsvp() {
      this.spr_u203C_ = spr_u201D_;
   }

   static {
      sprpeja[] asprpeja = new sprpeja[0];
      boolean flag = true;
      spr_u201D_ = asprpeja;
   }

   public sprpeja spr_u2534_/* $VF was: spr┴ */(int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      return this.spr_u203C_[i];
   }

   public static sprsvp spr_u2022__u2521_/* $VF was: spr•┡ */() {
      return new sprsvp(16);
   }

   public void spr_u2512__u2521_/* $VF was: spr┒┡ */(sprpeja[] asprpeja) {
      this.spr_u2440__u2521_/* $VF was: spr⑀┡ */(this.spr_u2020_, asprpeja);
   }

   public void spr_u2440__u2521_/* $VF was: spr⑀┡ */(int i, sprpeja[] asprpeja) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(asprpeja, "array");
      this.spr_u21C6__u2529_/* $VF was: spr⇆┩ */(i, asprpeja, asprpeja.length);
   }

   public void spr_u201D__u2529_/* $VF was: spr”┩ */(int i, sprsvp sprsvp) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprsvp, "list");
      this.spr_u21C6__u2529_/* $VF was: spr⇆┩ */(i, sprsvp.spr_u203C_, sprsvp.spr_u2020_);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2020_;
   }

   public sprsvp(sprsvp sprsvp) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprsvp, "list");
      this.spr_u203C_ = sprsvp.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      this.spr_u2020_ = sprsvp.spr_u2020_;
   }

   public void spr_u2510__u2521_/* $VF was: spr┐┡ */() {
      int i = (int)(this.spr_u203C_.length * 0.9);
      if (this.spr_u2020_ < i) {
         this.spr_u233E__u2507_/* $VF was: spr⌾┇ */(this.spr_u2020_);
      }
   }

   public int spr_u232B__u2529_/* $VF was: spr⌫┩ */(sprpeja sprpeja, int i, int j) {
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(i, j);
      return sprjgga.spr_u25D0__u2042__uFEFF__u2014_/* $VF was: spr◐⁂﻿— */(this.spr_u203C_, sprpeja, i, j);
   }

   public sprsvp(sprpeja[] asprpeja, boolean i) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(asprpeja, "array");
      this.spr_u2020_ = asprpeja.length;
      if (i) {
         sprpeja[] asprpeja1 = new sprpeja[this.spr_u2020_];
         boolean flag = true;
         this.spr_u203C_ = asprpeja1;
         System.arraycopy(asprpeja, 0, this.spr_u203C_, 0, asprpeja.length);
      } else {
         this.spr_u203C_ = asprpeja;
      }
   }

   public int spr_u2103__u2521_/* $VF was: spr℃┡ */(sprpeja sprpeja, int i, int j) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u00B6__u2529_/* $VF was: spr¶┩ */(this.spr_u2020_ - 1 - i, j);
      return sprjgga.spr_u2030__u2042__uFEFF__u2014_/* $VF was: spr‰⁂﻿— */(this.spr_u203C_, sprpeja, i, j);
   }

   public sprpeja[] spr_u2584__u222B_/* $VF was: spr▄∫ */() {
      sprpeja[] asprpeja1 = new sprpeja[this.spr_u2020_];
      boolean flag = true;
      sprpeja[] asprpeja = asprpeja1;
      System.arraycopy(this.spr_u203C_, 0, asprpeja, 0, this.spr_u2020_);
      return asprpeja;
   }

   public int spr_u2517__u2529_/* $VF was: spr┗┩ */(sprpeja sprpeja) {
      return this.spr_u2156__u2521_/* $VF was: spr⅖┡ */(sprpeja, 0);
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2020_--;
      if (i < this.spr_u2020_) {
         System.arraycopy(this.spr_u203C_, i + 1, this.spr_u203C_, i, this.spr_u2020_ - i);
      }

      this.spr_u203C_[this.spr_u2020_] = spr_u2026_;
   }

   
       private /* synthetic */ void spr_u00B6__u2529_(int arg0, int arg1) {
           sprpop.spr_u25A9__u2523_((int)arg0, (String)"index");
           sprpop.spr_u25A9__u2523_((int)arg1, (String)"count");
           if (arg0 + arg1 > this.spr_u2020_) {
               throw new IllegalArgumentException(sprwqc.spr_u2156__u201C_((String)"}nL&No_cG&@hMcQ&Ft\u0006gGb\teFsGr\tuYcJoO\u007f\tgG&@h_gEoM&F`OuLr\tjLhNrA("));
           }
       }
   private void spr_u2515__u2521_(int index) { sprpop.spr_u232B__u252B_(index, 0, this.spr_u2020_ - 1, "index"); }



   private /* synthetic */ void spr_u25A0__u2521_(int arg0) {
           sprpop.spr_u232B__u252B_((int)arg0, (int)0, (int)this.spr_u2020_, (String)"index");
       }

   private void spr_u21C6__u2529_(int arg0, com.spire.presentation.packages.sprpeja[] arg1, int arg2) {
      this.spr_u25A0__u2521_((int)(arg0));
      if (arg2 != 0) {
         int recoveredValue0 = this.spr_u2020_;
         int recoveredValue1 = (recoveredValue0 + arg2);
         this.spr_u2031__u2510_((int)(recoveredValue1));
         int recoveredValue2 = this.spr_u2020_;
         if (arg0 >= recoveredValue2) {
            com.spire.presentation.packages.sprpeja[] recoveredValue3 = this.spr_u203C_;
            if (((java.lang.Object)(recoveredValue3)) != ((java.lang.Object)(arg1))) {
               com.spire.presentation.packages.sprpeja[] recoveredValue4 = this.spr_u203C_;
               java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue4), (int)(arg0), (int)(arg2));
               int recoveredValue5 = this.spr_u2020_;
               int recoveredValue6 = (recoveredValue5 + arg2);
               this.spr_u2020_ = recoveredValue6;
               return;
            } else {
               com.spire.presentation.packages.sprpeja[] recoveredValue7 = this.spr_u203C_;
               com.spire.presentation.packages.sprpeja[] recoveredValue8 = this.spr_u203C_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue7), (int)(0), (java.lang.Object)(recoveredValue8), (int)(arg0), (int)(arg0));
               com.spire.presentation.packages.sprpeja[] recoveredValue9 = this.spr_u203C_;
               int recoveredValue10 = (arg0 + arg2);
               com.spire.presentation.packages.sprpeja[] recoveredValue11 = this.spr_u203C_;
               int recoveredValue12 = (arg0 * 2);
               int recoveredValue13 = this.spr_u2020_;
               int recoveredValue14 = (recoveredValue13 - arg0);
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue9), (int)(recoveredValue10), (java.lang.Object)(recoveredValue11), (int)(recoveredValue12), (int)(recoveredValue14));
               int recoveredValue15 = this.spr_u2020_;
               int recoveredValue16 = (recoveredValue15 + arg2);
               this.spr_u2020_ = recoveredValue16;
               return;
            }
         } else {
            com.spire.presentation.packages.sprpeja[] recoveredValue17 = this.spr_u203C_;
            com.spire.presentation.packages.sprpeja[] recoveredValue18 = this.spr_u203C_;
            int recoveredValue19 = (arg0 + arg2);
            int recoveredValue20 = this.spr_u2020_;
            int recoveredValue21 = (recoveredValue20 - arg0);
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue17), (int)(arg0), (java.lang.Object)(recoveredValue18), (int)(recoveredValue19), (int)(recoveredValue21));
            com.spire.presentation.packages.sprpeja[] recoveredValue22 = this.spr_u203C_;
            if (((java.lang.Object)(recoveredValue22)) != ((java.lang.Object)(arg1))) {
               com.spire.presentation.packages.sprpeja[] recoveredValue23 = this.spr_u203C_;
               java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue23), (int)(arg0), (int)(arg2));
               int recoveredValue24 = this.spr_u2020_;
               int recoveredValue25 = (recoveredValue24 + arg2);
               this.spr_u2020_ = recoveredValue25;
               return;
            } else {
               com.spire.presentation.packages.sprpeja[] recoveredValue26 = this.spr_u203C_;
               com.spire.presentation.packages.sprpeja[] recoveredValue27 = this.spr_u203C_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue26), (int)(0), (java.lang.Object)(recoveredValue27), (int)(arg0), (int)(arg0));
               com.spire.presentation.packages.sprpeja[] recoveredValue28 = this.spr_u203C_;
               int recoveredValue29 = (arg0 + arg2);
               com.spire.presentation.packages.sprpeja[] recoveredValue30 = this.spr_u203C_;
               int recoveredValue31 = (arg0 * 2);
               int recoveredValue32 = this.spr_u2020_;
               int recoveredValue33 = (recoveredValue32 - arg0);
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue28), (int)(recoveredValue29), (java.lang.Object)(recoveredValue30), (int)(recoveredValue31), (int)(recoveredValue33));
               int recoveredValue34 = this.spr_u2020_;
               int recoveredValue35 = (recoveredValue34 + arg2);
               this.spr_u2020_ = recoveredValue35;
               return;
            }
         }
      } else {
         return;
      }
   }
}
