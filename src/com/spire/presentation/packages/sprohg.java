package com.spire.presentation.packages;

public final class sprohg extends sprlog {
   @Override
   public short spr_u2444__u2328_/* $VF was: spr⑄⌨ */(short i, short j) {
      short short2 = this.spr_u258B__u2247_/* $VF was: spr▋≇ */((short)i, (short)i);
      short short1;
      return this.spr_u258B__u2247_/* $VF was: spr▋≇ */(
         this.spr_u2523__u2327_/* $VF was: spr┣⌧ */(
            this.spr_u233E__u2328_/* $VF was: spr⌾⌨ */(
               this.spr_u2523__u2327_/* $VF was: spr┣⌧ */(this.spr_u233E__u2328_/* $VF was: spr⌾⌨ */(short1 = this.spr_u2523__u2327_/* $VF was: spr┣⌧ */(short2, short2)), short1)
            ),
            short1
         ),
         (short)j
      );
   }

   @Override
   public void spr_u2535__u2328_/* $VF was: spr┵⌨ */(int i, int[] aint, short[] ashort, short[] ashort1, short[] ashort2, int[] aint1) {
      int l3 = 1;
      aint1[0] = this.spr_u00A7__u2328_/* $VF was: spr§⌨ */(ashort1[0], ashort2[0]);

      for (int j = 1; l3 < i; l3 = j) {
         aint1[j + j - 1] = 0;
         short short1 = ashort1[j];
         short short2 = ashort2[j];

         int k;
         for (int k1 = k = 0; k1 < j; k1 = k) {
            int i4 = j + k;
            int j4 = aint1[j + k] ^ this.spr_u251F__u2328_/* $VF was: spr┟⌨ */(short1, ashort2[k], ashort1[k], short2);
            k++;
            aint1[i4] = j4;
         }

         int k2 = j + j;
         int j3 = this.spr_u00A7__u2328_/* $VF was: spr§⌨ */(short1, short2);
         j++;
         aint1[k2] = j3;
      }

      int l;
      for (int l1 = l = (i - 1) * 2; l1 >= i; l1 = --l) {
         int i1 = aint1[l];

         int j1;
         for (int i2 = j1 = 0; i2 < aint.length; i2 = j1) {
            int l2 = l - i + aint[j1];
            int k3 = aint1[l - i + aint[j1]] ^ i1;
            j1++;
            aint1[l2] = k3;
         }
      }

      for (int j2 = l = 0; j2 < i; j2 = l) {
         int i3 = l;
         short short3 = this.spr_u2524__u2247_/* $VF was: spr┤≇ */(aint1[l]);
         l++;
         ashort[i3] = short3;
      }
   }

   @Override
   public short spr_u2524__u2247_/* $VF was: spr┤≇ */(int i) {
      int j = i & 8191;
      int k;
      int l;
      int i1 = (l = (k = i >>> 13) << 4 ^ k << 3 ^ k << 1) >>> 13;
      int j1 = l & 8191;
      int k1 = i1 << 4 ^ i1 << 3 ^ i1 << 1;
      return (short)(j ^ k ^ i1 ^ j1 ^ k1);
   }

   @Override
   public int spr_u257F__u2247_/* $VF was: spr╿≇ */(short i) {
      return sprxlh.spr_u215B__u2339_/* $VF was: spr⅛⌹ */(i);
   }

   @Override
   public void spr_u2440__u2328_/* $VF was: spr⑀⌨ */(int i, int[] aint, short[] ashort, short[] ashort1, int[] aint1) {
      int l2 = 1;
      aint1[0] = this.spr_u257F__u2247_/* $VF was: spr╿≇ */(ashort1[0]);

      for (int j = 1; l2 < i; l2 = j) {
         aint1[j + j - 1] = 0;
         int i3 = j + j;
         int j3 = this.spr_u257F__u2247_/* $VF was: spr╿≇ */(ashort1[j]);
         j++;
         aint1[i3] = j3;
      }

      int i1;
      for (int j1 = i1 = (i - 1) * 2; j1 >= i; j1 = --i1) {
         int k = aint1[i1];

         int l;
         for (int k1 = l = 0; k1 < aint.length; k1 = l) {
            int i2 = i1 - i + aint[l];
            int k2 = aint1[i1 - i + aint[l]] ^ k;
            l++;
            aint1[i2] = k2;
         }
      }

      for (int l1 = i1 = 0; l1 < i; l1 = i1) {
         int j2 = i1;
         short short1 = this.spr_u2524__u2247_/* $VF was: spr┤≇ */(aint1[i1]);
         i1++;
         ashort[j2] = short1;
      }
   }

   @Override
   public short spr_u2540__u2247_/* $VF was: spr╀≇ */(short i) {
      int j = sprxlh.spr_u215B__u2339_/* $VF was: spr⅛⌹ */(i);
      return this.spr_u2524__u2247_/* $VF was: spr┤≇ */(j);
   }

