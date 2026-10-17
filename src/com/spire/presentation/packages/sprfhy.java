package com.spire.presentation.packages;

import com.spire.presentation.TriState;

@sprtea
public class sprfhy implements sprjha {
   public short spr_u2022_;
   public int[] spr_u00AE_;
   public short spr_u00A9_;
   private static final int spr_u2019_ = 65535;
   public int spr_u00B6_;
   public byte spr_u201C_;
   public int spr_u2018_ = 0;
   public int spr_u2020_;
   public int spr_u2026_ = 0;
   public sprsby spr_u203C_;
   public int spr_u201D_;
   public int spr_u2031_ = 65535;

   public void spr_u2594__u2586_/* $VF was: spr▔▆ */(sprney sprney) {
      if (sprney == null) {
         throw new NullPointerException(sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011&\u001d7&% ;\u0006&\u00157\f,\u000b"));
      }

      this.spr_u00B6_ = sprney.spr_u00B6_;
      this.spr_u00AE_ = sprney.spr_u00AE_;
      this.spr_u203C_ = sprney.spr_u203C_;
      this.spr_u2031_ = sprney.spr_u2031_;
      this.spr_u00A9_ = sprney.spr_u00A9_;
      this.spr_u2026_ = sprney.spr_u2026_;
      this.spr_u2018_ = sprney.spr_u2018_;
      this.spr_u2020_ = sprney.spr_u2020_;
      this.spr_u2022_ = sprney.spr_u2022_;
      this.spr_u201D_ = sprney.spr_u201D_;
   }

   @sprtea
   public boolean spr_u21A1__u2586_/* $VF was: spr↡▆ */(sprfhy sprfhy) {
      if (this.spr_u2018_ != sprfhy.spr_u2018_) {
         return false;
      } else if (this.spr_u2018_ == 0) {
         return true;
      } else if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(15360)) {
         return false;
      } else if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(65535) && this.spr_u2026_ != sprfhy.spr_u2026_) {
         return false;
      } else if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(65536) && this.spr_u2031_ != sprfhy.spr_u2031_) {
         return false;
      } else if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(2097152) && this.spr_u2020_ != sprfhy.spr_u2020_) {
         return false;
      } else if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(4194304) && this.spr_u00B6_ != sprfhy.spr_u00B6_) {
         return false;
      } else if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(8388608) && this.spr_u201D_ != sprfhy.spr_u201D_) {
         return false;
      } else if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(131072) && this.spr_u00A9_ != sprfhy.spr_u00A9_) {
         return false;
      } else if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(262144) && this.spr_u203C_.spr_u2579__u2588_/* $VF was: spr╹█ */() != sprfhy.spr_u203C_.spr_u2579__u2588_/* $VF was: spr╹█ */()) {
         return false;
      } else {
         return this.spr_u2581__u2586_/* $VF was: spr▁▆ */(524288) && this.spr_u2022_ != sprfhy.spr_u2022_
            ? false
            : !this.spr_u2581__u2586_/* $VF was: spr▁▆ */(1048576) || this.spr_u201C_ == sprfhy.spr_u201C_;
      }
   }

   public int spr_u252E__u2586_/* $VF was: spr┮▆ */(int i) {
      if (!this.spr_u2581__u2586_/* $VF was: spr▁▆ */(this.spr_u2447__u2586_/* $VF was: spr⑇▆ */(i))) {
         return TriState.NULL.getValue();
      } else {
         return (this.spr_u2026_ & i) != 0 ? TriState.TRUE.getValue() : TriState.FALSE.getValue();
      }
   }

   @sprtea
   public void spr_u2557__u2585_/* $VF was: spr╗▅ */(long i) {
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(this.spr_u2018_ == i);
   }

   public sprfhy() {
      this.spr_u2020_ = 65535;
      this.spr_u00B6_ = 65535;
      this.spr_u201D_ = 65535;
      this.spr_u00AE_ = new int[]{1, 2, 4, 16, 32, 128, 512};
   }

   public void spr_u2476__u2586_/* $VF was: spr⑶▆ */(int i, int j) {
      int k = this.spr_u2447__u2586_/* $VF was: spr⑇▆ */(i);
      if (j == TriState.NULL.getValue()) {
         this.spr_u2018_ = (this.spr_u2018_ | k) ^ k;
      } else {
         this.spr_u2018_ |= k;
         this.spr_u2026_ |= i;
         if (j == TriState.FALSE.getValue()) {
            this.spr_u2026_ ^= i;
         }
      }
   }

   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2018_);
      if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(15728639)) {
         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(65535)) {
            sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u2026_);
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(65536)) {
            sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u2031_);
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(2097152)) {
            sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u2020_);
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(4194304)) {
            sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u00B6_);
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(8388608)) {
            sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u201D_);
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(131072)) {
            sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */(this.spr_u00A9_);
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(262144)) {
            sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u203C_.spr_u2579__u2588_/* $VF was: spr╹█ */());
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(524288)) {
            sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */(this.spr_u2022_);
         }
      }

      if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(1048576)) {
         sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u201C_ & 0xFF);
      }
   }

   public void spr_u257B__u2586_/* $VF was: spr╻▆ */(sprfhy sprfhy) {
      if (sprfhy != null) {
         int a;
         if (((a = sprfhy.spr_u2018_ ^ sprfhy.spr_u2018_ & this.spr_u2018_) & 15695543) != 0) {
            if ((a & 65535) != 0) {
               this.spr_u2026_ = this.spr_u2026_ | sprfhy.spr_u2026_;
            }

            if ((a & 65536) != 0) {
               this.spr_u2031_ = sprfhy.spr_u2031_;
            }

            if ((a & 2097152) != 0) {
               this.spr_u2020_ = sprfhy.spr_u2020_;
            }

            if ((a & 4194304) != 0) {
               this.spr_u00B6_ = sprfhy.spr_u00B6_;
            }

            if ((a & 8388608) != 0) {
               this.spr_u201D_ = sprfhy.spr_u201D_;
            }

            if ((a & 131072) != 0) {
               this.spr_u00A9_ = sprfhy.spr_u00A9_;
            }

            if ((a & 262144) != 0) {
               this.spr_u203C_ = (sprsby)sprfhy.spr_u203C_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
            }

            if ((a & 524288) != 0) {
               this.spr_u2022_ = sprfhy.spr_u2022_;
            }
         }

         if ((a & 1048576) != 0) {
            this.spr_u201C_ = sprfhy.spr_u201C_;
         }

         this.spr_u2018_ = this.spr_u2018_ | sprfhy.spr_u2018_;
      }
   }

   public void spr_u2440__u2586_/* $VF was: spr⑀▆ */(sprfhy sprfhy) {
      if (sprfhy != null) {
         int a;
         if (((a = sprfhy.spr_u2018_ & this.spr_u2018_) & 15695543) != 0) {
            int i1;
            label74: {
               if ((a & 32439) != 0) {
                  if (this.spr_u2026_ == sprfhy.spr_u2026_) {
                     i1 = a;
                     this.spr_u2013__u2586_/* $VF was: spr–▆ */(32439, false);
                     break label74;
                  }

                  int ax;
                  for (int j1 = ax = 0; j1 < this.spr_u00AE_.length; j1 = ++ax) {
                     int axx = this.spr_u252E__u2586_/* $VF was: spr┮▆ */(this.spr_u00AE_[ax]);
                     int l = sprfhy.spr_u252E__u2586_/* $VF was: spr┮▆ */(this.spr_u00AE_[ax]);
                     if (axx != TriState.NULL.getValue() && axx == l) {
                        this.spr_u2476__u2586_/* $VF was: spr⑶▆ */(this.spr_u00AE_[ax], TriState.NULL.getValue());
                     }
                  }
               }

               i1 = a;
            }

            if ((i1 & 65536) != 0 && this.spr_u2031_ == sprfhy.spr_u2031_) {
               this.spr_u2013__u2586_/* $VF was: spr–▆ */(65536, false);
            }

            if ((a & 2097152) != 0 && this.spr_u2020_ == sprfhy.spr_u2020_) {
               this.spr_u2013__u2586_/* $VF was: spr–▆ */(2097152, false);
            }

            if ((a & 4194304) != 0 && this.spr_u00B6_ == sprfhy.spr_u00B6_) {
               this.spr_u2013__u2586_/* $VF was: spr–▆ */(4194304, false);
            }

            if ((a & 8388608) != 0 && this.spr_u201D_ == sprfhy.spr_u201D_) {
               this.spr_u2013__u2586_/* $VF was: spr–▆ */(8388608, false);
            }

            if ((a & 131072) != 0 && this.spr_u00A9_ == sprfhy.spr_u00A9_) {
               this.spr_u2013__u2586_/* $VF was: spr–▆ */(131072, false);
            }

            if ((a & 262144) != 0 && this.spr_u203C_.spr_u2579__u2588_/* $VF was: spr╹█ */() == sprfhy.spr_u203C_.spr_u2579__u2588_/* $VF was: spr╹█ */()) {
               this.spr_u2013__u2586_/* $VF was: spr–▆ */(262144, false);
            }

            if ((a & 524288) != 0 && this.spr_u2022_ == sprfhy.spr_u2022_) {
               this.spr_u2013__u2586_/* $VF was: spr–▆ */(524288, false);
            }
         }
      }
   }

   @Override
   public String toString() {
      StringBuilder a;
      StringBuilder stringbuilder1 = a = new StringBuilder();
      String s = sprxky.spr_u2156__u201C_/* $VF was: spr⅖“ */("/1LWBp|z51?it!5Ir=/j>l");
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = (long)this.spr_u2018_;
      aobject[1] = spreey.spr_u2243_/* $VF was: spr≃ */(this.spr_u2018_);
      sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(stringbuilder1, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(15695543)) {
         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(32439)) {
            s = sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */("cE\u0005\n-\u0011\u0010\u0011:\t&(\"\u0016(EcEyEs\u001d8Uy=>Ic\u001er\u0018");
            aobject = new Object[2];
            flag = true;
            aobject[0] = (long)this.spr_u2026_;
            aobject[1] = sprqzx.spr_u2243_/* $VF was: spr≃ */(this.spr_u2026_);
            sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
            if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(1)) {
               s = sprxky.spr_u2156__u201C_/* $VF was: spr⅖“ */("/1M~cu/1/1/+/j?l");
               aobject = new Object[1];
               flag = true;
               aobject[0] = this.spr_u252E__u2586_/* $VF was: spr┮▆ */(1) == TriState.TRUE.getValue();
               sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
            }

            if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(2)) {
               s = sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */("cE\n\u0011\"\t*\u0006cEc_c\u001es\u0018");
               aobject = new Object[1];
               flag = true;
               aobject[0] = this.spr_u252E__u2586_/* $VF was: spr┮▆ */(2) == TriState.TRUE.getValue();
               sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
            }

            if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(4)) {
               s = sprxky.spr_u2156__u201C_/* $VF was: spr⅖“ */("/1Z\u007fkt}}f\u007fj+/j?l");
               aobject = new Object[1];
               flag = true;
               aobject[0] = this.spr_u252E__u2586_/* $VF was: spr┮▆ */(4) == TriState.TRUE.getValue();
               sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
            }

            if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(16)) {
               s = sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */("cE\u0010\r\"\u0001,\u0012cEc_c\u001es\u0018");
               aobject = new Object[1];
               flag = true;
               aobject[0] = this.spr_u252E__u2586_/* $VF was: spr┮▆ */(16) == TriState.TRUE.getValue();
               sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
            }

            if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(32)) {
               s = sprxky.spr_u2156__u201C_/* $VF was: spr⅖“ */("/1Itgxae/1/+/j?l");
               aobject = new Object[1];
               flag = true;
               aobject[0] = this.spr_u252E__u2586_/* $VF was: spr┮▆ */(32) == TriState.TRUE.getValue();
               sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
            }

            if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(128)) {
               s = sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */("cE\b\u0010.\fcEcEc_c\u001es\u0018");
               aobject = new Object[1];
               flag = true;
               aobject[0] = this.spr_u252E__u2586_/* $VF was: spr┮▆ */(128) == TriState.TRUE.getValue();
               sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
            }

            if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(512)) {
               s = sprxky.spr_u2156__u201C_/* $VF was: spr⅖“ */("/1J|m~|b/1/+/j?l");
               aobject = new Object[1];
               flag = true;
               aobject[0] = this.spr_u252E__u2586_/* $VF was: spr┮▆ */(512) == TriState.TRUE.getValue();
               sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
            }

            if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(15360)) {
               s = sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */("cE\u00135z7\u0017EcEc_cU;\u001es_\u001b\u0018");
               aobject = new Object[1];
               flag = true;
               aobject[0] = (this.spr_u2026_ & 15360 & 4294967295L) >> 10;
               sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
            }
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(65536)) {
            s = sprxky.spr_u2156__u201C_/* $VF was: spr⅖“ */("/1I~ae]ti+/j?l");
            aobject = new Object[1];
            flag = true;
            aobject[0] = this.spr_u2031_;
            sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(2097152)) {
            s = sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ec*/\u0001\u0006\u0004\u0005\n-\u0011\u0011\u0000%_c\u001es\u0018");
            aobject = new Object[1];
            flag = true;
            aobject[0] = this.spr_u2020_;
            sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(4194304)) {
            s = sprxky.spr_u2156__u201C_/* $VF was: spr⅖“ */("/1N\u007f|xI~ae]ti+/j?l");
            aobject = new Object[1];
            flag = true;
            aobject[0] = this.spr_u00B6_;
            sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(8388608)) {
            s = sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */("cE\u0010\u001c.\u0007,\t\u0005\n-\u0011\u0011\u0000%_c\u001es\u0018");
            aobject = new Object[1];
            flag = true;
            aobject[0] = this.spr_u201D_;
            sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(131072)) {
            s = sprxky.spr_u2156__u201C_/* $VF was: spr⅖“ */("1/W`\u007f{Bfkj+/j?l");
            aobject = new Object[1];
            flag = true;
            aobject[0] = this.spr_u00A9_;
            sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(262144)) {
            s = sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */("cE\u0000\n/\n1_c\u001es\u0018");
            aobject = new Object[1];
            flag = true;
            aobject[0] = this.spr_u203C_;
            sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(524288)) {
            s = sprxky.spr_u2156__u201C_/* $VF was: spr⅖“ */("1/A`bfef~a+/j?l");
            aobject = new Object[1];
            flag = true;
            aobject[0] = this.spr_u2022_;
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }
      }

      if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(1048576)) {
         s = sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */("cE\u00135rU\u0011\u0010-,\u0007_c\u001es\u0018");
         aobject = new Object[1];
         flag = true;
         aobject[0] = this.spr_u201C_;
         sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      }

      return a.toString();
   }

   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u2018_ = (int)(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */() & 4294967295L);
      if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(15728639)) {
         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(65535)) {
            this.spr_u2026_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(65536)) {
            this.spr_u2031_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(2097152)) {
            this.spr_u2020_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(4194304)) {
            this.spr_u00B6_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(8388608)) {
            this.spr_u201D_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(131072)) {
            this.spr_u00A9_ = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(262144)) {
            this.spr_u203C_ = new sprsby(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(524288)) {
            this.spr_u2022_ = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
         }
      }

      if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(1048576)) {
         this.spr_u201C_ = (byte)(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */() & 4294967295L & 15L);
      }
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      int i = 4;
      if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(15728639)) {
         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(65535)) {
            i += 2;
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(65536)) {
            i += 2;
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(2097152)) {
            i += 2;
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(4194304)) {
            i += 2;
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(8388608)) {
            i += 2;
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(131072)) {
            i += 2;
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(262144)) {
            i += 4;
         }

         if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(524288)) {
            i += 2;
         }
      }

      if (this.spr_u2581__u2586_/* $VF was: spr▁▆ */(1048576)) {
         i += 4;
      }

      return i;
   }

   public void spr_u2013__u2586_/* $VF was: spr–▆ */(int i, boolean j) {
      this.spr_u2018_ |= i;
      if (!j) {
         this.spr_u2018_ ^= i;
      }
   }

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u2018_ == 0;
   }

   public void spr_u322E__u20DE__u253B_/* $VF was: spr㈮⃞┻ */(boolean i) {
      if (i) {
         this.spr_u2018_ = 0;
         this.spr_u203C_ = null;
      }
   }

   public boolean spr_u2581__u2586_/* $VF was: spr▁▆ */(int i) {
      return (this.spr_u2018_ & i) != 0;
   }

   private int spr_u2447__u2586_(int flag) {
      int a;
      if ((a = flag & 32439) == 0) {
         throw new IllegalStateException();
      } else {
         return a;
      }
   }
}
