package com.spire.presentation.packages;


import com.spire.presentation.packages.spralq;
import com.spire.presentation.packages.sprcmn;
import com.spire.presentation.packages.sprcun;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.sprfzo;
import com.spire.presentation.packages.sprhdaa;
import com.spire.presentation.packages.sprhmn;
import com.spire.presentation.packages.sproin;
import com.spire.presentation.packages.sprpon;
import com.spire.presentation.packages.sprppn;
import com.spire.presentation.packages.sprqjn;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprszca;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprtqo;
import com.spire.presentation.packages.sprvqo;
import com.spire.presentation.packages.sprxmn;
import com.spire.presentation.packages.sprznp;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.AbstractMap.SimpleEntry;

@sprtea
public class sprypn {
   private sprppn spr_u2018_;
   private sprcun spr_u2020_ = new sprcun();
   private sproin spr_u2026_;
   private sprxmn spr_u203C_;
   private int spr_u201D_;
   private spralq spr_u2031_ = new spralq();

   @sprtea
   public sprypn(sproin sproin, sprppn sprppn) {
      this.spr_u2026_ = sproin;
      this.spr_u2018_ = sprppn;
   }

   @sprtea
   public sprppn spr_u253E__u2508_/* $VF was: spr┾┈ */() {
      return this.spr_u2018_;
   }

   @sprtea
   public String spr_u254B__u250C_/* $VF was: spr╋┌ */(byte[] abyte, sprtqo sprtqo) {
      String s;
      if (!sprznp.spr_u2589__u252A_/* $VF was: spr▉┪ */(s = (String)this.spr_u2020_.spr_u2583__u250D_/* $VF was: spr▃┍ */(abyte, sprtqo))) {
         sprcmn sprcmn = com.spire.presentation.packages.sprcmn.spr_u2582__u250A_/* $VF was: spr▂┊ */(this, abyte, sprtqo);
         s = this.spr_u2523__u00A7_/* $VF was: spr┣§ */().spr_u2502__u250C_/* $VF was: spr│┌ */(sprcmn);
         this.spr_u2020_.spr_u232D__u2511_/* $VF was: spr⌭┑ */(abyte, sprtqo, s);
      }

      return s;
   }

   @sprtea
   public sproin spr_u258E__u2507_/* $VF was: spr▎┇ */() {
      return this.spr_u2026_;
   }

   @sprtea
   public void spr_u2540__u2508_/* $VF was: spr╀┈ */(sprfzo sprfzo, sprpon[] asprpon) {
      sprvqo sprvqo = this.spr_u253A__u2508_/* $VF was: spr┺┈ */(sprfzo);
      sprpon[] asprpon1 = asprpon;
      int i = asprpon.length;

      int j;
      for (int k1 = j = 0; k1 < i; k1 = ++j) {
         sprpon sprpon;
         sprqjn[] asprqjn;
         int k = (asprqjn = (sprpon = asprpon1[j]).spr_u2440__u2506_/* $VF was: spr⑀┆ */()).length;

         int l;
         for (int j1 = l = 0; j1 < k; j1 = ++l) {
            sprqjn sprqjn = asprqjn[l];
            int i1 = sprvqo.spr_u2018__u2525_/* $VF was: spr‘┥ */(sprqjn.spr_u257C__u2507_/* $VF was: spr╼┇ */());
            if (sprpon.spr_u2158__u2507_/* $VF was: spr⅘┇ */().length == 1 && sprpon.spr_u2440__u2506_/* $VF was: spr⑀┆ */().length == 1) {
               sprvqo.spr_u2327__u251D_/* $VF was: spr⌧┝ */(sprpon.spr_u2158__u2507_/* $VF was: spr⅘┇ */()[0], i1);
            }
         }
      }
   }