   @Override
   public short spr_u3020__u2247_/* $VF was: spr〠≇ */(short i, short j) {
      short short1 = (short)i;
      short short2 = (short)j;
      int k = short1 * (short2 & 1);

      int l;
      for (int i1 = l = 1; i1 < 13; i1 = l) {
         int j1 = short2 & 1 << l;
         l++;
         k ^= short1 * j1;
      }

      return this.spr_u2524__u2247_/* $VF was: spr┤≇ */(k);
   }

   @Override
   public short spr_u2529__u2328_/* $VF was: spr┩⌨ */(short i) {
      return this.spr_u2444__u2328_/* $VF was: spr⑄⌨ */((short)i, (short)1);
   }

   @Override
   public int spr_u00A7__u2328_/* $VF was: spr§⌨ */(short i, short j) {
      short short1 = (short)i;
      short short2 = (short)j;
      int k = short1 * (short2 & 1);

      int l;
      for (int i1 = l = 1; i1 < 13; i1 = l) {
         int j1 = short2 & 1 << l;
         l++;
         k ^= short1 * j1;
      }

      return k;
   }

   private short spr_u233E__u2328_(short arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprxlh.spr_u215B__u2339_((int)(arg0));
      int recoveredValue1 = recoveredValue0;
      short recoveredValue2 = ((com.spire.presentation.packages.sprohg)(this)).spr_u2524__u2247_((int)(recoveredValue1));
      short recoveredValue3 = recoveredValue2;
      int recoveredValue4 = com.spire.presentation.packages.sprxlh.spr_u215B__u2339_((int)(recoveredValue2));
      short recoveredValue5 = ((com.spire.presentation.packages.sprohg)(this)).spr_u2524__u2247_((int)(recoveredValue4));
      return recoveredValue5;
   }

   private short spr_u2523__u2327_(short arg0, short arg1) {
      long recoveredValue0 = (long)(arg0);
      long recoveredValue1 = recoveredValue0;
      long recoveredValue2 = (long)(arg1);
      long recoveredValue3 = recoveredValue2;
      long recoveredValue4 = (recoveredValue2 << 18);
      long recoveredValue5 = (recoveredValue1 & 64L);
      long recoveredValue6 = (recoveredValue4 * recoveredValue5);
      long recoveredValue7 = recoveredValue6;
      long recoveredValue8 = (recoveredValue1 << 21);
      long recoveredValue9 = (recoveredValue1 ^ recoveredValue8);
      long recoveredValue10 = recoveredValue9;
      long recoveredValue11 = (recoveredValue3 << 0);
      long recoveredValue12 = (recoveredValue10 & 268435457L);
      long recoveredValue13 = (recoveredValue11 * recoveredValue12);
      long recoveredValue14 = (recoveredValue7 ^ recoveredValue13);
      long recoveredValue15 = recoveredValue14;
      long recoveredValue16 = (recoveredValue3 << 3);
      long recoveredValue17 = (recoveredValue10 & 536870914L);
      long recoveredValue18 = (recoveredValue16 * recoveredValue17);
      long recoveredValue19 = (recoveredValue14 ^ recoveredValue18);
      long recoveredValue20 = recoveredValue19;
      long recoveredValue21 = (recoveredValue3 << 6);
      long recoveredValue22 = (recoveredValue10 & 1073741828L);
      long recoveredValue23 = (recoveredValue21 * recoveredValue22);
      long recoveredValue24 = (recoveredValue19 ^ recoveredValue23);
      long recoveredValue25 = recoveredValue24;
      long recoveredValue26 = (recoveredValue3 << 9);
      long recoveredValue27 = (recoveredValue10 & 2147483656L);
      long recoveredValue28 = (recoveredValue26 * recoveredValue27);
      long recoveredValue29 = (recoveredValue24 ^ recoveredValue28);
      long recoveredValue30 = recoveredValue29;
      long recoveredValue31 = (recoveredValue3 << 12);
      long recoveredValue32 = (recoveredValue10 & 4294967312L);
      long recoveredValue33 = (recoveredValue31 * recoveredValue32);
      long recoveredValue34 = (recoveredValue29 ^ recoveredValue33);
      long recoveredValue35 = recoveredValue34;
      long recoveredValue36 = (recoveredValue3 << 15);
      long recoveredValue37 = (recoveredValue10 & 8589934624L);
      long recoveredValue38 = (recoveredValue36 * recoveredValue37);
      long recoveredValue39 = (recoveredValue34 ^ recoveredValue38);
      long recoveredValue40 = recoveredValue39;
      long recoveredValue41 = (recoveredValue39 & 2305834213120671744L);
      long recoveredValue42 = recoveredValue41;
      long recoveredValue43 = (recoveredValue42 >>> 18);
      long recoveredValue44 = (recoveredValue42 >>> 20);
      long recoveredValue45 = (recoveredValue43 ^ recoveredValue44);
      long recoveredValue46 = (recoveredValue42 >>> 24);
      long recoveredValue47 = (recoveredValue45 ^ recoveredValue46);
      long recoveredValue48 = (recoveredValue42 >>> 26);
      long recoveredValue49 = (recoveredValue47 ^ recoveredValue48);
      long recoveredValue50 = (recoveredValue40 ^ recoveredValue49);
      long recoveredValue51 = recoveredValue50;
      long recoveredValue52 = (recoveredValue50 & 8796025913344L);
      long recoveredValue53 = recoveredValue52;
      long recoveredValue54 = (recoveredValue53 >>> 18);
      long recoveredValue55 = (recoveredValue53 >>> 20);
      long recoveredValue56 = (recoveredValue54 ^ recoveredValue55);
      long recoveredValue57 = (recoveredValue53 >>> 24);
      long recoveredValue58 = (recoveredValue56 ^ recoveredValue57);
      long recoveredValue59 = (recoveredValue53 >>> 26);
      long recoveredValue60 = (recoveredValue58 ^ recoveredValue59);
      long recoveredValue61 = (recoveredValue51 ^ recoveredValue60);
      long recoveredValue62 = recoveredValue61;
      int recoveredValue63 = (int)(recoveredValue62);
      int recoveredValue64 = (recoveredValue63 & 67108863);
      short recoveredValue65 = ((com.spire.presentation.packages.sprohg)(this)).spr_u2524__u2247_((int)(recoveredValue64));
      return (short)(recoveredValue65);
   }

