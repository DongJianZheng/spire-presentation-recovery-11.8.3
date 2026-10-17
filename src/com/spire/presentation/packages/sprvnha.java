package com.spire.presentation.packages;


import com.spire.presentation.packages.spralq;
import com.spire.presentation.packages.sprepa;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprigha;
import com.spire.presentation.packages.sprnhha;
import com.spire.presentation.packages.sprpnha;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrnha;
import com.spire.presentation.packages.spruiha;
import com.spire.presentation.packages.sprzzga;
public class sprvnha extends sprzzga implements sprepa {
   private sprghha spr_u2022_;
   private spralq spr_u00AE_;
   private sprnhha[] spr_u00A9_;
   private spruiha spr_u2019_;
   private sprpnha[] spr_u00B6_;
   private boolean spr_u201C_;
   private sprrnha spr_u2018_;
   private boolean spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private sprigha[] spr_u201D_;
   private int spr_u2031_;

   @Override
   public boolean spr_u2157__u2030__uFEFF__u2014_/* $VF was: spr⅗‰﻿— */(String s, String s1) {
      int i;
      if ((i = this.spr_u232D__u21A1__uFEFF__u2014_/* $VF was: spr⌭↡﻿— */(s, s1)) == 0) {
         return false;
      }

      this.spr_u2026_ = i;
      this.spr_u2020_ = true;
      this.spr_u201C_ = false;
      return true;
   }

   @Override
   public boolean spr_u322B__u20E1__u06E9__uFEFF__u2014_/* $VF was: spr㈫⃡۩﻿— */() {
      if (!this.spr_u201C_) {
         this.spr_u201C_ = true;
         this.spr_u2020_ = false;
         return true;
      }

      int i = this.spr_u00B6_[this.spr_u203C_].spr_u00AE_;
      if (this.spr_u00B6_[this.spr_u203C_].spr_u00AE_ == 0) {
         return false;
      }

      this.spr_u203C_ = i;
      return true;
   }

   @Override
   public int spr_u253D__u2019_/* $VF was: spr┽’ */() {
      return this.spr_u2020_ ? this.spr_u00A9_[this.spr_u2026_].spr_u203C_ : this.spr_u00B6_[this.spr_u203C_].spr_u2031_;
   }

   public sprvnha(spruiha spruiha) {
      this.spr_u2019_ = spruiha;
   }

