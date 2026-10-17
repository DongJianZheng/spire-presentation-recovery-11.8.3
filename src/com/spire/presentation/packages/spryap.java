package com.spire.presentation.packages;

@sprtea
public abstract class spryap extends sprkqo {
   @sprtea
   public static final int spr_u203B_ = 0;
   public sprdsp spr_u00A7_;
   public static final int spr_u2046_ = 4;
   @sprtea
   public static final int spr_u2122_ = 1;
   @sprtea
   public static final int spr_u2021_ = 0;
   @sprtea
   public static final int spr_u2022_ = 1;
   @sprtea
   public static final int spr_u00AE_ = 3;
   @sprtea
   public static final int spr_u00A9_ = 1;
   @sprtea
   public static final int spr_u2019_ = 2;
   @sprtea
   public static final int spr_u00B6_ = 1033;
   @sprtea
   public static final int spr_u201C_ = 3;
   @sprtea
   public static final int spr_u2018_ = 25;
   @sprtea
   public static final int spr_u2020_ = 0;
   public static final int spr_u2026_ = 12;
   public int spr_u203C_;
   @sprtea
   public static final int spr_u201D_ = 10;
   @sprtea
   public static final int spr_u2031_ = 0;

   public abstract boolean spr_u2519__u251D_/* $VF was: spr┙┝ */();

   @sprtea
   public static spruxo[] spr_u250B__u251D_/* $VF was: spr┋┝ */(sprmzo sprmzo) {
      if ((sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535) != 0) {
         throw new IllegalStateException(
            sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */(" ,\u0010:\u0005'\u00166\u0010&U!\u0018#\u0005b\u0001#\u0017.\u0010b\u0003'\u00071\u001c-\u001bl")
         );
      } else {
         return spr_u00A9__u251D_/* $VF was: spr©┝ */(sprmzo, sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535);
      }
   }

   @sprtea
   @Override
   public void spr_u2590__u251C_/* $VF was: spr▐├ */(sprruo sprruo) {
      sprwpo[] asprwpo = this.spr_u2503__u251D_/* $VF was: spr┃┝ */();
      sprwvn sprwvn = new sprwvn();

      int i;
      for (int i1 = i = 0; i1 < asprwpo.length; i1 = i) {
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, asprwpo[i++].spr_u2500__u251D_/* $VF was: spr─┝ */());
      }

      sprruo.spr_u2501__u2517_/* $VF was: spr━┗ */(0);
      sprruo.spr_u2501__u2517_/* $VF was: spr━┗ */(asprwpo.length);
      i = 4 + 8 * asprwpo.length;

      int j;
      for (int k = j = 0; k < asprwpo.length; k = j) {
         sprruo.spr_u2501__u2517_/* $VF was: spr━┗ */(asprwpo[j].spr_u2542__u251D_/* $VF was: spr╂┝ */());
         sprruo.spr_u2501__u2517_/* $VF was: spr━┗ */(asprwpo[j].spr_u2545__u251D_/* $VF was: spr╅┝ */());
         sprruo.spr_u2121__u251A_/* $VF was: spr℡┚ */(i);
         byte[] abyte = (byte[])sprwvn.get(j);
         j++;
         i += abyte.length;
      }

