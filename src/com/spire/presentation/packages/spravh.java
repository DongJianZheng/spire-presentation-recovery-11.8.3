package com.spire.presentation.packages;

import java.math.BigInteger;

public class spravh {
   private static final BigInteger spr_u00B6_ = sprck.spr_u2026_.negate();
   public static final sprmoh[] spr_u201C_;
   public static final byte[][] spr_u2018_;
   private static final BigInteger spr_u2020_ = sprck.spr_u2031_.negate();
   private static final BigInteger spr_u2026_ = sprck.spr_u2018_.negate();
   public static final byte[][] spr_u203C_;
   public static final sprmoh[] spr_u201D_;
   public static final byte spr_u2031_ = 4;

   public static BigInteger spr_u2530__u203C_/* $VF was: spr┰‼ */(byte i, int j) {
      if (j == 4) {
         return i == 1 ? BigInteger.valueOf(6L) : BigInteger.valueOf(10L);
      }

      BigInteger[] abiginteger = spr_u2156__u203C_/* $VF was: spr⅖‼ */((byte)i, j, false);
      BigInteger biginteger = sprck.spr_u2020_.setBit(j);
      BigInteger biginteger1 = abiginteger[1].modInverse(biginteger);
      return abiginteger[0].shiftLeft(1).multiply(biginteger1).mod(biginteger);
   }

   public static int spr_u00B6__u2030_/* $VF was: spr¶‰ */(BigInteger biginteger) {
      if (biginteger != null) {
         if (biginteger.equals(sprck.spr_u2026_)) {
            return 1;
         }

         if (biginteger.equals(sprck.spr_u203C_)) {
            return 2;
         }
      }

      throw new IllegalArgumentException(spryth.spr_u2156__u201C_/* $VF was: spr⅖“ */("t14Rsw}rh~n8<|ibh1~t<#<~n1("));
   }

   public static sprmoh spr_u2328__u233B_/* $VF was: spr⌨⌻ */(sprqsh sprqsh, BigInteger biginteger, byte i, byte j, byte k) {
      int l = sprqsh.spr_u2588_/* $VF was: spr█ */();
      BigInteger[] abiginteger = sprqsh.spr_u251B__u2031_/* $VF was: spr┛‱ */();
      BigInteger biginteger1;
      sprqsh sprqshx;
      if (j == 1) {
         biginteger1 = abiginteger[0].add(abiginteger[1]);
         sprqshx = sprqsh;
      } else {
         biginteger1 = abiginteger[0].subtract(abiginteger[1]);
         sprqshx = sprqsh;
      }

      BigInteger biginteger2;
      BigInteger biginteger5;
      if (sprqshx.spr_u2440__u2030_/* $VF was: spr⑀‰ */()) {
         biginteger2 = sprck.spr_u2031_.shiftLeft(l).add(sprck.spr_u2031_).subtract(sprqsh.spr_u252D__u2013_/* $VF was: spr┭– */().multiply(sprqsh.spr_u322D__u20DF__u203C_/* $VF was: spr㈭⃟‼ */()));
         biginteger5 = biginteger;
      } else {
         biginteger2 = spr_u2156__u203C_/* $VF was: spr⅖‼ */((byte)j, l, true)[1];
         biginteger5 = biginteger;
      }

      sprhuh sprhuhx = spr_u257C__u203B_/* $VF was: spr╼※ */(biginteger5, abiginteger[0], biginteger2, (byte)i, l, k);
      sprhuh sprhuhx__local64_14 = spr_u257C__u203B_/* $VF was: spr╼※ */(biginteger, abiginteger[1], biginteger2, (byte)i, l, k);
      sprmoh sprmoh = spr_u2543__u233B_/* $VF was: spr╃⌻ */(sprhuhx__local64_14, sprhuhx__local64_14, (byte)j);
      BigInteger biginteger3 = biginteger.subtract(biginteger1.multiply(sprmoh.spr_u201D_)).subtract(abiginteger[1].multiply(sprmoh.spr_u2031_).shiftLeft(1));
      BigInteger biginteger4 = abiginteger[1].multiply(sprmoh.spr_u201D_).subtract(abiginteger[0].multiply(sprmoh.spr_u2031_));
      return new sprmoh(biginteger3, biginteger4);
   }