   private short spr_u258B__u2247_(short arg0, short arg1) {
      long recoveredValue0 = (long)(arg0);
      long recoveredValue1 = recoveredValue0;
      long recoveredValue2 = (long)(arg1);
      long recoveredValue3 = recoveredValue2;
      long recoveredValue4 = (recoveredValue2 << 6);
      long recoveredValue5 = (recoveredValue1 & 64L);
      long recoveredValue6 = (recoveredValue4 * recoveredValue5);
      long recoveredValue7 = recoveredValue6;
      long recoveredValue8 = (recoveredValue1 << 7);
      long recoveredValue9 = (recoveredValue1 ^ recoveredValue8);
      long recoveredValue10 = recoveredValue9;
      long recoveredValue11 = (recoveredValue3 << 0);
      long recoveredValue12 = (recoveredValue10 & 16385L);
      long recoveredValue13 = (recoveredValue11 * recoveredValue12);
      long recoveredValue14 = (recoveredValue7 ^ recoveredValue13);
      long recoveredValue15 = recoveredValue14;
      long recoveredValue16 = (recoveredValue3 << 1);
      long recoveredValue17 = (recoveredValue10 & 32770L);
      long recoveredValue18 = (recoveredValue16 * recoveredValue17);
      long recoveredValue19 = (recoveredValue14 ^ recoveredValue18);
      long recoveredValue20 = recoveredValue19;
      long recoveredValue21 = (recoveredValue3 << 2);
      long recoveredValue22 = (recoveredValue10 & 65540L);
      long recoveredValue23 = (recoveredValue21 * recoveredValue22);
      long recoveredValue24 = (recoveredValue19 ^ recoveredValue23);
      long recoveredValue25 = recoveredValue24;
      long recoveredValue26 = (recoveredValue3 << 3);
      long recoveredValue27 = (recoveredValue10 & 131080L);
      long recoveredValue28 = (recoveredValue26 * recoveredValue27);
      long recoveredValue29 = (recoveredValue24 ^ recoveredValue28);
      long recoveredValue30 = recoveredValue29;
      long recoveredValue31 = (recoveredValue3 << 4);
      long recoveredValue32 = (recoveredValue10 & 262160L);
      long recoveredValue33 = (recoveredValue31 * recoveredValue32);
      long recoveredValue34 = (recoveredValue29 ^ recoveredValue33);
      long recoveredValue35 = recoveredValue34;
      long recoveredValue36 = (recoveredValue3 << 5);
      long recoveredValue37 = (recoveredValue10 & 524320L);
      long recoveredValue38 = (recoveredValue36 * recoveredValue37);
      long recoveredValue39 = (recoveredValue34 ^ recoveredValue38);
      long recoveredValue40 = recoveredValue39;
      long recoveredValue41 = (recoveredValue39 & 137371844608L);
      long recoveredValue42 = recoveredValue41;
      long recoveredValue43 = (recoveredValue42 >>> 18);
      long recoveredValue44 = (recoveredValue42 >>> 20);
      long recoveredValue45 = (recoveredValue43 ^ recoveredValue44);
      long recoveredValue46 = (recoveredValue42 >>> 24);
      long recoveredValue47 = (recoveredValue45 ^ recoveredValue46);
      long recoveredValue48 = (recoveredValue42 >>> 26);
      long recoveredValue49 = (recoveredValue47 ^ recoveredValue48);
      long recoveredValue50 = (recoveredValue40 ^ recoveredValue49);
      long recoveredValue51 = recoveredValue50;
      int recoveredValue52 = (int)(recoveredValue51);
      int recoveredValue53 = (recoveredValue52 & 67108863);
      short recoveredValue54 = ((com.spire.presentation.packages.sprohg)(this)).spr_u2524__u2247_((int)(recoveredValue53));
      return (short)(recoveredValue54);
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
         if (recoveredValue14 >= 13) {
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
