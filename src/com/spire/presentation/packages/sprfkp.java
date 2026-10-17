package com.spire.presentation.packages;

public class sprfkp {
   @sprtea
   public static long spr_u322D__u20DF__u2528_/* $VF was: spr㈭⃟┨ */(spruep spruep, long i) {
      long j = i;
      long k = spruep.spr_u2042__u2521_/* $VF was: spr⁂┡ */(spruep, i);
      long l = 0L;
      long i1 = 1L;

      for (long j1 = k; (j1 & 4294967295L) != 0L; j1 = k = (k & 4294967295L) % (j & 4294967295L)) {
         if ((k & 4294967295L) == 1L) {
            return i1;
         }

         l = (l & 4294967295L) + (j & 4294967295L) / (k & 4294967295L) * (i1 & 4294967295L);
         if (((j = (j & 4294967295L) % (k & 4294967295L)) & 4294967295L) == 0L) {
            break;
         }

         if ((j & 4294967295L) == 1L) {
            return (i & 4294967295L) - (l & 4294967295L);
         }

         i1 = (i1 & 4294967295L) + (k & 4294967295L) / (j & 4294967295L) * (l & 4294967295L);
      }

      return 0L;
   }

   @sprtea
   public static spruep[] spr_u2159__u2520_/* $VF was: spr⅙┠ */(spruep spruep, long i) {
      spruep spruepx = new spruep(1, spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep));
      long j = 0L;
      long i1 = spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep);

      while (true) {
         long k = i1 - 1L;
         if ((i1 & 4294967295L) <= 0L) {
            spruep.spr_u253F__u2528_/* $VF was: spr┿┨ */(spruepx);
            spruep spruepxx = spruep.spr_u244A__u2528_/* $VF was: spr⑊┨ */(j & 4294967295L);
            spruep[] aspruep = new spruep[2];
            boolean flag = true;
            aspruep[0] = spruepx;
            aspruep[1] = spruepxx;
            return aspruep;
         }

         long l;
         j = (l = j << 32) | spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep)[(int)k];
         spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruepx)[(int)k] = j / (i & 4294967295L);
         j %= i & 4294967295L;
         i1 = k;
      }
   }

   @sprtea
   public static long spr_u258D__u2528_/* $VF was: spr▍┨ */(spruep spruep, long i) {
      long j = 0L;
      long i1 = spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep);

      while (true) {
         long k = i1 - 1L;
         if ((i1 & 4294967295L) <= 0L) {
            spruep.spr_u253F__u2528_/* $VF was: spr┿┨ */(spruep);
            return j;
         }

         long l;
         j = (l = j << 32) | spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep)[(int)k];
         spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep)[(int)k] = j / (i & 4294967295L);
         j %= i & 4294967295L;
         i1 = k;
      }
   }

      public static com.spire.presentation.packages.spruep spr_u25A6__u2528_(com.spire.presentation.packages.spruep arg0, com.spire.presentation.packages.spruep arg1) {
      long recoveredValue0 = com.spire.presentation.packages.spruep.spr_u00AE__u2521_((com.spire.presentation.packages.spruep)(arg1));
      long recoveredValue1 = (recoveredValue0 & 4294967295L);
      int recoveredValue2 = (recoveredValue1 > 1L ? 1 : recoveredValue1 == 1L ? 0 : -1);
      if (!(recoveredValue2 != 0)) {
         long[] recoveredValue3 = com.spire.presentation.packages.spruep.spr_u2587__u2528_((com.spire.presentation.packages.spruep)(arg1));
         long recoveredValue4 = recoveredValue3[0];
         long recoveredValue5 = com.spire.presentation.packages.sprfkp.spr_u322D__u20DF__u2528_((com.spire.presentation.packages.spruep)(arg0), (long)(recoveredValue4));
         com.spire.presentation.packages.spruep recoveredValue6 = com.spire.presentation.packages.spruep.spr_u244A__u2528_((long)(recoveredValue5));
         return (com.spire.presentation.packages.spruep)(recoveredValue6);
      }
      com.spire.presentation.packages.spruep[] recoveredValue7 = new com.spire.presentation.packages.spruep[2];
      com.spire.presentation.packages.spruep recoveredValue8 = com.spire.presentation.packages.spruep.spr_u250E__u2528_((int)(0));
      ((java.lang.Object[])(recoveredValue7))[0] = recoveredValue8;
      com.spire.presentation.packages.spruep recoveredValue9 = com.spire.presentation.packages.spruep.spr_u250E__u2528_((int)(1));
      ((java.lang.Object[])(recoveredValue7))[1] = recoveredValue9;
      com.spire.presentation.packages.spruep[] recoveredValue10 = recoveredValue7;
      com.spire.presentation.packages.spruep[] recoveredValue11 = new com.spire.presentation.packages.spruep[2];
      com.spire.presentation.packages.spruep[] recoveredValue12 = recoveredValue11;
      com.spire.presentation.packages.spruep[] recoveredValue13 = new com.spire.presentation.packages.spruep[2];
      com.spire.presentation.packages.spruep recoveredValue14 = com.spire.presentation.packages.spruep.spr_u250E__u2528_((int)(0));
      ((java.lang.Object[])(recoveredValue13))[0] = recoveredValue14;
      com.spire.presentation.packages.spruep recoveredValue15 = com.spire.presentation.packages.spruep.spr_u250E__u2528_((int)(0));
      ((java.lang.Object[])(recoveredValue13))[1] = recoveredValue15;
      com.spire.presentation.packages.spruep[] recoveredValue16 = recoveredValue13;
      int recoveredValue17 = 0;
      com.spire.presentation.packages.spruep recoveredValue18 = arg1;
      com.spire.presentation.packages.spruep recoveredValue19 = arg0;
      com.spire.presentation.packages.spreep recoveredValue21 = new com.spire.presentation.packages.spreep((com.spire.presentation.packages.spruep)(arg1));
      com.spire.presentation.packages.spreep recoveredValue22 = recoveredValue21;
      int recoveredValue23 = (int)(recoveredValue17);
      com.spire.presentation.packages.spruep recoveredValue24 = (com.spire.presentation.packages.spruep)(recoveredValue18);
      com.spire.presentation.packages.spruep recoveredValue25 = (com.spire.presentation.packages.spruep)(recoveredValue19);
      com.spire.presentation.packages.spruep recoveredValue26 = (com.spire.presentation.packages.spruep)(recoveredValue19);
      looprecoveredValue27: while (true) {
         boolean recoveredValue28 = com.spire.presentation.packages.spruep.spr_u25D0__u2528_((com.spire.presentation.packages.spruep)(recoveredValue26), (long)(0L));
         if ((recoveredValue28 ? 1 : 0) == 0) {
            com.spire.presentation.packages.spruep recoveredValue29 = recoveredValue16[0];
            boolean recoveredValue30 = com.spire.presentation.packages.spruep.spr_u25D0__u2528_((com.spire.presentation.packages.spruep)(recoveredValue29), (long)(1L));
            if (!((recoveredValue30 ? 1 : 0) == 0)) {
               java.lang.ArithmeticException recoveredValue34 = new java.lang.ArithmeticException((java.lang.String)((com.spire.presentation.packages.sprstq.spr_u2156__u201C_((java.lang.String)(("\u0016\"x$6;=?+(y"))))));
               throw recoveredValue34;
            }
            com.spire.presentation.packages.spruep recoveredValue35 = recoveredValue10[0];
            com.spire.presentation.packages.spruep recoveredValue36 = recoveredValue10[1];
            com.spire.presentation.packages.spruep recoveredValue37 = recoveredValue12[0];
            com.spire.presentation.packages.spruep recoveredValue38 = com.spire.presentation.packages.spruep.spr_u203C__u2528_((com.spire.presentation.packages.spruep)(recoveredValue36), (com.spire.presentation.packages.spruep)(recoveredValue37));
            com.spire.presentation.packages.spruep recoveredValue39 = ((com.spire.presentation.packages.spreep)(recoveredValue22)).spr_u254B__u2528_((com.spire.presentation.packages.spruep)(recoveredValue35), (com.spire.presentation.packages.spruep)(recoveredValue38));
            return (com.spire.presentation.packages.spruep)(recoveredValue39);
         } else {
            joinrecoveredValue40: {
      if (recoveredValue23 <= 1) {
               
               break joinrecoveredValue40;
            } else {
               com.spire.presentation.packages.spruep recoveredValue42 = recoveredValue10[0];
               com.spire.presentation.packages.spruep recoveredValue43 = recoveredValue10[1];
               com.spire.presentation.packages.spruep recoveredValue44 = recoveredValue12[0];
               com.spire.presentation.packages.spruep recoveredValue45 = com.spire.presentation.packages.spruep.spr_u203C__u2528_((com.spire.presentation.packages.spruep)(recoveredValue43), (com.spire.presentation.packages.spruep)(recoveredValue44));
               com.spire.presentation.packages.spruep recoveredValue46 = ((com.spire.presentation.packages.spreep)(recoveredValue22)).spr_u254B__u2528_((com.spire.presentation.packages.spruep)(recoveredValue42), (com.spire.presentation.packages.spruep)(recoveredValue45));
               com.spire.presentation.packages.spruep recoveredValue47 = recoveredValue46;
               com.spire.presentation.packages.spruep recoveredValue48 = recoveredValue10[1];
               ((java.lang.Object[])(recoveredValue10))[0] = recoveredValue48;
               ((java.lang.Object[])(recoveredValue10))[1] = recoveredValue47;
               
               break joinrecoveredValue40;
            }
            }
            com.spire.presentation.packages.spruep[] recoveredValue50 = com.spire.presentation.packages.sprfkp.spr_u2103__u2520_((com.spire.presentation.packages.spruep)(recoveredValue24), (com.spire.presentation.packages.spruep)(recoveredValue25));
            com.spire.presentation.packages.spruep[] recoveredValue51 = recoveredValue50;
            com.spire.presentation.packages.spruep recoveredValue52 = recoveredValue12[1];
            ((java.lang.Object[])(recoveredValue12))[0] = recoveredValue52;
            com.spire.presentation.packages.spruep recoveredValue53 = recoveredValue51[0];
            ((java.lang.Object[])(recoveredValue12))[1] = recoveredValue53;
            com.spire.presentation.packages.spruep recoveredValue54 = recoveredValue16[1];
            ((java.lang.Object[])(recoveredValue16))[0] = recoveredValue54;
            com.spire.presentation.packages.spruep recoveredValue55 = recoveredValue51[1];
            ((java.lang.Object[])(recoveredValue16))[1] = recoveredValue55;
            com.spire.presentation.packages.spruep recoveredValue56 = recoveredValue25;
            int recoveredValue57 = recoveredValue23 + (1);
            com.spire.presentation.packages.spruep recoveredValue58 = recoveredValue51[1];
            com.spire.presentation.packages.spruep recoveredValue59 = recoveredValue58;
            int recoveredValue60 = (int)(recoveredValue57);
            com.spire.presentation.packages.spruep recoveredValue61 = (com.spire.presentation.packages.spruep)(recoveredValue56);
            com.spire.presentation.packages.spruep recoveredValue62 = (com.spire.presentation.packages.spruep)(recoveredValue59);
            com.spire.presentation.packages.spruep recoveredValue63 = (com.spire.presentation.packages.spruep)(recoveredValue59);
            recoveredValue23 = recoveredValue60;
            recoveredValue24 = recoveredValue61;
            recoveredValue25 = recoveredValue62;
            recoveredValue26 = recoveredValue63;
            continue looprecoveredValue27;
         }
      }
   }


      public static void spr_u257E__u2520_(com.spire.presentation.packages.spruep arg0, com.spire.presentation.packages.spruep arg1) {
      long recoveredValue0 = 0L;
      int recoveredValue1 = 0;
      long recoveredValue2 = com.spire.presentation.packages.spruep.spr_u00AE__u2521_((com.spire.presentation.packages.spruep)(arg0));
      long recoveredValue3 = (recoveredValue2 & 4294967295L);
      long recoveredValue4 = com.spire.presentation.packages.spruep.spr_u00AE__u2521_((com.spire.presentation.packages.spruep)(arg1));
      long recoveredValue5 = (recoveredValue4 & 4294967295L);
      int recoveredValue6 = (recoveredValue3 > recoveredValue5 ? 1 : recoveredValue3 == recoveredValue5 ? 0 : -1);
      long[] recoveredValue27;
      long[] recoveredValue28;
      long recoveredValue29;
      long recoveredValue30;
      int recoveredValue31;
      joinrecoveredValue7: {
if (recoveredValue6 >= 0) {
         long[] recoveredValue8 = com.spire.presentation.packages.spruep.spr_u2587__u2528_((com.spire.presentation.packages.spruep)(arg0));
         long[] recoveredValue9 = recoveredValue8;
         long recoveredValue10 = com.spire.presentation.packages.spruep.spr_u00AE__u2521_((com.spire.presentation.packages.spruep)(arg0));
         long recoveredValue11 = recoveredValue10;
         long[] recoveredValue12 = com.spire.presentation.packages.spruep.spr_u2587__u2528_((com.spire.presentation.packages.spruep)(arg1));
         long[] recoveredValue13 = recoveredValue12;
         long recoveredValue14 = com.spire.presentation.packages.spruep.spr_u00AE__u2521_((com.spire.presentation.packages.spruep)(arg1));
         long recoveredValue15 = recoveredValue14;
         recoveredValue27 = (long[])(recoveredValue9);
recoveredValue28 = (long[])(recoveredValue13);
recoveredValue29 = (long)(recoveredValue15);
recoveredValue30 = (long)(recoveredValue11);
recoveredValue31 = (int)(recoveredValue1);
         break joinrecoveredValue7;
      } else {
         int recoveredValue17 = 1;
         long[] recoveredValue18 = com.spire.presentation.packages.spruep.spr_u2587__u2528_((com.spire.presentation.packages.spruep)(arg1));
         long[] recoveredValue19 = recoveredValue18;
         long recoveredValue20 = com.spire.presentation.packages.spruep.spr_u00AE__u2521_((com.spire.presentation.packages.spruep)(arg1));
         long recoveredValue21 = recoveredValue20;
         long[] recoveredValue22 = com.spire.presentation.packages.spruep.spr_u2587__u2528_((com.spire.presentation.packages.spruep)(arg0));
         long[] recoveredValue23 = recoveredValue22;
         long recoveredValue24 = com.spire.presentation.packages.spruep.spr_u00AE__u2521_((com.spire.presentation.packages.spruep)(arg0));
         long recoveredValue25 = recoveredValue24;
         recoveredValue27 = (long[])(recoveredValue19);
recoveredValue28 = (long[])(recoveredValue23);
recoveredValue29 = (long)(recoveredValue25);
recoveredValue30 = (long)(recoveredValue21);
recoveredValue31 = (int)(recoveredValue17);
         break joinrecoveredValue7;
      }
      }
      long[] recoveredValue32 = com.spire.presentation.packages.spruep.spr_u2587__u2528_((com.spire.presentation.packages.spruep)(arg0));
      long[] recoveredValue33 = recoveredValue32;
      long recoveredValue34 = 0L;
      long recoveredValue35 = (long)(recoveredValue0);
      long recoveredValue36 = (long)(recoveredValue34);
      looprecoveredValue37: while (true) {
         int recoveredValue38 = (int)(recoveredValue35);
         long recoveredValue39 = recoveredValue27[recoveredValue38];
         long recoveredValue40 = (recoveredValue39 & 4294967295L);
         int recoveredValue41 = (int)(recoveredValue35);
         long recoveredValue42 = recoveredValue28[recoveredValue41];
         long recoveredValue43 = (recoveredValue42 & 4294967295L);
         long recoveredValue44 = (recoveredValue40 + recoveredValue43);
         long recoveredValue45 = (recoveredValue36 + recoveredValue44);
         long recoveredValue46 = recoveredValue45;
         int recoveredValue47 = (int)(recoveredValue35);
         recoveredValue33[recoveredValue47] = recoveredValue46;
         long recoveredValue48 = (recoveredValue46 >>> 32);
         long recoveredValue49 = recoveredValue48;
         long recoveredValue50 = (recoveredValue35 + 1L);
         long recoveredValue51 = recoveredValue50;
         long recoveredValue52 = (recoveredValue50 & 4294967295L);
         long recoveredValue53 = (recoveredValue29 & 4294967295L);
         int recoveredValue54 = (recoveredValue52 > recoveredValue53 ? 1 : recoveredValue52 == recoveredValue53 ? 0 : -1);
         if (recoveredValue54 < 0) {
            long recoveredValue55 = (long)(recoveredValue51);
            long recoveredValue56 = (long)(recoveredValue49);
            recoveredValue35 = recoveredValue55;
            recoveredValue36 = recoveredValue56;
            continue looprecoveredValue37;
         } else {
            int recoveredValue57 = (recoveredValue49 > 0L ? 1 : recoveredValue49 == 0L ? 0 : -1);
            int recoveredValue61;
            joinrecoveredValue58: {
      if (recoveredValue57 == 0) {
               recoveredValue61 = (int)(0);
               break joinrecoveredValue58;
            } else {
               recoveredValue61 = (int)(1);
               break joinrecoveredValue58;
            }
            }
            int recoveredValue62 = recoveredValue61;
            if (recoveredValue62 == 0) {
               if (recoveredValue31 == 0) {
                  long recoveredValue63 = (recoveredValue30 & 4294967295L);
                  long recoveredValue64 = (recoveredValue63 + 1L);
                  long recoveredValue65 = com.spire.presentation.packages.spruep.spr_u2505__u2528_((com.spire.presentation.packages.spruep)(arg0), (long)(recoveredValue64));
                  com.spire.presentation.packages.spruep.spr_u253F__u2528_((com.spire.presentation.packages.spruep)(arg0));
                  return;
               } else {
                  long recoveredValue66 = (recoveredValue51 & 4294967295L);
                  long recoveredValue67 = (recoveredValue30 & 4294967295L);
                  long recoveredValue68 = (recoveredValue67 - 1L);
                  int recoveredValue69 = (recoveredValue66 > recoveredValue68 ? 1 : recoveredValue66 == recoveredValue68 ? 0 : -1);
                  if (recoveredValue69 >= 0) {
                     long recoveredValue70 = (recoveredValue30 & 4294967295L);
                     long recoveredValue71 = (recoveredValue70 + 1L);
                     long recoveredValue72 = com.spire.presentation.packages.spruep.spr_u2505__u2528_((com.spire.presentation.packages.spruep)(arg0), (long)(recoveredValue71));
                     com.spire.presentation.packages.spruep.spr_u253F__u2528_((com.spire.presentation.packages.spruep)(arg0));
                     return;
                  } else {
                     long recoveredValue73 = (long)(recoveredValue51);
                     looprecoveredValue74: while (true) {
                        int recoveredValue75 = (int)(recoveredValue73);
                        int recoveredValue76 = (int)(recoveredValue73);
                        long recoveredValue77 = recoveredValue27[recoveredValue76];
                        recoveredValue33[recoveredValue75] = recoveredValue77;
                        long recoveredValue78 = (recoveredValue73 + 1L);
                        long recoveredValue79 = recoveredValue78;
                        long recoveredValue80 = (recoveredValue78 & 4294967295L);
                        long recoveredValue81 = (recoveredValue30 & 4294967295L);
                        int recoveredValue82 = (recoveredValue80 > recoveredValue81 ? 1 : recoveredValue80 == recoveredValue81 ? 0 : -1);
                        if (recoveredValue82 < 0) {
                           long recoveredValue83 = (long)(recoveredValue79);
                           recoveredValue73 = recoveredValue83;
                           continue looprecoveredValue74;
                        } else {
                           long recoveredValue84 = (recoveredValue30 & 4294967295L);
                           long recoveredValue85 = (recoveredValue84 + 1L);
                           long recoveredValue86 = com.spire.presentation.packages.spruep.spr_u2505__u2528_((com.spire.presentation.packages.spruep)(arg0), (long)(recoveredValue85));
                           com.spire.presentation.packages.spruep.spr_u253F__u2528_((com.spire.presentation.packages.spruep)(arg0));
                           return;
                        }
                     }
                  }
               }
            } else {
               long recoveredValue87 = (recoveredValue51 & 4294967295L);
               long recoveredValue88 = (recoveredValue30 & 4294967295L);
               int recoveredValue89 = (recoveredValue87 > recoveredValue88 ? 1 : recoveredValue87 == recoveredValue88 ? 0 : -1);
               if (recoveredValue89 >= 0) {
                  if (!(recoveredValue62 == 0)) {
                     int recoveredValue90 = (int)(recoveredValue51);
                     recoveredValue33[recoveredValue90] = 1L;
                     long recoveredValue91 = (recoveredValue51 + 1L);
                     long recoveredValue92 = recoveredValue91;
                     long recoveredValue93 = com.spire.presentation.packages.spruep.spr_u2505__u2528_((com.spire.presentation.packages.spruep)(arg0), (long)(recoveredValue91));
                     return;
                  }
                  if (recoveredValue31 == 0) {
                     long recoveredValue94 = (recoveredValue30 & 4294967295L);
                     long recoveredValue95 = (recoveredValue94 + 1L);
                     long recoveredValue96 = com.spire.presentation.packages.spruep.spr_u2505__u2528_((com.spire.presentation.packages.spruep)(arg0), (long)(recoveredValue95));
                     com.spire.presentation.packages.spruep.spr_u253F__u2528_((com.spire.presentation.packages.spruep)(arg0));
                     return;
                  } else {
                     long recoveredValue97 = (recoveredValue51 & 4294967295L);
                     long recoveredValue98 = (recoveredValue30 & 4294967295L);
                     long recoveredValue99 = (recoveredValue98 - 1L);
                     int recoveredValue100 = (recoveredValue97 > recoveredValue99 ? 1 : recoveredValue97 == recoveredValue99 ? 0 : -1);
                     if (recoveredValue100 >= 0) {
                        long recoveredValue101 = (recoveredValue30 & 4294967295L);
                        long recoveredValue102 = (recoveredValue101 + 1L);
                        long recoveredValue103 = com.spire.presentation.packages.spruep.spr_u2505__u2528_((com.spire.presentation.packages.spruep)(arg0), (long)(recoveredValue102));
                        com.spire.presentation.packages.spruep.spr_u253F__u2528_((com.spire.presentation.packages.spruep)(arg0));
                        return;
                     } else {
                        long recoveredValue104 = (long)(recoveredValue51);
                        looprecoveredValue105: while (true) {
                           int recoveredValue106 = (int)(recoveredValue104);
                           int recoveredValue107 = (int)(recoveredValue104);
                           long recoveredValue108 = recoveredValue27[recoveredValue107];
                           recoveredValue33[recoveredValue106] = recoveredValue108;
                           long recoveredValue109 = (recoveredValue104 + 1L);
                           long recoveredValue110 = recoveredValue109;
                           long recoveredValue111 = (recoveredValue109 & 4294967295L);
                           long recoveredValue112 = (recoveredValue30 & 4294967295L);
                           int recoveredValue113 = (recoveredValue111 > recoveredValue112 ? 1 : recoveredValue111 == recoveredValue112 ? 0 : -1);
                           if (recoveredValue113 < 0) {
                              long recoveredValue114 = (long)(recoveredValue110);
                              recoveredValue104 = recoveredValue114;
                              continue looprecoveredValue105;
                           } else {
                              long recoveredValue115 = (recoveredValue30 & 4294967295L);
                              long recoveredValue116 = (recoveredValue115 + 1L);
                              long recoveredValue117 = com.spire.presentation.packages.spruep.spr_u2505__u2528_((com.spire.presentation.packages.spruep)(arg0), (long)(recoveredValue116));
                              com.spire.presentation.packages.spruep.spr_u253F__u2528_((com.spire.presentation.packages.spruep)(arg0));
                              return;
                           }
                        }
                     }
                  }
               } else {
                  long recoveredValue118 = (long)(recoveredValue51);
                  int recoveredValue119 = (int)(recoveredValue62);
                  looprecoveredValue120: while (true) {
                     int recoveredValue121 = (int)(recoveredValue118);
                     int recoveredValue122 = (int)(recoveredValue118);
                     long recoveredValue123 = recoveredValue27[recoveredValue122];
                     long recoveredValue124 = (recoveredValue123 & 4294967295L);
                     long recoveredValue125 = (recoveredValue124 + 1L);
                     recoveredValue33[recoveredValue121] = recoveredValue125;
                     int recoveredValue126 = (recoveredValue125 > 0L ? 1 : recoveredValue125 == 0L ? 0 : -1);
                     int recoveredValue130;
                     joinrecoveredValue127: {
               if (recoveredValue126 != 0) {
                        recoveredValue130 = (int)(0);
                        break joinrecoveredValue127;
                     } else {
                        recoveredValue130 = (int)(1);
                        break joinrecoveredValue127;
                     }
                     }
                     int recoveredValue131 = recoveredValue130;
                     long recoveredValue132 = (recoveredValue118 + 1L);
                     long recoveredValue133 = recoveredValue132;
                     long recoveredValue134 = (recoveredValue132 & 4294967295L);
                     long recoveredValue135 = (recoveredValue30 & 4294967295L);
                     int recoveredValue136 = (recoveredValue134 > recoveredValue135 ? 1 : recoveredValue134 == recoveredValue135 ? 0 : -1);
                     if (recoveredValue136 >= 0) {
                        if (!(recoveredValue131 == 0)) {
                           int recoveredValue137 = (int)(recoveredValue133);
                           recoveredValue33[recoveredValue137] = 1L;
                           long recoveredValue138 = (recoveredValue133 + 1L);
                           long recoveredValue139 = recoveredValue138;
                           long recoveredValue140 = com.spire.presentation.packages.spruep.spr_u2505__u2528_((com.spire.presentation.packages.spruep)(arg0), (long)(recoveredValue138));
                           return;
                        }
                        if (recoveredValue31 == 0) {
                           long recoveredValue141 = (recoveredValue30 & 4294967295L);
                           long recoveredValue142 = (recoveredValue141 + 1L);
                           long recoveredValue143 = com.spire.presentation.packages.spruep.spr_u2505__u2528_((com.spire.presentation.packages.spruep)(arg0), (long)(recoveredValue142));
                           com.spire.presentation.packages.spruep.spr_u253F__u2528_((com.spire.presentation.packages.spruep)(arg0));
                           return;
                        } else {
                           long recoveredValue144 = (recoveredValue133 & 4294967295L);
                           long recoveredValue145 = (recoveredValue30 & 4294967295L);
                           long recoveredValue146 = (recoveredValue145 - 1L);
                           int recoveredValue147 = (recoveredValue144 > recoveredValue146 ? 1 : recoveredValue144 == recoveredValue146 ? 0 : -1);
                           if (recoveredValue147 >= 0) {
                              long recoveredValue148 = (recoveredValue30 & 4294967295L);
                              long recoveredValue149 = (recoveredValue148 + 1L);
                              long recoveredValue150 = com.spire.presentation.packages.spruep.spr_u2505__u2528_((com.spire.presentation.packages.spruep)(arg0), (long)(recoveredValue149));
                              com.spire.presentation.packages.spruep.spr_u253F__u2528_((com.spire.presentation.packages.spruep)(arg0));
                              return;
                           } else {
                              long recoveredValue151 = (long)(recoveredValue133);
                              looprecoveredValue152: while (true) {
                                 int recoveredValue153 = (int)(recoveredValue151);
                                 int recoveredValue154 = (int)(recoveredValue151);
                                 long recoveredValue155 = recoveredValue27[recoveredValue154];
                                 recoveredValue33[recoveredValue153] = recoveredValue155;
                                 long recoveredValue156 = (recoveredValue151 + 1L);
                                 long recoveredValue157 = recoveredValue156;
                                 long recoveredValue158 = (recoveredValue156 & 4294967295L);
                                 long recoveredValue159 = (recoveredValue30 & 4294967295L);
                                 int recoveredValue160 = (recoveredValue158 > recoveredValue159 ? 1 : recoveredValue158 == recoveredValue159 ? 0 : -1);
                                 if (recoveredValue160 < 0) {
                                    long recoveredValue161 = (long)(recoveredValue157);
                                    recoveredValue151 = recoveredValue161;
                                    continue looprecoveredValue152;
                                 } else {
                                    long recoveredValue162 = (recoveredValue30 & 4294967295L);
                                    long recoveredValue163 = (recoveredValue162 + 1L);
                                    long recoveredValue164 = com.spire.presentation.packages.spruep.spr_u2505__u2528_((com.spire.presentation.packages.spruep)(arg0), (long)(recoveredValue163));
                                    com.spire.presentation.packages.spruep.spr_u253F__u2528_((com.spire.presentation.packages.spruep)(arg0));
                                    return;
                                 }
                              }
                           }
                        }
                     } else {
                        if (recoveredValue131 != 0) {
                           long recoveredValue165 = (long)(recoveredValue133);
                           int recoveredValue166 = (int)(recoveredValue131);
                           recoveredValue118 = recoveredValue165;
                           recoveredValue119 = recoveredValue166;
                           continue looprecoveredValue120;
                        } else {
                           if (!(recoveredValue131 == 0)) {
                              int recoveredValue167 = (int)(recoveredValue133);
                              recoveredValue33[recoveredValue167] = 1L;
                              long recoveredValue168 = (recoveredValue133 + 1L);
                              long recoveredValue169 = recoveredValue168;
                              long recoveredValue170 = com.spire.presentation.packages.spruep.spr_u2505__u2528_((com.spire.presentation.packages.spruep)(arg0), (long)(recoveredValue168));
                              return;
                           }
                           if (recoveredValue31 == 0) {
                              long recoveredValue171 = (recoveredValue30 & 4294967295L);
                              long recoveredValue172 = (recoveredValue171 + 1L);
                              long recoveredValue173 = com.spire.presentation.packages.spruep.spr_u2505__u2528_((com.spire.presentation.packages.spruep)(arg0), (long)(recoveredValue172));
                              com.spire.presentation.packages.spruep.spr_u253F__u2528_((com.spire.presentation.packages.spruep)(arg0));
                              return;
                           } else {
                              long recoveredValue174 = (recoveredValue133 & 4294967295L);
                              long recoveredValue175 = (recoveredValue30 & 4294967295L);
                              long recoveredValue176 = (recoveredValue175 - 1L);
                              int recoveredValue177 = (recoveredValue174 > recoveredValue176 ? 1 : recoveredValue174 == recoveredValue176 ? 0 : -1);
                              if (recoveredValue177 >= 0) {
                                 long recoveredValue178 = (recoveredValue30 & 4294967295L);
                                 long recoveredValue179 = (recoveredValue178 + 1L);
                                 long recoveredValue180 = com.spire.presentation.packages.spruep.spr_u2505__u2528_((com.spire.presentation.packages.spruep)(arg0), (long)(recoveredValue179));
                                 com.spire.presentation.packages.spruep.spr_u253F__u2528_((com.spire.presentation.packages.spruep)(arg0));
                                 return;
                              } else {
                                 long recoveredValue181 = (long)(recoveredValue133);
                                 looprecoveredValue182: while (true) {
                                    int recoveredValue183 = (int)(recoveredValue181);
                                    int recoveredValue184 = (int)(recoveredValue181);
                                    long recoveredValue185 = recoveredValue27[recoveredValue184];
                                    recoveredValue33[recoveredValue183] = recoveredValue185;
                                    long recoveredValue186 = (recoveredValue181 + 1L);
                                    long recoveredValue187 = recoveredValue186;
                                    long recoveredValue188 = (recoveredValue186 & 4294967295L);
                                    long recoveredValue189 = (recoveredValue30 & 4294967295L);
                                    int recoveredValue190 = (recoveredValue188 > recoveredValue189 ? 1 : recoveredValue188 == recoveredValue189 ? 0 : -1);
                                    if (recoveredValue190 < 0) {
                                       long recoveredValue191 = (long)(recoveredValue187);
                                       recoveredValue181 = recoveredValue191;
                                       continue looprecoveredValue182;
                                    } else {
                                       long recoveredValue192 = (recoveredValue30 & 4294967295L);
                                       long recoveredValue193 = (recoveredValue192 + 1L);
                                       long recoveredValue194 = com.spire.presentation.packages.spruep.spr_u2505__u2528_((com.spire.presentation.packages.spruep)(arg0), (long)(recoveredValue193));
                                       com.spire.presentation.packages.spruep.spr_u253F__u2528_((com.spire.presentation.packages.spruep)(arg0));
                                       return;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }


   @sprtea
   public static spruep spr_u322F__u20E0__u2520_/* $VF was: spr㈯⃠┠ */(spruep spruep, long i) {
      spruep spruepx = new spruep(1, spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep));
      long j = 0L;
      long i1 = spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep);

      while (true) {
         long k = i1 - 1L;
         if ((i1 & 4294967295L) <= 0L) {
            spruep.spr_u253F__u2528_/* $VF was: spr┿┨ */(spruepx);
            return spruepx;
         }

         long l;
         j = (l = j << 32) | spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep)[(int)k];
         spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruepx)[(int)k] = j / (i & 4294967295L);
         j %= i & 4294967295L;
         i1 = k;
      }
   }

   @sprtea
   public static spruep spr_u2026__u2528_/* $VF was: spr…┨ */(spruep spruep, int i) {
      if (i == 0) {
         return new spruep(spruep);
      }

      int j = i >> 5;
      int k = i & 31;
      spruep spruepx;
      long l = (
            spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruepx = new spruep(1, (spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep) & 4294967295L) - (j & 4294967295L) + 1L)).length
               & 4294967295L
         )
         - 1L;
      if (k != 0) {
         long j1 = 0L;
         long l1 = l;

         while (true) {
            l = l1 - 1L;
            if ((l1 & 4294967295L) <= 0L) {
               break;
            }

            long i1 = spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep)[(int)(l & 4294967295L) + j];
            spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruepx)[(int)l] = (i1 & 4294967295L) >> i | j1 & 4294967295L;
            j1 = i1 << 32 - i & 4294967295L;
            l1 = l;
         }
      } else {
         long k1 = l;

         while (true) {
            l = k1 - 1L;
            if ((k1 & 4294967295L) <= 0L) {
               break;
            }

            long[] along = spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruepx);
            k1 = l;
            along[(int)l] = spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep)[(int)(l & 4294967295L) + j];
         }
      }

      spruep.spr_u253F__u2528_/* $VF was: spr┿┨ */(spruepx);
      return spruepx;
   }

   @sprtea
   public static void spr_u215B__u2520_/* $VF was: spr⅛┠ */(long[] along, int i, int j, long[] along1, int k, int l, long[] along2, int i1, int j1) {
      long k1;
      long l1 = ((k1 = i) & 4294967295L) + (j & 4294967295L);
      long i2;
      long j2 = ((i2 = k) & 4294967295L) + (l & 4294967295L);
      long k2;
      long l2 = ((k2 = i1) & 4294967295L) + (j1 & 4294967295L);

      for (long i4 = k1; (i4 & 4294967295L) < (l1 & 4294967295L); i4 = k1) {
         if ((along[(int)k1] & 4294967295L) == 0L) {
            i4 = k1;
         } else {
            long i3 = 0L;
            long j3 = k2;

            long k3;
            for (long l3 = k3 = i2; (l3 & 4294967295L) < (j2 & 4294967295L) && (j3 & 4294967295L) < (l2 & 4294967295L); l3 = k3) {
               i3 += (along[(int)k1] & 4294967295L) * (along1[(int)k3] & 4294967295L) + (along2[(int)j3] & 4294967295L);
               i3 = (along2[(int)j3] = i3) >>> 32;
               k3++;
               j3++;
            }

            if (i3 != 0L && (j3 & 4294967295L) < (l2 & 4294967295L)) {
               along2[(int)j3] = i3;
            }

            i4 = k1;
         }

         k1 = i4 + 1L;
         k2++;
      }
   }

   @sprtea
   public static spruep[] spr_u2103__u2520_/* $VF was: spr℃┠ */(spruep spruep, spruep spruep2) {
      if (spr_u322F__u20E0__u2528_/* $VF was: spr㈯⃠┨ */(spruep, spruep) == -1) {
         spruep[] aspruep2 = new spruep[2];
         boolean flag = true;
         aspruep2[0] = spruep.spr_u250E__u2528_/* $VF was: spr┎┨ */(0);
         boolean flag2 = true;
         aspruep2[1] = new spruep(spruep);
         return aspruep2;
      }

      spruep.spr_u253F__u2528_/* $VF was: spr┿┨ */(spruep);
      spruep.spr_u253F__u2528_/* $VF was: spr┿┨ */(spruep);
      if ((spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep) & 4294967295L) == 1L) {
         return spr_u2159__u2520_/* $VF was: spr⅙┠ */(spruep, spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep)[0]);
      }

      long i = (spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep) & 4294967295L) + 1L;
      int j = (int)(spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep) & 4294967295L) + 1;
      long k = 2147483648L;
      long l = spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep)[(int)(spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep) & 4294967295L) - 1];
      int i1 = 0;
      int j1 = (int)(spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep) & 4294967295L) - (int)(spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep) & 4294967295L);
      long j5 = k;

      while ((j5 & 4294967295L) != 0L && (l & 4294967295L & k & 4294967295L) == 0L) {
         j5 = k & 4294967295L;
         i1++;
         j5 = k = j5 >> 1;
      }

      spruep spruepx = new spruep(1, (spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep) & 4294967295L) - (spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep) & 4294967295L) + 1L);
      spruep spruepxx;
      long[] along = spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruepxx = spruep.spr_u253A__u2528_/* $VF was: spr┺┨ */(spruep, i1));
      spruep = spruep.spr_u253A__u2528_/* $VF was: spr┺┨ */(spruep, i1);
      int k1 = (int)((i & 4294967295L) - (spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep) & 4294967295L));
      int l1 = (int)(i & 4294967295L) - 1;
      long i2 = spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep)[(int)(spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep) & 4294967295L) - 1];
      long j2 = spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep)[(int)(spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep) & 4294967295L) - 2] & 4294967295L;

      for (int l4 = k1; l4 > 0; l4 = --k1) {
         long k2;
         long l2 = (k2 = ((along[l1] & 4294967295L) << 32) + (along[l1 - 1] & 4294967295L)) / (i2 & 4294967295L);
         long i3 = k2 % (i2 & 4294967295L);

         for (long i5 = l2; i5 == 4294967296L || l2 * j2 > (i3 << 32) + (along[l1 - 2] & 4294967295L); i5 = l2) {
            l2--;
            if ((i3 += i2 & 4294967295L) >= 4294967296L) {
               break;
            }
         }

         long k3 = 0L;
         int l3 = l1 - j + 1;
         long i4 = 0L;
         long j4 = l2;

         do {
            i4 += (spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep)[(int)k3] & 4294967295L) * (j4 & 4294967295L);
            long j3 = along[l3];
            along[l3] = (along[l3] & 4294967295L) - (i4 & 4294967295L);
            i4 >>>= 32;
            if ((along[l3] & 4294967295L) > (j3 & 4294967295L)) {
               i4++;
            }

            l3++;
         } while ((++k3 & 4294967295L) < j);

         l3 = l1 - j + 1;
         k3 = 0L;
         if (i4 != 0L) {
            j4--;
            long k4 = 0L;

            do {
               k4 = (along[l3] & 4294967295L) + (spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep)[(int)k3] & 4294967295L) + k4;
               along[l3] = k4;
               k4 >>>= 32;
               l3++;
            } while ((++k3 & 4294967295L) < j);
         }

         long[] along1 = spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruepx);
         int k5 = j1--;
         l1--;
         along1[k5] = j4;
      }

      spruep.spr_u253F__u2528_/* $VF was: spr┿┨ */(spruepx);
      spruep.spr_u253F__u2528_/* $VF was: spr┿┨ */(spruepxx);
      spruep[] aspruep1 = new spruep[2];
      boolean flag1 = true;
      aspruep1[0] = spruepx;
      aspruep1[1] = spruepxx;
      spruep[] aspruep = aspruep1;
      if (i1 != 0) {
         aspruep[1] = spruep.spr_u244A__u2528_/* $VF was: spr⑊┨ */(spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(aspruep[1])[0] >> i1);
      }

      return aspruep;
   }

   @sprtea
   public static void spr_u2243__u2528_/* $VF was: spr≃┨ */(spruep spruep, spruep spruep2) {
      long[] along = spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep);
      long[] along1 = spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep2);
      long i = 0L;
      long j = 0L;

      long l;
      do {
         long k;
         boolean flag;
         long[] along2;
         if ((k = ((k = along1[(int)i]) & 4294967295L) + (j & 4294967295L)) < (j & 4294967295L)) {
            flag = true;
            along2 = along;
         } else {
            flag = false;
            along2 = along;
         }

         if (flag | (along2[(int)i] = (along[(int)i] & 4294967295L) - (k & 4294967295L)) > ~(k & 4294967295L)) {
            j = 1L;
            l = i;
         } else {
            j = 0L;
            l = i;
         }
      } while (((i = l + 1L) & 4294967295L) < (spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep2) & 4294967295L));

      if (i != spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep) && (int)(j & 4294967295L) == 1) {
         long previousIndex;
         do {
            along[(int)i]--;
            previousIndex = i++;
         } while ((along[(int)previousIndex] & 4294967295L) == 0L && (i & 4294967295L) < (spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep) & 4294967295L));
      }

      spruep spruepx = spruep;

      while (
         (spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruepx) & 4294967295L) > 0L
            && (spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep)[(int)(spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep) & 4294967295L) - 1] & 4294967295L) == 0L
      ) {
         spruepx = spruep;
         spruep.spr_u2523__u2528_/* $VF was: spr┣┨ */(spruep);
      }

      if ((spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep) & 4294967295L) == 0L) {
         spruep.spr_u2519__u2528_/* $VF was: spr┙┨ */(spruep);
      }
   }

   @sprtea
   public static void spr_u2525__u2528_/* $VF was: spr┥┨ */(spruep spruep, long[][] along) {
      long[] along1 = along[0];
      along[0] = spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep);
      long[] along2 = spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep);
      long i = spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep);
      spruep.spr_u2122__u2528_/* $VF was: spr™┨ */(spruep, along1);
      long j = along1.length;

      long k;
      for (long k4 = k = 0L; (k4 & 4294967295L) < (j & 4294967295L); k4 = ++k) {
         along1[(int)k] = 0L;
      }

      k = 0L;
      long l = 0L;

      long i1;
      for (long k3 = i1 = 0L; (k3 & 4294967295L) < (i & 4294967295L); k3 = i1) {
         if ((along2[(int)k] & 4294967295L) == 0L) {
            k3 = i1;
         } else {
            long j1 = 0L;
            long k1 = along2[(int)k];
            long l1 = (k & 4294967295L) + 1L;
            long i2 = (l & 4294967295L) + 2L * (i1 & 4294967295L) + 1L;

            long j2;
            for (long l3 = j2 = (i1 & 4294967295L) + 1L; (l3 & 4294967295L) < (i & 4294967295L); l3 = j2) {
               j1 += (k1 & 4294967295L) * (along2[(int)l1] & 4294967295L) + (along1[(int)i2] & 4294967295L);
               j1 = (along1[(int)i2] = j1) >>> 32;
               j2++;
               i2++;
               l1++;
            }

            if (j1 != 0L) {
               along1[(int)i2] = j1;
            }

            k3 = i1;
         }

         i1 = k3 + 1L;
         k++;
      }

      l = 0L;
      long k2 = 0L;

      for (long i4 = l; (i4 & 4294967295L) < (j & 4294967295L); i4 = ++l) {
         i1 = along1[(int)l];
         along1[(int)l] = i1 << 1 & 4294967295L | k2 & 4294967295L;
         k2 = (i1 & 4294967295L) >> 31;
      }

      if ((k2 & 4294967295L) != 0L) {
         along1[(int)l] = k2;
      }

      k = 0L;
      l = 0L;
      long l2 = (k & 4294967295L) + (i & 4294967295L);

      for (long j4 = k; (j4 & 4294967295L) < (l2 & 4294967295L); j4 = k) {
         long i3;
         long l4 = i3 = (along2[(int)k] & 4294967295L) * (along2[(int)k] & 4294967295L) + (along1[(int)l] & 4294967295L);
         along1[(int)l] = i3;
         i3 = l4 >>> 32;
         along1[(int)(++l)] = (along1[(int)(++l)] & 4294967295L) + (i3 & 4294967295L);
         if ((along1[(int)l] & 4294967295L) < (i3 & 4294967295L)) {
            long j3 = l;
            long[] along3 = along1;
            along1[(int)(++j3)]++;

            while ((along3[(int)(j3++)] & 4294967295L) == 0L) {
               along3 = along1;
               along1[(int)j3]++;
            }
         }

         k++;
         l++;
      }

      spruep.spr_u2513__u2528_/* $VF was: spr┓┨ */(spruep, 1);
      long[] along4 = along1;

      while (
         (along4[(int)(spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep) & 4294967295L) - 1] & 4294967295L) == 0L
            && (spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep) & 4294967295L) > 1L
      ) {
         along4 = along1;
         spruep.spr_u2523__u2528_/* $VF was: spr┣┨ */(spruep);
      }
   }

   @sprtea
   public static void spr_u250F__u2528_/* $VF was: spr┏┨ */(long[] along, long i, long j, long[] along1, long k, long l, long[] along2, long i1) {
      long j1 = i;
      long k1 = (i & 4294967295L) + (j & 4294967295L);
      long l1 = k;
      long i2 = (k & 4294967295L) + (l & 4294967295L);
      long j2 = i1;

      for (long k3 = j1; (k3 & 4294967295L) < (k1 & 4294967295L); k3 = j1) {
         if ((along[(int)j1] & 4294967295L) == 0L) {
            k3 = j1;
         } else {
            long k2 = 0L;
            long l2 = j2;

            long i3;
            for (long j3 = i3 = l1; (j3 & 4294967295L) < (i2 & 4294967295L); j3 = i3) {
               k2 += (along[(int)j1] & 4294967295L) * (along1[(int)i3] & 4294967295L) + (along2[(int)l2] & 4294967295L);
               k2 = (along2[(int)l2] = k2) >>> 32;
               i3++;
               l2++;
            }

            if (k2 != 0L) {
               along2[(int)l2] = k2;
            }

            k3 = j1;
         }

         j1 = k3 + 1L;
         j2++;
      }
   }

   @sprtea
   public static spruep spr_u2528__u2528_/* $VF was: spr┨┨ */(spruep spruep, spruep spruep2) {
      spruep spruepx;
      long[] along = spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruepx = new spruep(1, spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep)));
      long[] along1 = spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep);
      long[] along2 = spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep2);
      long i = 0L;
      long j = 0L;

      long l;
      do {
         long k;
         boolean flag;
         long[] along3;
         if ((k = ((k = along2[(int)i]) & 4294967295L) + (j & 4294967295L)) < (j & 4294967295L)) {
            flag = true;
            along3 = along;
         } else {
            flag = false;
            along3 = along;
         }

         if (flag | (along3[(int)i] = (along1[(int)i] & 4294967295L) - (k & 4294967295L)) > ~(k & 4294967295L)) {
            j = 1L;
            l = i;
         } else {
            j = 0L;
            l = i;
         }
      } while (((i = l + 1L) & 4294967295L) < (spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep2) & 4294967295L));

      if (i == spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep)) {
         spruep.spr_u253F__u2528_/* $VF was: spr┿┨ */(spruepx);
         return spruepx;
      }

      if ((j & 4294967295L) == 1L) {
         do {
            along[(int)i] = (along1[(int)i] & 4294967295L) - 1L;
         } while ((along1[(int)(i++)] & 4294967295L) == 0L && (i & 4294967295L) < (spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep) & 4294967295L));

         if (i == spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep)) {
            spruep.spr_u253F__u2528_/* $VF was: spr┿┨ */(spruepx);
            return spruepx;
         }
      }

      do {
         along[(int)i] = along1[(int)i];
      } while ((++i & 4294967295L) < (spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep) & 4294967295L));

      spruep.spr_u253F__u2528_/* $VF was: spr┿┨ */(spruepx);
      return spruepx;
   }

      public static com.spire.presentation.packages.spruep spr_u252E__u2528_(com.spire.presentation.packages.spruep arg0, com.spire.presentation.packages.spruep arg1) {
      com.spire.presentation.packages.spruep recoveredValue0 = arg0;
      com.spire.presentation.packages.spruep recoveredValue1 = arg1;
      com.spire.presentation.packages.spruep recoveredValue2 = arg1;
      com.spire.presentation.packages.spruep recoveredValue3 = (com.spire.presentation.packages.spruep)(recoveredValue0);
      com.spire.presentation.packages.spruep recoveredValue4 = (com.spire.presentation.packages.spruep)(recoveredValue1);
      com.spire.presentation.packages.spruep recoveredValue5 = (com.spire.presentation.packages.spruep)(recoveredValue2);
      com.spire.presentation.packages.spruep recoveredValue6 = (com.spire.presentation.packages.spruep)(recoveredValue0);
      looprecoveredValue7: while (true) {
         long recoveredValue8 = com.spire.presentation.packages.spruep.spr_u00AE__u2521_((com.spire.presentation.packages.spruep)(recoveredValue6));
         long recoveredValue9 = (recoveredValue8 & 4294967295L);
         int recoveredValue10 = (recoveredValue9 > 1L ? 1 : recoveredValue9 == 1L ? 0 : -1);
         if (recoveredValue10 <= 0) {
            boolean recoveredValue11 = com.spire.presentation.packages.spruep.spr_u00A7__u2521_((com.spire.presentation.packages.spruep)(recoveredValue3), (long)(0L));
            if (!((recoveredValue11 ? 1 : 0) == 0)) {
               return (com.spire.presentation.packages.spruep)(recoveredValue5);
            }
            long[] recoveredValue12 = com.spire.presentation.packages.spruep.spr_u2587__u2528_((com.spire.presentation.packages.spruep)(recoveredValue3));
            long recoveredValue13 = recoveredValue12[0];
            long recoveredValue14 = recoveredValue13;
            long recoveredValue15 = com.spire.presentation.packages.spruep.spr_u2042__u2521_((com.spire.presentation.packages.spruep)(recoveredValue4), (long)(recoveredValue14));
            long recoveredValue16 = recoveredValue15;
            int recoveredValue17 = 0;
            long recoveredValue18 = (long)(recoveredValue14);
            long recoveredValue19 = (long)(recoveredValue16);
            int recoveredValue20 = (int)(recoveredValue17);
            long recoveredValue21 = (long)(recoveredValue16);
            looprecoveredValue22: while (true) {
               long recoveredValue23 = (recoveredValue21 & 4294967295L);
               long recoveredValue24 = (recoveredValue18 & 4294967295L);
               long recoveredValue25 = (recoveredValue23 | recoveredValue24);
               long recoveredValue26 = (recoveredValue25 & 1L);
               int recoveredValue27 = (recoveredValue26 > 0L ? 1 : recoveredValue26 == 0L ? 0 : -1);
               if (recoveredValue27 != 0) {
                  long recoveredValue28 = (long)(recoveredValue18);
                  long recoveredValue29 = (long)(recoveredValue19);
                  long recoveredValue30 = (long)(recoveredValue19);
                  looprecoveredValue31: while (true) {
                     long recoveredValue32 = (recoveredValue30 & 4294967295L);
                     int recoveredValue33 = (recoveredValue32 > 0L ? 1 : recoveredValue32 == 0L ? 0 : -1);
                     if (recoveredValue33 == 0) {
                        long recoveredValue34 = (recoveredValue28 << recoveredValue20);
                        long recoveredValue35 = (recoveredValue34 & 4294967295L);
                        com.spire.presentation.packages.spruep recoveredValue36 = com.spire.presentation.packages.spruep.spr_u244A__u2528_((long)(recoveredValue35));
                        return (com.spire.presentation.packages.spruep)(recoveredValue36);
                     } else {
                        long recoveredValue37 = (long)(recoveredValue29);
                        long recoveredValue38 = (long)(recoveredValue29);
                        looprecoveredValue39: while (true) {
                           long recoveredValue40 = (recoveredValue38 & 4294967295L);
                           long recoveredValue41 = (recoveredValue40 & 1L);
                           int recoveredValue42 = (recoveredValue41 > 0L ? 1 : recoveredValue41 == 0L ? 0 : -1);
                           if (recoveredValue42 != 0) {
                              long recoveredValue43 = (long)(recoveredValue28);
                              long recoveredValue44 = (long)(recoveredValue28);
                              looprecoveredValue45: while (true) {
                                 long recoveredValue46 = (recoveredValue44 & 4294967295L);
                                 long recoveredValue47 = (recoveredValue46 & 1L);
                                 int recoveredValue48 = (recoveredValue47 > 0L ? 1 : recoveredValue47 == 0L ? 0 : -1);
                                 if (recoveredValue48 != 0) {
                                    long recoveredValue49 = (recoveredValue37 & 4294967295L);
                                    long recoveredValue50 = (recoveredValue43 & 4294967295L);
                                    int recoveredValue51 = (recoveredValue49 > recoveredValue50 ? 1 : recoveredValue49 == recoveredValue50 ? 0 : -1);
                                    if (recoveredValue51 < 0) {
                                       long recoveredValue52 = (recoveredValue43 & 4294967295L);
                                       long recoveredValue53 = (recoveredValue37 & 4294967295L);
                                       long recoveredValue54 = (recoveredValue52 - recoveredValue53);
                                       long recoveredValue55 = (recoveredValue54 >> 1);
                                       long recoveredValue56 = recoveredValue55;
                                       long recoveredValue57 = (long)(recoveredValue56);
                                       long recoveredValue58 = (long)(recoveredValue37);
                                       long recoveredValue59 = (long)(recoveredValue37);
                                       recoveredValue28 = recoveredValue57;
                                       recoveredValue29 = recoveredValue58;
                                       recoveredValue30 = recoveredValue59;
                                       continue looprecoveredValue31;
                                    } else {
                                       long recoveredValue60 = (recoveredValue37 & 4294967295L);
                                       long recoveredValue61 = (recoveredValue43 & 4294967295L);
                                       long recoveredValue62 = (recoveredValue60 - recoveredValue61);
                                       long recoveredValue63 = (recoveredValue62 >> 1);
                                       long recoveredValue64 = recoveredValue63;
                                       long recoveredValue65 = (long)(recoveredValue43);
                                       long recoveredValue66 = (long)(recoveredValue64);
                                       long recoveredValue67 = (long)(recoveredValue63);
                                       recoveredValue28 = recoveredValue65;
                                       recoveredValue29 = recoveredValue66;
                                       recoveredValue30 = recoveredValue67;
                                       continue looprecoveredValue31;
                                    }
                                 } else {
                                    long recoveredValue68 = (recoveredValue43 & 4294967295L);
                                    long recoveredValue69 = (recoveredValue68 >> 1);
                                    long recoveredValue70 = recoveredValue69;
                                    long recoveredValue71 = (long)(recoveredValue70);
                                    long recoveredValue72 = (long)(recoveredValue69);
                                    recoveredValue43 = recoveredValue71;
                                    recoveredValue44 = recoveredValue72;
                                    continue looprecoveredValue45;
                                 }
                              }
                           } else {
                              long recoveredValue73 = (recoveredValue37 & 4294967295L);
                              long recoveredValue74 = (recoveredValue73 >> 1);
                              long recoveredValue75 = recoveredValue74;
                              long recoveredValue76 = (long)(recoveredValue75);
                              long recoveredValue77 = (long)(recoveredValue74);
                              recoveredValue37 = recoveredValue76;
                              recoveredValue38 = recoveredValue77;
                              continue looprecoveredValue39;
                           }
                        }
                     }
                  }
               } else {
                  long recoveredValue78 = (recoveredValue19 & 4294967295L);
                  long recoveredValue79 = (recoveredValue78 >> 1);
                  long recoveredValue80 = recoveredValue79;
                  long recoveredValue81 = (recoveredValue18 & 4294967295L);
                  int recoveredValue82 = recoveredValue20 + (1);
                  long recoveredValue83 = (recoveredValue81 >> 1);
                  long recoveredValue84 = recoveredValue83;
                  long recoveredValue85 = (long)(recoveredValue84);
                  long recoveredValue86 = (long)(recoveredValue80);
                  int recoveredValue87 = (int)(recoveredValue82);
                  long recoveredValue88 = (long)(recoveredValue80);
                  recoveredValue18 = recoveredValue85;
                  recoveredValue19 = recoveredValue86;
                  recoveredValue20 = recoveredValue87;
                  recoveredValue21 = recoveredValue88;
                  continue looprecoveredValue22;
               }
            }
         } else {
            com.spire.presentation.packages.spruep recoveredValue89 = recoveredValue3;
            com.spire.presentation.packages.spruep recoveredValue90 = com.spire.presentation.packages.spruep.spr_u215C__u2528_((com.spire.presentation.packages.spruep)(recoveredValue4), (com.spire.presentation.packages.spruep)(recoveredValue3));
            com.spire.presentation.packages.spruep recoveredValue91 = recoveredValue90;
            com.spire.presentation.packages.spruep recoveredValue92 = recoveredValue89;
            com.spire.presentation.packages.spruep recoveredValue93 = (com.spire.presentation.packages.spruep)(recoveredValue91);
            com.spire.presentation.packages.spruep recoveredValue94 = (com.spire.presentation.packages.spruep)(recoveredValue92);
            com.spire.presentation.packages.spruep recoveredValue95 = (com.spire.presentation.packages.spruep)(recoveredValue89);
            com.spire.presentation.packages.spruep recoveredValue96 = (com.spire.presentation.packages.spruep)(recoveredValue91);
            recoveredValue3 = recoveredValue93;
            recoveredValue4 = recoveredValue94;
            recoveredValue5 = recoveredValue95;
            recoveredValue6 = recoveredValue96;
            continue looprecoveredValue7;
         }
      }
   }


   @sprtea
   public static int spr_u322F__u20E0__u2528_/* $VF was: spr㈯⃠┨ */(spruep spruep, spruep spruep2) {
      long i = spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep);
      long j = spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep2);
      long l = i;

      while ((l & 4294967295L) > 0L && (spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep)[(int)(i & 4294967295L) - 1] & 4294967295L) == 0L) {
         l = --i;
      }

      l = j;

      while ((l & 4294967295L) > 0L && (spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep2)[(int)(j & 4294967295L) - 1] & 4294967295L) == 0L) {
         l = --j;
      }

      if ((i & 4294967295L) == 0L && (j & 4294967295L) == 0L) {
         return 0;
      }

      if ((i & 4294967295L) < (j & 4294967295L)) {
         return -1;
      }

      if ((i & 4294967295L) > (j & 4294967295L)) {
         return 1;
      }

      long k;
      l = k = (i & 4294967295L) - 1L;

      while ((l & 4294967295L) != 0L && spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep)[(int)k] == spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep2)[(int)k]) {
         l = --k;
      }

      if ((spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep)[(int)k] & 4294967295L) < (spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep2)[(int)k] & 4294967295L)) {
         return -1;
      } else {
         return (spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep)[(int)k] & 4294967295L) > (spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep2)[(int)k] & 4294967295L) ? 1 : 0;
      }
   }

   @sprtea
   public static spruep spr_u2157__u2528_/* $VF was: spr⅗┨ */(spruep spruep, int i) {
      if (i == 0) {
         return new spruep(spruep, (spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep) & 4294967295L) + 1L);
      }

      int j = i >> 5;
      i &= 31;
      spruep spruepx = new spruep(1, (spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep) & 4294967295L) + 1L + (j & 4294967295L));
      long k = 0L;
      long l = spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep);
      spruep spruepxx;
      if (i != 0) {
         long j1 = 0L;

         for (long l1 = k; (l1 & 4294967295L) < (l & 4294967295L); l1 = ++k) {
            long i1 = spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep)[(int)k];
            spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruepx)[(int)(k & 4294967295L) + j] = i1 << i & 4294967295L | j1 & 4294967295L;
            j1 = (i1 & 4294967295L) >> 32 - i;
         }

         spruepxx = spruepx;
         spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruepx)[(int)(k & 4294967295L) + j] = j1;
      } else {
         for (long k1 = k; (k1 & 4294967295L) < (l & 4294967295L); k1 = ++k) {
            spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruepx)[(int)(k & 4294967295L) + j] = spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep)[(int)(k & 4294967295L)];
         }

         spruepxx = spruepx;
      }

      spruep.spr_u253F__u2528_/* $VF was: spr┿┨ */(spruepxx);
      return spruepx;
   }

      public static com.spire.presentation.packages.spruep spr_u2533__u2528_(com.spire.presentation.packages.spruep arg0, com.spire.presentation.packages.spruep arg1) {
      long recoveredValue0 = 0L;
      long recoveredValue1 = com.spire.presentation.packages.spruep.spr_u00AE__u2521_((com.spire.presentation.packages.spruep)(arg0));
      long recoveredValue2 = (recoveredValue1 & 4294967295L);
      long recoveredValue3 = com.spire.presentation.packages.spruep.spr_u00AE__u2521_((com.spire.presentation.packages.spruep)(arg1));
      long recoveredValue4 = (recoveredValue3 & 4294967295L);
      int recoveredValue5 = (recoveredValue2 > recoveredValue4 ? 1 : recoveredValue2 == recoveredValue4 ? 0 : -1);
      long[] recoveredValue25;
      long[] recoveredValue26;
      long recoveredValue27;
      long recoveredValue28;
      joinrecoveredValue6: {
if (recoveredValue5 >= 0) {
         long[] recoveredValue7 = com.spire.presentation.packages.spruep.spr_u2587__u2528_((com.spire.presentation.packages.spruep)(arg0));
         long[] recoveredValue8 = recoveredValue7;
         long recoveredValue9 = com.spire.presentation.packages.spruep.spr_u00AE__u2521_((com.spire.presentation.packages.spruep)(arg0));
         long recoveredValue10 = recoveredValue9;
         long[] recoveredValue11 = com.spire.presentation.packages.spruep.spr_u2587__u2528_((com.spire.presentation.packages.spruep)(arg1));
         long[] recoveredValue12 = recoveredValue11;
         long recoveredValue13 = com.spire.presentation.packages.spruep.spr_u00AE__u2521_((com.spire.presentation.packages.spruep)(arg1));
         long recoveredValue14 = recoveredValue13;
         recoveredValue25 = (long[])(recoveredValue8);
recoveredValue26 = (long[])(recoveredValue12);
recoveredValue27 = (long)(recoveredValue14);
recoveredValue28 = (long)(recoveredValue10);
         break joinrecoveredValue6;
      } else {
         long[] recoveredValue16 = com.spire.presentation.packages.spruep.spr_u2587__u2528_((com.spire.presentation.packages.spruep)(arg1));
         long[] recoveredValue17 = recoveredValue16;
         long recoveredValue18 = com.spire.presentation.packages.spruep.spr_u00AE__u2521_((com.spire.presentation.packages.spruep)(arg1));
         long recoveredValue19 = recoveredValue18;
         long[] recoveredValue20 = com.spire.presentation.packages.spruep.spr_u2587__u2528_((com.spire.presentation.packages.spruep)(arg0));
         long[] recoveredValue21 = recoveredValue20;
         long recoveredValue22 = com.spire.presentation.packages.spruep.spr_u00AE__u2521_((com.spire.presentation.packages.spruep)(arg0));
         long recoveredValue23 = recoveredValue22;
         recoveredValue25 = (long[])(recoveredValue17);
recoveredValue26 = (long[])(recoveredValue21);
recoveredValue27 = (long)(recoveredValue23);
recoveredValue28 = (long)(recoveredValue19);
         break joinrecoveredValue6;
      }
      }
      com.spire.presentation.packages.spruep recoveredValue32 = new com.spire.presentation.packages.spruep((int)(1), (long)(((((recoveredValue28 & 4294967295L)) + 1L))));
      com.spire.presentation.packages.spruep recoveredValue33 = recoveredValue32;
      long[] recoveredValue34 = com.spire.presentation.packages.spruep.spr_u2587__u2528_((com.spire.presentation.packages.spruep)(recoveredValue32));
      long[] recoveredValue35 = recoveredValue34;
      long recoveredValue36 = 0L;
      long recoveredValue37 = (long)(recoveredValue0);
      long recoveredValue38 = (long)(recoveredValue36);
      looprecoveredValue39: while (true) {
         int recoveredValue40 = (int)(recoveredValue37);
         long recoveredValue41 = recoveredValue25[recoveredValue40];
         long recoveredValue42 = (recoveredValue41 & 4294967295L);
         int recoveredValue43 = (int)(recoveredValue37);
         long recoveredValue44 = recoveredValue26[recoveredValue43];
         long recoveredValue45 = (recoveredValue44 & 4294967295L);
         long recoveredValue46 = (recoveredValue42 + recoveredValue45);
         long recoveredValue47 = (recoveredValue46 + recoveredValue38);
         long recoveredValue48 = recoveredValue47;
         int recoveredValue49 = (int)(recoveredValue37);
         recoveredValue35[recoveredValue49] = recoveredValue48;
         long recoveredValue50 = (recoveredValue48 >>> 32);
         long recoveredValue51 = recoveredValue50;
         long recoveredValue52 = (recoveredValue37 + 1L);
         long recoveredValue53 = recoveredValue52;
         long recoveredValue54 = (recoveredValue52 & 4294967295L);
         long recoveredValue55 = (recoveredValue27 & 4294967295L);
         int recoveredValue56 = (recoveredValue54 > recoveredValue55 ? 1 : recoveredValue54 == recoveredValue55 ? 0 : -1);
         if (recoveredValue56 < 0) {
            long recoveredValue57 = (long)(recoveredValue53);
            long recoveredValue58 = (long)(recoveredValue51);
            recoveredValue37 = recoveredValue57;
            recoveredValue38 = recoveredValue58;
            continue looprecoveredValue39;
         } else {
            int recoveredValue59 = (recoveredValue51 > 0L ? 1 : recoveredValue51 == 0L ? 0 : -1);
            int recoveredValue63;
            joinrecoveredValue60: {
      if (recoveredValue59 == 0) {
               recoveredValue63 = (int)(0);
               break joinrecoveredValue60;
            } else {
               recoveredValue63 = (int)(1);
               break joinrecoveredValue60;
            }
            }
            int recoveredValue64 = recoveredValue63;
            if (recoveredValue64 == 0) {
               long recoveredValue65 = (recoveredValue53 & 4294967295L);
               long recoveredValue66 = (recoveredValue28 & 4294967295L);
               int recoveredValue67 = (recoveredValue65 > recoveredValue66 ? 1 : recoveredValue65 == recoveredValue66 ? 0 : -1);
               if (recoveredValue67 >= 0) {
                  com.spire.presentation.packages.spruep.spr_u253F__u2528_((com.spire.presentation.packages.spruep)(recoveredValue33));
                  return (com.spire.presentation.packages.spruep)(recoveredValue33);
               } else {
                  long recoveredValue68 = (long)(recoveredValue53);
                  looprecoveredValue69: while (true) {
                     int recoveredValue70 = (int)(recoveredValue68);
                     int recoveredValue71 = (int)(recoveredValue68);
                     long recoveredValue72 = recoveredValue25[recoveredValue71];
                     recoveredValue35[recoveredValue70] = recoveredValue72;
                     long recoveredValue73 = (recoveredValue68 + 1L);
                     long recoveredValue74 = recoveredValue73;
                     long recoveredValue75 = (recoveredValue73 & 4294967295L);
                     long recoveredValue76 = (recoveredValue28 & 4294967295L);
                     int recoveredValue77 = (recoveredValue75 > recoveredValue76 ? 1 : recoveredValue75 == recoveredValue76 ? 0 : -1);
                     if (recoveredValue77 < 0) {
                        long recoveredValue78 = (long)(recoveredValue74);
                        recoveredValue68 = recoveredValue78;
                        continue looprecoveredValue69;
                     } else {
                        com.spire.presentation.packages.spruep.spr_u253F__u2528_((com.spire.presentation.packages.spruep)(recoveredValue33));
                        return (com.spire.presentation.packages.spruep)(recoveredValue33);
                     }
                  }
               }
            } else {
               long recoveredValue79 = (recoveredValue53 & 4294967295L);
               long recoveredValue80 = (recoveredValue28 & 4294967295L);
               int recoveredValue81 = (recoveredValue79 > recoveredValue80 ? 1 : recoveredValue79 == recoveredValue80 ? 0 : -1);
               if (recoveredValue81 >= 0) {
                  if (!(recoveredValue64 == 0)) {
                     int recoveredValue82 = (int)(recoveredValue53);
                     recoveredValue35[recoveredValue82] = 1L;
                     long recoveredValue83 = (recoveredValue53 + 1L);
                     long recoveredValue84 = recoveredValue83;
                     long recoveredValue85 = com.spire.presentation.packages.spruep.spr_u2505__u2528_((com.spire.presentation.packages.spruep)(recoveredValue33), (long)(recoveredValue83));
                     return (com.spire.presentation.packages.spruep)(recoveredValue33);
                  }
                  long recoveredValue86 = (recoveredValue53 & 4294967295L);
                  long recoveredValue87 = (recoveredValue28 & 4294967295L);
                  int recoveredValue88 = (recoveredValue86 > recoveredValue87 ? 1 : recoveredValue86 == recoveredValue87 ? 0 : -1);
                  if (recoveredValue88 >= 0) {
                     com.spire.presentation.packages.spruep.spr_u253F__u2528_((com.spire.presentation.packages.spruep)(recoveredValue33));
                     return (com.spire.presentation.packages.spruep)(recoveredValue33);
                  } else {
                     long recoveredValue89 = (long)(recoveredValue53);
                     looprecoveredValue90: while (true) {
                        int recoveredValue91 = (int)(recoveredValue89);
                        int recoveredValue92 = (int)(recoveredValue89);
                        long recoveredValue93 = recoveredValue25[recoveredValue92];
                        recoveredValue35[recoveredValue91] = recoveredValue93;
                        long recoveredValue94 = (recoveredValue89 + 1L);
                        long recoveredValue95 = recoveredValue94;
                        long recoveredValue96 = (recoveredValue94 & 4294967295L);
                        long recoveredValue97 = (recoveredValue28 & 4294967295L);
                        int recoveredValue98 = (recoveredValue96 > recoveredValue97 ? 1 : recoveredValue96 == recoveredValue97 ? 0 : -1);
                        if (recoveredValue98 < 0) {
                           long recoveredValue99 = (long)(recoveredValue95);
                           recoveredValue89 = recoveredValue99;
                           continue looprecoveredValue90;
                        } else {
                           com.spire.presentation.packages.spruep.spr_u253F__u2528_((com.spire.presentation.packages.spruep)(recoveredValue33));
                           return (com.spire.presentation.packages.spruep)(recoveredValue33);
                        }
                     }
                  }
               } else {
                  long recoveredValue100 = (long)(recoveredValue53);
                  int recoveredValue101 = (int)(recoveredValue64);
                  looprecoveredValue102: while (true) {
                     int recoveredValue103 = (int)(recoveredValue100);
                     int recoveredValue104 = (int)(recoveredValue100);
                     long recoveredValue105 = recoveredValue25[recoveredValue104];
                     long recoveredValue106 = (recoveredValue105 & 4294967295L);
                     long recoveredValue107 = (recoveredValue106 + 1L);
                     recoveredValue35[recoveredValue103] = recoveredValue107;
                     int recoveredValue108 = (recoveredValue107 > 0L ? 1 : recoveredValue107 == 0L ? 0 : -1);
                     int recoveredValue112;
                     joinrecoveredValue109: {
               if (recoveredValue108 != 0) {
                        recoveredValue112 = (int)(0);
                        break joinrecoveredValue109;
                     } else {
                        recoveredValue112 = (int)(1);
                        break joinrecoveredValue109;
                     }
                     }
                     int recoveredValue113 = recoveredValue112;
                     long recoveredValue114 = (recoveredValue100 + 1L);
                     long recoveredValue115 = recoveredValue114;
                     long recoveredValue116 = (recoveredValue114 & 4294967295L);
                     long recoveredValue117 = (recoveredValue28 & 4294967295L);
                     int recoveredValue118 = (recoveredValue116 > recoveredValue117 ? 1 : recoveredValue116 == recoveredValue117 ? 0 : -1);
                     if (recoveredValue118 >= 0) {
                        if (!(recoveredValue113 == 0)) {
                           int recoveredValue119 = (int)(recoveredValue115);
                           recoveredValue35[recoveredValue119] = 1L;
                           long recoveredValue120 = (recoveredValue115 + 1L);
                           long recoveredValue121 = recoveredValue120;
                           long recoveredValue122 = com.spire.presentation.packages.spruep.spr_u2505__u2528_((com.spire.presentation.packages.spruep)(recoveredValue33), (long)(recoveredValue120));
                           return (com.spire.presentation.packages.spruep)(recoveredValue33);
                        }
                        long recoveredValue123 = (recoveredValue115 & 4294967295L);
                        long recoveredValue124 = (recoveredValue28 & 4294967295L);
                        int recoveredValue125 = (recoveredValue123 > recoveredValue124 ? 1 : recoveredValue123 == recoveredValue124 ? 0 : -1);
                        if (recoveredValue125 >= 0) {
                           com.spire.presentation.packages.spruep.spr_u253F__u2528_((com.spire.presentation.packages.spruep)(recoveredValue33));
                           return (com.spire.presentation.packages.spruep)(recoveredValue33);
                        } else {
                           long recoveredValue126 = (long)(recoveredValue115);
                           looprecoveredValue127: while (true) {
                              int recoveredValue128 = (int)(recoveredValue126);
                              int recoveredValue129 = (int)(recoveredValue126);
                              long recoveredValue130 = recoveredValue25[recoveredValue129];
                              recoveredValue35[recoveredValue128] = recoveredValue130;
                              long recoveredValue131 = (recoveredValue126 + 1L);
                              long recoveredValue132 = recoveredValue131;
                              long recoveredValue133 = (recoveredValue131 & 4294967295L);
                              long recoveredValue134 = (recoveredValue28 & 4294967295L);
                              int recoveredValue135 = (recoveredValue133 > recoveredValue134 ? 1 : recoveredValue133 == recoveredValue134 ? 0 : -1);
                              if (recoveredValue135 < 0) {
                                 long recoveredValue136 = (long)(recoveredValue132);
                                 recoveredValue126 = recoveredValue136;
                                 continue looprecoveredValue127;
                              } else {
                                 com.spire.presentation.packages.spruep.spr_u253F__u2528_((com.spire.presentation.packages.spruep)(recoveredValue33));
                                 return (com.spire.presentation.packages.spruep)(recoveredValue33);
                              }
                           }
                        }
                     } else {
                        if (recoveredValue113 != 0) {
                           long recoveredValue137 = (long)(recoveredValue115);
                           int recoveredValue138 = (int)(recoveredValue113);
                           recoveredValue100 = recoveredValue137;
                           recoveredValue101 = recoveredValue138;
                           continue looprecoveredValue102;
                        } else {
                           if (!(recoveredValue113 == 0)) {
                              int recoveredValue139 = (int)(recoveredValue115);
                              recoveredValue35[recoveredValue139] = 1L;
                              long recoveredValue140 = (recoveredValue115 + 1L);
                              long recoveredValue141 = recoveredValue140;
                              long recoveredValue142 = com.spire.presentation.packages.spruep.spr_u2505__u2528_((com.spire.presentation.packages.spruep)(recoveredValue33), (long)(recoveredValue140));
                              return (com.spire.presentation.packages.spruep)(recoveredValue33);
                           }
                           long recoveredValue143 = (recoveredValue115 & 4294967295L);
                           long recoveredValue144 = (recoveredValue28 & 4294967295L);
                           int recoveredValue145 = (recoveredValue143 > recoveredValue144 ? 1 : recoveredValue143 == recoveredValue144 ? 0 : -1);
                           if (recoveredValue145 >= 0) {
                              com.spire.presentation.packages.spruep.spr_u253F__u2528_((com.spire.presentation.packages.spruep)(recoveredValue33));
                              return (com.spire.presentation.packages.spruep)(recoveredValue33);
                           } else {
                              long recoveredValue146 = (long)(recoveredValue115);
                              looprecoveredValue147: while (true) {
                                 int recoveredValue148 = (int)(recoveredValue146);
                                 int recoveredValue149 = (int)(recoveredValue146);
                                 long recoveredValue150 = recoveredValue25[recoveredValue149];
                                 recoveredValue35[recoveredValue148] = recoveredValue150;
                                 long recoveredValue151 = (recoveredValue146 + 1L);
                                 long recoveredValue152 = recoveredValue151;
                                 long recoveredValue153 = (recoveredValue151 & 4294967295L);
                                 long recoveredValue154 = (recoveredValue28 & 4294967295L);
                                 int recoveredValue155 = (recoveredValue153 > recoveredValue154 ? 1 : recoveredValue153 == recoveredValue154 ? 0 : -1);
                                 if (recoveredValue155 < 0) {
                                    long recoveredValue156 = (long)(recoveredValue152);
                                    recoveredValue146 = recoveredValue156;
                                    continue looprecoveredValue147;
                                 } else {
                                    com.spire.presentation.packages.spruep.spr_u253F__u2528_((com.spire.presentation.packages.spruep)(recoveredValue33));
                                    return (com.spire.presentation.packages.spruep)(recoveredValue33);
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }


   @sprtea
   public static long spr_u2586__u2520_/* $VF was: spr▆┠ */(spruep spruep, long i) {
      long j = 0L;
      long i1 = spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep);

      while (true) {
         long k = i1 - 1L;
         if ((i1 & 4294967295L) <= 0L) {
            return j;
         }

         long l;
         j = ((l = j << 32) | spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep)[(int)k]) % (i & 4294967295L);
         i1 = k;
      }
   }

   @sprtea
   public static spruep spr_u2588__u2520_/* $VF was: spr█┠ */(spruep spruep, long i) {
      spruep spruepx = new spruep(1, (spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep) & 4294967295L) + 1L);
      long j = 0L;
      long k = 0L;

      do {
         k += (spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruep)[(int)j] & 4294967295L) * (i & 4294967295L);
         k = (spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruepx)[(int)j] = k) >>> 32;
      } while ((++j & 4294967295L) < (spruep.spr_u00AE__u2521_/* $VF was: spr®┡ */(spruep) & 4294967295L));

      spruep.spr_u2587__u2528_/* $VF was: spr▇┨ */(spruepx)[(int)j] = k;
      spruep.spr_u253F__u2528_/* $VF was: spr┿┨ */(spruepx);
      return spruepx;
   }
}
