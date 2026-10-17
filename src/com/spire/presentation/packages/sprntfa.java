package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidParameterException;
import java.util.ArrayList;

public final class sprntfa {
   private InputStream spr_u2019_;
   private byte[] spr_u00B6_;
   public sprxnfa spr_u201C_;
   public sprwtfa spr_u2018_;
   private int spr_u2020_;
   private ArrayList spr_u2026_ = new ArrayList();
   public byte[] spr_u203C_;
   public long spr_u201D_;
   public sprqufa spr_u2031_;

   public synchronized sprpofa spr_u233B__u2021__uFEFF__u2014_/* $VF was: spr⌻‡﻿— */() throws sprrofa {
      if (!this.spr_u2026_.isEmpty()) {
         sprpofa sprpofa = (sprpofa)this.spr_u2026_.get(0);
         this.spr_u2026_.remove(0);
         return sprpofa;
      }

      sprpofa sprpofaxx = null;
      if (this.spr_u201D_ <= 3L) {
         return null;
      }

      try {
         if (this.spr_u201D_ < 6L) {
            return null;
         }

         int i = 0;

         int j;
         do {
            if ((j = this.spr_u2019_.read(this.spr_u00B6_, i, this.spr_u00B6_.length - i)) > 0) {
               i += j;
            }
         } while (j > 0);

         this.spr_u201D_ -= 6L;
         if (i < 4) {
            return null;
         }

         if (i != 6) {
            throw new sprrofa(sprckz.spr_u2156__u201C_/* $VF was: spr⅖“ */("9R\tD\u001cY\u000fH\tXLY\u0002XLS\n\u001c\nU\u0000YB"));
         }

         int k;
         if ((k = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(this.spr_u00B6_, 0)) == 0) {
            return null;
         }

         short short1 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(this.spr_u00B6_, 4);
         if ((k = k * 2 - 6) < 0) {
            throw new sprrofa(sprpaba.spr_u2156__u201C_/* $VF was: spr⅖“ */("MNgB+EyH`Be\t"));
         }

         byte[] abyte1 = new byte[k];
         boolean flag = true;
         byte[] abyte = abyte1;
         this.spr_u222E__u2020__uFEFF__u2014_/* $VF was: spr∮†﻿— */(abyte, 0, k);
         this.spr_u201D_ -= k;
         sprpofa sprpofax;
         switch (short1) {
            case 0:
               sprpofax = sprpofaxx = new sprxkfa();
               break;
            case 30:
               sprpofax = sprpofaxx = new sprotfa();
               break;
            case 53:
               sprpofax = sprpofaxx = new sprupfa();
               break;
            case 247:
               sprpofax = sprpofaxx = new sprdpfa();
               break;
            case 258:
               sprpofax = sprpofaxx = new sprdofa();
               break;
            case 259:
               sprpofax = sprpofaxx = new sprnmfa();
               break;
            case 260:
               sprpofax = sprpofaxx = new sprhrfa();
               break;
            case 262:
               sprpofax = sprpofaxx = new sprosfa();
               break;
            case 263:
               sprpofax = sprpofaxx = new sprtpfa();
               break;
            case 264:
               sprpofax = sprpofaxx = new spreofa();
               break;
            case 295:
               sprpofax = sprpofaxx = new sprxpfa();
               break;
            case 298:
               sprpofax = sprpofaxx = new spritfa();
               break;
            case 299:
               sprpofax = sprpofaxx = new sprarfa();
               break;
            case 300:
               sprpofax = sprpofaxx = new sprrvfa();
               break;
            case 301:
               sprpofax = sprpofaxx = new spreqfa();
               break;
            case 302:
               sprpofax = sprpofaxx = new sprxufa();
               break;
            case 322:
               sprpofax = sprpofaxx = new sprqqfa();
               break;
            case 496:
               sprpofax = sprpofaxx = new sprmpfa();
               break;
            case 505:
               sprpofax = sprpofaxx = new sprjtfa();
               break;
            case 513:
               sprpofax = sprpofaxx = new sprgofa();
               break;
            case 521:
               sprpofax = sprpofaxx = new sprusfa();
               break;
            case 523:
               sprpofax = sprpofaxx = new sprfufa();
               break;
            case 524:
               sprpofax = sprpofaxx = new sprmmfa();
               break;
            case 525:
               sprpofax = sprpofaxx = new sprymfa();
               break;
            case 526:
               sprpofax = sprpofaxx = new spryufa();
               break;
            case 527:
               sprpofax = sprpofaxx = new sprmrfa();
               break;
            case 529:
               sprpofax = sprpofaxx = new sprtlfa();
               break;
            case 531:
               sprpofax = sprpofaxx = new sprbsfa();
               break;
            case 532:
               sprpofax = sprpofaxx = new sprqkfa();
               break;
            case 544:
               sprpofax = sprpofaxx = new sprksfa();
               break;
            case 552:
               sprpofax = sprpofaxx = new spruvfa();
               break;
            case 762:
               sprpofax = sprpofaxx = new sprvrfa();
               break;
            case 763:
               sprpofax = sprpofaxx = new sprblfa();
               break;
            case 764:
               sprpofax = sprpofaxx = new sprsrfa();
               break;
            case 804:
               sprpofax = sprpofaxx = new sprqrfa();
               break;
            case 805:
               sprpofax = sprpofaxx = new sprsvfa();
               break;
            case 1040:
               sprpofax = sprpofaxx = new sprqnfa();
               break;
            case 1042:
               sprpofax = sprpofaxx = new sprysfa();
               break;
            case 1045:
               sprpofax = sprpofaxx = new sprpkfa();
               break;
            case 1046:
               sprpofax = sprpofaxx = new sprzrfa();
               break;
            case 1048:
               sprpofax = sprpofaxx = new sprspfa();
               break;
            case 1051:
               sprpofax = sprpofaxx = new sprttfa();
               break;
            case 1065:
               sprpofax = sprpofaxx = new sprknfa();
               break;
            case 1313:
               sprpofax = sprpofaxx = new sprkufa();
               break;
            case 1336:
               sprpofax = sprpofaxx = new sprsufa();
               break;
            case 1564:
               sprpofax = sprpofaxx = new sprasfa();
               break;
            case 1565:
               sprpofax = sprpofaxx = new spraqfa();
               break;
            case 1574:
               sprpofax = sprpofaxx = new sprpnfa();
               break;
            case 1791:
               sprpofax = sprpofaxx = new sprenfa();
               break;
            case 2071:
               sprpofax = sprpofaxx = new sprzufa();
               break;
            case 2074:
               sprpofax = sprpofaxx = new spratfa();
               break;
            case 2096:
               sprpofax = sprpofaxx = new sprslfa();
               break;
            case 2338:
               sprpofax = sprpofaxx = new sprzvfa();
               break;
            case 2368:
               sprpofax = sprpofaxx = new sprmtfa();
               break;
            case 2610:
               sprpofax = sprpofaxx = new sprlofa();
               break;
            case 2851:
               sprpofax = sprpofaxx = new sprypfa();
               break;
            case 2881:
               sprpofax = sprpofaxx = new sprhmfa();
               break;
            case 3907:
               sprpofax = sprpofaxx = new sprjnfa();
               break;
            default:
               sprpofax = sprpofaxx = new sprukfa(short1);
         }

         sprpofax.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, abyte.length);
         this.spr_u2020_++;
         return sprpofaxx;
      } catch (IOException ioexception) {
         throw new sprrofa(
            new StringBuilder()
               .insert(0, sprckz.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u001eN\u0003NLN\t]\bU\u0002[Lk\u0001ZLN\t_\u0003N\b\u001c\u0002I\u0001^\tNL"))
               .append(this.spr_u2020_)
               .toString(),
            ioexception
         );
      } catch (sprrofa sprrofa) {
         throw new sprrofa(
            new StringBuilder()
               .insert(0, sprpaba.spr_u2156__u201C_/* $VF was: spr⅖“ */("NUyHy\u0007yBjCbIl\u0007\\Jm\u0007yBhHyC+I~JiBy\u0007"))
               .append(this.spr_u2020_)
               .toString(),
            sprrofa
         );
      } catch (IndexOutOfBoundsException indexoutofboundsexception) {
         throw new sprrofa(
            new StringBuilder()
               .insert(0, sprckz.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u001eN\u0003NLN\t]\bU\u0002[Lk\u0001ZLN\t_\u0003N\b\u001c\u0002I\u0001^\tNL"))
               .append(this.spr_u2020_)
               .toString(),
            indexoutofboundsexception
         );
      }
   }

   public void spr_u2535__u2021__uFEFF__u2014_(java.io.InputStream arg0) throws com.spire.presentation.packages.sprrofa {
      if (!(arg0 != null)) {
         java.security.InvalidParameterException recoveredValue3 = new java.security.InvalidParameterException((java.lang.String)((com.spire.presentation.packages.sprpaba.spr_u2156__u201C_((java.lang.String)(("XSyBjJ+DjIeH\u007f\u0007iB+I~Kg\t"))))));
         throw recoveredValue3;
      }
      ((com.spire.presentation.packages.sprntfa)(this)).spr_u2019_ = arg0;
      ((com.spire.presentation.packages.sprntfa)(this)).spr_u2020_ = 0;
      this.spr_u00AC__u2536_();
      return;
   }

   public sprntfa() {
      byte[] abyte = new byte[6];
      boolean flag = true;
      this.spr_u00B6_ = abyte;
      this.spr_u203C_ = null;
      this.spr_u201D_ = 0L;
      this.spr_u2019_ = null;
   }

   private void spr_u222E__u2020__uFEFF__u2014_(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
      int recoveredValue0 = (arg1 + arg2);
      int recoveredValue1 = recoveredValue0;
      if (arg1 >= arg2) {
         return;
      } else {
         int recoveredValue2 = (int)(arg1);
         int recoveredValue3 = (int)(arg1);
         looprecoveredValue4: while (true) {
            if (recoveredValue3 >= recoveredValue1) {
               return;
            } else {
               java.io.InputStream recoveredValue5 = ((com.spire.presentation.packages.sprntfa)(this)).spr_u2019_;
               int recoveredValue6 = (recoveredValue1 - recoveredValue2);
               int recoveredValue7 = ((java.io.InputStream)(recoveredValue5)).read((byte[])(arg0), (int)(recoveredValue2), (int)(recoveredValue6));
               int recoveredValue8 = recoveredValue7;
               if (!(recoveredValue7 >= 0)) {
                  java.io.IOException recoveredValue12 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprpaba.spr_u2156__u201C_((java.lang.String)(("reBsWnD\u007fBo\u0007nIo\u0007dA+AbKn\t"))))));
                  throw recoveredValue12;
               }
               int recoveredValue13 = (recoveredValue2 + recoveredValue8);
               int recoveredValue14 = recoveredValue13;
               int recoveredValue15 = (int)(recoveredValue14);
               int recoveredValue16 = (int)(recoveredValue13);
               recoveredValue2 = recoveredValue15;
               recoveredValue3 = recoveredValue16;
               continue looprecoveredValue4;
            }
         }
      }
   }

   private void spr_u00AC__u2536_() throws com.spire.presentation.packages.sprrofa {
      try {
         byte[] recoveredValue0 = new byte[0];
         byte[] recoveredValue1 = recoveredValue0;
         int recoveredValue2 = 0;
         byte[] recoveredValue3 = (byte[])(recoveredValue1);
         int recoveredValue4 = (int)(recoveredValue2);
         looprecoveredValue5: while (true) {
            byte[] recoveredValue6 = (byte[])(recoveredValue3);
            int recoveredValue7 = (int)(recoveredValue4);
            byte[] recoveredValue198;
            int recoveredValue199;
            tryExitrecoveredValue8: {
      try {
               byte[] recoveredValue9 = this.spr_u2102__u2021__uFEFF__u2014_((byte[])(recoveredValue3), (int)(recoveredValue4), (int)(4));
               byte[] recoveredValue10 = recoveredValue9;
               recoveredValue6 = (byte[])(recoveredValue10);
               int recoveredValue11 = 0;
               recoveredValue7 = (int)(recoveredValue11);
               short recoveredValue12 = com.spire.presentation.packages.sprjsfa.spr_u2531__u2020__uFEFF__u2014_((byte[])(recoveredValue10), (int)(0));
               short recoveredValue13 = recoveredValue12;
               short recoveredValue14 = com.spire.presentation.packages.sprjsfa.spr_u2531__u2020__uFEFF__u2014_((byte[])(recoveredValue10), (int)(2));
               short recoveredValue15 = recoveredValue14;
               if (recoveredValue13 != -12841) {
                  if (recoveredValue13 < 0) {
                     if (recoveredValue13 <= 0) {
                        recoveredValue198 = (byte[])(recoveredValue10);
      recoveredValue199 = (int)(recoveredValue11);
                        break tryExitrecoveredValue8;
                     } else {
                        if (recoveredValue13 > 8) {
                           recoveredValue198 = (byte[])(recoveredValue10);
      recoveredValue199 = (int)(recoveredValue11);
                           break tryExitrecoveredValue8;
                        } else {
                           byte[] recoveredValue31;
                           com.spire.presentation.packages.sprxnfa recoveredValue32;
                           joinrecoveredValue18: {
                     if (recoveredValue15 != 0) {
                              byte[] recoveredValue19 = this.spr_u2102__u2021__uFEFF__u2014_((byte[])(recoveredValue10), (int)(recoveredValue11), (int)(8));
                              byte[] recoveredValue20 = recoveredValue19;
                              recoveredValue6 = (byte[])(recoveredValue20);
                              com.spire.presentation.packages.sprcofa recoveredValue22 = new com.spire.presentation.packages.sprcofa();
                              com.spire.presentation.packages.sprcofa recoveredValue23 = recoveredValue22;
                              recoveredValue31 = (byte[])(recoveredValue20);
                     recoveredValue32 = (com.spire.presentation.packages.sprxnfa)(recoveredValue23);
                              break joinrecoveredValue18;
                           } else {
                              byte[] recoveredValue25 = this.spr_u2102__u2021__uFEFF__u2014_((byte[])(recoveredValue10), (int)(recoveredValue11), (int)(16));
                              byte[] recoveredValue26 = recoveredValue25;
                              recoveredValue6 = (byte[])(recoveredValue26);
                              com.spire.presentation.packages.spriufa recoveredValue28 = new com.spire.presentation.packages.spriufa();
                              com.spire.presentation.packages.spriufa recoveredValue29 = recoveredValue28;
                              recoveredValue31 = (byte[])(recoveredValue26);
                     recoveredValue32 = (com.spire.presentation.packages.sprxnfa)(recoveredValue29);
                              break joinrecoveredValue18;
                           }
                           }
                           int recoveredValue33 = 0;
                           recoveredValue7 = (int)(recoveredValue33);
                           int recoveredValue34 = ((com.spire.presentation.packages.sprxnfa)(recoveredValue32)).spr_u2542__u2020__uFEFF__u2014_((byte[])(recoveredValue31), (int)(recoveredValue33));
                           int recoveredValue35 = (recoveredValue33 + recoveredValue34);
                           int recoveredValue36 = recoveredValue35;
                           recoveredValue7 = (int)(recoveredValue36);
                           ((com.spire.presentation.packages.sprntfa)(this)).spr_u201C_ = recoveredValue32;
                           byte[] recoveredValue37 = (byte[])(recoveredValue31);
                           int recoveredValue38 = (int)(recoveredValue36);
                           recoveredValue3 = recoveredValue37;
                           recoveredValue4 = recoveredValue38;
                           continue looprecoveredValue5;
                        }
                     }
                  } else {
                     if (recoveredValue13 > 1) {
                        if (recoveredValue13 <= 0) {
                           recoveredValue198 = (byte[])(recoveredValue10);
      recoveredValue199 = (int)(recoveredValue11);
                           break tryExitrecoveredValue8;
                        } else {
                           if (recoveredValue13 > 8) {
                              recoveredValue198 = (byte[])(recoveredValue10);
      recoveredValue199 = (int)(recoveredValue11);
                              break tryExitrecoveredValue8;
                           } else {
                              byte[] recoveredValue54;
                              com.spire.presentation.packages.sprxnfa recoveredValue55;
                              joinrecoveredValue41: {
                        if (recoveredValue15 != 0) {
                                 byte[] recoveredValue42 = this.spr_u2102__u2021__uFEFF__u2014_((byte[])(recoveredValue10), (int)(recoveredValue11), (int)(8));
                                 byte[] recoveredValue43 = recoveredValue42;
                                 recoveredValue6 = (byte[])(recoveredValue43);
                                 com.spire.presentation.packages.sprcofa recoveredValue45 = new com.spire.presentation.packages.sprcofa();
                                 com.spire.presentation.packages.sprcofa recoveredValue46 = recoveredValue45;
                                 recoveredValue54 = (byte[])(recoveredValue43);
                        recoveredValue55 = (com.spire.presentation.packages.sprxnfa)(recoveredValue46);
                                 break joinrecoveredValue41;
                              } else {
                                 byte[] recoveredValue48 = this.spr_u2102__u2021__uFEFF__u2014_((byte[])(recoveredValue10), (int)(recoveredValue11), (int)(16));
                                 byte[] recoveredValue49 = recoveredValue48;
                                 recoveredValue6 = (byte[])(recoveredValue49);
                                 com.spire.presentation.packages.spriufa recoveredValue51 = new com.spire.presentation.packages.spriufa();
                                 com.spire.presentation.packages.spriufa recoveredValue52 = recoveredValue51;
                                 recoveredValue54 = (byte[])(recoveredValue49);
                        recoveredValue55 = (com.spire.presentation.packages.sprxnfa)(recoveredValue52);
                                 break joinrecoveredValue41;
                              }
                              }
                              int recoveredValue56 = 0;
                              recoveredValue7 = (int)(recoveredValue56);
                              int recoveredValue57 = ((com.spire.presentation.packages.sprxnfa)(recoveredValue55)).spr_u2542__u2020__uFEFF__u2014_((byte[])(recoveredValue54), (int)(recoveredValue56));
                              int recoveredValue58 = (recoveredValue56 + recoveredValue57);
                              int recoveredValue59 = recoveredValue58;
                              recoveredValue7 = (int)(recoveredValue59);
                              ((com.spire.presentation.packages.sprntfa)(this)).spr_u201C_ = recoveredValue55;
                              byte[] recoveredValue60 = (byte[])(recoveredValue54);
                              int recoveredValue61 = (int)(recoveredValue59);
                              recoveredValue3 = recoveredValue60;
                              recoveredValue4 = recoveredValue61;
                              continue looprecoveredValue5;
                           }
                        }
                     } else {
                        if (recoveredValue15 != 9) {
                           if (recoveredValue13 <= 0) {
                              recoveredValue198 = (byte[])(recoveredValue10);
      recoveredValue199 = (int)(recoveredValue11);
                              break tryExitrecoveredValue8;
                           } else {
                              if (recoveredValue13 > 8) {
                                 recoveredValue198 = (byte[])(recoveredValue10);
      recoveredValue199 = (int)(recoveredValue11);
                                 break tryExitrecoveredValue8;
                              } else {
                                 byte[] recoveredValue77;
                                 com.spire.presentation.packages.sprxnfa recoveredValue78;
                                 joinrecoveredValue64: {
                           if (recoveredValue15 != 0) {
                                    byte[] recoveredValue65 = this.spr_u2102__u2021__uFEFF__u2014_((byte[])(recoveredValue10), (int)(recoveredValue11), (int)(8));
                                    byte[] recoveredValue66 = recoveredValue65;
                                    recoveredValue6 = (byte[])(recoveredValue66);
                                    com.spire.presentation.packages.sprcofa recoveredValue68 = new com.spire.presentation.packages.sprcofa();
                                    com.spire.presentation.packages.sprcofa recoveredValue69 = recoveredValue68;
                                    recoveredValue77 = (byte[])(recoveredValue66);
                           recoveredValue78 = (com.spire.presentation.packages.sprxnfa)(recoveredValue69);
                                    break joinrecoveredValue64;
                                 } else {
                                    byte[] recoveredValue71 = this.spr_u2102__u2021__uFEFF__u2014_((byte[])(recoveredValue10), (int)(recoveredValue11), (int)(16));
                                    byte[] recoveredValue72 = recoveredValue71;
                                    recoveredValue6 = (byte[])(recoveredValue72);
                                    com.spire.presentation.packages.spriufa recoveredValue74 = new com.spire.presentation.packages.spriufa();
                                    com.spire.presentation.packages.spriufa recoveredValue75 = recoveredValue74;
                                    recoveredValue77 = (byte[])(recoveredValue72);
                           recoveredValue78 = (com.spire.presentation.packages.sprxnfa)(recoveredValue75);
                                    break joinrecoveredValue64;
                                 }
                                 }
                                 int recoveredValue79 = 0;
                                 recoveredValue7 = (int)(recoveredValue79);
                                 int recoveredValue80 = ((com.spire.presentation.packages.sprxnfa)(recoveredValue78)).spr_u2542__u2020__uFEFF__u2014_((byte[])(recoveredValue77), (int)(recoveredValue79));
                                 int recoveredValue81 = (recoveredValue79 + recoveredValue80);
                                 int recoveredValue82 = recoveredValue81;
                                 recoveredValue7 = (int)(recoveredValue82);
                                 ((com.spire.presentation.packages.sprntfa)(this)).spr_u201C_ = recoveredValue78;
                                 byte[] recoveredValue83 = (byte[])(recoveredValue77);
                                 int recoveredValue84 = (int)(recoveredValue82);
                                 recoveredValue3 = recoveredValue83;
                                 recoveredValue4 = recoveredValue84;
                                 continue looprecoveredValue5;
                              }
                           }
                        } else {
                           recoveredValue198 = (byte[])(recoveredValue10);
      recoveredValue199 = (int)(recoveredValue11);
                           break tryExitrecoveredValue8;
                        }
                     }
                  }
               } else {
                  if (recoveredValue15 != -25914) {
                     if (recoveredValue13 < 0) {
                        if (recoveredValue13 <= 0) {
                           recoveredValue198 = (byte[])(recoveredValue10);
      recoveredValue199 = (int)(recoveredValue11);
                           break tryExitrecoveredValue8;
                        } else {
                           if (recoveredValue13 > 8) {
                              recoveredValue198 = (byte[])(recoveredValue10);
      recoveredValue199 = (int)(recoveredValue11);
                              break tryExitrecoveredValue8;
                           } else {
                              byte[] recoveredValue101;
                              com.spire.presentation.packages.sprxnfa recoveredValue102;
                              joinrecoveredValue88: {
                        if (recoveredValue15 != 0) {
                                 byte[] recoveredValue89 = this.spr_u2102__u2021__uFEFF__u2014_((byte[])(recoveredValue10), (int)(recoveredValue11), (int)(8));
                                 byte[] recoveredValue90 = recoveredValue89;
                                 recoveredValue6 = (byte[])(recoveredValue90);
                                 com.spire.presentation.packages.sprcofa recoveredValue92 = new com.spire.presentation.packages.sprcofa();
                                 com.spire.presentation.packages.sprcofa recoveredValue93 = recoveredValue92;
                                 recoveredValue101 = (byte[])(recoveredValue90);
                        recoveredValue102 = (com.spire.presentation.packages.sprxnfa)(recoveredValue93);
                                 break joinrecoveredValue88;
                              } else {
                                 byte[] recoveredValue95 = this.spr_u2102__u2021__uFEFF__u2014_((byte[])(recoveredValue10), (int)(recoveredValue11), (int)(16));
                                 byte[] recoveredValue96 = recoveredValue95;
                                 recoveredValue6 = (byte[])(recoveredValue96);
                                 com.spire.presentation.packages.spriufa recoveredValue98 = new com.spire.presentation.packages.spriufa();
                                 com.spire.presentation.packages.spriufa recoveredValue99 = recoveredValue98;
                                 recoveredValue101 = (byte[])(recoveredValue96);
                        recoveredValue102 = (com.spire.presentation.packages.sprxnfa)(recoveredValue99);
                                 break joinrecoveredValue88;
                              }
                              }
                              int recoveredValue103 = 0;
                              recoveredValue7 = (int)(recoveredValue103);
                              int recoveredValue104 = ((com.spire.presentation.packages.sprxnfa)(recoveredValue102)).spr_u2542__u2020__uFEFF__u2014_((byte[])(recoveredValue101), (int)(recoveredValue103));
                              int recoveredValue105 = (recoveredValue103 + recoveredValue104);
                              int recoveredValue106 = recoveredValue105;
                              recoveredValue7 = (int)(recoveredValue106);
                              ((com.spire.presentation.packages.sprntfa)(this)).spr_u201C_ = recoveredValue102;
                              byte[] recoveredValue107 = (byte[])(recoveredValue101);
                              int recoveredValue108 = (int)(recoveredValue106);
                              recoveredValue3 = recoveredValue107;
                              recoveredValue4 = recoveredValue108;
                              continue looprecoveredValue5;
                           }
                        }
                     } else {
                        if (recoveredValue13 > 1) {
                           if (recoveredValue13 <= 0) {
                              recoveredValue198 = (byte[])(recoveredValue10);
      recoveredValue199 = (int)(recoveredValue11);
                              break tryExitrecoveredValue8;
                           } else {
                              if (recoveredValue13 > 8) {
                                 recoveredValue198 = (byte[])(recoveredValue10);
      recoveredValue199 = (int)(recoveredValue11);
                                 break tryExitrecoveredValue8;
                              } else {
                                 byte[] recoveredValue124;
                                 com.spire.presentation.packages.sprxnfa recoveredValue125;
                                 joinrecoveredValue111: {
                           if (recoveredValue15 != 0) {
                                    byte[] recoveredValue112 = this.spr_u2102__u2021__uFEFF__u2014_((byte[])(recoveredValue10), (int)(recoveredValue11), (int)(8));
                                    byte[] recoveredValue113 = recoveredValue112;
                                    recoveredValue6 = (byte[])(recoveredValue113);
                                    com.spire.presentation.packages.sprcofa recoveredValue115 = new com.spire.presentation.packages.sprcofa();
                                    com.spire.presentation.packages.sprcofa recoveredValue116 = recoveredValue115;
                                    recoveredValue124 = (byte[])(recoveredValue113);
                           recoveredValue125 = (com.spire.presentation.packages.sprxnfa)(recoveredValue116);
                                    break joinrecoveredValue111;
                                 } else {
                                    byte[] recoveredValue118 = this.spr_u2102__u2021__uFEFF__u2014_((byte[])(recoveredValue10), (int)(recoveredValue11), (int)(16));
                                    byte[] recoveredValue119 = recoveredValue118;
                                    recoveredValue6 = (byte[])(recoveredValue119);
                                    com.spire.presentation.packages.spriufa recoveredValue121 = new com.spire.presentation.packages.spriufa();
                                    com.spire.presentation.packages.spriufa recoveredValue122 = recoveredValue121;
                                    recoveredValue124 = (byte[])(recoveredValue119);
                           recoveredValue125 = (com.spire.presentation.packages.sprxnfa)(recoveredValue122);
                                    break joinrecoveredValue111;
                                 }
                                 }
                                 int recoveredValue126 = 0;
                                 recoveredValue7 = (int)(recoveredValue126);
                                 int recoveredValue127 = ((com.spire.presentation.packages.sprxnfa)(recoveredValue125)).spr_u2542__u2020__uFEFF__u2014_((byte[])(recoveredValue124), (int)(recoveredValue126));
                                 int recoveredValue128 = (recoveredValue126 + recoveredValue127);
                                 int recoveredValue129 = recoveredValue128;
                                 recoveredValue7 = (int)(recoveredValue129);
                                 ((com.spire.presentation.packages.sprntfa)(this)).spr_u201C_ = recoveredValue125;
                                 byte[] recoveredValue130 = (byte[])(recoveredValue124);
                                 int recoveredValue131 = (int)(recoveredValue129);
                                 recoveredValue3 = recoveredValue130;
                                 recoveredValue4 = recoveredValue131;
                                 continue looprecoveredValue5;
                              }
                           }
                        } else {
                           if (recoveredValue15 != 9) {
                              if (recoveredValue13 <= 0) {
                                 recoveredValue198 = (byte[])(recoveredValue10);
      recoveredValue199 = (int)(recoveredValue11);
                                 break tryExitrecoveredValue8;
                              } else {
                                 if (recoveredValue13 > 8) {
                                    recoveredValue198 = (byte[])(recoveredValue10);
      recoveredValue199 = (int)(recoveredValue11);
                                    break tryExitrecoveredValue8;
                                 } else {
                                    byte[] recoveredValue147;
                                    com.spire.presentation.packages.sprxnfa recoveredValue148;
                                    joinrecoveredValue134: {
                              if (recoveredValue15 != 0) {
                                       byte[] recoveredValue135 = this.spr_u2102__u2021__uFEFF__u2014_((byte[])(recoveredValue10), (int)(recoveredValue11), (int)(8));
                                       byte[] recoveredValue136 = recoveredValue135;
                                       recoveredValue6 = (byte[])(recoveredValue136);
                                       com.spire.presentation.packages.sprcofa recoveredValue138 = new com.spire.presentation.packages.sprcofa();
                                       com.spire.presentation.packages.sprcofa recoveredValue139 = recoveredValue138;
                                       recoveredValue147 = (byte[])(recoveredValue136);
                              recoveredValue148 = (com.spire.presentation.packages.sprxnfa)(recoveredValue139);
                                       break joinrecoveredValue134;
                                    } else {
                                       byte[] recoveredValue141 = this.spr_u2102__u2021__uFEFF__u2014_((byte[])(recoveredValue10), (int)(recoveredValue11), (int)(16));
                                       byte[] recoveredValue142 = recoveredValue141;
                                       recoveredValue6 = (byte[])(recoveredValue142);
                                       com.spire.presentation.packages.spriufa recoveredValue144 = new com.spire.presentation.packages.spriufa();
                                       com.spire.presentation.packages.spriufa recoveredValue145 = recoveredValue144;
                                       recoveredValue147 = (byte[])(recoveredValue142);
                              recoveredValue148 = (com.spire.presentation.packages.sprxnfa)(recoveredValue145);
                                       break joinrecoveredValue134;
                                    }
                                    }
                                    int recoveredValue149 = 0;
                                    recoveredValue7 = (int)(recoveredValue149);
                                    int recoveredValue150 = ((com.spire.presentation.packages.sprxnfa)(recoveredValue148)).spr_u2542__u2020__uFEFF__u2014_((byte[])(recoveredValue147), (int)(recoveredValue149));
                                    int recoveredValue151 = (recoveredValue149 + recoveredValue150);
                                    int recoveredValue152 = recoveredValue151;
                                    recoveredValue7 = (int)(recoveredValue152);
                                    ((com.spire.presentation.packages.sprntfa)(this)).spr_u201C_ = recoveredValue148;
                                    byte[] recoveredValue153 = (byte[])(recoveredValue147);
                                    int recoveredValue154 = (int)(recoveredValue152);
                                    recoveredValue3 = recoveredValue153;
                                    recoveredValue4 = recoveredValue154;
                                    continue looprecoveredValue5;
                                 }
                              }
                           } else {
                              recoveredValue198 = (byte[])(recoveredValue10);
      recoveredValue199 = (int)(recoveredValue11);
                              break tryExitrecoveredValue8;
                           }
                        }
                     }
                  } else {
                     byte[] recoveredValue156 = this.spr_u2102__u2021__uFEFF__u2014_((byte[])(recoveredValue10), (int)(recoveredValue11), (int)(22));
                     byte[] recoveredValue157 = recoveredValue156;
                     recoveredValue6 = (byte[])(recoveredValue157);
                     int recoveredValue158 = 0;
                     recoveredValue7 = (int)(recoveredValue158);
                     com.spire.presentation.packages.sprwtfa recoveredValue160 = new com.spire.presentation.packages.sprwtfa();
                     com.spire.presentation.packages.sprwtfa recoveredValue161 = recoveredValue160;
                     int recoveredValue162 = ((com.spire.presentation.packages.sprwtfa)(recoveredValue160)).spr_u2542__u2020__uFEFF__u2014_((byte[])(recoveredValue157), (int)(recoveredValue158));
                     int recoveredValue163 = (recoveredValue158 + recoveredValue162);
                     int recoveredValue164 = recoveredValue163;
                     recoveredValue7 = (int)(recoveredValue164);
                     java.awt.Rectangle recoveredValue165 = ((com.spire.presentation.packages.sprwtfa)(recoveredValue161)).spr_u2031_;
                     double recoveredValue166 = ((java.awt.Rectangle)(recoveredValue165)).getWidth();
                     int recoveredValue167 = (recoveredValue166 > 0.0D ? 1 : recoveredValue166 == 0.0D ? 0 : -1);
                     if (recoveredValue167 == 0) {
                        java.lang.Object recoveredValue168 = null;
                        byte[] recoveredValue169 = (byte[])(recoveredValue157);
                        int recoveredValue170 = (int)(recoveredValue164);
                        recoveredValue3 = recoveredValue169;
                        recoveredValue4 = recoveredValue170;
                        continue looprecoveredValue5;
                     } else {
                        java.awt.Rectangle recoveredValue171 = ((com.spire.presentation.packages.sprwtfa)(recoveredValue161)).spr_u2031_;
                        double recoveredValue172 = ((java.awt.Rectangle)(recoveredValue171)).getHeight();
                        int recoveredValue173 = (recoveredValue172 > 0.0D ? 1 : recoveredValue172 == 0.0D ? 0 : -1);
                        if (recoveredValue173 == 0) {
                           java.lang.Object recoveredValue174 = null;
                           byte[] recoveredValue175 = (byte[])(recoveredValue157);
                           int recoveredValue176 = (int)(recoveredValue164);
                           recoveredValue3 = recoveredValue175;
                           recoveredValue4 = recoveredValue176;
                           continue looprecoveredValue5;
                        } else {
                           ((com.spire.presentation.packages.sprntfa)(this)).spr_u2018_ = recoveredValue161;
                           byte[] recoveredValue177 = (byte[])(recoveredValue157);
                           int recoveredValue178 = (int)(recoveredValue164);
                           recoveredValue3 = recoveredValue177;
                           recoveredValue4 = recoveredValue178;
                           continue looprecoveredValue5;
                        }
                     }
                  }
               }
            } catch (com.spire.presentation.packages.sprrofa recoveredValue179) {
               byte[] recoveredValue180 = recoveredValue6;
               int recoveredValue181 = recoveredValue7;
               com.spire.presentation.packages.sprqufa recoveredValue183 = new com.spire.presentation.packages.sprqufa();
               com.spire.presentation.packages.sprqufa recoveredValue184 = recoveredValue183;
               byte[] recoveredValue185 = this.spr_u2102__u2021__uFEFF__u2014_((byte[])(recoveredValue180), (int)(recoveredValue181), (int)(18));
               byte[] recoveredValue186 = recoveredValue185;
               int recoveredValue187 = ((com.spire.presentation.packages.sprqufa)(recoveredValue184)).spr_u2542__u2020__uFEFF__u2014_((byte[])(recoveredValue186), (int)(0));
               int recoveredValue188 = (recoveredValue181 + recoveredValue187);
               int recoveredValue189 = recoveredValue188;
               ((com.spire.presentation.packages.sprntfa)(this)).spr_u2031_ = recoveredValue184;
               com.spire.presentation.packages.sprqufa recoveredValue190 = ((com.spire.presentation.packages.sprntfa)(this)).spr_u2031_;
               int recoveredValue191 = ((com.spire.presentation.packages.sprqufa)(recoveredValue190)).spr_u2026_;
               com.spire.presentation.packages.sprqufa recoveredValue192 = ((com.spire.presentation.packages.sprntfa)(this)).spr_u2031_;
               short recoveredValue193 = ((com.spire.presentation.packages.sprqufa)(recoveredValue192)).spr_u2158__u2538_();
               int recoveredValue194 = (recoveredValue191 - recoveredValue193);
               long recoveredValue195 = (long)(recoveredValue194);
               ((com.spire.presentation.packages.sprntfa)(this)).spr_u201D_ = recoveredValue195;
               long recoveredValue196 = ((com.spire.presentation.packages.sprntfa)(this)).spr_u201D_;
               long recoveredValue197 = (recoveredValue196 * 2L);
               ((com.spire.presentation.packages.sprntfa)(this)).spr_u201D_ = recoveredValue197;
               return;
            }
            }
            com.spire.presentation.packages.sprqufa recoveredValue201 = new com.spire.presentation.packages.sprqufa();
            com.spire.presentation.packages.sprqufa recoveredValue202 = recoveredValue201;
            byte[] recoveredValue203 = this.spr_u2102__u2021__uFEFF__u2014_((byte[])(recoveredValue198), (int)(recoveredValue199), (int)(18));
            byte[] recoveredValue204 = recoveredValue203;
            int recoveredValue205 = ((com.spire.presentation.packages.sprqufa)(recoveredValue202)).spr_u2542__u2020__uFEFF__u2014_((byte[])(recoveredValue204), (int)(0));
            int recoveredValue206 = (recoveredValue199 + recoveredValue205);
            int recoveredValue207 = recoveredValue206;
            ((com.spire.presentation.packages.sprntfa)(this)).spr_u2031_ = recoveredValue202;
            com.spire.presentation.packages.sprqufa recoveredValue208 = ((com.spire.presentation.packages.sprntfa)(this)).spr_u2031_;
            int recoveredValue209 = ((com.spire.presentation.packages.sprqufa)(recoveredValue208)).spr_u2026_;
            com.spire.presentation.packages.sprqufa recoveredValue210 = ((com.spire.presentation.packages.sprntfa)(this)).spr_u2031_;
            short recoveredValue211 = ((com.spire.presentation.packages.sprqufa)(recoveredValue210)).spr_u2158__u2538_();
            int recoveredValue212 = (recoveredValue209 - recoveredValue211);
            long recoveredValue213 = (long)(recoveredValue212);
            ((com.spire.presentation.packages.sprntfa)(this)).spr_u201D_ = recoveredValue213;
            long recoveredValue214 = ((com.spire.presentation.packages.sprntfa)(this)).spr_u201D_;
            long recoveredValue215 = (recoveredValue214 * 2L);
            ((com.spire.presentation.packages.sprntfa)(this)).spr_u201D_ = recoveredValue215;
            return;
         }
      } catch (java.io.IOException recoveredValue216) {
         com.spire.presentation.packages.sprrofa recoveredValue220 = new com.spire.presentation.packages.sprrofa((java.lang.String)((com.spire.presentation.packages.sprckz.spr_u2156__u201C_((java.lang.String)(("%s)D\u000fY\u001cH\u0005S\u0002\u001c\u0003_\u000fI\u001eY\b\u001c\bI\u001eU\u0002[LQ\tH\rZ\u0005P\t\u001c\u001eY\rX\u0005R\u000b"))))), (java.lang.Throwable)(recoveredValue216));
         throw recoveredValue220;
      }
   }

   private byte[] spr_u2102__u2021__uFEFF__u2014_(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = (recoveredValue0 - arg1);
      if (recoveredValue1 >= arg2) {
         int recoveredValue2 = arg0.length;
         int recoveredValue3 = (recoveredValue2 - arg1);
         byte[] recoveredValue4 = new byte[recoveredValue3];
         byte[] recoveredValue5 = recoveredValue4;
         int recoveredValue6 = 0;
         int recoveredValue7 = (int)(arg1);
         int recoveredValue8 = (int)(recoveredValue6);
         int recoveredValue9 = (int)(arg1);
         looprecoveredValue10: while (true) {
            int recoveredValue11 = arg0.length;
            if (recoveredValue9 >= recoveredValue11) {
               int recoveredValue12 = (arg2 - recoveredValue8);
               this.spr_u222E__u2020__uFEFF__u2014_((byte[])(recoveredValue5), (int)(recoveredValue8), (int)(recoveredValue12));
               return (byte[])(recoveredValue5);
            } else {
               int recoveredValue13 = recoveredValue7 + (1);
               int recoveredValue14 = recoveredValue8 + (1);
               byte recoveredValue15 = arg0[recoveredValue7];
               recoveredValue5[recoveredValue8] = recoveredValue15;
               int recoveredValue16 = (int)(recoveredValue13);
               int recoveredValue17 = (int)(recoveredValue14);
               int recoveredValue18 = (int)(recoveredValue13);
               recoveredValue7 = recoveredValue16;
               recoveredValue8 = recoveredValue17;
               recoveredValue9 = recoveredValue18;
               continue looprecoveredValue10;
            }
         }
      } else {
         byte[] recoveredValue19 = new byte[arg2];
         byte[] recoveredValue20 = recoveredValue19;
         int recoveredValue21 = arg0.length;
         int recoveredValue22 = (recoveredValue21 - arg1);
         int recoveredValue23 = recoveredValue22;
         joinrecoveredValue24: {
   if (recoveredValue22 >= 0) {
            
            break joinrecoveredValue24;
         } else {
            java.io.InputStream recoveredValue26 = ((com.spire.presentation.packages.sprntfa)(this)).spr_u2019_;
            int recoveredValue27 = -(recoveredValue23);
            long recoveredValue28 = (long)(recoveredValue27);
            long recoveredValue29 = ((java.io.InputStream)(recoveredValue26)).skip((long)(recoveredValue28));
            
            break joinrecoveredValue24;
         }
         }
         int recoveredValue31 = 0;
         int recoveredValue32 = (int)(arg1);
         int recoveredValue33 = (int)(recoveredValue31);
         int recoveredValue34 = (int)(arg1);
         looprecoveredValue35: while (true) {
            int recoveredValue36 = arg0.length;
            if (recoveredValue34 >= recoveredValue36) {
               int recoveredValue37 = (arg2 - recoveredValue33);
               this.spr_u222E__u2020__uFEFF__u2014_((byte[])(recoveredValue20), (int)(recoveredValue33), (int)(recoveredValue37));
               return (byte[])(recoveredValue20);
            } else {
               int recoveredValue38 = recoveredValue32 + (1);
               int recoveredValue39 = recoveredValue33 + (1);
               byte recoveredValue40 = arg0[recoveredValue32];
               recoveredValue20[recoveredValue33] = recoveredValue40;
               int recoveredValue41 = (int)(recoveredValue38);
               int recoveredValue42 = (int)(recoveredValue39);
               int recoveredValue43 = (int)(recoveredValue38);
               recoveredValue32 = recoveredValue41;
               recoveredValue33 = recoveredValue42;
               recoveredValue34 = recoveredValue43;
               continue looprecoveredValue35;
            }
         }
      }
   }
}
