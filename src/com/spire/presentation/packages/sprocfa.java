package com.spire.presentation.packages;

public class sprocfa {
   private byte spr_u00AE_;
   private int spr_u00A9_;
   private long spr_u2019_;
   private int spr_u00B6_;
   private final sprvsea spr_u201C_;
   private int spr_u2018_ = 0;
   private int spr_u2020_;
   private int spr_u2026_;
   private long spr_u203C_;
   private final byte[] spr_u201D_;
   private byte[] spr_u2031_;

   public sprocfa(sprvsea sprvsea, long i) {
      this.spr_u201C_ = sprvsea;
      this.spr_u203C_ = i;
      this.spr_u201D_ = sprgvfa.spr_u2588__u2019__uFEFF__u2014_/* $VF was: spr█’﻿— */(i);
      this.spr_u00A9_ = sprvsea.spr_u2102__u00AC_/* $VF was: sprℂ¬ */(this.spr_u201D_);
      this.spr_u2019_ = sprvsea.spr_u25A6_/* $VF was: spr▦ */();
   }

   public int spr_u233E__u2019__uFEFF__u2014_/* $VF was: spr⌾’﻿— */(byte[] abyte, int i, int j) {
      j = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(j, abyte.length);
      int[] aint1 = new int[1];
      byte b2 = 1;
      aint1[0] = i;
      int[] aint = aint1;
      this.spr_u2031__u2018__uFEFF__u2014_/* $VF was: spr‱‘﻿— */(abyte, aint, j);
      i = aint1[0];
      if (this.spr_u2018_ == 0) {
         while (i < j && this.spr_u00A9_ > 0) {
            if (this.spr_u2026_ == this.spr_u00A9_) {
               this.spr_u2547__u2503_/* $VF was: spr╇┃ */();
            }

            byte b0;
            if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0 = this.spr_u201D_[this.spr_u2026_++], 6) > 127) {
               int k1 = 257 - spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6);
               if (this.spr_u2026_ == this.spr_u00A9_) {
                  this.spr_u2547__u2503_/* $VF was: spr╇┃ */();
               }

               byte b1 = this.spr_u201D_[this.spr_u2026_++];
               int l1 = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(k1, j - i);

               int i2;
               for (int l2 = i2 = 0; l2 < l1; l2 = i2) {
                  int j3 = i++;
                  i2++;
                  abyte[j3] = b1;
               }

               if ((k1 = k1 - l1) > 0) {
                  this.spr_u00AE_ = b1;
                  this.spr_u2020_ = k1;
                  this.spr_u2018_ = 2;
                  return i;
               }
            } else {
               int k = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) + 1;
               int l = 0;

               while (k > 0) {
                  if (this.spr_u2026_ == this.spr_u00A9_) {
                     this.spr_u2547__u2503_/* $VF was: spr╇┃ */();
                  }

                  int i1 = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(this.spr_u00A9_ - this.spr_u2026_, k), j - i);

                  int j1;
                  for (int j2 = j1 = 0; j2 < i1; j2 = j1) {
                     int k3 = i++;
                     b2 = this.spr_u201D_[this.spr_u2026_++];
                     j1++;
                     abyte[k3] = b2;
                  }

