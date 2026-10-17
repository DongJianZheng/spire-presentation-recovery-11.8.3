package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprswo extends spriro {
   public static final String spr_u232D_ = "hebr";
   public static final String spr_u222E_ = "SRB";
   private sprvrx spr_u232C_ = new sprvrx();
   public static final String spr_u224B_ = "SND";
   public static final String spr_uFE34_ = "guru";
   public static final String spr_u2042_ = "URD";
   public static final String spr_u2030_ = "ZHP";
   public static final String spr_uFE3C_ = "FAR";
   public static final String spr_u2023_ = "latn";
   public static final String spr_u2013_ = "armn";
   public static final String spr_uFEFF__u2014_ = "LTH";
   public static final String spr_u00AC_ = "IPPH";
   public static final String spr_uFE3B_ = "ZHS";
   public static final String spr_u203B_ = "MLY";
   public static final String spr_u00A7_ = "default";
   public static final String spr_u2046_ = "arab";
   public static final String spr_u2122_ = "JAN";
   public static final String spr_u2021_ = "cyrl";
   public static final String spr_u2022_ = "ZHT";
   public static final String spr_u00AE_ = "GSUB";
   public static final String spr_u00A9_ = "BOS";
   public static final String spr_u2019_ = "ROM";
   public static final String spr_u00B6_ = "kana";
   public static final String spr_u201C_ = "thai";
   public static final String spr_u2018_ = "gujr";
   public static final String spr_u2020_ = "KOR";
   public static final String spr_u2026_ = "deva";
   public static final String spr_u203C_ = "TRK";
   public static final String spr_u201D_ = "CHN";
   public static final String spr_u2031_ = "hani";

   @sprtea
   public void spr_u2536__u2525_/* $VF was: spr┶┥ */() {
   }

   @sprtea
   public void spr_u2506__u2525_/* $VF was: spr┆┥ */() {
   }

   @sprtea
   public void spr_u2501__u251E_/* $VF was: spr━┞ */(String s, String s1, sprivo sprivo) {
      if (!sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s) && sprivo != null) {
         sprdz sprdz;
         if ((sprdz = this.spr_u2018__u251E_/* $VF was: spr‘┞ */(s, s1)) != null && sprdz.size() > 0) {
            Iterator iterator;
            Iterator iterator1 = iterator = sprdz.iterator();

            while (iterator1.hasNext()) {
               sprbxo sprbxo = (sprbxo)iterator.next();
               iterator1 = iterator;
               this.spr_u232E__u2525_/* $VF was: spr⌮┥ */(sprbxo, sprivo);
            }
         }
      }
   }

   @Override
   public void spr_u2529__u2525_/* $VF was: spr┩┥ */(sprujo sprujo, long i) {
      String s = spruqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("6Y$HQl\u0014k\u0005\u007f\u0003oQ|\u0010x\u0018k\u0005c\u001ed\u0002");
      Object[] aobject = new Object[0];
      boolean flag = true;
      sprrzo.spr_u322C__u20DD__u251D_/* $VF was: spr㈬⃝┝ */(s, aobject);
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return "GSUB";
   }

   @sprtea
   public void spr_u258F__u2525_/* $VF was: spr▏┥ */() {
   }

   public sprdz spr_u06E9__u251E_/* $VF was: spr۩┞ */() {
      return this.spr_u232C_;
   }

   @Override
   public void spr_u2534__u2525_/* $VF was: spr┴┥ */(sprujo sprujo, long i, int j, int k, int[] aint, int l) {
      sprbxo sprbxo = new sprbxo(k, l);
      sproyo[] asproyo1 = new sproyo[aint.length];
      boolean flag = true;
      sproyo[] asproyo = asproyo1;
      int j1 = 0;
      sprbxo.spr_u215D__u2525_/* $VF was: spr⅝┥ */(asproyo);

      for (int i1 = 0; j1 < aint.length; j1 = i1) {
         sproyo sproyo = sprbxo.spr_u2525__u2525_/* $VF was: spr┥┥ */(j & 65535, sprujo, i + (aint[i1] & 65535));
         int k1 = i1;
         sproyo.spr_u2031_ = this;
         i1++;
         asproyo[k1] = sproyo;
      }

      this.spr_u06E9__u251E_/* $VF was: spr۩┞ */().spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprbxo);
   }

   private void spr_u232E__u2525_(com.spire.presentation.packages.sprbxo arg0, com.spire.presentation.packages.sprivo arg1) {
      com.spire.presentation.packages.sproyo[] recoveredValue0 = ((com.spire.presentation.packages.sprbxo)(arg0)).spr_u203B__u251E_();
      com.spire.presentation.packages.sproyo[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = recoveredValue0.length;
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= recoveredValue3) {
            return;
         } else {
            com.spire.presentation.packages.sproyo recoveredValue8 = recoveredValue1[recoveredValue5];
            com.spire.presentation.packages.sproyo recoveredValue9 = recoveredValue8;
            int recoveredValue10 = recoveredValue5 + (1);
            this.spr_u215C__u2525_((com.spire.presentation.packages.sproyo)(recoveredValue9), (com.spire.presentation.packages.sprivo)(arg1));
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue10);
            recoveredValue5 = recoveredValue11;
            recoveredValue6 = recoveredValue12;
            continue looprecoveredValue7;
         }
      }
   }

   private com.spire.presentation.packages.sprdz spr_u2018__u251E_(java.lang.String arg0, java.lang.String arg1) {
      com.spire.presentation.packages.sprdz recoveredValue0 = this.spr_u233E__u251E_((java.lang.String)(arg0), (java.lang.String)(arg1));
      com.spire.presentation.packages.sprdz recoveredValue1 = recoveredValue0;
      if (recoveredValue0 == null) {
         return (com.spire.presentation.packages.sprdz)(null);
      } else {
         int recoveredValue2 = ((com.spire.presentation.packages.sprdz)(recoveredValue1)).size();
         if (recoveredValue2 <= 0) {
            return (com.spire.presentation.packages.sprdz)(null);
         } else {
            com.spire.presentation.packages.sprvrx recoveredValue4 = new com.spire.presentation.packages.sprvrx();
            com.spire.presentation.packages.sprvrx recoveredValue5 = recoveredValue4;
            java.util.Iterator recoveredValue6 = ((java.lang.Iterable)(recoveredValue1)).iterator();
            java.util.Iterator recoveredValue7 = recoveredValue6;
            looprecoveredValue8: while (true) {
               boolean recoveredValue9 = ((java.util.Iterator)(recoveredValue7)).hasNext();
               if ((recoveredValue9 ? 1 : 0) == 0) {
                  return (com.spire.presentation.packages.sprdz)(recoveredValue5);
               } else {
                  java.lang.Object recoveredValue10 = ((java.util.Iterator)(recoveredValue7)).next();
                  com.spire.presentation.packages.sprxip recoveredValue11 = (com.spire.presentation.packages.sprxip)(recoveredValue10);
                  int[] recoveredValue12 = ((com.spire.presentation.packages.sprxip)(recoveredValue11)).spr_u25CD__u2525_();
                  int[] recoveredValue13 = recoveredValue12;
                  int recoveredValue14 = recoveredValue12.length;
                  int recoveredValue15 = recoveredValue14;
                  int recoveredValue16 = 0;
                  int recoveredValue17 = (int)(recoveredValue16);
                  int recoveredValue18 = (int)(0);
                  looprecoveredValue19: while (true) {
                     if (recoveredValue18 >= recoveredValue15) {
                        continue looprecoveredValue8;
                     } else {
                        int recoveredValue20 = recoveredValue13[recoveredValue17];
                        int recoveredValue21 = recoveredValue20;
                        com.spire.presentation.packages.sprdz recoveredValue22 = ((com.spire.presentation.packages.sprswo)(this)).spr_u06E9__u251E_();
                        int recoveredValue23 = recoveredValue17 + (1);
                        int recoveredValue24 = (recoveredValue21 & 65535);
                        java.lang.Object recoveredValue25 = ((com.spire.presentation.packages.sprdz)(recoveredValue22)).spr_u232C__u00A9_((int)(recoveredValue24));
                        ((com.spire.presentation.packages.sprdz)(recoveredValue5)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue25));
                        int recoveredValue26 = (int)(recoveredValue23);
                        int recoveredValue27 = (int)(recoveredValue23);
                        recoveredValue17 = recoveredValue26;
                        recoveredValue18 = recoveredValue27;
                        continue looprecoveredValue19;
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u215C__u2525_(com.spire.presentation.packages.sproyo arg0, com.spire.presentation.packages.sprivo arg1) {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.spruto);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         boolean recoveredValue1 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprgto);
         if ((recoveredValue1 ? 1 : 0) == 0) {
            boolean recoveredValue2 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.spriyo);
            if ((recoveredValue2 ? 1 : 0) == 0) {
               return;
            } else {
               com.spire.presentation.packages.spriyo recoveredValue3 = (com.spire.presentation.packages.spriyo)((java.lang.Object)(arg0));
               this.spr_u2593__u2525_((com.spire.presentation.packages.spriyo)(recoveredValue3), (com.spire.presentation.packages.sprivo)(arg1));
               return;
            }
         } else {
            com.spire.presentation.packages.sprgto recoveredValue4 = (com.spire.presentation.packages.sprgto)((java.lang.Object)(arg0));
            this.spr_u2508__u251E_((com.spire.presentation.packages.sprgto)(recoveredValue4), (com.spire.presentation.packages.sprivo)(arg1));
            return;
         }
      } else {
         com.spire.presentation.packages.spruto recoveredValue5 = (com.spire.presentation.packages.spruto)((java.lang.Object)(arg0));
         this.spr_u252A__u2525_((com.spire.presentation.packages.spruto)(recoveredValue5), (com.spire.presentation.packages.sprivo)(arg1));
         return;
      }
   }

   private void spr_u252A__u2525_(com.spire.presentation.packages.spruto arg0, com.spire.presentation.packages.sprivo arg1) {
      java.lang.String recoveredValue0 = "C\u001a~\u0014|\u0016C\u0006r\u0000d\u001ad\u0006d\u001a\u007f\u001dW\u001fi\u0003x\u00000?{ e\u0011D\u0012r\u001fu'!5}\u0007!";
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprjdda.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      java.lang.Object[] recoveredValue2 = new java.lang.Object[0];
      com.spire.presentation.packages.sprrzo.spr_u322C__u20DD__u251D_((java.lang.String)(recoveredValue1), (java.lang.Object[])(recoveredValue2));
      return;
   }

   private void spr_u2508__u251E_(com.spire.presentation.packages.sprgto arg0, com.spire.presentation.packages.sprivo arg1) {
      com.spire.presentation.packages.sprzhp recoveredValue0 = ((com.spire.presentation.packages.sprgto)(arg0)).spr_u251C__u251E_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprivo)(arg1)).spr_u2520__u2507_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprzhp)(recoveredValue0)).spr_u2520__u2525_((int)(recoveredValue1));
      int recoveredValue3 = recoveredValue2;
      if (recoveredValue2 <= -1) {
         return;
      } else {
         com.spire.presentation.packages.sprtvp recoveredValue4 = ((com.spire.presentation.packages.sprivo)(arg1)).spr_u2586__u251C_();
         int[] recoveredValue5 = ((com.spire.presentation.packages.sprgto)(arg0)).spr_u2538__u2525_();
         int recoveredValue6 = recoveredValue5[recoveredValue3];
         int recoveredValue7 = (recoveredValue6 & 65535);
         ((com.spire.presentation.packages.sprtvp)(recoveredValue4)).spr_u2554__u00B6_((int)(recoveredValue7));
         return;
      }
   }

   private com.spire.presentation.packages.sprdz spr_u233E__u251E_(java.lang.String arg0, java.lang.String arg1) {
      int[] recoveredValue0 = this.spr_u3004__u2525_((java.lang.String)(arg0), (java.lang.String)(arg1));
      int[] recoveredValue1 = recoveredValue0;
      if (recoveredValue0 == null) {
         return (com.spire.presentation.packages.sprdz)(null);
      } else {
         int recoveredValue2 = recoveredValue1.length;
         if (recoveredValue2 <= 0) {
            return (com.spire.presentation.packages.sprdz)(null);
         } else {
            com.spire.presentation.packages.sprvrx recoveredValue4 = new com.spire.presentation.packages.sprvrx();
            com.spire.presentation.packages.sprvrx recoveredValue5 = recoveredValue4;
            int[] recoveredValue6 = recoveredValue1;
            int recoveredValue7 = recoveredValue1.length;
            int recoveredValue8 = recoveredValue7;
            int recoveredValue9 = 0;
            int recoveredValue10 = (int)(recoveredValue9);
            int recoveredValue11 = (int)(0);
            looprecoveredValue12: while (true) {
               if (recoveredValue11 >= recoveredValue8) {
                  return (com.spire.presentation.packages.sprdz)(recoveredValue5);
               } else {
                  int recoveredValue13 = recoveredValue6[recoveredValue10];
                  int recoveredValue14 = recoveredValue13;
                  com.spire.presentation.packages.sprcep recoveredValue15 = ((com.spire.presentation.packages.sprswo)(this)).spr_u253D__u2525_();
                  com.spire.presentation.packages.sprxip[] recoveredValue16 = ((com.spire.presentation.packages.sprcep)(recoveredValue15)).spr_u2031_;
                  int recoveredValue17 = (recoveredValue14 & 65535);
                  int recoveredValue18 = recoveredValue10 + (1);
                  com.spire.presentation.packages.sprxip recoveredValue19 = recoveredValue16[recoveredValue17];
                  ((com.spire.presentation.packages.sprdz)(recoveredValue5)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue19));
                  int recoveredValue20 = (int)(recoveredValue18);
                  int recoveredValue21 = (int)(recoveredValue18);
                  recoveredValue10 = recoveredValue20;
                  recoveredValue11 = recoveredValue21;
                  continue looprecoveredValue12;
               }
            }
         }
      }
   }

   private void spr_u2593__u2525_(com.spire.presentation.packages.spriyo arg0, com.spire.presentation.packages.sprivo arg1) {
      com.spire.presentation.packages.sprtro[] recoveredValue0 = ((com.spire.presentation.packages.spriyo)(arg0)).spr_u2514__u251E_();
      com.spire.presentation.packages.sprtro[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = recoveredValue0.length;
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= recoveredValue3) {
            return;
         } else {
            com.spire.presentation.packages.sprtro recoveredValue8 = recoveredValue1[recoveredValue5];
            com.spire.presentation.packages.sprtro recoveredValue9 = recoveredValue8;
            com.spire.presentation.packages.sprdz recoveredValue10 = ((com.spire.presentation.packages.sprswo)(this)).spr_u06E9__u251E_();
            int recoveredValue11 = ((com.spire.presentation.packages.sprtro)(recoveredValue9)).spr_u2031_;
            int recoveredValue12 = (recoveredValue11 & 65535);
            java.lang.Object recoveredValue13 = ((com.spire.presentation.packages.sprdz)(recoveredValue10)).spr_u232C__u00A9_((int)(recoveredValue12));
            int recoveredValue14 = recoveredValue5 + (1);
            com.spire.presentation.packages.sprbxo recoveredValue15 = (com.spire.presentation.packages.sprbxo)((java.lang.Object)(recoveredValue13));
            this.spr_u232E__u2525_((com.spire.presentation.packages.sprbxo)(recoveredValue15), (com.spire.presentation.packages.sprivo)(arg1));
            int recoveredValue16 = (int)(recoveredValue14);
            int recoveredValue17 = (int)(recoveredValue14);
            recoveredValue5 = recoveredValue16;
            recoveredValue6 = recoveredValue17;
            continue looprecoveredValue7;
         }
      }
   }

   private int[] spr_u3004__u2525_(java.lang.String arg0, java.lang.String arg1) {
      long recoveredValue0 = com.spire.presentation.packages.sprrzo.spr_u2530__u251D_((java.lang.String)(arg0));
      long recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprkvo recoveredValue2 = ((com.spire.presentation.packages.sprswo)(this)).spr_u2102__u2525_();
      com.spire.presentation.packages.sprgzo recoveredValue3 = ((com.spire.presentation.packages.sprkvo)(recoveredValue2)).spr_u251D__u251E_((long)(recoveredValue1));
      com.spire.presentation.packages.sprgzo recoveredValue4 = recoveredValue3;
      if (recoveredValue3 == null) {
         return (int[])(null);
      } else {
         com.spire.presentation.packages.sprjyo recoveredValue5 = this.spr_u2440__u251E_((java.lang.String)(arg1), (com.spire.presentation.packages.sprgzo)(recoveredValue4));
         com.spire.presentation.packages.sprjyo recoveredValue6 = recoveredValue5;
         if (recoveredValue5 == null) {
            return (int[])(null);
         } else {
            int[] recoveredValue7 = ((com.spire.presentation.packages.sprjyo)(recoveredValue6)).spr_u2512__u2525_();
            return (int[])(recoveredValue7);
         }
      }
   }

   private com.spire.presentation.packages.sprjyo spr_u2440__u251E_(java.lang.String arg0, com.spire.presentation.packages.sprgzo arg1) {
      com.spire.presentation.packages.sprjyo recoveredValue0 = ((com.spire.presentation.packages.sprgzo)(arg1)).spr_u250C__u2525_();
      com.spire.presentation.packages.sprjyo recoveredValue1 = recoveredValue0;
      boolean recoveredValue2 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(arg0));
      if ((recoveredValue2 ? 1 : 0) != 0) {
         return (com.spire.presentation.packages.sprjyo)(recoveredValue1);
      } else {
         java.lang.String recoveredValue3 = "default";
         boolean recoveredValue4 = ((java.lang.String)(recoveredValue3)).equals((java.lang.Object)(arg0));
         if ((recoveredValue4 ? 1 : 0) != 0) {
            return (com.spire.presentation.packages.sprjyo)(recoveredValue1);
         } else {
            long recoveredValue5 = com.spire.presentation.packages.sprrzo.spr_u2530__u251D_((java.lang.String)(arg0));
            long recoveredValue6 = recoveredValue5;
            com.spire.presentation.packages.sprjyo[] recoveredValue7 = ((com.spire.presentation.packages.sprgzo)(arg1)).spr_u2515__u251E_();
            com.spire.presentation.packages.sprjyo[] recoveredValue8 = recoveredValue7;
            int recoveredValue9 = recoveredValue7.length;
            int recoveredValue10 = recoveredValue9;
            int recoveredValue11 = 0;
            com.spire.presentation.packages.sprjyo recoveredValue12 = (com.spire.presentation.packages.sprjyo)(recoveredValue1);
            int recoveredValue13 = (int)(recoveredValue11);
            int recoveredValue14 = (int)(0);
            looprecoveredValue15: while (true) {
               if (recoveredValue14 >= recoveredValue10) {
                  return (com.spire.presentation.packages.sprjyo)(recoveredValue12);
               } else {
                  com.spire.presentation.packages.sprjyo recoveredValue16 = recoveredValue8[recoveredValue13];
                  com.spire.presentation.packages.sprjyo recoveredValue17 = recoveredValue16;
                  long recoveredValue18 = ((com.spire.presentation.packages.sprjyo)(recoveredValue16)).spr_u2476__u2525_();
                  int recoveredValue19 = (recoveredValue18 > recoveredValue6 ? 1 : recoveredValue18 == recoveredValue6 ? 0 : -1);
                  if (recoveredValue19 != 0) {
                     int recoveredValue20 = recoveredValue13 + (1);
                     com.spire.presentation.packages.sprjyo recoveredValue21 = (com.spire.presentation.packages.sprjyo)(recoveredValue12);
                     int recoveredValue22 = (int)(recoveredValue20);
                     int recoveredValue23 = (int)(recoveredValue20);
                     recoveredValue12 = recoveredValue21;
                     recoveredValue13 = recoveredValue22;
                     recoveredValue14 = recoveredValue23;
                     continue looprecoveredValue15;
                  } else {
                     com.spire.presentation.packages.sprjyo recoveredValue24 = recoveredValue17;
                     int recoveredValue25 = recoveredValue13 + (1);
                     com.spire.presentation.packages.sprjyo recoveredValue26 = (com.spire.presentation.packages.sprjyo)(recoveredValue24);
                     int recoveredValue27 = (int)(recoveredValue25);
                     int recoveredValue28 = (int)(recoveredValue25);
                     recoveredValue12 = recoveredValue26;
                     recoveredValue13 = recoveredValue27;
                     recoveredValue14 = recoveredValue28;
                     continue looprecoveredValue15;
                  }
               }
            }
         }
      }
   }
}
