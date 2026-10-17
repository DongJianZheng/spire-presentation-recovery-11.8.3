package com.spire.presentation.packages;

public final class sprrmg extends sprlog {
   @Override
   public short spr_u2524__u2247_/* $VF was: spr┤≇ */(int i) {
      int j = i & 4095;
      int k = i >>> 12;
      int l = (i & 2093056) >>> 9;
      int i1 = (i & 14680064) >>> 18;
      int j1 = i >>> 21;
      return (short)(j ^ k ^ l ^ i1 ^ j1);
   }

   @Override
   public void spr_u2440__u2328_/* $VF was: spr⑀⌨ */(int i, int[] aint, short[] ashort, short[] ashort1, int[] aint1) {
      int j3 = 1;
      aint1[0] = this.spr_u257F__u2247_/* $VF was: spr╿≇ */(ashort1[0]);

      for (int j = 1; j3 < i; j3 = j) {
         aint1[j + j - 1] = 0;
         int k3 = j + j;
         int l3 = this.spr_u257F__u2247_/* $VF was: spr╿≇ */(ashort1[j]);
         j++;
         aint1[k3] = l3;
      }

      int i1;
      for (int j1 = i1 = (i - 1) * 2; j1 >= i; j1 = i1) {
         int k = aint1[i1];

         int l;
         for (int k1 = l = 0; k1 < aint.length - 1; k1 = l) {
            int i2 = i1 - i + aint[l];
            int l2 = aint1[i1 - i + aint[l]] ^ k;
            l++;
            aint1[i2] = l2;
         }

         int j2 = i1 - i;
         int i3 = aint1[i1 - i] ^ k << 1;
         i1--;
         aint1[j2] = i3;
      }

      for (int l1 = i1 = 0; l1 < i; l1 = i1) {
         int k2 = i1;
         short short1 = this.spr_u2524__u2247_/* $VF was: spr┤≇ */(aint1[i1]);
         i1++;
         ashort[k2] = short1;
      }
   }

   @Override
   public short spr_u2444__u2328_/* $VF was: spr⑄⌨ */(short i, short j) {
      return this.spr_u3020__u2247_/* $VF was: spr〠≇ */(this.spr_u2529__u2328_/* $VF was: spr┩⌨ */((short)i), (short)j);
   }

   @Override
   public int spr_u257F__u2247_/* $VF was: spr╿≇ */(short i) {
      return sprxlh.spr_u215B__u2339_/* $VF was: spr⅛⌹ */(i);
   }

   @Override
   public short spr_u2540__u2247_/* $VF was: spr╀≇ */(short i) {
      int j = sprxlh.spr_u215B__u2339_/* $VF was: spr⅛⌹ */(i);
      return this.spr_u2524__u2247_/* $VF was: spr┤≇ */(j);
   }

   @Override
   public void spr_u2535__u2328_/* $VF was: spr┵⌨ */(int i, int[] aint, short[] ashort, short[] ashort1, short[] ashort2, int[] aint1) {
      int j4 = 1;
      aint1[0] = this.spr_u00A7__u2328_/* $VF was: spr§⌨ */(ashort1[0], ashort2[0]);

      for (int j = 1; j4 < i; j4 = j) {
         aint1[j + j - 1] = 0;
         short short1 = ashort1[j];
         short short2 = ashort2[j];

         int k;
         for (int k1 = k = 0; k1 < j; k1 = k) {
            int k4 = j + k;
            int l4 = aint1[j + k] ^ this.spr_u251F__u2328_/* $VF was: spr┟⌨ */(short1, ashort2[k], ashort1[k], short2);
            k++;
            aint1[k4] = l4;
         }

         int k2 = j + j;
         int k3 = this.spr_u00A7__u2328_/* $VF was: spr§⌨ */(short1, short2);
         j++;
         aint1[k2] = k3;
      }

      int l;
      for (int l1 = l = (i - 1) * 2; l1 >= i; l1 = l) {
         int i1 = aint1[l];

         int j1;
         for (int i2 = j1 = 0; i2 < aint.length - 1; i2 = j1) {
            int l2 = l - i + aint[j1];
            int l3 = aint1[l - i + aint[j1]] ^ i1;
            j1++;
            aint1[l2] = l3;
         }

         int i3 = l - i;
         int i4 = aint1[l - i] ^ i1 << 1;
         l--;
         aint1[i3] = i4;
      }

      for (int j2 = l = 0; j2 < i; j2 = l) {
         int j3 = l;
         short short3 = this.spr_u2524__u2247_/* $VF was: spr┤≇ */(aint1[l]);
         l++;
         ashort[j3] = short3;
      }
   }