                  if ((k -= i1) > 0 && j == i) {
                     if (l == 0) {
                        byte[] abyte2 = new byte[k];
                        boolean flag = true;
                        this.spr_u2031_ = abyte2;
                        this.spr_u00B6_ = 0;
                        this.spr_u2018_ = 1;
                     }

                     i1 = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(this.spr_u00A9_ - this.spr_u2026_, k);

                     for (int k2 = j1 = l; k2 < i1 + l; k2 = j1) {
                        byte[] abyte1 = this.spr_u2031_;
                        int i3 = j1;
                        b2 = this.spr_u201D_[this.spr_u2026_++];
                        j1++;
                        abyte1[i3] = b2;
                     }

                     k -= i1;
                     l = j1;
                  }
               }
            }
         }
      }

      return i;
   }

   private void spr_u2547__u2503_() {
      this.spr_u203C_ -= (long)this.spr_u00A9_;
      long var1;
      if ((var1 = sprrgga.spr_u25A6__u2042__uFEFF__u2014_(this.spr_u203C_, sprvvja.spr_u2243__u2158_(this.spr_u201D_).spr_u2547__u2449__uFEFF__u2014_())) <= 0L) {
         throw new spreica(sprpgo.spr_u2156__u201C_("o~XQR\u007fM`XaN}OWEqXbI{R|\u00072izX2NfOw\\\u007f\u001dz\\a\u001d|R2P}Ow\u001dv\\f\\<\u001dBRaN{_~D2IzX2MsNaXv\u001dv\\f\\2Ta\u001dqR`OgMf\u0013"));
      } else {
         this.spr_u2026_ = 0;
         this.spr_u201C_.spr_u25CF__u2501_(this.spr_u2019_);
         this.spr_u00A9_ = this.spr_u201C_.spr_u2586__u00AC_(this.spr_u201D_, 0, spresca.spr_u232E__u2158_(var1, 11));
         this.spr_u2019_ += (long)this.spr_u00A9_;
         if ((long)this.spr_u00A9_ != var1) {
            throw new spreica(sprjto.spr_u2156__u201C_("@\u001fw0}\u001eb\u0001w\u0000a\u001c`6j\u0010w\u0003f\u001a}\u001d(S@\u0016s\u00172\u001a|\u0010}\u0001`\u0016q\u00072\u0011k\u0007w\u00002\u0010}\u0006|\u0007<SB\u0001}\u0011s\u0011~\n2\u0007z\u00162\u0017s\u0007sS{\u00002\u0010}\u0001`\u0006b\u0007<"));
         }
      }
   }

   private void spr_u2031__u2018__uFEFF__u2014_(byte[] arg0, int[] arg1, int arg2) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprocfa)(this)).spr_u2018_;
      if (recoveredValue0 != 1) {
         int recoveredValue1 = ((com.spire.presentation.packages.sprocfa)(this)).spr_u2018_;
         if (recoveredValue1 != 2) {
            return;
         } else {
            int recoveredValue2 = arg1[0];
            int recoveredValue3 = (arg2 - recoveredValue2);
            int recoveredValue4 = ((com.spire.presentation.packages.sprocfa)(this)).spr_u2020_;
            int recoveredValue5 = com.spire.presentation.packages.sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(recoveredValue3), (int)(recoveredValue4));
            int recoveredValue6 = recoveredValue5;
            int recoveredValue7 = 0;
            int recoveredValue8 = (int)(recoveredValue7);
            int recoveredValue9 = (int)(0);
            looprecoveredValue10: while (true) {
               if (recoveredValue9 >= recoveredValue6) {
                  int recoveredValue11 = ((com.spire.presentation.packages.sprocfa)(this)).spr_u2020_;
                  int recoveredValue12 = (recoveredValue11 - recoveredValue6);
                  ((com.spire.presentation.packages.sprocfa)(this)).spr_u2020_ = recoveredValue12;
                  int recoveredValue13 = ((com.spire.presentation.packages.sprocfa)(this)).spr_u2020_;
                  if (recoveredValue13 != 0) {
                     return;
                  } else {
                     ((com.spire.presentation.packages.sprocfa)(this)).spr_u2018_ = 0;
                     return;
                  }
               } else {
                  int recoveredValue14 = arg1[0];
                  int recoveredValue15 = (recoveredValue14 + 1);
                  arg1[0] = recoveredValue15;
                  byte recoveredValue16 = ((com.spire.presentation.packages.sprocfa)(this)).spr_u00AE_;
                  int recoveredValue17 = recoveredValue8 + (1);
                  arg0[recoveredValue14] = recoveredValue16;
                  int recoveredValue18 = (int)(recoveredValue17);
                  int recoveredValue19 = (int)(recoveredValue17);
                  recoveredValue8 = recoveredValue18;
                  recoveredValue9 = recoveredValue19;
                  continue looprecoveredValue10;
               }
            }
         }
      } else {
         int recoveredValue20 = arg1[0];
         int recoveredValue21 = (arg2 - recoveredValue20);
         byte[] recoveredValue22 = ((com.spire.presentation.packages.sprocfa)(this)).spr_u2031_;
         int recoveredValue23 = recoveredValue22.length;
         int recoveredValue24 = ((com.spire.presentation.packages.sprocfa)(this)).spr_u00B6_;
         int recoveredValue25 = (recoveredValue23 - recoveredValue24);
         int recoveredValue26 = com.spire.presentation.packages.sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(recoveredValue21), (int)(recoveredValue25));
         int recoveredValue27 = recoveredValue26;
         int recoveredValue28 = 0;
         int recoveredValue29 = (int)(recoveredValue28);
         int recoveredValue30 = (int)(0);
         looprecoveredValue31: while (true) {
            if (recoveredValue30 >= recoveredValue27) {
               byte[] recoveredValue32 = ((com.spire.presentation.packages.sprocfa)(this)).spr_u2031_;
               int recoveredValue33 = recoveredValue32.length;
               int recoveredValue34 = ((com.spire.presentation.packages.sprocfa)(this)).spr_u00B6_;
               int recoveredValue35 = (recoveredValue33 - recoveredValue34);
               int recoveredValue36 = recoveredValue35;
               if (recoveredValue35 != 0) {
                  return;
               } else {
                  ((com.spire.presentation.packages.sprocfa)(this)).spr_u2018_ = 0;
                  ((com.spire.presentation.packages.sprocfa)(this)).spr_u2031_ = null;
                  return;
               }
            } else {
               int recoveredValue37 = arg1[0];
               int recoveredValue38 = (recoveredValue37 + 1);
               arg1[0] = recoveredValue38;
               byte[] recoveredValue39 = ((com.spire.presentation.packages.sprocfa)(this)).spr_u2031_;
               int recoveredValue40 = ((com.spire.presentation.packages.sprocfa)(this)).spr_u00B6_;
               int recoveredValue41 = (recoveredValue40 + 1);
               ((com.spire.presentation.packages.sprocfa)(this)).spr_u00B6_ = recoveredValue41;
               byte recoveredValue42 = recoveredValue39[recoveredValue40];
               int recoveredValue43 = recoveredValue29 + (1);
               arg0[recoveredValue37] = recoveredValue42;
               int recoveredValue44 = (int)(recoveredValue43);
               int recoveredValue45 = (int)(recoveredValue43);
               recoveredValue29 = recoveredValue44;
               recoveredValue30 = recoveredValue45;
               continue looprecoveredValue31;
            }
         }
      }
   }
}
