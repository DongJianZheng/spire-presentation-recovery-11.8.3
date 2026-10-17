package com.spire.presentation.packages;

public class spreoy extends sprtwr {
   public byte[] spr_u2026_;
   public sprqjy spr_u203C_;
   public static final int spr_u201D_ = 4010;
   public sprcoy[] spr_u2031_ ;

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4010;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      if (this.spr_u203C_.spr_u2519__u2590_/* $VF was: spr┙▐ */(sprwvy.class) == null
         && this.spr_u203C_.spr_u2519__u2590_/* $VF was: spr┙▐ */(sprfdz.class) == null
         && this.spr_u203C_.spr_u2519__u2590_/* $VF was: spr┙▐ */(sprfez.class) == null
         && this.spr_u203C_.spr_u2519__u2590_/* $VF was: spr┙▐ */(sprnry.class) == null
         && this.spr_u203C_.spr_u2519__u2590_/* $VF was: spr┙▐ */(sprhdz.class) == null) {
         sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i, this.spr_u203C_.spr_u252B__u2590_/* $VF was: spr┫▐ */().length() + 1);
         sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 4, 1);
         sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, i + 8, (short)0);
         return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
      } else {
         sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i, this.spr_u203C_.spr_u252B__u2590_/* $VF was: spr┫▐ */().length());
         sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 4, 1);
         sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, i + 8, (short)0);
         sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 10, 1);
         sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 14, 0);
         return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
      }
   }

   public void spr_u2555__u258F_/* $VF was: spr╕▏ */() throws sprftaa {
      if (this.spr_u203C_ != null) {
         if (this.spr_u203C_.spr_u2031_ != null) {
            if (this.spr_u2031_ != null) {
               if (this.spr_u203C_.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() >= 1) {
                  if (this.spr_u2031_.length >= 1) {
                     int i = this.spr_u203C_.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */();
                     int j = 0;
                     int k = 0;
                     int l = -1;
                     int i1 = 0;
                     sprsqaa sprsqaa = null;

                     while (j < i) {
                        if (i1 < 1) {
                           i1 += this.spr_u2031_[++l].spr_u2026_;
                        }

                        int j1;
                        label47: {
                           String s = this.spr_u203C_
                              .spr_u2031_
                              .spr_u2534_/* $VF was: spr┴ */(j)
                              .spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */()
                              .spr_u2534_/* $VF was: spr┴ */(k)
                              .spr_u2531__u3180_/* $VF was: spr┱ㆀ */();
                           if (i1 > 0) {
                              if (i1 < s.length()) {
                                 sprsqaa sprsqaax = sprsqaa = new sprsqaa(
                                    this.spr_u203C_.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(j).spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().spr_u2534_/* $VF was: spr┴ */(k)
                                 );
                                 sprsqaa.spr_u2523__u3180_/* $VF was: spr┣ㆀ */(s.substring(0, 0 + i1));
                                 sprsqaa.spr_u222F__u322E__u20DE_/* $VF was: spr∯㈮⃞ */(this.spr_u2031_[l].spr_u2020_);
                                 sprsqaax.spr_u00AC__u322E__u20DE_/* $VF was: spr¬㈮⃞ */(this.spr_u2031_[l].spr_u201C_);
                                 this.spr_u203C_
                                    .spr_u2031_
                                    .spr_u2534_/* $VF was: spr┴ */(j)
                                    .spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */()
                                    .spr_u2534_/* $VF was: spr┴ */(k)
                                    .spr_u2523__u3180_/* $VF was: spr┣ㆀ */(s.substring(i1, i1 + (s.length() - i1)));
                                 this.spr_u203C_.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(j).spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().spr_u2339__u322E__u20DE_/* $VF was: spr⌹㈮⃞ */(k++, sprsqaa);
                                 i1 = 0;
                                 j1 = k;
                                 break label47;
                              }

                              sprsqaa = this.spr_u203C_.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(j).spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().spr_u2534_/* $VF was: spr┴ */(k);
                              sprsqaa.spr_u2013_ = this.spr_u2031_[l].spr_u2020_;
                              sprsqaa.spr_uFEFF__u2014_ = this.spr_u2031_[l].spr_u201C_;
                              String s1 = this.spr_u203C_
                                 .spr_u2031_
                                 .spr_u2534_/* $VF was: spr┴ */(j)
                                 .spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */()
                                 .spr_u2534_/* $VF was: spr┴ */(k)
                                 .spr_u2531__u3180_/* $VF was: spr┱ㆀ */();
                              k++;
                              i1 -= s1.length();
                           }

                           j1 = k;
                        }

                        if (j1 >= this.spr_u203C_.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(j).spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */()) {
                           j++;
                           k = 0;
                           i1--;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return this.spr_u203C_.spr_u2519__u2590_/* $VF was: spr┙▐ */(sprwvy.class) == null
            && this.spr_u203C_.spr_u2519__u2590_/* $VF was: spr┙▐ */(sprfdz.class) == null
            && this.spr_u203C_.spr_u2519__u2590_/* $VF was: spr┙▐ */(sprfez.class) == null
            && this.spr_u203C_.spr_u2519__u2590_/* $VF was: spr┙▐ */(sprnry.class) == null
            && this.spr_u203C_.spr_u2519__u2590_/* $VF was: spr┙▐ */(sprhdz.class) == null
         ? 10
         : 18;
   }

   

   

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      int k = i + j;
      sprwvn sprwvn = new sprwvn();

      while (i < k) {
         sprcoy a;
         sprcoy sprcoyx = a = new sprcoy();
         int k1 = i + 4;
         sprcoyx.spr_u2026_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i);
         int ax = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, k1);
         int j4 = ax & 1;
         i = k1 + 4;
         if (j4 != 0) {
            int k4 = i;
            i += 2;
            a.spr_u203C_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, k4);
         }

         if ((ax & 2) != 0) {
            int j3 = i;
            i += 2;
            a.spr_u2020_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, j3);
         }

         if ((ax & 4) != 0) {
            int k3 = i;
            i += 2;
            a.spr_u201C_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, k3);
         }

         if ((ax & 64) != 0) {
            int l3 = i;
            i += 2;
            a.spr_u201D_ = (byte)sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, l3);
         }

         if ((ax & 32) != 0) {
            int j2 = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i);
            i += 4;
            a.spr_u2018_ = (byte)(j2 & 15);
         }

         if ((ax & 512) != 0) {
            int k2 = i;
            i += 4;
            int axx = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, k2);
            if (axx > 0) {
               j4 = 0;
               long[] along1 = new long[axx];
               boolean flag1 = true;
               a.spr_u2031_ = along1;

               for (int axxx = 0; j4 < a.spr_u2031_.length; j4 = axxx) {
                  long[] along = a.spr_u2031_;
                  int l2 = axxx;
                  long i4 = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i);
                  axxx++;
                  i += 4;
                  along[l2] = i4;
               }
            }
         }

         if (i <= k) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, a);
         }
      }

      if (sprwvn.size() > 0) {
         Object[] aobject = sprwvn.toArray();
         sprcoy[] asprcoy = new sprcoy[aobject.length];
         boolean flag = true;
         this.spr_u2031_ = asprcoy;

         int l1;
         for (int i2 = l1 = 0; i2 < this.spr_u2031_.length; i2 = l1) {
            int i3 = l1;
            sprcoy sprcoyx = (sprcoy)aobject[l1];
            l1++;
            this.spr_u2031_[i3] = sprcoyx;
         }
      }
   }

   


   public spreoy(java.lang.Object arg0, int arg1, int arg2, int arg3, byte[] arg4, com.spire.presentation.packages.sprqjy arg5) {
      super();
      this.spr_u2031_ = null;
      ((com.spire.presentation.packages.sprtwr)(this)).spr_u2026_ = arg1;
      this.spr_u203C_ = arg5;
      ((com.spire.presentation.packages.sprtwr)(this)).spr_u2019_ = arg0;
      byte[] recoveredValue0 = new byte[arg3];
      this.spr_u2026_ = recoveredValue0;
      byte[] recoveredValue1 = ((com.spire.presentation.packages.spreoy)(this)).spr_u2026_;
      java.lang.System.arraycopy((java.lang.Object)(arg4), (int)(arg2), (java.lang.Object)(recoveredValue1), (int)(0), (int)(arg3));
      ((com.spire.presentation.packages.spreoy)(this)).spr_u00AC__u2544_((byte[])(arg4), (int)(arg2), (int)(arg3));
      return;
   }

   public spreoy() {
      super();
      this.spr_u2031_ = null;
      ((com.spire.presentation.packages.sprtwr)(this)).spr_u2026_ = 4010;
      return;
   }

   public spreoy(com.spire.presentation.packages.sprqjy arg0) {
      super();
      this.spr_u2031_ = null;
      ((com.spire.presentation.packages.sprtwr)(this)).spr_u2026_ = 4010;
      this.spr_u203C_ = arg0;
      com.spire.presentation.packages.sprnty recoveredValue0 = ((com.spire.presentation.packages.sprqjy)(arg0)).spr_u222F__u2026_();
      java.lang.Object recoveredValue1 = ((com.spire.presentation.packages.sprtwr)(recoveredValue0)).spr_u2019_;
      ((com.spire.presentation.packages.sprtwr)(this)).spr_u2019_ = recoveredValue1;
      return;
   }
}