   @Override
   public short spr_u3020__u2247_/* $VF was: spr〠≇ */(short i, short j) {
      short short1 = (short)i;
      short short2 = (short)j;
      int k = short1 * (short2 & 1);

      int l;
      for (int i1 = l = 1; i1 < 12; i1 = l) {
         int j1 = short2 & 1 << l;
         l++;
         k ^= short1 * j1;
      }

      return this.spr_u2524__u2247_/* $VF was: spr┤≇ */(k);
   }

   @Override
   public short spr_u2529__u2328_/* $VF was: spr┩⌨ */(short i) {
      short short3 = (short)i;
      short short1;
      short short2;
      return this.spr_u2540__u2247_/* $VF was: spr╀≇ */(
         this.spr_u3020__u2247_/* $VF was: spr〠≇ */(
            this.spr_u2540__u2247_/* $VF was: spr╀≇ */(
               this.spr_u3020__u2247_/* $VF was: spr〠≇ */(
                  this.spr_u2540__u2247_/* $VF was: spr╀≇ */(
                     this.spr_u2540__u2247_/* $VF was: spr╀≇ */(
                        this.spr_u3020__u2247_/* $VF was: spr〠≇ */(
                           this.spr_u2540__u2247_/* $VF was: spr╀≇ */(
                              this.spr_u2540__u2247_/* $VF was: spr╀≇ */(
                                 this.spr_u2540__u2247_/* $VF was: spr╀≇ */(
                                    this.spr_u2540__u2247_/* $VF was: spr╀≇ */(
                                       short2 = this.spr_u3020__u2247_/* $VF was: spr〠≇ */(
                                          this.spr_u2540__u2247_/* $VF was: spr╀≇ */(
                                             this.spr_u2540__u2247_/* $VF was: spr╀≇ */(
                                                short1 = this.spr_u3020__u2247_/* $VF was: spr〠≇ */(this.spr_u2540__u2247_/* $VF was: spr╀≇ */(short3), (short)i)
                                             )
                                          ),
                                          short1
                                       )
                                    )
                                 )
                              )
                           ),
                           short2
                        )
                     )
                  ),
                  short1
               )
            ),
            (short)i
         )
      );
   }

   @Override
   public int spr_u00A7__u2328_/* $VF was: spr§⌨ */(short i, short j) {
      short short1 = (short)i;
      short short2 = (short)j;
      int k = short1 * (short2 & 1);

      int l;
      for (int i1 = l = 1; i1 < 12; i1 = l) {
         int j1 = short2 & 1 << l;
         l++;
         k ^= short1 * j1;
      }

      return k;
   }

   private int spr_u251F__u2328_(short arg0, short arg1, short arg2, short arg3) {
      short recoveredValue0 = arg0;
      short recoveredValue1 = arg1;
      short recoveredValue2 = arg2;
      short recoveredValue3 = arg3;
      int recoveredValue4 = (recoveredValue1 & 1);
      int recoveredValue5 = (recoveredValue0 * recoveredValue4);
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = (recoveredValue3 & 1);
      int recoveredValue8 = (recoveredValue2 * recoveredValue7);
      int recoveredValue9 = recoveredValue8;
      int recoveredValue10 = 1;
      int recoveredValue11 = (int)(recoveredValue6);
      int recoveredValue12 = (int)(recoveredValue9);
      int recoveredValue13 = (int)(recoveredValue10);
      int recoveredValue14 = (int)(1);
      looprecoveredValue15: while (true) {
         if (recoveredValue14 >= 12) {
            int recoveredValue16 = (recoveredValue11 ^ recoveredValue12);
            return (int)(recoveredValue16);
         } else {
            int recoveredValue17 = (1 << recoveredValue13);
            int recoveredValue18 = (recoveredValue1 & recoveredValue17);
            int recoveredValue19 = (recoveredValue0 * recoveredValue18);
            int recoveredValue20 = (recoveredValue11 ^ recoveredValue19);
            int recoveredValue21 = recoveredValue20;
            int recoveredValue22 = (1 << recoveredValue13);
            int recoveredValue23 = (recoveredValue3 & recoveredValue22);
            int recoveredValue24 = recoveredValue13 + (1);
            int recoveredValue25 = (recoveredValue2 * recoveredValue23);
            int recoveredValue26 = (recoveredValue12 ^ recoveredValue25);
            int recoveredValue27 = recoveredValue26;
            int recoveredValue28 = (int)(recoveredValue21);
            int recoveredValue29 = (int)(recoveredValue27);
            int recoveredValue30 = (int)(recoveredValue24);
            int recoveredValue31 = (int)(recoveredValue24);
            recoveredValue11 = recoveredValue28;
            recoveredValue12 = recoveredValue29;
            recoveredValue13 = recoveredValue30;
            recoveredValue14 = recoveredValue31;
            continue looprecoveredValue15;
         }
      }
   }
}