   @Override
   public sprzzga spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprvnha(this);
   }

   @Override
   public boolean spr_u2546__u2019_/* $VF was: spr╆’ */() {
      return true;
   }

   @Override
   public String spr_u25A7__u253B_/* $VF was: spr▧┻ */() {
      if (this.spr_u201C_) {
         return this.spr_u00B6_[this.spr_u203C_].spr_u201C_;
      } else {
         return this.spr_u2020_ ? this.spr_u00A9_[this.spr_u2026_].spr_u2019_ : this.spr_u201D_[this.spr_u2031_].spr_u2031_;
      }
   }

   @Override
   public String spr_u2540_/* $VF was: spr╀ */() {
      if (this.spr_u2020_) {
         return this.spr_u00A9_[this.spr_u2026_].spr_u2026_;
      }

      if (!this.spr_u201C_) {
         return this.spr_u201D_[this.spr_u2031_].spr_u201D_;
      }

      switch (this.spr_u00B6_[this.spr_u203C_].spr_u203C_) {
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:

            return this.spr_u00B6_[this.spr_u203C_].spr_u2046_;
         default:
            int i = this.spr_u00B6_[this.spr_u203C_].spr_u2021_;
            if (this.spr_u00B6_[this.spr_u203C_].spr_u2021_ == 0) {
               return sprraia.spr_u201D_;
            } else {
               sprvnha sprvnha;
               if (this.spr_u2022_ == null) {
                  this.spr_u2022_ = new sprghha();
                  sprvnha = this;
               } else {
                  this.spr_u2022_.spr_u215B__u2505_/* $VF was: spr⅛┅ */(0);
                  sprvnha = this;
               }

               int j;
               if ((j = sprvnha.spr_u00B6_[this.spr_u203C_].spr_u2018_) == 0) {
                  int k = this.spr_u203C_;

                  do {
                     k = this.spr_u00B6_[k].spr_u00AE_;
                     j = this.spr_u00B6_[k].spr_u2018_;
                  } while (this.spr_u00B6_[k].spr_u2018_ == 0 && k != 0);

                  if (j == 0) {
                     j = this.spr_u00B6_.length;
                  }
               }

               for (int l = i; l < j; l = ++i) {
                  switch (this.spr_u00B6_[i].spr_u203C_) {
                     case 4:
                     case 5:
                     case 6:

                        this.spr_u2022_.spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_u00B6_[i].spr_u2046_);
                  }
               }

               return this.spr_u2022_.toString();
            }
      }
   }

   @Override
   public boolean spr_u201D__u21A1__uFEFF__u2014_/* $VF was: spr”↡﻿— */() {
      if (this.spr_u2020_) {
         return false;
      }

      int i = this.spr_u00B6_[this.spr_u203C_].spr_u2022_;
      if (this.spr_u00B6_[this.spr_u203C_].spr_u2022_ == 0) {
         return false;
      }

      int j;
      for (int k = j = i; k != 0; k = j = this.spr_u00B6_[i].spr_u2022_) {
         i = j;
      }

      this.spr_u203C_ = i;
      this.spr_u201C_ = true;
      return true;
   }

   public sprvnha(sprrnha sprrnha, spruiha spruiha, sprpnha[] asprpnha, sprnhha[] asprnhha, sprigha[] asprigha, spralq spralq) {
      this.spr_u00B6_ = asprpnha;
      this.spr_u00A9_ = asprnhha;
      this.spr_u201D_ = asprigha;
      this.spr_u00AE_ = spralq;
      this.spr_u2019_ = spruiha;
      this.spr_u252B__u06E9__uFEFF__u2014_/* $VF was: spr┫۩﻿— */();
      this.spr_u2018_ = sprrnha;
   }

   @Override
   public boolean spr_u2589__u2542_/* $VF was: spr▉╂ */() {
      return this.spr_u201C_ ? this.spr_u00B6_[this.spr_u203C_].spr_u00B6_ : false;
   }

   @Override
   public String spr_u25A0__u250E_/* $VF was: spr■┎ */() {
      if (this.spr_u201C_) {
         return this.spr_u00B6_[this.spr_u203C_].spr_u2019_;
      } else {
         return this.spr_u2020_ ? this.spr_u00A9_[this.spr_u2026_].spr_u2018_ : sprraia.spr_u201D_;
      }
   }

   @Override
   public boolean spr_u2579__u06E9__uFEFF__u2014_/* $VF was: spr╹۩﻿— */(String s) {
      if (this.spr_u00AE_.containsKey(s)) {
         this.spr_u203C_ = (Integer)this.spr_u00AE_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s);
         this.spr_u201C_ = true;
         this.spr_u2020_ = false;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public String spr_u258B__u253B_/* $VF was: spr▋┻ */(String s, String s1) {
      int i;
      return (i = this.spr_u232D__u21A1__uFEFF__u2014_/* $VF was: spr⌭↡﻿— */(s, s1)) != 0 ? this.spr_u00A9_[i].spr_u2026_ : sprraia.spr_u201D_;
   }

   @Override
   public boolean spr_u252D__u2542_/* $VF was: spr┭╂ */() {
      if (!this.spr_u2020_) {
         return false;
      }

      int i = this.spr_u00A9_[this.spr_u2026_].spr_u2031_;
      if (this.spr_u00A9_[this.spr_u2026_].spr_u2031_ == 0) {
         return false;
      }

      this.spr_u2026_ = i;
      return true;
   }

   @Override
   public String spr_u2525__u253B_/* $VF was: spr┥┻ */() {
      return this.spr_u00B6_[this.spr_u203C_].spr_u2020_;
   }

   @Override
   public int spr_u322F__u20E0__uFE3B__uFEFF__u2014_/* $VF was: spr㈯⃠︻﻿— */(sprzzga sprzzga) {
      sprvnha sprvnha = sprzzga instanceof sprvnha ? (sprvnha)sprzzga : null;
      if (sprvnha == null || sprvnha.spr_u2018_ != this.spr_u2018_) {
         return 3;
      }

      if (this.spr_u203C_ > sprvnha.spr_u203C_) {
         return 1;
      }

      if (this.spr_u203C_ < sprvnha.spr_u203C_) {
         return 0;
      }

      if (sprvnha.spr_u2020_) {
         if (!this.spr_u2020_) {
            return 0;
         } else if (this.spr_u2026_ > sprvnha.spr_u2026_) {
            return 1;
         } else {
            return this.spr_u2026_ < sprvnha.spr_u2026_ ? 0 : 2;
         }
      } else if (!sprvnha.spr_u201C_) {
         if (this.spr_u201C_) {
            return 0;
         } else if (this.spr_u2031_ > sprvnha.spr_u2031_) {
            return 1;
         } else {
            return this.spr_u2031_ < sprvnha.spr_u2031_ ? 0 : 2;
         }
      } else {
         return !sprvnha.spr_u201C_ ? 0 : 2;
      }
   }

   @Override
   public int spr_u2586__u2122_/* $VF was: spr▆™ */() {
      if (this.spr_u201C_) {
         return this.spr_u00B6_[this.spr_u203C_].spr_u203C_;
      } else {
         return this.spr_u2020_ ? 2 : 3;
      }
   }

   @Override
   public boolean spr_u252F__uFE3B__uFEFF__u2014_/* $VF was: spr┯︻﻿— */() {
      if (this.spr_u2020_) {
         return false;
      }

      int i = this.spr_u00B6_[this.spr_u203C_].spr_u2018_;
      if (this.spr_u00B6_[this.spr_u203C_].spr_u2018_ == 0) {
         return false;
      }

      this.spr_u203C_ = i;
      this.spr_u201C_ = true;
      return true;
   }

   @Override
   public boolean spr_u2018__u06E9__uFEFF__u2014_/* $VF was: spr‘۩﻿— */(int i) {
      return !this.spr_u2020_ && !this.spr_u201C_ ? this.spr_u250F__u21A0__uFEFF__u2014_/* $VF was: spr┏↠﻿— */(this.spr_u201D_[this.spr_u2031_].spr_u2020_, i) : false;
   }

   @Override
   public boolean spr_u2523__u06E9__uFEFF__u2014_/* $VF was: spr┣۩﻿— */(sprzzga sprzzga) {
      sprvnha sprvnha = sprzzga instanceof sprvnha ? (sprvnha)sprzzga : null;
      if (sprvnha == null || sprvnha.spr_u2018_ != this.spr_u2018_) {
         return false;
      } else if (this.spr_u203C_ != sprvnha.spr_u203C_ || this.spr_u2020_ != sprvnha.spr_u2020_ || this.spr_u201C_ != sprvnha.spr_u201C_) {
         return false;
      } else if (this.spr_u2020_) {
         return this.spr_u2026_ == sprvnha.spr_u2026_;
      } else {
         return this.spr_u201C_ ? true : this.spr_u2031_ == sprvnha.spr_u2031_;
      }
   }

   @Override
   public boolean spr_u25A2__u06E9__uFEFF__u2014_/* $VF was: spr▢۩﻿— */() {
      if (this.spr_u2020_) {
         return false;
      }

      int i = this.spr_u00B6_[this.spr_u203C_].spr_u2022_;
      if (this.spr_u00B6_[this.spr_u203C_].spr_u2022_ == 0) {
         return false;
      }

      this.spr_u203C_ = i;
      this.spr_u201C_ = true;
      return true;
   }

   @Override
   public boolean spr_u215D__u06E9__uFEFF__u2014_/* $VF was: spr⅝۩﻿— */(int i) {
      return !this.spr_u201C_ ? false : this.spr_u250F__u21A0__uFEFF__u2014_/* $VF was: spr┏↠﻿— */(this.spr_u00B6_[this.spr_u203C_].spr_u00A9_, i);
   }

   @Override
   public String spr_u222E__u253B_/* $VF was: spr∮┻ */() {
      return this.spr_u00B6_[this.spr_u203C_].spr_u2122_;
   }

   @Override
   public String spr_u251F__uFE3C__uFEFF__u2014_/* $VF was: spr┟︼﻿— */(String s) {
      int i;
      if (this.spr_u201C_ && this.spr_u00B6_[this.spr_u203C_].spr_u203C_ == 1) {
         for (int j = i = this.spr_u00B6_[this.spr_u203C_].spr_u00A9_; j != 0; j = i = this.spr_u201D_[i].spr_u2020_) {
            if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u201D_[i].spr_u2031_, s)) {
               return this.spr_u201D_[i].spr_u201D_;
            }
         }
      }

      return sprraia.spr_u201D_;
   }

   @Override
   public void spr_u252B__u06E9__uFEFF__u2014_/* $VF was: spr┫۩﻿— */() {
      this.spr_u201C_ = 0 != (this.spr_u203C_ = 1);
      this.spr_u2020_ = false;
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      String s;
      String s1;
      if (this.spr_u201C_) {
         s = this.spr_u00B6_[this.spr_u203C_].spr_u00A7_;
         s1 = this.spr_u00B6_[this.spr_u203C_].spr_u201C_;
      } else {
         if (!this.spr_u2020_) {
            return this.spr_u201D_[this.spr_u2031_].spr_u2031_;
         }

         s = this.spr_u00A9_[this.spr_u2026_].spr_u201D_;
         s1 = this.spr_u00A9_[this.spr_u2026_].spr_u2019_;
      }

      if (!"".equals(s)) {
         Object[] aobject = new Object[3];
         boolean flag = true;
         aobject[0] = s;
         aobject[1] = ':';
         aobject[2] = s1;
         return sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject);
      } else {
         return s1;
      }
   }

   @Override
   public spruiha spr_u3027__u252E_/* $VF was: spr〧┮ */() {
      return this.spr_u2019_;
   }

   @Override
   public boolean spr_u257B__u203B__uFEFF__u2014_/* $VF was: spr╻※﻿— */() {
      if (!this.spr_u201C_) {
         return false;
      }

      int i = this.spr_u00B6_[this.spr_u203C_].spr_u201D_;
      if (this.spr_u00B6_[this.spr_u203C_].spr_u201D_ == 0) {
         return false;
      }

      this.spr_u2026_ = i;
      this.spr_u2020_ = true;
      this.spr_u201C_ = false;
      return true;
   }

   @Override
   public boolean spr_u25A2__u253B_/* $VF was: spr▢┻ */() {
      return this.spr_u201C_ ? this.spr_u00B6_[this.spr_u203C_].spr_u201D_ != 0 : false;
   }

   @Override
   public int spr_u2579__u2018_/* $VF was: spr╹‘ */() {
      return this.spr_u2020_ ? this.spr_u00A9_[this.spr_u2026_].spr_u00B6_ : this.spr_u00B6_[this.spr_u203C_].spr_u2026_;
   }

   @Override
   public String spr_u258D__u250F_/* $VF was: spr▍┏ */() {
      if (this.spr_u201C_) {
         return this.spr_u00B6_[this.spr_u203C_].spr_u00A7_;
      } else {
         return this.spr_u2020_ ? this.spr_u00A9_[this.spr_u2026_].spr_u201D_ : sprraia.spr_u201D_;
      }
   }

   @Override
   public boolean spr_u322E__u20DE__u06E9__uFEFF__u2014_/* $VF was: spr㈮⃞۩﻿— */() {
      if (!this.spr_u201C_) {
         return false;
      }

      int i = this.spr_u00B6_[this.spr_u203C_].spr_u2021_;
      if (this.spr_u00B6_[this.spr_u203C_].spr_u2021_ == 0) {
         return false;
      }

      this.spr_u203C_ = i;
      return true;
   }

   @Override
   public boolean spr_u2242__u21A1__uFEFF__u2014_/* $VF was: spr≂↡﻿— */(sprzzga sprzzga) {
      sprvnha sprvnha = sprzzga instanceof sprvnha ? (sprvnha)sprzzga : null;
      if (sprvnha != null && sprvnha.spr_u2018_ == this.spr_u2018_) {
         if (sprvnha.spr_u203C_ == this.spr_u203C_) {
            return !sprvnha.spr_u201C_;
         }

         int i;
         for (int j = i = this.spr_u00B6_[sprvnha.spr_u203C_].spr_u00AE_; j != 0; j = i = this.spr_u00B6_[i].spr_u00AE_) {
            if (i == this.spr_u203C_) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   @Override
   public boolean spr_u224B__u2030_/* $VF was: spr≋‰ */() {
      return this.spr_u201C_ ? this.spr_u00B6_[this.spr_u203C_].spr_u2021_ != 0 : false;
   }

   public sprvnha(sprvnha sprvnha) {
      this(sprvnha.spr_u2018_, sprvnha.spr_u2019_, sprvnha.spr_u00B6_, sprvnha.spr_u00A9_, sprvnha.spr_u201D_, sprvnha.spr_u00AE_);
      this.spr_u201C_ = sprvnha.spr_u201C_;
      this.spr_u2020_ = sprvnha.spr_u2020_;
      this.spr_u203C_ = sprvnha.spr_u203C_;
      this.spr_u2026_ = sprvnha.spr_u2026_;
      this.spr_u2031_ = sprvnha.spr_u2031_;
   }

   @Override
   public boolean spr_u2530__u06E9__uFEFF__u2014_/* $VF was: spr┰۩﻿— */(sprzzga sprzzga) {
      sprvnha sprvnha = sprzzga instanceof sprvnha ? (sprvnha)sprzzga : null;
      if (sprvnha != null && sprvnha.spr_u2018_ == this.spr_u2018_) {
         this.spr_u203C_ = sprvnha.spr_u203C_;
         this.spr_u2026_ = sprvnha.spr_u2026_;
         this.spr_u2031_ = sprvnha.spr_u2031_;
         this.spr_u201C_ = sprvnha.spr_u201C_;
         this.spr_u2020_ = sprvnha.spr_u2020_;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean spr_u257E__u06E9__uFEFF__u2014_/* $VF was: spr╾۩﻿— */(String s) {
      int i = this.spr_u00B6_[this.spr_u203C_].spr_u00A9_;
      if (this.spr_u00B6_[this.spr_u203C_].spr_u00A9_ == 0) {
         return false;
      }

      for (int j = i; j != 0; j = i = this.spr_u201D_[i].spr_u2020_) {
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u201D_[i].spr_u2031_, s)) {
            this.spr_u2446__u21A1__uFEFF__u2014_/* $VF was: spr⑆↡﻿— */(i);
            return true;
         }
      }

      return false;
   }

   private /* synthetic */ int spr_u232D__u21A1__uFEFF__u2014_(String arg0, String arg1) {
        if (this.spr_u201C_) {
            sprvnha sprvnha2 = this;
            if (sprvnha2.spr_u00B6_[sprvnha2.spr_u203C_].spr_u203C_ == 1) {
                int n;
                sprvnha sprvnha3 = this;
                int n2 = n = sprvnha3.spr_u00B6_[sprvnha3.spr_u203C_].spr_u201D_;
                while (n2 != 0) {
                    if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_((String)this.spr_u00A9_[n].spr_u2019_, (String)arg0) && sprraia.spr_u25A5__u21C6__uFEFF__u2014_((String)this.spr_u00A9_[n].spr_u2018_, (String)arg1)) {
                        return n;
                    }
                    n2 = this.spr_u00A9_[n].spr_u2031_;
                }
            }
        }
        return 0;
    }

   private /* synthetic */ boolean spr_u250F__u21A0__uFEFF__u2014_(int arg0, int arg1) {
        if (arg0 == 0) {
            return false;
        }
        if (arg1 == 2 && this.spr_u201D_[arg0].spr_u2026_ != this.spr_u203C_) {
            return false;
        }
        if (arg1 != 0 && "http://www.w3.org/XML/1998/namespace".equals(this.spr_u201D_[arg0].spr_u201D_)) {
            return false;
        }
        if (arg0 != 0) {
            this.spr_u2446__u21A1__uFEFF__u2014_(arg0);
            return true;
        }
        return false;
    }

   private /* synthetic */ void spr_u2446__u21A1__uFEFF__u2014_(int arg0) {
        sprvnha sprvnha2 = this;
        sprvnha2.spr_u2020_ = false;
        sprvnha2.spr_u201C_ = false;
        this.spr_u2031_ = arg0;
    }
}
