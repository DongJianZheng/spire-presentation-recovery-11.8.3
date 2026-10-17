package com.spire.presentation.packages;

import com.spire.presentation.TriState;

@sprtea
public class sprohy implements sprjha {
   public short spr_u2013_;
   public short spr_uFEFF__u2014_;
   public short spr_u00AC_;
   public boolean spr_uFE3B_;
   public int spr_u203B_;
   public short spr_u00A7_;
   public int spr_u2046_;
   public sprfey spr_u2122_;
   public short spr_u2021_;
   public sprsby spr_u2022_;
   public short spr_u00AE_;
   public sprigy spr_u00A9_;
   public int spr_u2019_;
   private int spr_u00B6_;
   public int[] spr_u201C_;
   public int spr_u2018_;
   public short spr_u2020_;
   public int spr_u2026_;
   public short spr_u203C_;
   private int spr_u201D_ = 0;
   public short spr_u2031_;

   public sprohy() {
      this.spr_u00B6_ = 0;
      this.spr_u2046_ = 65535;
      this.spr_u2018_ = 0;
      this.spr_u2026_ = 0;
      this.spr_u203B_ = 0;
      this.spr_u2019_ = 0;
      this.spr_u00AC_ = -1;
      this.spr_u2122_ = new sprfey();
      this.spr_u201C_ = new int[]{1, 2, 4, 8};
   }

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u201D_ == 0;
   }

   @sprtea
   public void spr_u322D__u20DF__u2585_/* $VF was: spr㈭⃟▅ */(long i) {
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(this.spr_u201D_ == i);
   }

   public void spr_u224B__u2586_/* $VF was: spr≋▆ */(boolean i) {
      if (!i) {
         this.spr_u2534__u2586_/* $VF was: spr┴▆ */(1082624, false);
      }
   }

   public void spr_u2534__u2586_/* $VF was: spr┴▆ */(int i, boolean j) {
      this.spr_u201D_ |= i;
      if (!j) {
         this.spr_u201D_ ^= i;
      }
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      int i = 4;
      if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(4193791)) {
         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(15)) {
            i += 2;
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(128)) {
            i += 2;
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(16)) {
            i += 2;
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(64)) {
            i += 2;
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(32)) {
            i += 4;
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(2048)) {
            i += 2;
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(4096)) {
            i += 2;
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(8192)) {
            i += 2;
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(16384)) {
            i += 2;
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(256)) {
            i += 2;
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(1024)) {
            i += 2;
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(32768)) {
            i += 2;
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(1048576)) {
            i += this.spr_u00A9_.spr_u252F__u2013_/* $VF was: spr┯– */();
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(65536)) {
            i += 2;
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(917504)) {
            i += 2;
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(2097152)) {
            i += 2;
         }
      }

      if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(58720256)) {
         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(8388608)) {
            i += 2;
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(33554432)) {
            i += 2;
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(16777216)) {
            i += this.spr_u2122_.spr_u2339_/* $VF was: spr⌹ */();
         }
      }

      return i;
   }

   public int spr_u2545__u2586_/* $VF was: spr╅▆ */(int i) {
      if (!this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(this.spr_u215E__u2585_/* $VF was: spr⅞▅ */(i))) {
         return TriState.NULL.getValue();
      } else {
         return (this.spr_u203B_ & i) != 0 ? TriState.TRUE.getValue() : TriState.FALSE.getValue();
      }
   }

   public void spr_u252A__u2586_/* $VF was: spr┪▆ */(sprohy sprohy) {
      if (sprohy != null) {
         int a;
         if (((a = sprohy.spr_u201D_ ^ sprohy.spr_u201D_ & this.spr_u201D_) & 4193791) != 0) {
            int ax;
            if ((a & 15) != 0) {
               for (int l = ax = 0; l < this.spr_u201C_.length; l = ++ax) {
                  int axx;
                  if (!this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(axx = this.spr_u257E__u2585_/* $VF was: spr╾▅ */(this.spr_u201C_[ax])) && sprohy.spr_u215C__u2585_/* $VF was: spr⅜▅ */(axx)) {
                     this.spr_u2534__u2586_/* $VF was: spr┴▆ */(axx, true);
                     this.spr_u2553__u2586_/* $VF was: spr╓▆ */(this.spr_u201C_[ax], sprohy.spr_u2589__u2586_/* $VF was: spr▉▆ */(this.spr_u201C_[ax]));
                  }
               }
            }

            if ((a & 128) != 0) {
               this.spr_u2031_ = sprohy.spr_u2031_;
            }

            if ((a & 16) != 0) {
               this.spr_u2046_ = sprohy.spr_u2046_;
            }

            if ((a & 64) != 0) {
               this.spr_u00A7_ = sprohy.spr_u00A7_;
            }

            if ((a & 32) != 0) {
               this.spr_u2022_ = sprohy.spr_u2022_;
            }

            if ((a & 2048) != 0) {
               this.spr_u2018_ = sprohy.spr_u2018_;
            }

            if ((a & 4096) != 0) {
               this.spr_u2013_ = sprohy.spr_u2013_;
            }

            if ((a & 8192) != 0) {
               this.spr_uFEFF__u2014_ = sprohy.spr_uFEFF__u2014_;
            }

            if ((a & 16384) != 0) {
               this.spr_u2021_ = sprohy.spr_u2021_;
            }

            if ((a & 256) != 0) {
               this.spr_u2020_ = sprohy.spr_u2020_;
            }

            if ((a & 1024) != 0) {
               this.spr_u203C_ = sprohy.spr_u203C_;
            }

            if ((a & 32768) != 0) {
               this.spr_u00AE_ = sprohy.spr_u00AE_;
            }

            if ((a & 1048576) != 0) {
               this.spr_u00A9_ = sprohy.spr_u00A9_;
            }

            if ((a & 65536) != 0) {
               this.spr_u2026_ = sprohy.spr_u2026_;
            }

            if ((a & 917504) != 0) {
               this.spr_u203B_ = sprohy.spr_u203B_;
            }

            if ((a & 2097152) != 0) {
               this.spr_u2019_ = sprohy.spr_u2019_;
            }
         }

         if ((a & 58720256) != 0) {
            if ((a & 8388608) != 0) {
               this.spr_u00AC_ = sprohy.spr_u00AC_;
            }

            if ((a & 33554432) != 0) {
               this.spr_uFE3B_ = sprohy.spr_uFE3B_;
            }

            if ((a & 16777216) != 0) {
               this.spr_u2122_ = sprohy.spr_u2122_;
            }
         }

         this.spr_u201D_ = this.spr_u201D_ | sprohy.spr_u201D_;
      }
   }

   public boolean spr_u2517__u2586_/* $VF was: spr┗▆ */() {
      return this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(1082624);
   }

   @sprtea
   public boolean spr_u2541__u2586_/* $VF was: spr╁▆ */(sprohy sprohy) {
      if (this.spr_u201D_ != sprohy.spr_u201D_) {
         return false;
      } else if (this.spr_u201D_ == 0) {
         return true;
      } else if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(15) && this.spr_u00B6_ != sprohy.spr_u00B6_) {
         return false;
      } else if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(128) && this.spr_u2031_ != sprohy.spr_u2031_) {
         return false;
      } else if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(16) && this.spr_u2046_ != sprohy.spr_u2046_) {
         return false;
      } else if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(64) && this.spr_u00A7_ != sprohy.spr_u00A7_) {
         return false;
      } else if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(32) && this.spr_u2022_.spr_u2579__u2588_/* $VF was: spr╹█ */() != sprohy.spr_u2022_.spr_u2579__u2588_/* $VF was: spr╹█ */()) {
         return false;
      } else if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(2048) && this.spr_u2018_ != sprohy.spr_u2018_) {
         return false;
      } else if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(4096) && this.spr_u2013_ != sprohy.spr_u2013_) {
         return false;
      } else if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(8192) && this.spr_uFEFF__u2014_ != sprohy.spr_uFEFF__u2014_) {
         return false;
      } else if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(16384) && this.spr_u2021_ != sprohy.spr_u2021_) {
         return false;
      } else if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(256) && this.spr_u2020_ != sprohy.spr_u2020_) {
         return false;
      } else if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(1024) && this.spr_u203C_ != sprohy.spr_u203C_) {
         return false;
      } else if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(32768) && this.spr_u00AE_ != sprohy.spr_u00AE_) {
         return false;
      } else if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(1048576) && !this.spr_u00A9_.spr_u25A4__u2585_/* $VF was: spr▤▅ */(sprohy.spr_u00A9_)) {
         return false;
      } else if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(65536) && this.spr_u2026_ != sprohy.spr_u2026_) {
         return false;
      } else if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(917504) && this.spr_u203B_ != sprohy.spr_u203B_) {
         return false;
      } else if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(2097152) && this.spr_u2019_ != sprohy.spr_u2019_) {
         return false;
      } else if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(8388608) && this.spr_u00AC_ != sprohy.spr_u00AC_) {
         return false;
      } else {
         return this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(33554432) && this.spr_uFE3B_ != sprohy.spr_uFE3B_
            ? false
            : !this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(16777216) || this.spr_u2122_.spr_u222D__u2586_/* $VF was: spr∭▆ */(sprohy.spr_u2122_);
      }
   }

   public void spr_u06E9__u2586_/* $VF was: spr۩▆ */(int i, int j) {
      int k = this.spr_u215E__u2585_/* $VF was: spr⅞▅ */(i);
      if (j == TriState.NULL.getValue()) {
         this.spr_u201D_ = (this.spr_u201D_ | k) ^ k;
      } else {
         this.spr_u201D_ |= k;
         this.spr_u203B_ |= i;
         if (j == TriState.FALSE.getValue()) {
            this.spr_u203B_ ^= i;
         }
      }
   }

   public int spr_u2589__u2586_/* $VF was: spr▉▆ */(int i) {
      if (!this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(this.spr_u257E__u2585_/* $VF was: spr╾▅ */(i))) {
         return TriState.NULL.getValue();
      } else {
         return (this.spr_u00B6_ & i) != 0 ? TriState.TRUE.getValue() : TriState.FALSE.getValue();
      }
   }

   public void spr_u2503__u2586_/* $VF was: spr┃▆ */(sprohy sprohy) {
      if (sprohy != null) {
         int a;
         if (((a = sprohy.spr_u201D_ & this.spr_u201D_) & 4193791) != 0) {
            int i1;
            label122: {
               if ((a & 15) != 0) {
                  if (this.spr_u00B6_ == sprohy.spr_u00B6_) {
                     i1 = a;
                     this.spr_u2534__u2586_/* $VF was: spr┴▆ */(15, false);
                     break label122;
                  }

                  int ax;
                  for (int j1 = ax = 0; j1 < this.spr_u201C_.length; j1 = ++ax) {
                     int axx = this.spr_u2589__u2586_/* $VF was: spr▉▆ */(this.spr_u201C_[ax]);
                     int l = sprohy.spr_u2589__u2586_/* $VF was: spr▉▆ */(this.spr_u201C_[ax]);
                     if (axx != TriState.NULL.getValue() && axx == l) {
                        this.spr_u2553__u2586_/* $VF was: spr╓▆ */(this.spr_u201C_[ax], TriState.NULL.getValue());
                     }
                  }
               }

               i1 = a;
            }

            if ((i1 & 128) != 0 && this.spr_u2031_ == sprohy.spr_u2031_) {
               this.spr_u2534__u2586_/* $VF was: spr┴▆ */(128, false);
            }

            if ((a & 16) != 0 && this.spr_u2046_ == sprohy.spr_u2046_) {
               this.spr_u2534__u2586_/* $VF was: spr┴▆ */(16, false);
            }

            if ((a & 64) != 0 && this.spr_u00A7_ == sprohy.spr_u00A7_) {
               this.spr_u2534__u2586_/* $VF was: spr┴▆ */(64, false);
            }

            if ((a & 32) != 0 && this.spr_u2022_ == sprohy.spr_u2022_) {
               this.spr_u2534__u2586_/* $VF was: spr┴▆ */(32, false);
            }

            if ((a & 2048) != 0 && this.spr_u2018_ == sprohy.spr_u2018_) {
               this.spr_u2534__u2586_/* $VF was: spr┴▆ */(2048, false);
            }

            if ((a & 4096) != 0 && this.spr_u2013_ == sprohy.spr_u2013_) {
               this.spr_u2534__u2586_/* $VF was: spr┴▆ */(4096, false);
            }

            if ((a & 8192) != 0 && this.spr_uFEFF__u2014_ == sprohy.spr_uFEFF__u2014_) {
               this.spr_u2534__u2586_/* $VF was: spr┴▆ */(8192, false);
            }

            if ((a & 16384) != 0 && this.spr_u2021_ == sprohy.spr_u2021_) {
               this.spr_u2534__u2586_/* $VF was: spr┴▆ */(16384, false);
            }

            if ((a & 256) != 0 && this.spr_u2020_ == sprohy.spr_u2020_) {
               this.spr_u2534__u2586_/* $VF was: spr┴▆ */(256, false);
            }

            if ((a & 1024) != 0 && this.spr_u203C_ == sprohy.spr_u203C_) {
               this.spr_u2534__u2586_/* $VF was: spr┴▆ */(1024, false);
            }

            if ((a & 32768) != 0 && this.spr_u00AE_ == sprohy.spr_u00AE_) {
               this.spr_u2534__u2586_/* $VF was: spr┴▆ */(32768, false);
            }

            if ((a & 1048576) != 0 && this.spr_u00A9_ == sprohy.spr_u00A9_) {
               this.spr_u2534__u2586_/* $VF was: spr┴▆ */(1048576, false);
            }

            if ((a & 65536) != 0 && this.spr_u2026_ == sprohy.spr_u2026_) {
               this.spr_u2534__u2586_/* $VF was: spr┴▆ */(65536, false);
            }

            if ((a & 917504) != 0 && this.spr_u203B_ == sprohy.spr_u203B_) {
               this.spr_u2534__u2586_/* $VF was: spr┴▆ */(917504, false);
            }

            if ((a & 2097152) != 0 && this.spr_u2019_ == sprohy.spr_u2019_) {
               this.spr_u2534__u2586_/* $VF was: spr┴▆ */(2097152, false);
            }
         }
      }
   }

   public void spr_u2553__u2586_/* $VF was: spr╓▆ */(int i, int j) {
      int k = this.spr_u257E__u2585_/* $VF was: spr╾▅ */(i);
      if (j == TriState.NULL.getValue()) {
         this.spr_u201D_ = (this.spr_u201D_ | k) ^ k;
      } else {
         this.spr_u201D_ |= k;
         this.spr_u00B6_ |= i;
         if (j == TriState.FALSE.getValue()) {
            this.spr_u00B6_ ^= i;
         }
      }
   }

   public void spr_u322E__u20DE__u253B_/* $VF was: spr㈮⃞┻ */(boolean i) {
      if (i) {
         this.spr_u201D_ = 0;
         this.spr_u2022_ = null;
         this.spr_u00A9_ = null;
         this.spr_u2122_ = null;
      }
   }

   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u201D_ = (int)(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */() & 4294967295L);
      if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(4193791)) {
         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(15)) {
            this.spr_u00B6_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(128)) {
            this.spr_u2031_ = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(16)) {
            this.spr_u2046_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(64)) {
            this.spr_u00A7_ = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(32)) {
            this.spr_u2022_ = new sprsby(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(2048)) {
            this.spr_u2018_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(4096)) {
            this.spr_u2013_ = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(8192)) {
            this.spr_uFEFF__u2014_ = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(16384)) {
            this.spr_u2021_ = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(256)) {
            this.spr_u2020_ = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(1024)) {
            this.spr_u203C_ = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(32768)) {
            this.spr_u00AE_ = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(1048576)) {
            this.spr_u00A9_ = new sprigy(sprujo);
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(65536)) {
            this.spr_u2026_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(917504)) {
            this.spr_u203B_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(2097152)) {
            this.spr_u2019_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
         }
      }

      if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(58720256)) {
         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(8388608)) {
            this.spr_u00AC_ = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(33554432)) {
            this.spr_uFE3B_ = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */() != 0;
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(16777216)) {
            this.spr_u2122_.spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo);
         }
      }
   }

   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u201D_);
      if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(4193791)) {
         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(15)) {
            sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u00B6_);
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(128)) {
            sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */(this.spr_u2031_);
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(16)) {
            sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u2046_);
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(64)) {
            sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */(this.spr_u00A7_);
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(32)) {
            sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2022_.spr_u2579__u2588_/* $VF was: spr╹█ */());
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(2048)) {
            sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u2018_);
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(4096)) {
            sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */(this.spr_u2013_);
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(8192)) {
            sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */(this.spr_uFEFF__u2014_);
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(16384)) {
            sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */(this.spr_u2021_);
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(256)) {
            sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */(this.spr_u2020_);
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(1024)) {
            sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */(this.spr_u203C_);
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(32768)) {
            sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */(this.spr_u00AE_);
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(1048576)) {
            this.spr_u00A9_.spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja);
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(65536)) {
            sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u2026_);
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(917504)) {
            sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u203B_);
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(2097152)) {
            sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u2019_);
         }
      }

      if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(58720256)) {
         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(8388608)) {
            sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */(this.spr_u00AC_);
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(33554432)) {
            sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_uFE3B_ ? 1 : 0);
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(16777216)) {
            this.spr_u2122_.spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja);
         }
      }
   }

   @Override
   public String toString() {
      StringBuilder a;
      StringBuilder stringbuilder1 = a = new StringBuilder();
      String s = spruvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\u0007wajFTL\u001d\u0007\u0017_\\\u0017\u001d\u007fZ\u000b\u0007\\\u0016Z");
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = (long)this.spr_u201D_;
      aobject[1] = sprnay.spr_u2243_/* $VF was: spr≃ */(this.spr_u201D_);
      sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(stringbuilder1, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(4193791)) {
         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(15)) {
            s = sprhzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u001c]IsPzHyP~[l\u001c?\u001c%\u001c/Dd\f%db\u0010?G.A");
            aobject = new Object[2];
            flag = true;
            aobject[0] = this.spr_u00B6_;
            aobject[1] = sprrcy.spr_u2243_/* $VF was: spr≃ */(this.spr_u00B6_);
            sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
            if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(1)) {
               s = spruvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\u0007oFTeRKKBS\u0007\u0007\u0007\u0007\u0007\u001d\u0007\\\u0017Z");
               aobject = new Object[1];
               flag = true;
               aobject[0] = this.spr_u2589__u2586_/* $VF was: spr▉▆ */(1) == TriState.TRUE.getValue();
               sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
            }

            if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(2)) {
               s = sprhzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c?~jPsYkt~OYSqH?\u0006?G/A");
               aobject = new Object[1];
               flag = true;
               aobject[0] = this.spr_u2589__u2586_/* $VF was: spr▉▆ */(2) == TriState.TRUE.getValue();
               sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
            }

            if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(4)) {
               s = spruvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\u0007eRKKBSoFTdHKHU\u001d\u0007\\\u0017Z");
               aobject = new Object[1];
               flag = true;
               aobject[0] = this.spr_u2589__u2586_/* $VF was: spr▉▆ */(4) == TriState.TRUE.getValue();
               sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
            }

            if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(8)) {
               s = sprhzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c?~jPsYkt~OLUeY?\u0006?G/A");
               aobject = new Object[1];
               flag = true;
               aobject[0] = this.spr_u2589__u2586_/* $VF was: spr▉▆ */(8) == TriState.TRUE.getValue();
               sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
            }
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(128)) {
            s = spruvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\u0007eRKKBSdOFU\u001d\u0007\\\u0017Z");
            aobject = new Object[1];
            flag = true;
            aobject[0] = this.spr_u2031_;
            sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(16)) {
            s = sprhzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u001c]IsPzHYSqHMYy\u0006?G/A");
            aobject = new Object[1];
            flag = true;
            aobject[0] = this.spr_u2046_;
            sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(64)) {
            s = spruvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\u0007eRKKBStN]B\u001d\u0007\\\u0017Z");
            aobject = new Object[1];
            flag = true;
            aobject[0] = this.spr_u00A7_;
            sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(32)) {
            s = sprhzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u001c]IsPzH\\SsSm\u0006?G/A");
            aobject = new Object[1];
            flag = true;
            aobject[0] = this.spr_u2022_;
            sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(2048)) {
            s = spruvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\u0007sB_SfKN@IJBIS\u001d\u0007\\\u0017Z");
            aobject = new Object[1];
            flag = true;
            aobject[0] = sprhux.spr_u2243_/* $VF was: spr≃ */(this.spr_u2018_);
            sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(4096)) {
            s = sprhzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u001cSUqYLL~_vRx\u0006?G/A");
            aobject = new Object[1];
            flag = true;
            aobject[0] = this.spr_u2013_;
            sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(8192)) {
            s = spruvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\u0007tWFDBeBAHUB\u001d\u0007\\\u0017Z");
            aobject = new Object[1];
            flag = true;
            aobject[0] = this.spr_uFEFF__u2014_;
            sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(16384)) {
            s = sprhzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c?oo]|Y^ZkYm\u0006?G/A");
            aobject = new Object[1];
            flag = true;
            aobject[0] = this.spr_u2021_;
            sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(256)) {
            s = spruvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\u0007kBASjFU@NI\u001d\u0007\\\u0017Z");
            aobject = new Object[1];
            flag = true;
            aobject[0] = this.spr_u2020_;
            sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(1024)) {
            s = sprhzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c?uqXzRk\u0006?G/A");
            aobject = new Object[1];
            flag = true;
            aobject[0] = this.spr_u203C_;
            sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(32768)) {
            s = spruvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\u0007cBAFRKSsFEtN]B\u001d\u0007\\\u0017Z");
            aobject = new Object[1];
            flag = true;
            aobject[0] = this.spr_u00AE_;
            sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(1048576)) {
            s = sprhzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c?h~^LHpLl\u0006?G/A");
            aobject = new Object[1];
            flag = true;
            aobject[0] = this.spr_u00A9_;
            sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(65536)) {
            s = spruvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\u0007aHISfKN@I\u001d\u0007\\\u0017Z");
            aobject = new Object[1];
            flag = true;
            aobject[0] = sprpvx.spr_u2243_/* $VF was: spr≃ */(this.spr_u2026_);
            sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(917504)) {
            s = sprhzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u001cHN~LyP~[l\u001c?\u001c%\u001c/Dd\f%db\u0010?G.A");
            aobject = new Object[2];
            flag = true;
            aobject[0] = this.spr_u203B_;
            aobject[1] = sprlyx.spr_u2243_/* $VF was: spr≃ */(this.spr_u203B_);
            sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
            if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(131072)) {
               s = spruvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\u0007dOFUpUFW\u001d\u0007\\\u0017Z");
               aobject = new Object[1];
               flag = true;
               aobject[0] = this.spr_u2545__u2586_/* $VF was: spr╅▆ */(1) == TriState.TRUE.getValue();
               sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
            }

            if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(262144)) {
               s = sprhzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c?kpN{km]o\u0006?G/A");
               aobject = new Object[1];
               flag = true;
               aobject[0] = this.spr_u2545__u2586_/* $VF was: spr╅▆ */(2) == TriState.TRUE.getValue();
               sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
            }

            if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(524288)) {
               s = spruvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\u0007hQBUAHP\u001d\u0007\\\u0017Z");
               aobject = new Object[1];
               flag = true;
               aobject[0] = this.spr_u2545__u2586_/* $VF was: spr╅▆ */(4) == TriState.TRUE.getValue();
               sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
            }
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(2097152)) {
            s = sprhzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u001cKYgH[UmY|HvSq\u0006?G/A");
            aobject = new Object[1];
            flag = true;
            aobject[0] = sprsey.spr_u2243_/* $VF was: spr≃ */(this.spr_u2019_);
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }
      }

      if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(58720256)) {
         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(8388608)) {
            s = spruvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\u0007eRKKBSeKNW\u001d\u0007\\\u0017Z");
            aobject = new Object[1];
            flag = true;
            aobject[0] = this.spr_u00AC_;
            sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(33554432)) {
            s = sprhzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u001c]IsPzHW]lo|TzQz\u0006?G/A");
            aobject = new Object[1];
            flag = true;
            aobject[0] = this.spr_uFE3B_;
            sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }

         if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(16777216)) {
            s = spruvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\u0007eRKKBStDOBJB\u001d\u0007\\\u0017Z");
            aobject = new Object[1];
            flag = true;
            aobject[0] = this.spr_u2122_;
            sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }
      }

      return a.toString();
   }

   public boolean spr_u215C__u2585_/* $VF was: spr⅜▅ */(int i) {
      return (this.spr_u201D_ & i) != 0;
   }

   private int spr_u257E__u2585_(int flag) {
      int a;
      if ((a = flag & 15) == 0) {
         throw new IllegalStateException();
      } else {
         return a;
      }
   }

   private int spr_u215E__u2585_(int flag) {
      int a;
      if ((a = (int)((long)flag << 17 & 4294967295L) & 917504) == 0) {
         throw new IllegalStateException();
      } else {
         return a;
      }
   }
}