      public static com.spire.presentation.packages.sprdrh spr_u252E__u233B_(com.spire.presentation.packages.sprdrh arg0, com.spire.presentation.packages.sprdrh arg1, byte[] arg2) {
      com.spire.presentation.packages.sprgxh recoveredValue0 = ((com.spire.presentation.packages.sprdrh)(arg0)).spr_u00AC__u203C_();
      com.spire.presentation.packages.spreuh recoveredValue1 = ((com.spire.presentation.packages.sprgxh)(recoveredValue0)).spr_u252D__u203C_();
      com.spire.presentation.packages.sprdrh recoveredValue2 = (com.spire.presentation.packages.sprdrh)((java.lang.Object)(recoveredValue1));
      com.spire.presentation.packages.sprdrh recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = arg2.length;
      int recoveredValue6 = (recoveredValue5 - 1);
      int recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprdrh recoveredValue8 = (com.spire.presentation.packages.sprdrh)(recoveredValue3);
      int recoveredValue9 = (int)(recoveredValue4);
      int recoveredValue10 = (int)(recoveredValue7);
      int recoveredValue11 = (int)(recoveredValue6);
      looprecoveredValue12: while (true) {
         if (recoveredValue11 < 0) {
            com.spire.presentation.packages.sprdrh recoveredValue18;
            joinrecoveredValue13: {
      if (recoveredValue9 <= 0) {
               recoveredValue18 = (com.spire.presentation.packages.sprdrh)(recoveredValue8);
               break joinrecoveredValue13;
            } else {
               com.spire.presentation.packages.sprdrh recoveredValue15 = ((com.spire.presentation.packages.sprdrh)(recoveredValue8)).spr_u2328__u233C_((int)(recoveredValue9));
               com.spire.presentation.packages.sprdrh recoveredValue16 = recoveredValue15;
               recoveredValue18 = (com.spire.presentation.packages.sprdrh)(recoveredValue16);
               break joinrecoveredValue13;
            }
            }
            return (com.spire.presentation.packages.sprdrh)(recoveredValue18);
         } else {
            int recoveredValue19 = recoveredValue9 + (1);
            byte recoveredValue20 = arg2[recoveredValue10];
            byte recoveredValue21 = recoveredValue20;
            com.spire.presentation.packages.sprdrh recoveredValue36;
            int recoveredValue37;
            joinrecoveredValue22: {
      if (recoveredValue20 == 0) {
               recoveredValue36 = (com.spire.presentation.packages.sprdrh)(recoveredValue8);
      recoveredValue37 = (int)(recoveredValue19);
               break joinrecoveredValue22;
            } else {
               com.spire.presentation.packages.sprdrh recoveredValue24 = ((com.spire.presentation.packages.sprdrh)(recoveredValue8)).spr_u2328__u233C_((int)(recoveredValue19));
               com.spire.presentation.packages.sprdrh recoveredValue25 = recoveredValue24;
               int recoveredValue26 = 0;
               com.spire.presentation.packages.sprdrh recoveredValue30;
               joinrecoveredValue27: {
         if (recoveredValue21 <= 0) {
                  recoveredValue30 = (com.spire.presentation.packages.sprdrh)(arg1);
                  break joinrecoveredValue27;
               } else {
                  recoveredValue30 = (com.spire.presentation.packages.sprdrh)(arg0);
                  break joinrecoveredValue27;
               }
               }
               com.spire.presentation.packages.sprdrh recoveredValue31 = recoveredValue30;
               com.spire.presentation.packages.spreuh recoveredValue32 = ((com.spire.presentation.packages.sprdrh)(recoveredValue25)).spr_u201C__u233C_((com.spire.presentation.packages.spreuh)(recoveredValue31));
               com.spire.presentation.packages.sprdrh recoveredValue33 = (com.spire.presentation.packages.sprdrh)((java.lang.Object)(recoveredValue32));
               com.spire.presentation.packages.sprdrh recoveredValue34 = recoveredValue33;
               recoveredValue36 = (com.spire.presentation.packages.sprdrh)(recoveredValue34);
      recoveredValue37 = (int)(recoveredValue26);
               break joinrecoveredValue22;
            }
            }
            int recoveredValue38 = recoveredValue10 + (-1);
            com.spire.presentation.packages.sprdrh recoveredValue39 = (com.spire.presentation.packages.sprdrh)(recoveredValue36);
            int recoveredValue40 = (int)(recoveredValue37);
            int recoveredValue41 = (int)(recoveredValue38);
            int recoveredValue42 = (int)(recoveredValue38);
            recoveredValue8 = recoveredValue39;
            recoveredValue9 = recoveredValue40;
            recoveredValue10 = recoveredValue41;
            recoveredValue11 = recoveredValue42;
            continue looprecoveredValue12;
         }
      }
   }


   public static byte[] spr_u2553__u233B_/* $VF was: spr╓⌻ */(byte i, sprmoh sprmoh) {
      if (i != 1 && i != -1) {
         throw new IllegalArgumentException(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nhGp\u0012n\u0013=\u0005xG,Gr\u0015=J,"));
      }

      int j;
      int k = (j = spr_u233A__u233B_/* $VF was: spr⌺⌻ */((byte)i, sprmoh).bitLength()) > 30 ? j + 4 : 34;
      byte[] abyte2 = new byte[k];
      boolean flag = true;
      byte[] abyte = abyte2;
      int l = 0;
      int i1 = 0;
      BigInteger biginteger = sprmoh.spr_u201D_;
      BigInteger biginteger1 = sprmoh.spr_u2031_;

      for (BigInteger biginteger4 = biginteger; !biginteger4.equals(sprck.spr_u2020_) || !biginteger1.equals(sprck.spr_u2020_); biginteger4 = biginteger) {
         BigInteger biginteger5;
         if (biginteger.testBit(0)) {
            abyte[l] = (byte)sprck.spr_u2026_.subtract(biginteger.subtract(biginteger1.shiftLeft(1)).mod(sprck.spr_u203C_)).intValue();
            int j1;
            if (abyte[l] == 1) {
               biginteger = biginteger.clearBit(0);
               j1 = l;
            } else {
               biginteger = biginteger.add(sprck.spr_u2031_);
               j1 = l;
            }

            i1 = j1;
            biginteger5 = biginteger;
         } else {
            abyte[l] = 0;
            biginteger5 = biginteger;
         }

         BigInteger biginteger2 = biginteger5;
         BigInteger biginteger3 = biginteger.shiftRight(1);
         BigInteger biginteger6;
         if (i == 1) {
            biginteger = biginteger1.add(biginteger3);
            biginteger6 = biginteger2;
         } else {
            biginteger = biginteger1.subtract(biginteger3);
            biginteger6 = biginteger2;
         }

         l++;
         biginteger1 = biginteger6.shiftRight(1).negate();
      }

      abyte2 = new byte[++i1];
      flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, 0, abyte1, 0, i1);
      return abyte1;
   }

   public static sprdrh spr_u246B__u233B_/* $VF was: spr⑫⌻ */(sprdrh sprdrh, sprmoh sprmoh) {
      sprqsh sprqsh = (sprqsh)sprdrh.spr_u00AC__u203C_/* $VF was: spr¬‼ */();
      sprdrh sprdrhx = (sprdrh)sprdrh.spr_u00AE__u2030_/* $VF was: spr®‰ */();
      byte[] abyte = spr_u2553__u233B_/* $VF was: spr╓⌻ */(spr_u250F__u233C_/* $VF was: spr┏⌼ */(sprqsh.spr_u2026__u00A9_/* $VF was: spr…© */()), sprmoh);
      return spr_u252E__u233B_/* $VF was: spr┮⌻ */(sprdrh, sprdrhx, abyte);
   }

   public static sprdrh[] spr_u00B6__u233C_/* $VF was: spr¶⌼ */(sprdrh sprdrh, byte i) {
      sprdrh sprdrhx = (sprdrh)sprdrh.spr_u00AE__u2030_/* $VF was: spr®‰ */();
      byte[][] abyte = i == 0 ? spr_u2018_ : spr_u203C_;
      sprdrh[] asprdrh1 = new sprdrh[abyte.length + 1 >>> 1];
      boolean flag = true;
      sprdrh[] asprdrh = asprdrh1;
      asprdrh[0] = sprdrh;
      int j = abyte.length;

      byte b0;
      for (byte b1 = b0 = 3; b1 < j; b1 = b0) {
         int k = b0 >>> 1;
         sprdrh sprdrhxx = spr_u252E__u233B_/* $VF was: spr┮⌻ */(sprdrh, sprdrhx, abyte[b0]);
         b0 += 2;
         asprdrh[k] = sprdrhxx;
      }

      sprdrh.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u2120__u233B_/* $VF was: spr℠⌻ */(asprdrh);
      return asprdrh;
   }