   public void spr_u00AC__u250C_/* $VF was: spr¬┌ */(spreen spreen) {
      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u2031_.entrySet().iterator(); iterator1.hasNext(); iterator1 = iterator) {
         ((sprhmn)((SimpleEntry)iterator.next()).getValue()).spr_u201D__u2019_/* $VF was: spr”’ */(spreen);
      }
   }

   @sprtea
   public int spr_u250F__u250C_/* $VF was: spr┏┌ */() {
      return this.spr_u201D_++;
   }

   @sprtea
   public sprhmn spr_u2541__u250B_/* $VF was: spr╁┋ */(sprfzo sprfzo) {
      String s = this.spr_u2594__u250C_/* $VF was: spr▔┌ */(sprfzo.spr_u3020__u251C_/* $VF was: spr〠├ */());
      String s1 = this.spr_u2594__u250C_/* $VF was: spr▔┌ */(sprfzo.spr_u2543__u250E_/* $VF was: spr╃┎ */());
      String s2 = sprfzo.spr_u2545__u251C_/* $VF was: spr╅├ */(s, s1);
      sprfzo.spr_u2157__u251D_/* $VF was: spr⅗┝ */(s.replace(" ", ""));
      sprhmn sprhmn;
      if ((sprhmn = (sprhmn)this.spr_u2031_.get(s2)) == null) {
         sprhmn = new sprhmn(sprfzo);
         this.spr_u2031_.put(s2, sprhmn);
      }

      return sprhmn;
   }

   private java.lang.String spr_u2594__u250C_(java.lang.String arg0) {
      java.lang.String recoveredValue0 = "";
      java.lang.String recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue2 = "";
      java.lang.String recoveredValue3 = recoveredValue2;
      char[] recoveredValue4 = new char[3];
      recoveredValue4[0] = (char)(43);
      recoveredValue4[1] = (char)(45);
      recoveredValue4[2] = (char)(95);
      java.lang.String[] recoveredValue5 = com.spire.presentation.packages.sprraia.spr_u257C__u222B__uFEFF__u2014_((java.lang.String)(arg0), (char[])(recoveredValue4));
      java.lang.String[] recoveredValue6 = recoveredValue5;
      int recoveredValue7 = 1;
      int recoveredValue8 = recoveredValue6.length;
      if (recoveredValue8 <= 1) {
         java.lang.StringBuilder recoveredValue10 = new java.lang.StringBuilder();
         java.lang.StringBuilder recoveredValue11 = ((java.lang.StringBuilder)(recoveredValue10)).insert((int)(0), (java.lang.String)(recoveredValue1));
         java.lang.String recoveredValue12 = recoveredValue6[0];
         java.lang.StringBuilder recoveredValue13 = ((java.lang.StringBuilder)(recoveredValue11)).append((java.lang.String)(recoveredValue12));
         java.lang.String recoveredValue14 = ((java.lang.StringBuilder)(recoveredValue13)).toString();
         java.lang.String recoveredValue15 = recoveredValue14;
         return (java.lang.String)(recoveredValue15);
      } else {
         java.lang.StringBuilder recoveredValue17 = new java.lang.StringBuilder();
         java.lang.StringBuilder recoveredValue18 = ((java.lang.StringBuilder)(recoveredValue17)).insert((int)(0), (java.lang.String)(recoveredValue1));
         java.lang.String recoveredValue19 = recoveredValue6[0];
         java.lang.StringBuilder recoveredValue20 = ((java.lang.StringBuilder)(recoveredValue18)).append((java.lang.String)(recoveredValue19));
         java.lang.String recoveredValue21 = ((java.lang.StringBuilder)(recoveredValue20)).toString();
         java.lang.String recoveredValue22 = recoveredValue21;
         int recoveredValue23 = 1;
         java.lang.String recoveredValue24 = (java.lang.String)(recoveredValue22);
         java.lang.String recoveredValue25 = (java.lang.String)(recoveredValue3);
         int recoveredValue26 = (int)(recoveredValue7);
         int recoveredValue27 = (int)(recoveredValue23);
         int recoveredValue28 = (int)(1);
         looprecoveredValue29: while (true) {
            int recoveredValue30 = recoveredValue6.length;
            if (recoveredValue28 >= recoveredValue30) {
               return (java.lang.String)(recoveredValue24);
            } else {
               java.lang.String recoveredValue31 = recoveredValue6[recoveredValue27];
               boolean recoveredValue32 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue31));
               if ((recoveredValue32 ? 1 : 0) == 0) {
                  java.lang.String recoveredValue33 = recoveredValue6[recoveredValue27];
                  boolean recoveredValue34 = this.spr_u21C7__u250C_((java.lang.String)(recoveredValue33));
                  if ((recoveredValue34 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprszca recoveredValue35 = com.spire.presentation.packages.sprszca.spr_u2542__u00A9_();
                     java.lang.String recoveredValue36 = recoveredValue6[recoveredValue27];
                     byte[] recoveredValue37 = ((com.spire.presentation.packages.sprszca)(recoveredValue35)).spr_u2557__u2513_((java.lang.String)(recoveredValue36));
                     byte[] recoveredValue38 = recoveredValue37;
                     java.lang.String recoveredValue39 = recoveredValue6[recoveredValue27];
                     int recoveredValue40 = ((java.lang.String)(arg0)).indexOf((java.lang.String)(recoveredValue39), (int)(recoveredValue26));
                     int recoveredValue41 = recoveredValue40;
                     java.lang.StringBuilder recoveredValue43 = new java.lang.StringBuilder();
                     java.lang.StringBuilder recoveredValue44 = ((java.lang.StringBuilder)(recoveredValue43)).insert((int)(0), (java.lang.String)(recoveredValue25));
                     int recoveredValue45 = (recoveredValue41 - 1);
                     char recoveredValue46 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue45));
                     java.lang.StringBuilder recoveredValue47 = ((java.lang.StringBuilder)(recoveredValue44)).append((char)(recoveredValue46));
                     java.lang.String recoveredValue48 = ((java.lang.StringBuilder)(recoveredValue47)).toString();
                     java.lang.String recoveredValue49 = recoveredValue48;
                     int recoveredValue50 = 0;
                     java.lang.String recoveredValue51 = (java.lang.String)(recoveredValue49);
                     int recoveredValue52 = (int)(recoveredValue50);
                     int recoveredValue53 = (int)(0);
                     looprecoveredValue54: while (true) {
                        int recoveredValue55 = recoveredValue38.length;
                        if (recoveredValue53 >= recoveredValue55) {
                           java.lang.StringBuilder recoveredValue57 = new java.lang.StringBuilder();
                           java.lang.StringBuilder recoveredValue58 = ((java.lang.StringBuilder)(recoveredValue57)).insert((int)(0), (java.lang.String)(recoveredValue24));
                           java.lang.StringBuilder recoveredValue59 = ((java.lang.StringBuilder)(recoveredValue58)).append((java.lang.String)(recoveredValue51));
                           java.lang.String recoveredValue60 = ((java.lang.StringBuilder)(recoveredValue59)).toString();
                           java.lang.String recoveredValue61 = recoveredValue60;
                           java.lang.String recoveredValue62 = "";
                           java.lang.String recoveredValue63 = recoveredValue62;
                           int recoveredValue64 = recoveredValue27 + (1);
                           java.lang.String recoveredValue65 = (java.lang.String)(recoveredValue61);
                           java.lang.String recoveredValue66 = (java.lang.String)(recoveredValue63);
                           int recoveredValue67 = (int)(recoveredValue41);
                           int recoveredValue68 = (int)(recoveredValue64);
                           int recoveredValue69 = (int)(recoveredValue64);
                           recoveredValue24 = recoveredValue65;
                           recoveredValue25 = recoveredValue66;
                           recoveredValue26 = recoveredValue67;
                           recoveredValue27 = recoveredValue68;
                           recoveredValue28 = recoveredValue69;
                           continue looprecoveredValue29;
                        } else {
                           java.lang.StringBuilder recoveredValue71 = new java.lang.StringBuilder();
                           java.lang.StringBuilder recoveredValue72 = ((java.lang.StringBuilder)(recoveredValue71)).insert((int)(0), (java.lang.String)(recoveredValue51));
                           java.lang.String recoveredValue73 = "#";
                           java.lang.StringBuilder recoveredValue74 = ((java.lang.StringBuilder)(recoveredValue72)).append((java.lang.String)(recoveredValue73));
                           java.lang.String recoveredValue75 = "JL\u000b$L";
                           java.lang.String recoveredValue76 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue75));
                           java.lang.Object[] recoveredValue77 = new java.lang.Object[1];
                           byte recoveredValue78 = recoveredValue38[recoveredValue52];
                           java.lang.Byte recoveredValue79 = java.lang.Byte.valueOf((byte)(recoveredValue78));
                           ((java.lang.Object[])(recoveredValue77))[0] = recoveredValue79;
                           java.lang.String recoveredValue80 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue76), (java.lang.Object[])(recoveredValue77));
                           int recoveredValue81 = recoveredValue52 + (1);
                           java.lang.StringBuilder recoveredValue82 = ((java.lang.StringBuilder)(recoveredValue74)).append((java.lang.String)(recoveredValue80));
                           java.lang.String recoveredValue83 = ((java.lang.StringBuilder)(recoveredValue82)).toString();
                           java.lang.String recoveredValue84 = recoveredValue83;
                           java.lang.String recoveredValue85 = (java.lang.String)(recoveredValue84);
                           int recoveredValue86 = (int)(recoveredValue81);
                           int recoveredValue87 = (int)(recoveredValue81);
                           recoveredValue51 = recoveredValue85;
                           recoveredValue52 = recoveredValue86;
                           recoveredValue53 = recoveredValue87;
                           continue looprecoveredValue54;
                        }
                     }
                  } else {
                     java.lang.String recoveredValue88 = recoveredValue6[recoveredValue27];
                     int recoveredValue89 = ((java.lang.String)(arg0)).indexOf((java.lang.String)(recoveredValue88), (int)(recoveredValue26));
                     int recoveredValue90 = recoveredValue89;
                     java.lang.StringBuilder recoveredValue92 = new java.lang.StringBuilder();
                     java.lang.StringBuilder recoveredValue93 = ((java.lang.StringBuilder)(recoveredValue92)).insert((int)(0), (java.lang.String)(recoveredValue24));
                     int recoveredValue94 = (recoveredValue90 - 1);
                     char recoveredValue95 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue94));
                     java.lang.StringBuilder recoveredValue96 = ((java.lang.StringBuilder)(recoveredValue93)).append((char)(recoveredValue95));
                     java.lang.String recoveredValue97 = recoveredValue6[recoveredValue27];
                     java.lang.StringBuilder recoveredValue98 = ((java.lang.StringBuilder)(recoveredValue96)).append((java.lang.String)(recoveredValue97));
                     java.lang.String recoveredValue99 = ((java.lang.StringBuilder)(recoveredValue98)).toString();
                     java.lang.String recoveredValue100 = recoveredValue99;
                     int recoveredValue101 = recoveredValue27 + (1);
                     java.lang.String recoveredValue102 = (java.lang.String)(recoveredValue100);
                     java.lang.String recoveredValue103 = (java.lang.String)(recoveredValue25);
                     int recoveredValue104 = (int)(recoveredValue90);
                     int recoveredValue105 = (int)(recoveredValue101);
                     int recoveredValue106 = (int)(recoveredValue101);
                     recoveredValue24 = recoveredValue102;
                     recoveredValue25 = recoveredValue103;
                     recoveredValue26 = recoveredValue104;
                     recoveredValue27 = recoveredValue105;
                     recoveredValue28 = recoveredValue106;
                     continue looprecoveredValue29;
                  }
               } else {
                  int recoveredValue107 = recoveredValue27 + (1);
                  java.lang.String recoveredValue108 = (java.lang.String)(recoveredValue24);
                  java.lang.String recoveredValue109 = (java.lang.String)(recoveredValue25);
                  int recoveredValue110 = (int)(recoveredValue26);
                  int recoveredValue111 = (int)(recoveredValue107);
                  int recoveredValue112 = (int)(recoveredValue107);
                  recoveredValue24 = recoveredValue108;
                  recoveredValue25 = recoveredValue109;
                  recoveredValue26 = recoveredValue110;
                  recoveredValue27 = recoveredValue111;
                  recoveredValue28 = recoveredValue112;
                  continue looprecoveredValue29;
               }
            }
         }
      }
   }

   private com.spire.presentation.packages.sprvqo spr_u253A__u2508_(com.spire.presentation.packages.sprfzo arg0) {
      com.spire.presentation.packages.sprhmn recoveredValue0 = ((com.spire.presentation.packages.sprypn)(this)).spr_u2541__u250B_((com.spire.presentation.packages.sprfzo)(arg0));
      com.spire.presentation.packages.sprvqo recoveredValue1 = ((com.spire.presentation.packages.sprhmn)(recoveredValue0)).spr_u06E9__u2508_();
      return recoveredValue1;
   }

   private com.spire.presentation.packages.sprxmn spr_u2523__u00A7_() {
      com.spire.presentation.packages.sprxmn recoveredValue0 = this.spr_u203C_;
      if (recoveredValue0 != null) {
         com.spire.presentation.packages.sprxmn recoveredValue1 = this.spr_u203C_;
         return (com.spire.presentation.packages.sprxmn)(recoveredValue1);
      } else {
         com.spire.presentation.packages.sprxmn recoveredValue3 = new com.spire.presentation.packages.sprxmn((com.spire.presentation.packages.sprypn)(this));
         this.spr_u203C_ = recoveredValue3;
         com.spire.presentation.packages.sprxmn recoveredValue4 = this.spr_u203C_;
         return (com.spire.presentation.packages.sprxmn)(recoveredValue4);
      }
   }

   private boolean spr_u21C7__u250C_(java.lang.String arg0) {
      int recoveredValue0 = 1;
      char[] recoveredValue1 = ((java.lang.String)(arg0)).toCharArray();
      char[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue0);
      int recoveredValue5 = (int)(recoveredValue3);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = recoveredValue2.length;
         if (recoveredValue6 >= recoveredValue8) {
            return ((recoveredValue4 & 1) != 0);
         } else {
            char recoveredValue9 = recoveredValue2[recoveredValue5];
            if (recoveredValue9 == 35) {
               int recoveredValue10 = recoveredValue5 + (1);
               int recoveredValue11 = (int)(recoveredValue4);
               int recoveredValue12 = (int)(recoveredValue10);
               int recoveredValue13 = (int)(recoveredValue10);
               recoveredValue4 = recoveredValue11;
               recoveredValue5 = recoveredValue12;
               recoveredValue6 = recoveredValue13;
               continue looprecoveredValue7;
            } else {
               char recoveredValue14 = recoveredValue2[recoveredValue5];
               if (recoveredValue14 == 44) {
                  int recoveredValue15 = recoveredValue5 + (1);
                  int recoveredValue16 = (int)(recoveredValue4);
                  int recoveredValue17 = (int)(recoveredValue15);
                  int recoveredValue18 = (int)(recoveredValue15);
                  recoveredValue4 = recoveredValue16;
                  recoveredValue5 = recoveredValue17;
                  recoveredValue6 = recoveredValue18;
                  continue looprecoveredValue7;
               } else {
                  char recoveredValue19 = recoveredValue2[recoveredValue5];
                  if (recoveredValue19 < 48) {
                     char recoveredValue20 = recoveredValue2[recoveredValue5];
                     if (recoveredValue20 < 65) {
                        char recoveredValue21 = recoveredValue2[recoveredValue5];
                        if (recoveredValue21 < 97) {
                           int recoveredValue22 = 0;
                           return ((0 & 1) != 0);
                        } else {
                           char recoveredValue23 = recoveredValue2[recoveredValue5];
                           if (recoveredValue23 > 122) {
                              int recoveredValue24 = 0;
                              return ((0 & 1) != 0);
                           } else {
                              int recoveredValue25 = recoveredValue5 + (1);
                              int recoveredValue26 = (int)(recoveredValue4);
                              int recoveredValue27 = (int)(recoveredValue25);
                              int recoveredValue28 = (int)(recoveredValue25);
                              recoveredValue4 = recoveredValue26;
                              recoveredValue5 = recoveredValue27;
                              recoveredValue6 = recoveredValue28;
                              continue looprecoveredValue7;
                           }
                        }
                     } else {
                        char recoveredValue29 = recoveredValue2[recoveredValue5];
                        if (recoveredValue29 <= 90) {
                           int recoveredValue30 = recoveredValue5 + (1);
                           int recoveredValue31 = (int)(recoveredValue4);
                           int recoveredValue32 = (int)(recoveredValue30);
                           int recoveredValue33 = (int)(recoveredValue30);
                           recoveredValue4 = recoveredValue31;
                           recoveredValue5 = recoveredValue32;
                           recoveredValue6 = recoveredValue33;
                           continue looprecoveredValue7;
                        } else {
                           char recoveredValue34 = recoveredValue2[recoveredValue5];
                           if (recoveredValue34 < 97) {
                              int recoveredValue35 = 0;
                              return ((0 & 1) != 0);
                           } else {
                              char recoveredValue36 = recoveredValue2[recoveredValue5];
                              if (recoveredValue36 > 122) {
                                 int recoveredValue37 = 0;
                                 return ((0 & 1) != 0);
                              } else {
                                 int recoveredValue38 = recoveredValue5 + (1);
                                 int recoveredValue39 = (int)(recoveredValue4);
                                 int recoveredValue40 = (int)(recoveredValue38);
                                 int recoveredValue41 = (int)(recoveredValue38);
                                 recoveredValue4 = recoveredValue39;
                                 recoveredValue5 = recoveredValue40;
                                 recoveredValue6 = recoveredValue41;
                                 continue looprecoveredValue7;
                              }
                           }
                        }
                     }
                  } else {
                     char recoveredValue42 = recoveredValue2[recoveredValue5];
                     if (recoveredValue42 <= 57) {
                        int recoveredValue43 = recoveredValue5 + (1);
                        int recoveredValue44 = (int)(recoveredValue4);
                        int recoveredValue45 = (int)(recoveredValue43);
                        int recoveredValue46 = (int)(recoveredValue43);
                        recoveredValue4 = recoveredValue44;
                        recoveredValue5 = recoveredValue45;
                        recoveredValue6 = recoveredValue46;
                        continue looprecoveredValue7;
                     } else {
                        char recoveredValue47 = recoveredValue2[recoveredValue5];
                        if (recoveredValue47 < 65) {
                           char recoveredValue48 = recoveredValue2[recoveredValue5];
                           if (recoveredValue48 < 97) {
                              int recoveredValue49 = 0;
                              return ((0 & 1) != 0);
                           } else {
                              char recoveredValue50 = recoveredValue2[recoveredValue5];
                              if (recoveredValue50 > 122) {
                                 int recoveredValue51 = 0;
                                 return ((0 & 1) != 0);
                              } else {
                                 int recoveredValue52 = recoveredValue5 + (1);
                                 int recoveredValue53 = (int)(recoveredValue4);
                                 int recoveredValue54 = (int)(recoveredValue52);
                                 int recoveredValue55 = (int)(recoveredValue52);
                                 recoveredValue4 = recoveredValue53;
                                 recoveredValue5 = recoveredValue54;
                                 recoveredValue6 = recoveredValue55;
                                 continue looprecoveredValue7;
                              }
                           }
                        } else {
                           char recoveredValue56 = recoveredValue2[recoveredValue5];
                           if (recoveredValue56 <= 90) {
                              int recoveredValue57 = recoveredValue5 + (1);
                              int recoveredValue58 = (int)(recoveredValue4);
                              int recoveredValue59 = (int)(recoveredValue57);
                              int recoveredValue60 = (int)(recoveredValue57);
                              recoveredValue4 = recoveredValue58;
                              recoveredValue5 = recoveredValue59;
                              recoveredValue6 = recoveredValue60;
                              continue looprecoveredValue7;
                           } else {
                              char recoveredValue61 = recoveredValue2[recoveredValue5];
                              if (recoveredValue61 < 97) {
                                 int recoveredValue62 = 0;
                                 return ((0 & 1) != 0);
                              } else {
                                 char recoveredValue63 = recoveredValue2[recoveredValue5];
                                 if (recoveredValue63 > 122) {
                                    int recoveredValue64 = 0;
                                    return ((0 & 1) != 0);
                                 } else {
                                    int recoveredValue65 = recoveredValue5 + (1);
                                    int recoveredValue66 = (int)(recoveredValue4);
                                    int recoveredValue67 = (int)(recoveredValue65);
                                    int recoveredValue68 = (int)(recoveredValue65);
                                    recoveredValue4 = recoveredValue66;
                                    recoveredValue5 = recoveredValue67;
                                    recoveredValue6 = recoveredValue68;
                                    continue looprecoveredValue7;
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