      for (int l = j = 0; l < asprwpo.length; l = j) {
         Object object = sprwvn.get(j);
         j++;
         sprruo.spr_u2551__u2444_/* $VF was: spr║⑄ */((byte[])object);
      }
   }

   public spryap(sprdsp sprdsp, int i) {
      this.spr_u00A7_ = sprdsp;
      this.spr_u203C_ = i;
   }

   public void spr_u215F__u2524_/* $VF was: spr⅟┤ */(sprdsp sprdsp) {
      this.spr_u00A7_ = sprdsp;
   }

   public sprzwo spr_u2021__u2525_/* $VF was: spr‡┥ */(spryro spryro, sprxqo sprxqo, int i) {
      sprzwo sprzwox = new sprzwo();

      int j;
      for (int j1 = j = 0; j1 < i; j1 = j) {
         sprsqo sprsqo = spryro.spr_u2102__u251D_/* $VF was: sprℂ┝ */(j);
         sprivo sprivo;
         sprzwo sprzwox__local97_17 = sprzwox;
         if (sprxqo != null) {
            sprqzo sprqzo = sprxqo.spr_u25CF__u251C_/* $VF was: spr●├ */(j);
            sprivo = new sprivo(j, sprsqo.spr_u201D_, sprsqo.spr_u2031_, sprqzo.spr_u201D_, sprqzo.spr_u2031_);
         } else {
            sprivo = new sprivo(j, sprsqo.spr_u201D_, sprsqo.spr_u2031_, sprsqo.spr_u201D_, sprsqo.spr_u2031_);
         }

         j++;
         sprzwox__local97_17.spr_u258B__u251C_/* $VF was: spr▋├ */(sprivo);
      }

      sprzwox.spr_u257B__u251C_/* $VF was: spr╻├ */(sprzwox.spr_u2444__u2524_/* $VF was: spr⑄┤ */(0));
      sprzwox.spr_u257D__u2020_/* $VF was: spr╽† */(65535, 0);

      for (int i1 = j = 0; i1 < this.spr_u00A7_.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); i1 = j) {
         int k = this.spr_u00A7_.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(j);
         int l = (Integer)this.spr_u00A7_.spr_u253C__u250D_/* $VF was: spr┼┍ */(j);
         j++;
         sprzwox.spr_u257D__u2020_/* $VF was: spr╽† */(k, l);
      }

      return sprzwox;
   }

   public abstract sprwpo[] spr_u2503__u251D_/* $VF was: spr┃┝ */();

   public int[] spr_u2247__u251D_/* $VF was: spr≇┝ */() {
      return this.spr_u00A7_.spr_u257C__u00AC_/* $VF was: spr╼¬ */();
   }

   public boolean spr_u2042__u2525_/* $VF was: spr⁂┥ */(int i) {
      return this.spr_u00A7_.spr_u252B__u2529_/* $VF was: spr┫┩ */(i);
   }

   public static spryap spr_u2530__u251A_/* $VF was: spr┰┚ */(sprmzo sprmzo) {
      if ((sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535) != 0) {
         throw new IllegalStateException(
            sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */(" ,\u0010:\u0005'\u00166\u0010&U!\u0018#\u0005b\u0001#\u0017.\u0010b\u0003'\u00071\u001c-\u001bl")
         );
      } else {
         return spr_u3180__u2524_/* $VF was: sprㆀ┤ */(sprmzo, spr_u00A9__u251D_/* $VF was: spr©┝ */(sprmzo, sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535));
      }
   }

   private static spruxo[] spr_u00A9__u251D_(sprmzo arg0, int arg1) {
      long var2 = arg0.spr_u251A__u250B_().spr_u25A6_() - 4L;
      spruxo[] var10000 = new spruxo[arg1];
      boolean var10002 = true;
      spruxo[] var4 = var10000;

      int var5;
      for(int var14 = var5 = 0; var14 < arg1; var14 = var5) {
         int var6 = arg0.spr_u201C__u2514_() & '\uffff';
         int var7 = arg0.spr_u201C__u2514_() & '\uffff';
         int var8 = arg0.spr_u232C__u2503_();
         long var9 = arg0.spr_u251A__u250B_().spr_u25A6_();
         long var11 = var2 + (long)var8;
         arg0.spr_u251A__u250B_().spr_u25CF__u2501_(var11);
         int var13 = arg0.spr_u201C__u2514_() & '\uffff';
         arg0.spr_u251A__u250B_().spr_u25CF__u2501_(var9);
         int var10001 = var5;
         spruxo var15 = new spruxo(var6, var7, var13, var11);
         ++var5;
         var4[var10001] = var15;
      }

      return var4;
   }

   private static com.spire.presentation.packages.spryap spr_u3180__u2524_(com.spire.presentation.packages.sprmzo arg0, com.spire.presentation.packages.spruxo[] arg1) {
      com.spire.presentation.packages.spruxo recoveredValue0 = com.spire.presentation.packages.spryap.spr_u250F__u251D_((com.spire.presentation.packages.spruxo[])(arg1), (int)(3), (int)(10), (int)(12));
      com.spire.presentation.packages.spruxo recoveredValue1 = recoveredValue0;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprjqo recoveredValue2 = com.spire.presentation.packages.sprjqo.spr_u2583__u251D_((com.spire.presentation.packages.sprmzo)(arg0), (com.spire.presentation.packages.spruxo)(recoveredValue1));
         com.spire.presentation.packages.sprjqo recoveredValue3 = recoveredValue2;
         com.spire.presentation.packages.sprtvo recoveredValue7 = new com.spire.presentation.packages.sprtvo((com.spire.presentation.packages.sprdsp)((((com.spire.presentation.packages.sprjqo)(recoveredValue3)).spr_u3180__u251D_())), (int)((((com.spire.presentation.packages.sprjqo)(recoveredValue3)).spr_u2589__u2509_())));
         return (com.spire.presentation.packages.spryap)(recoveredValue7);
      }
      com.spire.presentation.packages.spruxo recoveredValue8 = com.spire.presentation.packages.spryap.spr_u250F__u251D_((com.spire.presentation.packages.spruxo[])(arg1), (int)(3), (int)(0), (int)(4));
      com.spire.presentation.packages.spruxo recoveredValue9 = recoveredValue8;
      if (!(recoveredValue8 == null)) {
         com.spire.presentation.packages.spruyo recoveredValue10 = com.spire.presentation.packages.spruyo.spr_u2583__u251D_((com.spire.presentation.packages.sprmzo)(arg0), (com.spire.presentation.packages.spruxo)(recoveredValue9));
         com.spire.presentation.packages.spruyo recoveredValue11 = recoveredValue10;
         com.spire.presentation.packages.sprpyo recoveredValue17 = new com.spire.presentation.packages.sprpyo((com.spire.presentation.packages.sprdsp)((((com.spire.presentation.packages.spruyo)(recoveredValue11)).spr_u3180__u251D_())), (int)((((com.spire.presentation.packages.spruyo)(recoveredValue11)).spr_u2589__u2509_())), (int)((((com.spire.presentation.packages.spruxo)(recoveredValue9)).spr_u2542__u251D_())), (int)((((com.spire.presentation.packages.spruxo)(recoveredValue9)).spr_u2545__u251D_())));
         return (com.spire.presentation.packages.spryap)(recoveredValue17);
      }
      com.spire.presentation.packages.spruxo recoveredValue18 = com.spire.presentation.packages.spryap.spr_u250F__u251D_((com.spire.presentation.packages.spruxo[])(arg1), (int)(3), (int)(1), (int)(4));
      com.spire.presentation.packages.spruxo recoveredValue19 = recoveredValue18;
      if (!(recoveredValue18 == null)) {
         com.spire.presentation.packages.spruyo recoveredValue20 = com.spire.presentation.packages.spruyo.spr_u2583__u251D_((com.spire.presentation.packages.sprmzo)(arg0), (com.spire.presentation.packages.spruxo)(recoveredValue19));
         com.spire.presentation.packages.spruyo recoveredValue21 = recoveredValue20;
         com.spire.presentation.packages.sprpyo recoveredValue27 = new com.spire.presentation.packages.sprpyo((com.spire.presentation.packages.sprdsp)((((com.spire.presentation.packages.spruyo)(recoveredValue21)).spr_u3180__u251D_())), (int)((((com.spire.presentation.packages.spruyo)(recoveredValue21)).spr_u2589__u2509_())), (int)((((com.spire.presentation.packages.spruxo)(recoveredValue19)).spr_u2542__u251D_())), (int)((((com.spire.presentation.packages.spruxo)(recoveredValue19)).spr_u2545__u251D_())));
         return (com.spire.presentation.packages.spryap)(recoveredValue27);
      }
      com.spire.presentation.packages.spruxo recoveredValue28 = com.spire.presentation.packages.spryap.spr_u251D__u251D_((com.spire.presentation.packages.spruxo[])(arg1), (int)(0), (int)(4));
      com.spire.presentation.packages.spruxo recoveredValue29 = recoveredValue28;
      if (!(recoveredValue28 == null)) {
         com.spire.presentation.packages.spruyo recoveredValue30 = com.spire.presentation.packages.spruyo.spr_u2583__u251D_((com.spire.presentation.packages.sprmzo)(arg0), (com.spire.presentation.packages.spruxo)(recoveredValue29));
         com.spire.presentation.packages.spruyo recoveredValue31 = recoveredValue30;
         com.spire.presentation.packages.sprpyo recoveredValue37 = new com.spire.presentation.packages.sprpyo((com.spire.presentation.packages.sprdsp)((((com.spire.presentation.packages.spruyo)(recoveredValue31)).spr_u3180__u251D_())), (int)((((com.spire.presentation.packages.spruyo)(recoveredValue31)).spr_u2589__u2509_())), (int)((((com.spire.presentation.packages.spruxo)(recoveredValue29)).spr_u2542__u251D_())), (int)((((com.spire.presentation.packages.spruxo)(recoveredValue29)).spr_u2545__u251D_())));
         return (com.spire.presentation.packages.spryap)(recoveredValue37);
      }
      java.lang.IllegalStateException recoveredValue41 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprprc.spr_u2156__u201C_((java.lang.String)(("Gtj{ka$sm{`5e5vpu`mgaq$vitt5a{gz`|jr$gavkg`;"))))));
      throw recoveredValue41;
   }

   private static com.spire.presentation.packages.spruxo spr_u251D__u251D_(com.spire.presentation.packages.spruxo[] arg0, int arg1, int arg2) {
      com.spire.presentation.packages.spruxo[] recoveredValue0 = arg0;
      int recoveredValue1 = arg0.length;
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 >= recoveredValue2) {
            return (com.spire.presentation.packages.spruxo)(null);
         } else {
            com.spire.presentation.packages.spruxo recoveredValue7 = recoveredValue0[recoveredValue4];
            com.spire.presentation.packages.spruxo recoveredValue8 = recoveredValue7;
            int recoveredValue9 = ((com.spire.presentation.packages.spruxo)(recoveredValue7)).spr_u2542__u251D_();
            if (recoveredValue9 != arg1) {
               int recoveredValue10 = recoveredValue4 + (1);
               int recoveredValue11 = (int)(recoveredValue10);
               int recoveredValue12 = (int)(recoveredValue10);
               recoveredValue4 = recoveredValue11;
               recoveredValue5 = recoveredValue12;
               continue looprecoveredValue6;
            } else {
               int recoveredValue13 = ((com.spire.presentation.packages.spruxo)(recoveredValue8)).spr_u2440__u00AC_();
               if (recoveredValue13 != arg2) {
                  int recoveredValue14 = recoveredValue4 + (1);
                  int recoveredValue15 = (int)(recoveredValue14);
                  int recoveredValue16 = (int)(recoveredValue14);
                  recoveredValue4 = recoveredValue15;
                  recoveredValue5 = recoveredValue16;
                  continue looprecoveredValue6;
               } else {
                  return (com.spire.presentation.packages.spruxo)(recoveredValue8);
               }
            }
         }
      }
   }

   private static com.spire.presentation.packages.spruxo spr_u250F__u251D_(com.spire.presentation.packages.spruxo[] arg0, int arg1, int arg2, int arg3) {
      com.spire.presentation.packages.spruxo[] recoveredValue0 = arg0;
      int recoveredValue1 = arg0.length;
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 >= recoveredValue2) {
            return (com.spire.presentation.packages.spruxo)(null);
         } else {
            com.spire.presentation.packages.spruxo recoveredValue7 = recoveredValue0[recoveredValue4];
            com.spire.presentation.packages.spruxo recoveredValue8 = recoveredValue7;
            int recoveredValue9 = ((com.spire.presentation.packages.spruxo)(recoveredValue7)).spr_u2542__u251D_();
            if (recoveredValue9 != arg1) {
               int recoveredValue10 = recoveredValue4 + (1);
               int recoveredValue11 = (int)(recoveredValue10);
               int recoveredValue12 = (int)(recoveredValue10);
               recoveredValue4 = recoveredValue11;
               recoveredValue5 = recoveredValue12;
               continue looprecoveredValue6;
            } else {
               int recoveredValue13 = ((com.spire.presentation.packages.spruxo)(recoveredValue8)).spr_u2545__u251D_();
               if (recoveredValue13 != arg2) {
                  int recoveredValue14 = recoveredValue4 + (1);
                  int recoveredValue15 = (int)(recoveredValue14);
                  int recoveredValue16 = (int)(recoveredValue14);
                  recoveredValue4 = recoveredValue15;
                  recoveredValue5 = recoveredValue16;
                  continue looprecoveredValue6;
               } else {
                  int recoveredValue17 = ((com.spire.presentation.packages.spruxo)(recoveredValue8)).spr_u2440__u00AC_();
                  if (recoveredValue17 != arg3) {
                     int recoveredValue18 = recoveredValue4 + (1);
                     int recoveredValue19 = (int)(recoveredValue18);
                     int recoveredValue20 = (int)(recoveredValue18);
                     recoveredValue4 = recoveredValue19;
                     recoveredValue5 = recoveredValue20;
                     continue looprecoveredValue6;
                  } else {
                     return (com.spire.presentation.packages.spruxo)(recoveredValue8);
                  }
               }
            }
         }
      }
   }
}
