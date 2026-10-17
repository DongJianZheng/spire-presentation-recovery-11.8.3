package com.spire.presentation.packages;

public abstract class sprhsea {
   public final int spr_u00B6_;
   public int spr_u201C_ = 7;
   private int spr_u2018_;
   private int spr_u2020_;
   private final int spr_u2026_;
   public final byte[] spr_u203C_;
   public int spr_u201D_;
   public int spr_u2031_;

   public void spr_u2539__u2122__uFEFF__u2014_/* $VF was: spr┹™﻿— */(int[] aint, sprfja sprfja) {
      int i = 0;
      int j = aint.length;
      int k = this.spr_u203C_.length;

      int l;
      for (int k1 = l = this.spr_u21C6__u2511_/* $VF was: spr⇆┑ */(j - i); k1 > 0; k1 = l = this.spr_u21C6__u2511_/* $VF was: spr⇆┑ */(j - i)) {
         this.spr_u253D__u2122__uFEFF__u2014_/* $VF was: spr┽™﻿— */(aint, i, l);
         i += l;
         this.spr_u2031_ -= l;
         int i1 = ((k - this.spr_u201D_) * 8 - (7 - this.spr_u201C_)) / this.spr_u2026_;
         if (this.spr_u2031_ == 0 || i1 == 0) {
            if (this.spr_u2031_ == 0 && this.spr_u201C_ != 7) {
               this.spr_u201D_++;
            }

            sprfja.spr_u251B__u2019_/* $VF was: spr┛’ */(this.spr_u203C_, this.spr_u201D_);
            sprhsea sprhsea;
            if (this.spr_u2031_ == 0) {
               sprhsea = this;
               int j1;
               sprfja.spr_u2518__u2018_/* $VF was: spr┘‘ */(j1 = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(this.spr_u2018_, this.spr_u2020_));
               this.spr_u2018_ -= j1;
               this.spr_u2031_ = this.spr_u00B6_ * sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(this.spr_u2018_, this.spr_u2020_);
               this.spr_u201C_ = 7;
            } else {
               if (this.spr_u201D_ > 0 && this.spr_u201D_ < k && this.spr_u201C_ < 7) {
                  this.spr_u203C_[0] = this.spr_u203C_[this.spr_u201D_];
               }

               sprhsea = this;
            }

            sprhsea.spr_u201D_ = 0;
         }
      }
   }

   public abstract void spr_u253D__u2122__uFEFF__u2014_/* $VF was: spr┽™﻿— */(int[] aint, int i, int j);

   public sprhsea(int i, int j, int k, int l) {
      this.spr_u2026_ = l;
      this.spr_u00B6_ = i;
      this.spr_u2020_ = k;
      this.spr_u2018_ = j;
      boolean flag = i * l % 8 != 0;
      if (flag) {
         this.spr_u2020_ = 1;
      }

      this.spr_u2031_ = this.spr_u2020_ * i;
      this.spr_u203C_ = sprgvfa.spr_u2588__u2019__uFEFF__u2014_/* $VF was: spr█’﻿— */((i * l + 7) / 8 * this.spr_u2020_);
      if (this.spr_u203C_.length * 8 / l == 0) {
         throw new spreica(
            sprjlp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n>81\u0017:?0;\u0012&4;'*>19dw\n?;w<\"81;%~62;14?#;3~>-w*81w-:?;2y~\u0014?908*w=80#79+2~2&2=\"*>19p")
         );
      }
   }

   private int spr_u21C6__u2511_(int arg0) {
      byte[] recoveredValue0 = this.spr_u203C_;
      int recoveredValue1 = recoveredValue0.length;
      int recoveredValue2 = this.spr_u201D_;
      int recoveredValue3 = (recoveredValue1 - recoveredValue2);
      int recoveredValue4 = (recoveredValue3 * 8);
      int recoveredValue5 = this.spr_u201C_;
      int recoveredValue6 = (7 - recoveredValue5);
      int recoveredValue7 = (recoveredValue4 - recoveredValue6);
      int recoveredValue8 = this.spr_u2026_;
      int recoveredValue9 = (recoveredValue7 / recoveredValue8);
      int recoveredValue10 = recoveredValue9;
      int recoveredValue11 = com.spire.presentation.packages.sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(arg0), (int)(recoveredValue10));
      int recoveredValue12 = recoveredValue11;
      int recoveredValue13 = this.spr_u2031_;
      int recoveredValue14 = com.spire.presentation.packages.sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(recoveredValue11), (int)(recoveredValue13));
      int recoveredValue15 = recoveredValue14;
      return (int)(recoveredValue14);
   }
}