   public static byte spr_u2527__u233C_/* $VF was: spr┧⌼ */(int i) {
      return (byte)(i == 0 ? -1 : 1);
   }

      public static com.spire.presentation.packages.sprmoh spr_u2543__u233B_(com.spire.presentation.packages.sprhuh arg0, com.spire.presentation.packages.sprhuh arg1, byte arg2) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprhuh)(arg0)).spr_u25A8__u203C_();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprhuh)(arg1)).spr_u25A8__u203C_();
      if (!(recoveredValue2 == recoveredValue1)) {
         java.lang.IllegalArgumentException recoveredValue6 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spryth.spr_u2156__u201C_((java.lang.String)(("}}|~u}!<pru<}}|~u} <us1r~h1tpjt<b}|y1or}}y"))))));
         throw recoveredValue6;
      }
      if (arg2 == 1) {
         java.math.BigInteger recoveredValue7 = ((com.spire.presentation.packages.sprhuh)(arg0)).spr_u2153__u2021_();
         java.math.BigInteger recoveredValue8 = recoveredValue7;
         java.math.BigInteger recoveredValue9 = ((com.spire.presentation.packages.sprhuh)(arg1)).spr_u2153__u2021_();
         java.math.BigInteger recoveredValue10 = recoveredValue9;
         com.spire.presentation.packages.sprhuh recoveredValue11 = ((com.spire.presentation.packages.sprhuh)(arg0)).spr_u2539__u203C_((java.math.BigInteger)(recoveredValue8));
         com.spire.presentation.packages.sprhuh recoveredValue12 = recoveredValue11;
         com.spire.presentation.packages.sprhuh recoveredValue13 = ((com.spire.presentation.packages.sprhuh)(arg1)).spr_u2539__u203C_((java.math.BigInteger)(recoveredValue10));
         com.spire.presentation.packages.sprhuh recoveredValue14 = recoveredValue13;
         com.spire.presentation.packages.sprhuh recoveredValue15 = ((com.spire.presentation.packages.sprhuh)(recoveredValue12)).spr_u253E__u233B_((com.spire.presentation.packages.sprhuh)(recoveredValue12));
         com.spire.presentation.packages.sprhuh recoveredValue16 = recoveredValue15;
         com.spire.presentation.packages.sprhuh recoveredValue24;
         joinrecoveredValue17: {
   if (arg2 != 1) {
            com.spire.presentation.packages.sprhuh recoveredValue18 = ((com.spire.presentation.packages.sprhuh)(recoveredValue16)).spr_u21C7__u233C_((com.spire.presentation.packages.sprhuh)(recoveredValue14));
            com.spire.presentation.packages.sprhuh recoveredValue19 = recoveredValue18;
            recoveredValue24 = (com.spire.presentation.packages.sprhuh)(recoveredValue19);
            break joinrecoveredValue17;
         } else {
            com.spire.presentation.packages.sprhuh recoveredValue21 = ((com.spire.presentation.packages.sprhuh)(recoveredValue16)).spr_u253E__u233B_((com.spire.presentation.packages.sprhuh)(recoveredValue14));
            com.spire.presentation.packages.sprhuh recoveredValue22 = recoveredValue21;
            recoveredValue24 = (com.spire.presentation.packages.sprhuh)(recoveredValue22);
            break joinrecoveredValue17;
         }
         }
         com.spire.presentation.packages.sprhuh recoveredValue25 = ((com.spire.presentation.packages.sprhuh)(recoveredValue14)).spr_u253E__u233B_((com.spire.presentation.packages.sprhuh)(recoveredValue14));
         com.spire.presentation.packages.sprhuh recoveredValue26 = ((com.spire.presentation.packages.sprhuh)(recoveredValue25)).spr_u253E__u233B_((com.spire.presentation.packages.sprhuh)(recoveredValue14));
         com.spire.presentation.packages.sprhuh recoveredValue27 = recoveredValue26;
         com.spire.presentation.packages.sprhuh recoveredValue28 = ((com.spire.presentation.packages.sprhuh)(recoveredValue26)).spr_u253E__u233B_((com.spire.presentation.packages.sprhuh)(recoveredValue14));
         com.spire.presentation.packages.sprhuh recoveredValue29 = recoveredValue28;
         com.spire.presentation.packages.sprhuh recoveredValue41;
         com.spire.presentation.packages.sprhuh recoveredValue42;
         joinrecoveredValue30: {
   if (arg2 != 1) {
            com.spire.presentation.packages.sprhuh recoveredValue31 = ((com.spire.presentation.packages.sprhuh)(recoveredValue12)).spr_u253E__u233B_((com.spire.presentation.packages.sprhuh)(recoveredValue27));
            com.spire.presentation.packages.sprhuh recoveredValue32 = recoveredValue31;
            com.spire.presentation.packages.sprhuh recoveredValue33 = ((com.spire.presentation.packages.sprhuh)(recoveredValue12)).spr_u21C7__u233C_((com.spire.presentation.packages.sprhuh)(recoveredValue29));
            com.spire.presentation.packages.sprhuh recoveredValue34 = recoveredValue33;
            recoveredValue41 = (com.spire.presentation.packages.sprhuh)(recoveredValue32);
   recoveredValue42 = (com.spire.presentation.packages.sprhuh)(recoveredValue34);
            break joinrecoveredValue30;
         } else {
            com.spire.presentation.packages.sprhuh recoveredValue36 = ((com.spire.presentation.packages.sprhuh)(recoveredValue12)).spr_u21C7__u233C_((com.spire.presentation.packages.sprhuh)(recoveredValue27));
            com.spire.presentation.packages.sprhuh recoveredValue37 = recoveredValue36;
            com.spire.presentation.packages.sprhuh recoveredValue38 = ((com.spire.presentation.packages.sprhuh)(recoveredValue12)).spr_u253E__u233B_((com.spire.presentation.packages.sprhuh)(recoveredValue29));
            com.spire.presentation.packages.sprhuh recoveredValue39 = recoveredValue38;
            recoveredValue41 = (com.spire.presentation.packages.sprhuh)(recoveredValue37);
   recoveredValue42 = (com.spire.presentation.packages.sprhuh)(recoveredValue39);
            break joinrecoveredValue30;
         }
         }
         int recoveredValue43 = 0;
         int recoveredValue44 = 0;
         java.math.BigInteger recoveredValue45 = com.spire.presentation.packages.sprck.spr_u2031_;
         int recoveredValue46 = ((com.spire.presentation.packages.sprhuh)(recoveredValue24)).spr_u233E__u203C_((java.math.BigInteger)(recoveredValue45));
         int recoveredValue62;
         int recoveredValue63;
         joinrecoveredValue47: {
   if (recoveredValue46 < 0) {
            java.math.BigInteger recoveredValue48 = com.spire.presentation.packages.sprck.spr_u2026_;
            int recoveredValue49 = ((com.spire.presentation.packages.sprhuh)(recoveredValue42)).spr_u233E__u203C_((java.math.BigInteger)(recoveredValue48));
            int recoveredValue54;
            joinrecoveredValue50: {
      if (recoveredValue49 < 0) {
               recoveredValue54 = (int)(recoveredValue44);
               break joinrecoveredValue50;
            } else {
               byte recoveredValue52 = arg2;
               recoveredValue54 = (int)(recoveredValue52);
               break joinrecoveredValue50;
            }
            }
            recoveredValue62 = (int)(recoveredValue43);
   recoveredValue63 = (int)(recoveredValue54);
            break joinrecoveredValue47;
         } else {
            java.math.BigInteger recoveredValue56 = com.spire.presentation.packages.spravh.spr_u2020_;
            int recoveredValue57 = ((com.spire.presentation.packages.sprhuh)(recoveredValue41)).spr_u233E__u203C_((java.math.BigInteger)(recoveredValue56));
            if (recoveredValue57 >= 0) {
               int recoveredValue58 = 1;
               recoveredValue62 = (int)(recoveredValue58);
   recoveredValue63 = (int)(recoveredValue44);
               break joinrecoveredValue47;
            } else {
               byte recoveredValue60 = arg2;
               recoveredValue62 = (int)(recoveredValue43);
   recoveredValue63 = (int)(recoveredValue60);
               break joinrecoveredValue47;
            }
         }
         }
         java.math.BigInteger recoveredValue64 = com.spire.presentation.packages.spravh.spr_u2020_;
         int recoveredValue65 = ((com.spire.presentation.packages.sprhuh)(recoveredValue24)).spr_u233E__u203C_((java.math.BigInteger)(recoveredValue64));
         int recoveredValue85;
         int recoveredValue86;
         joinrecoveredValue66: {
   if (recoveredValue65 >= 0) {
            java.math.BigInteger recoveredValue67 = com.spire.presentation.packages.spravh.spr_u00B6_;
            int recoveredValue68 = ((com.spire.presentation.packages.sprhuh)(recoveredValue42)).spr_u233E__u203C_((java.math.BigInteger)(recoveredValue67));
            int recoveredValue75;
            joinrecoveredValue69: {
      if (recoveredValue68 >= 0) {
               recoveredValue75 = (int)(recoveredValue63);
               break joinrecoveredValue69;
            } else {
               int recoveredValue71 = -(arg2);
               byte recoveredValue72 = (byte)(recoveredValue71);
               byte recoveredValue73 = recoveredValue72;
               recoveredValue75 = (int)(recoveredValue73);
               break joinrecoveredValue69;
            }
            }
            recoveredValue85 = (int)(recoveredValue62);
   recoveredValue86 = (int)(recoveredValue75);
            break joinrecoveredValue66;
         } else {
            java.math.BigInteger recoveredValue77 = com.spire.presentation.packages.sprck.spr_u2031_;
            int recoveredValue78 = ((com.spire.presentation.packages.sprhuh)(recoveredValue41)).spr_u233E__u203C_((java.math.BigInteger)(recoveredValue77));
            if (recoveredValue78 < 0) {
               int recoveredValue79 = -1;
               recoveredValue85 = (int)(recoveredValue79);
   recoveredValue86 = (int)(recoveredValue63);
               break joinrecoveredValue66;
            } else {
               int recoveredValue81 = -(arg2);
               byte recoveredValue82 = (byte)(recoveredValue81);
               byte recoveredValue83 = recoveredValue82;
               recoveredValue85 = (int)(recoveredValue62);
   recoveredValue86 = (int)(recoveredValue83);
               break joinrecoveredValue66;
            }
         }
         }
         long recoveredValue87 = (long)(recoveredValue85);
         java.math.BigInteger recoveredValue88 = java.math.BigInteger.valueOf((long)(recoveredValue87));
         java.math.BigInteger recoveredValue89 = ((java.math.BigInteger)(recoveredValue8)).add((java.math.BigInteger)(recoveredValue88));
         java.math.BigInteger recoveredValue90 = recoveredValue89;
         long recoveredValue91 = (long)(recoveredValue86);
         java.math.BigInteger recoveredValue92 = java.math.BigInteger.valueOf((long)(recoveredValue91));
         java.math.BigInteger recoveredValue93 = ((java.math.BigInteger)(recoveredValue10)).add((java.math.BigInteger)(recoveredValue92));
         java.math.BigInteger recoveredValue94 = recoveredValue93;
         com.spire.presentation.packages.sprmoh recoveredValue96 = new com.spire.presentation.packages.sprmoh((java.math.BigInteger)(recoveredValue90), (java.math.BigInteger)(recoveredValue94));
         return (com.spire.presentation.packages.sprmoh)(recoveredValue96);
      } else {
         if (!(arg2 == -1)) {
            java.lang.IllegalArgumentException recoveredValue100 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprlql.spr_u2156__u201C_((java.lang.String)(("\nhGp\u0012n\u0013=\u0005xG,Gr\u0015=J,"))))));
            throw recoveredValue100;
         }
         java.math.BigInteger recoveredValue101 = ((com.spire.presentation.packages.sprhuh)(arg0)).spr_u2153__u2021_();
         java.math.BigInteger recoveredValue102 = recoveredValue101;
         java.math.BigInteger recoveredValue103 = ((com.spire.presentation.packages.sprhuh)(arg1)).spr_u2153__u2021_();
         java.math.BigInteger recoveredValue104 = recoveredValue103;
         com.spire.presentation.packages.sprhuh recoveredValue105 = ((com.spire.presentation.packages.sprhuh)(arg0)).spr_u2539__u203C_((java.math.BigInteger)(recoveredValue102));
         com.spire.presentation.packages.sprhuh recoveredValue106 = recoveredValue105;
         com.spire.presentation.packages.sprhuh recoveredValue107 = ((com.spire.presentation.packages.sprhuh)(arg1)).spr_u2539__u203C_((java.math.BigInteger)(recoveredValue104));
         com.spire.presentation.packages.sprhuh recoveredValue108 = recoveredValue107;
         com.spire.presentation.packages.sprhuh recoveredValue109 = ((com.spire.presentation.packages.sprhuh)(recoveredValue106)).spr_u253E__u233B_((com.spire.presentation.packages.sprhuh)(recoveredValue106));
         com.spire.presentation.packages.sprhuh recoveredValue110 = recoveredValue109;
         com.spire.presentation.packages.sprhuh recoveredValue118;
         joinrecoveredValue111: {
   if (arg2 != 1) {
            com.spire.presentation.packages.sprhuh recoveredValue112 = ((com.spire.presentation.packages.sprhuh)(recoveredValue110)).spr_u21C7__u233C_((com.spire.presentation.packages.sprhuh)(recoveredValue108));
            com.spire.presentation.packages.sprhuh recoveredValue113 = recoveredValue112;
            recoveredValue118 = (com.spire.presentation.packages.sprhuh)(recoveredValue113);
            break joinrecoveredValue111;
         } else {
            com.spire.presentation.packages.sprhuh recoveredValue115 = ((com.spire.presentation.packages.sprhuh)(recoveredValue110)).spr_u253E__u233B_((com.spire.presentation.packages.sprhuh)(recoveredValue108));
            com.spire.presentation.packages.sprhuh recoveredValue116 = recoveredValue115;
            recoveredValue118 = (com.spire.presentation.packages.sprhuh)(recoveredValue116);
            break joinrecoveredValue111;
         }
         }
         com.spire.presentation.packages.sprhuh recoveredValue119 = ((com.spire.presentation.packages.sprhuh)(recoveredValue108)).spr_u253E__u233B_((com.spire.presentation.packages.sprhuh)(recoveredValue108));
         com.spire.presentation.packages.sprhuh recoveredValue120 = ((com.spire.presentation.packages.sprhuh)(recoveredValue119)).spr_u253E__u233B_((com.spire.presentation.packages.sprhuh)(recoveredValue108));
         com.spire.presentation.packages.sprhuh recoveredValue121 = recoveredValue120;
         com.spire.presentation.packages.sprhuh recoveredValue122 = ((com.spire.presentation.packages.sprhuh)(recoveredValue120)).spr_u253E__u233B_((com.spire.presentation.packages.sprhuh)(recoveredValue108));
         com.spire.presentation.packages.sprhuh recoveredValue123 = recoveredValue122;
         com.spire.presentation.packages.sprhuh recoveredValue135;
         com.spire.presentation.packages.sprhuh recoveredValue136;
         joinrecoveredValue124: {
   if (arg2 != 1) {
            com.spire.presentation.packages.sprhuh recoveredValue125 = ((com.spire.presentation.packages.sprhuh)(recoveredValue106)).spr_u253E__u233B_((com.spire.presentation.packages.sprhuh)(recoveredValue121));
            com.spire.presentation.packages.sprhuh recoveredValue126 = recoveredValue125;
            com.spire.presentation.packages.sprhuh recoveredValue127 = ((com.spire.presentation.packages.sprhuh)(recoveredValue106)).spr_u21C7__u233C_((com.spire.presentation.packages.sprhuh)(recoveredValue123));
            com.spire.presentation.packages.sprhuh recoveredValue128 = recoveredValue127;
            recoveredValue135 = (com.spire.presentation.packages.sprhuh)(recoveredValue126);
   recoveredValue136 = (com.spire.presentation.packages.sprhuh)(recoveredValue128);
            break joinrecoveredValue124;
         } else {
            com.spire.presentation.packages.sprhuh recoveredValue130 = ((com.spire.presentation.packages.sprhuh)(recoveredValue106)).spr_u21C7__u233C_((com.spire.presentation.packages.sprhuh)(recoveredValue121));
            com.spire.presentation.packages.sprhuh recoveredValue131 = recoveredValue130;
            com.spire.presentation.packages.sprhuh recoveredValue132 = ((com.spire.presentation.packages.sprhuh)(recoveredValue106)).spr_u253E__u233B_((com.spire.presentation.packages.sprhuh)(recoveredValue123));
            com.spire.presentation.packages.sprhuh recoveredValue133 = recoveredValue132;
            recoveredValue135 = (com.spire.presentation.packages.sprhuh)(recoveredValue131);
   recoveredValue136 = (com.spire.presentation.packages.sprhuh)(recoveredValue133);
            break joinrecoveredValue124;
         }
         }
         int recoveredValue137 = 0;
         int recoveredValue138 = 0;
         java.math.BigInteger recoveredValue139 = com.spire.presentation.packages.sprck.spr_u2031_;
         int recoveredValue140 = ((com.spire.presentation.packages.sprhuh)(recoveredValue118)).spr_u233E__u203C_((java.math.BigInteger)(recoveredValue139));
         int recoveredValue156;
         int recoveredValue157;
         joinrecoveredValue141: {
   if (recoveredValue140 < 0) {
            java.math.BigInteger recoveredValue142 = com.spire.presentation.packages.sprck.spr_u2026_;
            int recoveredValue143 = ((com.spire.presentation.packages.sprhuh)(recoveredValue136)).spr_u233E__u203C_((java.math.BigInteger)(recoveredValue142));
            int recoveredValue148;
            joinrecoveredValue144: {
      if (recoveredValue143 < 0) {
               recoveredValue148 = (int)(recoveredValue138);
               break joinrecoveredValue144;
            } else {
               byte recoveredValue146 = arg2;
               recoveredValue148 = (int)(recoveredValue146);
               break joinrecoveredValue144;
            }
            }
            recoveredValue156 = (int)(recoveredValue137);
   recoveredValue157 = (int)(recoveredValue148);
            break joinrecoveredValue141;
         } else {
            java.math.BigInteger recoveredValue150 = com.spire.presentation.packages.spravh.spr_u2020_;
            int recoveredValue151 = ((com.spire.presentation.packages.sprhuh)(recoveredValue135)).spr_u233E__u203C_((java.math.BigInteger)(recoveredValue150));
            if (recoveredValue151 >= 0) {
               int recoveredValue152 = 1;
               recoveredValue156 = (int)(recoveredValue152);
   recoveredValue157 = (int)(recoveredValue138);
               break joinrecoveredValue141;
            } else {
               byte recoveredValue154 = arg2;
               recoveredValue156 = (int)(recoveredValue137);
   recoveredValue157 = (int)(recoveredValue154);
               break joinrecoveredValue141;
            }
         }
         }
         java.math.BigInteger recoveredValue158 = com.spire.presentation.packages.spravh.spr_u2020_;
         int recoveredValue159 = ((com.spire.presentation.packages.sprhuh)(recoveredValue118)).spr_u233E__u203C_((java.math.BigInteger)(recoveredValue158));
         int recoveredValue179;
         int recoveredValue180;
         joinrecoveredValue160: {
   if (recoveredValue159 >= 0) {
            java.math.BigInteger recoveredValue161 = com.spire.presentation.packages.spravh.spr_u00B6_;
            int recoveredValue162 = ((com.spire.presentation.packages.sprhuh)(recoveredValue136)).spr_u233E__u203C_((java.math.BigInteger)(recoveredValue161));
            int recoveredValue169;
            joinrecoveredValue163: {
      if (recoveredValue162 >= 0) {
               recoveredValue169 = (int)(recoveredValue157);
               break joinrecoveredValue163;
            } else {
               int recoveredValue165 = -(arg2);
               byte recoveredValue166 = (byte)(recoveredValue165);
               byte recoveredValue167 = recoveredValue166;
               recoveredValue169 = (int)(recoveredValue167);
               break joinrecoveredValue163;
            }
            }
            recoveredValue179 = (int)(recoveredValue156);
   recoveredValue180 = (int)(recoveredValue169);
            break joinrecoveredValue160;
         } else {
            java.math.BigInteger recoveredValue171 = com.spire.presentation.packages.sprck.spr_u2031_;
            int recoveredValue172 = ((com.spire.presentation.packages.sprhuh)(recoveredValue135)).spr_u233E__u203C_((java.math.BigInteger)(recoveredValue171));
            if (recoveredValue172 < 0) {
               int recoveredValue173 = -1;
               recoveredValue179 = (int)(recoveredValue173);
   recoveredValue180 = (int)(recoveredValue157);
               break joinrecoveredValue160;
            } else {
               int recoveredValue175 = -(arg2);
               byte recoveredValue176 = (byte)(recoveredValue175);
               byte recoveredValue177 = recoveredValue176;
               recoveredValue179 = (int)(recoveredValue156);
   recoveredValue180 = (int)(recoveredValue177);
               break joinrecoveredValue160;
            }
         }
         }
         long recoveredValue181 = (long)(recoveredValue179);
         java.math.BigInteger recoveredValue182 = java.math.BigInteger.valueOf((long)(recoveredValue181));
         java.math.BigInteger recoveredValue183 = ((java.math.BigInteger)(recoveredValue102)).add((java.math.BigInteger)(recoveredValue182));
         java.math.BigInteger recoveredValue184 = recoveredValue183;
         long recoveredValue185 = (long)(recoveredValue180);
         java.math.BigInteger recoveredValue186 = java.math.BigInteger.valueOf((long)(recoveredValue185));
         java.math.BigInteger recoveredValue187 = ((java.math.BigInteger)(recoveredValue104)).add((java.math.BigInteger)(recoveredValue186));
         java.math.BigInteger recoveredValue188 = recoveredValue187;
         com.spire.presentation.packages.sprmoh recoveredValue190 = new com.spire.presentation.packages.sprmoh((java.math.BigInteger)(recoveredValue184), (java.math.BigInteger)(recoveredValue188));
         return (com.spire.presentation.packages.sprmoh)(recoveredValue190);
      }
   }


   public static BigInteger[] spr_u2519__u233B_/* $VF was: spr┙⌻ */(sprqsh sprqsh) {
      if (!sprqsh.spr_u2440__u2030_/* $VF was: spr⑀‰ */()) {
         throw new IllegalArgumentException(spryth.spr_u2156__u201C_/* $VF was: spr⅖“ */("ox<xo1xtzxrtx1z~n1W~~}uef1\u007fdngyb<~r}e"));
      } else {
         return spr_u25A9__u233B_/* $VF was: spr▩⌻ */(
            sprqsh.spr_u2588_/* $VF was: spr█ */(), sprqsh.spr_u2026__u00A9_/* $VF was: spr…© */().spr_u2158__u203C_/* $VF was: spr⅘‼ */().intValue(), sprqsh.spr_u322D__u20DF__u203C_/* $VF was: spr㈭⃟‼ */()
         );
      }
   }

   public static BigInteger spr_u233A__u233B_/* $VF was: spr⌺⌻ */(byte i, sprmoh sprmoh) {
      BigInteger biginteger = sprmoh.spr_u201D_.multiply(sprmoh.spr_u201D_);
      if (i == 1) {
         return sprmoh.spr_u2031_.shiftLeft(1).add(sprmoh.spr_u201D_).multiply(sprmoh.spr_u2031_).add(biginteger);
      } else if (i == -1) {
         return sprmoh.spr_u2031_.shiftLeft(1).subtract(sprmoh.spr_u201D_).multiply(sprmoh.spr_u2031_).add(biginteger);
      } else {
         throw new IllegalArgumentException(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nhGp\u0012n\u0013=\u0005xG,Gr\u0015=J,"));
      }
   }

   static {
      sprmoh[] asprmoh = new sprmoh[16];
      boolean flag = true;
      asprmoh[0] = null;
      boolean flag1 = true;
      asprmoh[1] = new sprmoh(sprck.spr_u2031_, sprck.spr_u2020_);
      asprmoh[2] = null;
      asprmoh[3] = new sprmoh(spr_u2026_, spr_u2020_);
      asprmoh[4] = null;
      asprmoh[5] = new sprmoh(spr_u2020_, spr_u2020_);
      asprmoh[6] = null;
      asprmoh[7] = new sprmoh(sprck.spr_u2031_, spr_u2020_);
      asprmoh[8] = null;
      asprmoh[9] = new sprmoh(spr_u2020_, sprck.spr_u2031_);
      asprmoh[10] = null;
      asprmoh[11] = new sprmoh(sprck.spr_u2031_, sprck.spr_u2031_);
      asprmoh[12] = null;
      asprmoh[13] = new sprmoh(sprck.spr_u2018_, sprck.spr_u2031_);
      asprmoh[14] = null;
      asprmoh[15] = new sprmoh(spr_u2020_, sprck.spr_u2020_);
      spr_u201C_ = asprmoh;
      byte[][] abyte = new byte[8][];
      flag = true;
      abyte[0] = null;
      abyte[1] = new byte[]{1};
      abyte[2] = null;
      byte[] abyte2 = new byte[3];
      flag1 = true;
      abyte2[0] = -1;
      abyte2[1] = 0;
      abyte2[2] = 1;
      abyte[3] = abyte2;
      abyte[4] = null;
      abyte[5] = new byte[]{1, 0, 1};
      abyte[6] = null;
      abyte2 = new byte[4];
      flag1 = true;
      abyte2[0] = -1;
      abyte2[1] = 0;
      abyte2[2] = 0;
      abyte2[3] = 1;
      abyte[7] = abyte2;
      spr_u2018_ = abyte;
      asprmoh = new sprmoh[16];
      flag = true;
      asprmoh[0] = null;
      asprmoh[1] = new sprmoh(sprck.spr_u2031_, sprck.spr_u2020_);
      asprmoh[2] = null;
      asprmoh[3] = new sprmoh(spr_u2026_, sprck.spr_u2031_);
      asprmoh[4] = null;
      asprmoh[5] = new sprmoh(spr_u2020_, sprck.spr_u2031_);
      asprmoh[6] = null;
      asprmoh[7] = new sprmoh(sprck.spr_u2031_, sprck.spr_u2031_);
      asprmoh[8] = null;
      asprmoh[9] = new sprmoh(spr_u2020_, spr_u2020_);
      asprmoh[10] = null;
      asprmoh[11] = new sprmoh(sprck.spr_u2031_, spr_u2020_);
      asprmoh[12] = null;
      asprmoh[13] = new sprmoh(sprck.spr_u2018_, spr_u2020_);
      asprmoh[14] = null;
      asprmoh[15] = new sprmoh(spr_u2020_, sprck.spr_u2020_);
      spr_u201D_ = asprmoh;
      byte[][] abyte1 = new byte[8][];
      flag = true;
      abyte1[0] = null;
      abyte1[1] = new byte[]{1};
      abyte1[2] = null;
      abyte2 = new byte[3];
      flag1 = true;
      abyte2[0] = -1;
      abyte2[1] = 0;
      abyte2[2] = 1;
      abyte1[3] = abyte2;
      abyte1[4] = null;
      abyte1[5] = new byte[]{1, 0, 1};
      abyte1[6] = null;
      abyte2 = new byte[4];
      flag1 = true;
      abyte2[0] = -1;
      abyte2[1] = 0;
      abyte2[2] = 0;
      abyte2[3] = -1;
      abyte1[7] = abyte2;
      spr_u203C_ = abyte1;
   }

   public static byte spr_u250F__u233C_/* $VF was: spr┏⌼ */(sprlsh sprlsh) {
      return (byte)(sprlsh.spr_u21AE_/* $VF was: spr↮ */() ? -1 : 1);
   }

      public static com.spire.presentation.packages.sprhuh spr_u2444__u233C_(byte arg0, com.spire.presentation.packages.sprhuh arg1, com.spire.presentation.packages.sprhuh arg2) {
      com.spire.presentation.packages.sprhuh recoveredValue0 = ((com.spire.presentation.packages.sprhuh)(arg1)).spr_u2449__u233C_((com.spire.presentation.packages.sprhuh)(arg1));
      com.spire.presentation.packages.sprhuh recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprhuh recoveredValue2 = ((com.spire.presentation.packages.sprhuh)(arg1)).spr_u2449__u233C_((com.spire.presentation.packages.sprhuh)(arg2));
      com.spire.presentation.packages.sprhuh recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprhuh recoveredValue4 = ((com.spire.presentation.packages.sprhuh)(arg2)).spr_u2449__u233C_((com.spire.presentation.packages.sprhuh)(arg2));
      com.spire.presentation.packages.sprhuh recoveredValue5 = ((com.spire.presentation.packages.sprhuh)(recoveredValue4)).spr_u252A__u2021_((int)(1));
      com.spire.presentation.packages.sprhuh recoveredValue6 = recoveredValue5;
      if (!(arg0 != 1)) {
         com.spire.presentation.packages.sprhuh recoveredValue7 = ((com.spire.presentation.packages.sprhuh)(recoveredValue1)).spr_u253E__u233B_((com.spire.presentation.packages.sprhuh)(recoveredValue3));
         com.spire.presentation.packages.sprhuh recoveredValue8 = ((com.spire.presentation.packages.sprhuh)(recoveredValue7)).spr_u253E__u233B_((com.spire.presentation.packages.sprhuh)(recoveredValue6));
         com.spire.presentation.packages.sprhuh recoveredValue9 = recoveredValue8;
         return (com.spire.presentation.packages.sprhuh)(recoveredValue8);
      }
      if (!(arg0 != -1)) {
         com.spire.presentation.packages.sprhuh recoveredValue10 = ((com.spire.presentation.packages.sprhuh)(recoveredValue1)).spr_u21C7__u233C_((com.spire.presentation.packages.sprhuh)(recoveredValue3));
         com.spire.presentation.packages.sprhuh recoveredValue11 = ((com.spire.presentation.packages.sprhuh)(recoveredValue10)).spr_u253E__u233B_((com.spire.presentation.packages.sprhuh)(recoveredValue6));
         com.spire.presentation.packages.sprhuh recoveredValue12 = recoveredValue11;
         return (com.spire.presentation.packages.sprhuh)(recoveredValue11);
      }
      java.lang.IllegalArgumentException recoveredValue16 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spryth.spr_u2156__u201C_((java.lang.String)(("|i1qdoe<sy1-1sc<<-"))))));
      throw recoveredValue16;
   }


   public static byte spr_u222E__u233C_/* $VF was: spr∮⌼ */(sprqsh sprqsh) {
      if (!sprqsh.spr_u2440__u2030_/* $VF was: spr⑀‰ */()) {
         throw new IllegalArgumentException(
            sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ")rGV\b\u007f\u000bt\u0013gG~\u0012o\u0011xG5&_$4K=3S&[Gp\u0012q\u0013t\u0017q\u000e~\u0006i\u000er\t=\tr\u0013=\u0017r\u0014n\u000e\u007f\u000bx"
            )
         );
      } else {
         return (byte)(sprqsh.spr_u2026__u00A9_/* $VF was: spr…© */().spr_u21AE_/* $VF was: spr↮ */() ? -1 : 1);
      }
   }

   public static byte[] spr_u2521__u233B_/* $VF was: spr┡⌻ */(byte i, sprmoh sprmoh, int j, int k, sprmoh[] asprmoh) {
      if (i != 1 && i != -1) {
         throw new IllegalArgumentException(spryth.spr_u2156__u201C_/* $VF was: spr⅖“ */("|i1qdoe<sy1-1sc<<-"));
      }

      int l;
      int i1 = (l = spr_u233A__u233B_/* $VF was: spr⌺⌻ */((byte)i, sprmoh).bitLength()) > 30 ? l + 4 + j : 34 + j;
      byte[] abyte1 = new byte[i1];
      boolean flag = true;
      byte[] abyte = abyte1;
      int j1 = (1 << j) - 1;
      int k1 = 32 - j;
      BigInteger biginteger = sprmoh.spr_u201D_;
      BigInteger biginteger1 = sprmoh.spr_u2031_;
      int l1 = 0;

      for (BigInteger biginteger3 = biginteger; biginteger3.bitLength() > 62 || biginteger1.bitLength() > 62; biginteger3 = biginteger) {
         if (biginteger.testBit(0)) {
            int i2;
            int j2 = (i2 = biginteger.intValue() + biginteger1.intValue() * k) & j1;
            abyte[l1] = (byte)(i2 << k1 >> k1);
            biginteger = biginteger.subtract(asprmoh[j2].spr_u201D_);
            biginteger1 = biginteger1.subtract(asprmoh[j2].spr_u2031_);
         }

         l1++;
         BigInteger biginteger2 = biginteger.shiftRight(1);
         BigInteger biginteger4;
         if (i == 1) {
            biginteger = biginteger1.add(biginteger2);
            biginteger4 = biginteger2;
         } else {
            biginteger = biginteger1.subtract(biginteger2);
            biginteger4 = biginteger2;
         }

         biginteger1 = biginteger4.negate();
      }

      long j3 = sprhdf.spr_u232B__u222C_/* $VF was: spr⌫∬ */(biginteger);
      long k2 = sprhdf.spr_u232B__u222C_/* $VF was: spr⌫∬ */(biginteger1);

      for (long l3 = j3; (l3 | k2) != 0L; l3 = j3) {
         if ((j3 & 1L) != 0L) {
            int l2;
            int i3 = (l2 = (int)j3 + (int)k2 * k) & j1;
            abyte[l1] = (byte)(l2 << k1 >> k1);
            j3 -= asprmoh[i3].spr_u201D_.intValue();
            k2 -= asprmoh[i3].spr_u2031_.intValue();
         }

         l1++;
         long k3 = j3 >> 1;
         long i4;
         if (i == 1) {
            j3 = k2 + k3;
            i4 = k3;
         } else {
            j3 = k2 - k3;
            i4 = k3;
         }

         k2 = -i4;
      }

      return abyte;
   }

   public static sprhuh spr_u257C__u203B_/* $VF was: spr╼※ */(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, byte i, int j, int k) {
      int l = (j + 5) / 2 + k;
      BigInteger biginteger3 = biginteger.shiftRight(j - l - 2 + i);
      BigInteger biginteger6 = biginteger1.multiply(biginteger3);
      BigInteger biginteger4 = biginteger6.shiftRight(j);
      biginteger6 = biginteger6.add(biginteger2.multiply(biginteger4));
      BigInteger biginteger5 = biginteger6.shiftRight(l - k);
      if (biginteger6.testBit(l - k - 1)) {
         biginteger5 = biginteger5.add(sprck.spr_u2031_);
      }

      return new sprhuh(biginteger5, k);
   }

   public static BigInteger[] spr_u25A9__u233B_/* $VF was: spr▩⌻ */(int i, int j, BigInteger biginteger) {
      byte b0 = spr_u2527__u233C_/* $VF was: spr┧⌼ */(j);
      int k = spr_u00B6__u2030_/* $VF was: spr¶‰ */(biginteger);
      int l = i + 3 - j;
      BigInteger[] abiginteger = spr_u2156__u203C_/* $VF was: spr⅖‼ */(b0, l, false);
      if (b0 == 1) {
         abiginteger[0] = abiginteger[0].negate();
         abiginteger[1] = abiginteger[1].negate();
      }

      BigInteger biginteger1 = sprck.spr_u2031_.add(abiginteger[1]).shiftRight(k);
      BigInteger biginteger2 = sprck.spr_u2031_.add(abiginteger[0]).shiftRight(k).negate();
      BigInteger[] abiginteger1 = new BigInteger[2];
      boolean flag = true;
      abiginteger1[0] = biginteger1;
      abiginteger1[1] = biginteger2;
      return abiginteger1;
   }

   public static sprdrh spr_u21A0__u233C_/* $VF was: spr↠⌼ */(sprdrh sprdrh, BigInteger biginteger) {
      sprqsh sprqsh = (sprqsh)sprdrh.spr_u00AC__u203C_/* $VF was: spr¬‼ */();
      int i;
      byte b0 = spr_u2527__u233C_/* $VF was: spr┧⌼ */(i = sprqsh.spr_u2026__u00A9_/* $VF was: spr…© */().spr_u2158__u203C_/* $VF was: spr⅘‼ */().intValue());
      sprmoh sprmoh = spr_u2328__u233B_/* $VF was: spr⌨⌻ */(sprqsh, biginteger, (byte)i, b0, (byte)10);
      return spr_u246B__u233B_/* $VF was: spr⑫⌻ */(sprdrh, sprmoh);
   }

   public static sprdrh spr_u258C__u233B_/* $VF was: spr▌⌻ */(sprdrh sprdrh) {
      return sprdrh.spr_u2018__u2031_/* $VF was: spr‘‱ */();
   }

   public static BigInteger[] spr_u2156__u203C_/* $VF was: spr⅖‼ */(byte i, int j, boolean k) {
      if (i != 1 && i != -1) {
         throw new IllegalArgumentException(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nhGp\u0012n\u0013=\u0005xG,Gr\u0015=J,"));
      }

      BigInteger biginteger;
      BigInteger biginteger1;
      if (k) {
         biginteger = sprck.spr_u2026_;
         biginteger1 = BigInteger.valueOf(i);
      } else {
         biginteger = sprck.spr_u2020_;
         biginteger1 = sprck.spr_u2031_;
      }

      int l;
      for (int i1 = l = 1; i1 < j; i1 = l) {
         BigInteger biginteger3 = biginteger1;
         if (i < 0) {
            biginteger3 = biginteger3.negate();
         }

         BigInteger biginteger2 = biginteger3.subtract(biginteger.shiftLeft(1));
         l++;
         biginteger = biginteger1;
         biginteger1 = biginteger2;
      }

      BigInteger[] abiginteger = new BigInteger[2];
      boolean flag = true;
      abiginteger[0] = biginteger;
      abiginteger[1] = biginteger1;
      return abiginteger;
   }
}
