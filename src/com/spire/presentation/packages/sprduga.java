package com.spire.presentation.packages;

public class sprduga extends spreen {
   public static sprszca spr_u00A9_ = new sprcjha(true, false, true);
   public static sprszca spr_u2019_ = new sprfkha(true, false, true);
   private sprszca spr_u00B6_;
   private spreen spr_u201C_;
   private byte[] spr_u2018_;
   public static spryyga spr_u2020_ = new spryyga(
      spridr.spr_u2156__u201C_/* $VF was: spr⅖“ */("-\u00042\u000b(\u0003 J!\u0004'\u0005 \u0003*\rd\u00194\u000f'\u0003\"\u0003'\u000b0\u0003+\u0004j")
   );
   public static sprszca spr_u2026_ = new sprfkha(false, false, true);
   public static sprszca spr_u203C_ = new sprkfha(false, true);
   private int spr_u201D_;
   private int spr_u2031_;

   public sprszca spr_u233E__u2505_/* $VF was: spr⌾┅ */() {
      return this.spr_u00B6_;
   }

   @Override
   public boolean spr_u251D__u2502_/* $VF was: spr┝│ */() {
      return this.spr_u201D_ > this.spr_u2031_ ? true : this.spr_u201C_.spr_u251D__u2502_/* $VF was: spr┝│ */();
   }

   @Override
   public void spr_u25CF__u2501_/* $VF was: spr●━ */(long i) {
      if (i < this.spr_u201D_) {
         this.spr_u2031_ = (int)i;
      } else {
         this.spr_u201C_.spr_u25CF__u2501_/* $VF was: spr●━ */(i - this.spr_u201D_);
      }
   }

   @Override
   public int spr_u2501__u00A9_/* $VF was: spr━© */() {
      return this.spr_u201D_ > this.spr_u2031_ ? this.spr_u2018_[this.spr_u2031_++] & 0xFF : this.spr_u201C_.spr_u2501__u00A9_/* $VF was: spr━© */();
   }

   public sprduga(spreen spreen) {
      this.spr_u2551__uFE3B__uFEFF__u2014_/* $VF was: spr║︻﻿— */(spreen);
   }

   @Override
   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) {
      if (j <= this.spr_u201D_ - this.spr_u2031_) {
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2018_), this.spr_u2031_, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, j);
         this.spr_u2031_ += j;
         return j;
      }

      int k = this.spr_u201D_ - this.spr_u2031_;
      if (this.spr_u201D_ > this.spr_u2031_) {
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2018_), this.spr_u2031_, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, k);
         this.spr_u2031_ += k;
      }

      return k + this.spr_u201C_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i + k, j - k);
   }

   @Override
   public long spr_u25A6_/* $VF was: spr▦ */() {
      return this.spr_u201C_.spr_u25A6_/* $VF was: spr▦ */() - this.spr_u201D_ + this.spr_u2031_;
   }

   @Override
   public boolean spr_u2046__u2502_/* $VF was: spr⁆│ */() {
      return false;
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      this.spr_u201C_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   @Override
   public boolean spr_u201D__u2502_/* $VF was: spr”│ */() {
      return false;
   }

   @Override
   public long spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u201C_.spr_u2031__u2013_/* $VF was: spr‱– */();
   }

   @Override
   public long spr_u2509__u2502_/* $VF was: spr┉│ */(long i, int j) {
      int k = this.spr_u201D_ - this.spr_u2031_;
      if (j == 1) {
         return i < k ? this.spr_u2018_[(int)(this.spr_u2031_ + i)] & 0xFF : this.spr_u201C_.spr_u2509__u2502_/* $VF was: spr┉│ */(i - k, j);
      } else {
         return this.spr_u201C_.spr_u2509__u2502_/* $VF was: spr┉│ */(i, j);
      }
   }

   @Override
   public void spr_u215C__u2501_/* $VF was: spr⅜━ */(long i) {
      this.spr_u201C_.spr_u215C__u2501_/* $VF was: spr⅜━ */(i);
   }

   @Override
   public void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) {
      throw new sprmmia();
   }

   @Override
   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
      this.spr_u201C_.spr_u222D__u00AE_/* $VF was: spr∭® */();
   }

   private void spr_u2551__uFE3B__uFEFF__u2014_(com.spire.presentation.packages.spreen arg0) {
      byte[] recoveredValue0 = new byte[6];
      ((com.spire.presentation.packages.sprduga)(this)).spr_u2018_ = recoveredValue0;
      ((com.spire.presentation.packages.sprduga)(this)).spr_u201C_ = arg0;
      com.spire.presentation.packages.sprszca recoveredValue1 = com.spire.presentation.packages.sprduga.spr_u203C_;
      ((com.spire.presentation.packages.sprduga)(this)).spr_u00B6_ = recoveredValue1;
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sprduga)(this)).spr_u2018_;
      byte[] recoveredValue3 = ((com.spire.presentation.packages.sprduga)(this)).spr_u2018_;
      int recoveredValue4 = recoveredValue3.length;
      int recoveredValue5 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u2586__u00AC_((byte[])(recoveredValue2), (int)(0), (int)(recoveredValue4));
      ((com.spire.presentation.packages.sprduga)(this)).spr_u201D_ = recoveredValue5;
      int recoveredValue6 = ((com.spire.presentation.packages.sprduga)(this)).spr_u201D_;
      if (recoveredValue6 == -1) {
         return;
      } else {
         int recoveredValue7 = ((com.spire.presentation.packages.sprduga)(this)).spr_u201D_;
         if (!(recoveredValue7 != 0)) {
            return;
         }
         int recoveredValue8 = this.spr_u2540__uFE3B__uFEFF__u2014_();
         int recoveredValue9 = recoveredValue8;
         switch (recoveredValue8) {
            case 0: {
            if (0 != 0) {
               int recoveredValue10 = (int)(recoveredValue9);
               com.spire.presentation.packages.sprduga recoveredValue11 = (com.spire.presentation.packages.sprduga)(this);
               looprecoveredValue12: while (true) {
                  if (0 != 0) {
                     int recoveredValue13 = (int)(recoveredValue10);
                     com.spire.presentation.packages.sprduga recoveredValue14 = (com.spire.presentation.packages.sprduga)(recoveredValue11);
                     recoveredValue10 = recoveredValue13;
                     recoveredValue11 = recoveredValue14;
                     continue looprecoveredValue12;
                  } else {
                     int recoveredValue15 = recoveredValue11.spr_u2540__uFE3B__uFEFF__u2014_();
                     int recoveredValue16 = recoveredValue15;
                     if (!(recoveredValue15 != 0)) {
                        com.spire.presentation.packages.sprszca recoveredValue17 = com.spire.presentation.packages.sprduga.spr_u00A9_;
                        ((com.spire.presentation.packages.sprduga)(this)).spr_u00B6_ = recoveredValue17;
                        return;
                     }
                     com.spire.presentation.packages.sprszca recoveredValue18 = com.spire.presentation.packages.sprduga.spr_u2019_;
                     ((com.spire.presentation.packages.sprduga)(this)).spr_u00B6_ = recoveredValue18;
                     return;
                  }
               }
            } else {
               int recoveredValue19 = this.spr_u2540__uFE3B__uFEFF__u2014_();
               int recoveredValue20 = recoveredValue19;
               if (!(recoveredValue19 != 0)) {
                  com.spire.presentation.packages.sprszca recoveredValue21 = com.spire.presentation.packages.sprduga.spr_u00A9_;
                  ((com.spire.presentation.packages.sprduga)(this)).spr_u00B6_ = recoveredValue21;
                  return;
               }
               com.spire.presentation.packages.sprszca recoveredValue22 = com.spire.presentation.packages.sprduga.spr_u2019_;
               ((com.spire.presentation.packages.sprduga)(this)).spr_u00B6_ = recoveredValue22;
               return;
            }
            }
            case 60: {
            int recoveredValue23 = this.spr_u2540__uFE3B__uFEFF__u2014_();
            int recoveredValue24 = recoveredValue23;
            if (recoveredValue23 != 0) {
               int recoveredValue25 = ((com.spire.presentation.packages.sprduga)(this)).spr_u201D_;
               if (recoveredValue25 < 4) {
                  int recoveredValue26 = ((com.spire.presentation.packages.sprduga)(this)).spr_u201D_;
                  joinrecoveredValue27: {
            if (recoveredValue26 < 10) {
                     
                     break joinrecoveredValue27;
                  } else {
                     java.lang.String recoveredValue29 = "ly>m";
                     java.lang.String recoveredValue30 = com.spire.presentation.packages.sprrgf.spr_u2156__u201C_((java.lang.String)(recoveredValue29));
                     com.spire.presentation.packages.sprszca recoveredValue31 = com.spire.presentation.packages.sprszca.spr_u2542__u00A9_();
                     byte[] recoveredValue32 = ((com.spire.presentation.packages.sprduga)(this)).spr_u2018_;
                     java.lang.String recoveredValue33 = ((com.spire.presentation.packages.sprszca)(recoveredValue31)).spr_u252C__u215B_((byte[])(recoveredValue32), (int)(2), (int)(8));
                     boolean recoveredValue34 = ((java.lang.String)(recoveredValue30)).equals((java.lang.Object)(recoveredValue33));
                     if ((recoveredValue34 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue27;
                     } else {
                        com.spire.presentation.packages.sprszca recoveredValue36 = com.spire.presentation.packages.sprszca.spr_u2542__u00A9_();
                        ((com.spire.presentation.packages.sprduga)(this)).spr_u00B6_ = recoveredValue36;
                        
                        break joinrecoveredValue27;
                     }
                  }
                  }
                  ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_ = 0;
                  return;
               } else {
                  java.lang.String recoveredValue38 = "ly>m";
                  java.lang.String recoveredValue39 = com.spire.presentation.packages.sprrgf.spr_u2156__u201C_((java.lang.String)(recoveredValue38));
                  java.lang.String recoveredValue40 = this.spr_u257D__uFE3B__uFEFF__u2014_((int)(1), (int)(4));
                  boolean recoveredValue41 = ((java.lang.String)(recoveredValue39)).equals((java.lang.Object)(recoveredValue40));
                  if ((recoveredValue41 ? 1 : 0) == 0) {
                     int recoveredValue42 = ((com.spire.presentation.packages.sprduga)(this)).spr_u201D_;
                     joinrecoveredValue43: {
               if (recoveredValue42 < 10) {
                        
                        break joinrecoveredValue43;
                     } else {
                        java.lang.String recoveredValue45 = "ly>m";
                        java.lang.String recoveredValue46 = com.spire.presentation.packages.sprrgf.spr_u2156__u201C_((java.lang.String)(recoveredValue45));
                        com.spire.presentation.packages.sprszca recoveredValue47 = com.spire.presentation.packages.sprszca.spr_u2542__u00A9_();
                        byte[] recoveredValue48 = ((com.spire.presentation.packages.sprduga)(this)).spr_u2018_;
                        java.lang.String recoveredValue49 = ((com.spire.presentation.packages.sprszca)(recoveredValue47)).spr_u252C__u215B_((byte[])(recoveredValue48), (int)(2), (int)(8));
                        boolean recoveredValue50 = ((java.lang.String)(recoveredValue46)).equals((java.lang.Object)(recoveredValue49));
                        if ((recoveredValue50 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue43;
                        } else {
                           com.spire.presentation.packages.sprszca recoveredValue52 = com.spire.presentation.packages.sprszca.spr_u2542__u00A9_();
                           ((com.spire.presentation.packages.sprduga)(this)).spr_u00B6_ = recoveredValue52;
                           
                           break joinrecoveredValue43;
                        }
                     }
                     }
                     ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_ = 0;
                     return;
                  } else {
                     int recoveredValue54 = ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_;
                     int recoveredValue55 = (recoveredValue54 + 4);
                     ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_ = recoveredValue55;
                     int recoveredValue56 = this.spr_u2018__u2022__uFEFF__u2014_();
                     int recoveredValue57 = recoveredValue56;
                     if (recoveredValue56 != 118) {
                        if (recoveredValue57 != 101) {
                           ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_ = 0;
                           return;
                        } else {
                           java.lang.String recoveredValue58 = "*\t+\u000e-\u0004#";
                           java.lang.String recoveredValue59 = com.spire.presentation.packages.spridr.spr_u2156__u201C_((java.lang.String)(recoveredValue58));
                           int recoveredValue60 = ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_;
                           java.lang.String recoveredValue61 = this.spr_u257D__uFE3B__uFEFF__u2014_((int)(recoveredValue60), (int)(7));
                           boolean recoveredValue62 = ((java.lang.String)(recoveredValue59)).equals((java.lang.Object)(recoveredValue61));
                           if ((recoveredValue62 ? 1 : 0) == 0) {
                              ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_ = 0;
                              return;
                           } else {
                              int recoveredValue63 = ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_;
                              int recoveredValue64 = (recoveredValue63 + 7);
                              ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_ = recoveredValue64;
                              int recoveredValue65 = this.spr_u2018__u2022__uFEFF__u2014_();
                              int recoveredValue66 = recoveredValue65;
                              if (!(recoveredValue65 == 61)) {
                                 com.spire.presentation.packages.spryyga recoveredValue67 = com.spire.presentation.packages.sprduga.spr_u2020_;
                                 throw recoveredValue67;
                              }
                              int recoveredValue68 = this.spr_u2018__u2022__uFEFF__u2014_();
                              int recoveredValue69 = recoveredValue68;
                              int recoveredValue70 = recoveredValue68;
                              com.spire.presentation.packages.sprghha recoveredValue72 = new com.spire.presentation.packages.sprghha();
                              com.spire.presentation.packages.sprghha recoveredValue73 = recoveredValue72;
                              int recoveredValue74 = (int)(recoveredValue69);
                              com.spire.presentation.packages.sprduga recoveredValue75 = (com.spire.presentation.packages.sprduga)(this);
                              looprecoveredValue76: while (true) {
                                 int recoveredValue77 = recoveredValue75.spr_u2540__uFE3B__uFEFF__u2014_();
                                 int recoveredValue78 = recoveredValue77;
                                 if (recoveredValue77 != recoveredValue70) {
                                    if (!(recoveredValue78 >= 0)) {
                                       com.spire.presentation.packages.spryyga recoveredValue79 = com.spire.presentation.packages.sprduga.spr_u2020_;
                                       throw recoveredValue79;
                                    }
                                    char recoveredValue80 = (char)(recoveredValue78);
                                    com.spire.presentation.packages.sprghha recoveredValue81 = ((com.spire.presentation.packages.sprghha)(recoveredValue73)).spr_u257D__u2523_((char)(recoveredValue80));
                                    int recoveredValue82 = (int)(recoveredValue78);
                                    com.spire.presentation.packages.sprduga recoveredValue83 = (com.spire.presentation.packages.sprduga)(this);
                                    recoveredValue74 = recoveredValue82;
                                    recoveredValue75 = recoveredValue83;
                                    continue looprecoveredValue76;
                                 } else {
                                    java.lang.String recoveredValue84 = ((com.spire.presentation.packages.sprghha)(recoveredValue73)).toString();
                                    java.lang.String recoveredValue85 = recoveredValue84;
                                    boolean recoveredValue86 = com.spire.presentation.packages.sprazga.spr_u2019__u21A1__uFEFF__u2014_((java.lang.String)(recoveredValue84));
                                    if (!((recoveredValue86 ? 1 : 0) != 0)) {
                                       com.spire.presentation.packages.spryyga recoveredValue87 = com.spire.presentation.packages.sprduga.spr_u2020_;
                                       throw recoveredValue87;
                                    }
                                    com.spire.presentation.packages.sprszca recoveredValue88 = com.spire.presentation.packages.sprszca.spr_u3181__u252E_((java.lang.String)(recoveredValue85));
                                    ((com.spire.presentation.packages.sprduga)(this)).spr_u00B6_ = recoveredValue88;
                                    ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_ = 0;
                                    return;
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue89 = (int)(recoveredValue57);
                        looprecoveredValue90: while (true) {
                           if (recoveredValue89 < 0) {
                              int recoveredValue91 = this.spr_u2018__u2022__uFEFF__u2014_();
                              int recoveredValue92 = recoveredValue91;
                              if (recoveredValue92 != 101) {
                                 ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_ = 0;
                                 return;
                              } else {
                                 java.lang.String recoveredValue93 = "*\t+\u000e-\u0004#";
                                 java.lang.String recoveredValue94 = com.spire.presentation.packages.spridr.spr_u2156__u201C_((java.lang.String)(recoveredValue93));
                                 int recoveredValue95 = ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_;
                                 java.lang.String recoveredValue96 = this.spr_u257D__uFE3B__uFEFF__u2014_((int)(recoveredValue95), (int)(7));
                                 boolean recoveredValue97 = ((java.lang.String)(recoveredValue94)).equals((java.lang.Object)(recoveredValue96));
                                 if ((recoveredValue97 ? 1 : 0) == 0) {
                                    ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_ = 0;
                                    return;
                                 } else {
                                    int recoveredValue98 = ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_;
                                    int recoveredValue99 = (recoveredValue98 + 7);
                                    ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_ = recoveredValue99;
                                    int recoveredValue100 = this.spr_u2018__u2022__uFEFF__u2014_();
                                    int recoveredValue101 = recoveredValue100;
                                    if (!(recoveredValue100 == 61)) {
                                       com.spire.presentation.packages.spryyga recoveredValue102 = com.spire.presentation.packages.sprduga.spr_u2020_;
                                       throw recoveredValue102;
                                    }
                                    int recoveredValue103 = this.spr_u2018__u2022__uFEFF__u2014_();
                                    int recoveredValue104 = recoveredValue103;
                                    int recoveredValue105 = recoveredValue103;
                                    com.spire.presentation.packages.sprghha recoveredValue107 = new com.spire.presentation.packages.sprghha();
                                    com.spire.presentation.packages.sprghha recoveredValue108 = recoveredValue107;
                                    int recoveredValue109 = (int)(recoveredValue104);
                                    com.spire.presentation.packages.sprduga recoveredValue110 = (com.spire.presentation.packages.sprduga)(this);
                                    looprecoveredValue111: while (true) {
                                       int recoveredValue112 = recoveredValue110.spr_u2540__uFE3B__uFEFF__u2014_();
                                       int recoveredValue113 = recoveredValue112;
                                       if (recoveredValue112 != recoveredValue105) {
                                          if (!(recoveredValue113 >= 0)) {
                                             com.spire.presentation.packages.spryyga recoveredValue114 = com.spire.presentation.packages.sprduga.spr_u2020_;
                                             throw recoveredValue114;
                                          }
                                          char recoveredValue115 = (char)(recoveredValue113);
                                          com.spire.presentation.packages.sprghha recoveredValue116 = ((com.spire.presentation.packages.sprghha)(recoveredValue108)).spr_u257D__u2523_((char)(recoveredValue115));
                                          int recoveredValue117 = (int)(recoveredValue113);
                                          com.spire.presentation.packages.sprduga recoveredValue118 = (com.spire.presentation.packages.sprduga)(this);
                                          recoveredValue109 = recoveredValue117;
                                          recoveredValue110 = recoveredValue118;
                                          continue looprecoveredValue111;
                                       } else {
                                          java.lang.String recoveredValue119 = ((com.spire.presentation.packages.sprghha)(recoveredValue108)).toString();
                                          java.lang.String recoveredValue120 = recoveredValue119;
                                          boolean recoveredValue121 = com.spire.presentation.packages.sprazga.spr_u2019__u21A1__uFEFF__u2014_((java.lang.String)(recoveredValue119));
                                          if (!((recoveredValue121 ? 1 : 0) != 0)) {
                                             com.spire.presentation.packages.spryyga recoveredValue122 = com.spire.presentation.packages.sprduga.spr_u2020_;
                                             throw recoveredValue122;
                                          }
                                          com.spire.presentation.packages.sprszca recoveredValue123 = com.spire.presentation.packages.sprszca.spr_u3181__u252E_((java.lang.String)(recoveredValue120));
                                          ((com.spire.presentation.packages.sprduga)(this)).spr_u00B6_ = recoveredValue123;
                                          ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_ = 0;
                                          return;
                                       }
                                    }
                                 }
                              }
                           } else {
                              int recoveredValue124 = this.spr_u2540__uFE3B__uFEFF__u2014_();
                              int recoveredValue125 = recoveredValue124;
                              if (recoveredValue124 != 48) {
                                 int recoveredValue126 = (int)(recoveredValue125);
                                 recoveredValue89 = recoveredValue126;
                                 continue looprecoveredValue90;
                              } else {
                                 int recoveredValue127 = this.spr_u2540__uFE3B__uFEFF__u2014_();
                                 int recoveredValue128 = this.spr_u2018__u2022__uFEFF__u2014_();
                                 int recoveredValue129 = recoveredValue128;
                                 if (recoveredValue129 != 101) {
                                    ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_ = 0;
                                    return;
                                 } else {
                                    java.lang.String recoveredValue130 = "*\t+\u000e-\u0004#";
                                    java.lang.String recoveredValue131 = com.spire.presentation.packages.spridr.spr_u2156__u201C_((java.lang.String)(recoveredValue130));
                                    int recoveredValue132 = ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_;
                                    java.lang.String recoveredValue133 = this.spr_u257D__uFE3B__uFEFF__u2014_((int)(recoveredValue132), (int)(7));
                                    boolean recoveredValue134 = ((java.lang.String)(recoveredValue131)).equals((java.lang.Object)(recoveredValue133));
                                    if ((recoveredValue134 ? 1 : 0) == 0) {
                                       ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_ = 0;
                                       return;
                                    } else {
                                       int recoveredValue135 = ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_;
                                       int recoveredValue136 = (recoveredValue135 + 7);
                                       ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_ = recoveredValue136;
                                       int recoveredValue137 = this.spr_u2018__u2022__uFEFF__u2014_();
                                       int recoveredValue138 = recoveredValue137;
                                       if (!(recoveredValue137 == 61)) {
                                          com.spire.presentation.packages.spryyga recoveredValue139 = com.spire.presentation.packages.sprduga.spr_u2020_;
                                          throw recoveredValue139;
                                       }
                                       int recoveredValue140 = this.spr_u2018__u2022__uFEFF__u2014_();
                                       int recoveredValue141 = recoveredValue140;
                                       int recoveredValue142 = recoveredValue140;
                                       com.spire.presentation.packages.sprghha recoveredValue144 = new com.spire.presentation.packages.sprghha();
                                       com.spire.presentation.packages.sprghha recoveredValue145 = recoveredValue144;
                                       int recoveredValue146 = (int)(recoveredValue141);
                                       com.spire.presentation.packages.sprduga recoveredValue147 = (com.spire.presentation.packages.sprduga)(this);
                                       looprecoveredValue148: while (true) {
                                          int recoveredValue149 = recoveredValue147.spr_u2540__uFE3B__uFEFF__u2014_();
                                          int recoveredValue150 = recoveredValue149;
                                          if (recoveredValue149 != recoveredValue142) {
                                             if (!(recoveredValue150 >= 0)) {
                                                com.spire.presentation.packages.spryyga recoveredValue151 = com.spire.presentation.packages.sprduga.spr_u2020_;
                                                throw recoveredValue151;
                                             }
                                             char recoveredValue152 = (char)(recoveredValue150);
                                             com.spire.presentation.packages.sprghha recoveredValue153 = ((com.spire.presentation.packages.sprghha)(recoveredValue145)).spr_u257D__u2523_((char)(recoveredValue152));
                                             int recoveredValue154 = (int)(recoveredValue150);
                                             com.spire.presentation.packages.sprduga recoveredValue155 = (com.spire.presentation.packages.sprduga)(this);
                                             recoveredValue146 = recoveredValue154;
                                             recoveredValue147 = recoveredValue155;
                                             continue looprecoveredValue148;
                                          } else {
                                             java.lang.String recoveredValue156 = ((com.spire.presentation.packages.sprghha)(recoveredValue145)).toString();
                                             java.lang.String recoveredValue157 = recoveredValue156;
                                             boolean recoveredValue158 = com.spire.presentation.packages.sprazga.spr_u2019__u21A1__uFEFF__u2014_((java.lang.String)(recoveredValue156));
                                             if (!((recoveredValue158 ? 1 : 0) != 0)) {
                                                com.spire.presentation.packages.spryyga recoveredValue159 = com.spire.presentation.packages.sprduga.spr_u2020_;
                                                throw recoveredValue159;
                                             }
                                             com.spire.presentation.packages.sprszca recoveredValue160 = com.spire.presentation.packages.sprszca.spr_u3181__u252E_((java.lang.String)(recoveredValue157));
                                             ((com.spire.presentation.packages.sprduga)(this)).spr_u00B6_ = recoveredValue160;
                                             ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_ = 0;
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
            } else {
               int recoveredValue161 = this.spr_u2540__uFE3B__uFEFF__u2014_();
               joinrecoveredValue162: {
         if (recoveredValue161 != 0) {
                  com.spire.presentation.packages.sprszca recoveredValue163 = com.spire.presentation.packages.sprszca.spr_u2542__u00A9_();
                  ((com.spire.presentation.packages.sprduga)(this)).spr_u00B6_ = recoveredValue163;
                  
                  break joinrecoveredValue162;
               } else {
                  com.spire.presentation.packages.sprszca recoveredValue165 = com.spire.presentation.packages.sprszca.spr_u2031__u215C_();
                  ((com.spire.presentation.packages.sprduga)(this)).spr_u00B6_ = recoveredValue165;
                  
                  break joinrecoveredValue162;
               }
               }
               ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_ = 0;
               return;
            }
            }
            case 239: {
            int recoveredValue167 = this.spr_u2540__uFE3B__uFEFF__u2014_();
            int recoveredValue168 = recoveredValue167;
            if (recoveredValue167 != 187) {
               byte[] recoveredValue169 = ((com.spire.presentation.packages.sprduga)(this)).spr_u2018_;
               int recoveredValue170 = ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_;
               int recoveredValue171 = (recoveredValue170 - 1);
               ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_ = recoveredValue171;
               recoveredValue169[recoveredValue171] = (byte)(-17);
               return;
            } else {
               int recoveredValue172 = this.spr_u2540__uFE3B__uFEFF__u2014_();
               int recoveredValue173 = recoveredValue172;
               if (!(recoveredValue172 == 191)) {
                  ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_ = 0;
                  return;
               }
               return;
            }
            }
            case 254: {
            int recoveredValue174 = this.spr_u2540__uFE3B__uFEFF__u2014_();
            int recoveredValue175 = recoveredValue174;
            if (!(recoveredValue174 != 255)) {
               com.spire.presentation.packages.sprszca recoveredValue176 = com.spire.presentation.packages.sprszca.spr_u233B__u215C_();
               ((com.spire.presentation.packages.sprduga)(this)).spr_u00B6_ = recoveredValue176;
               return;
            }
            ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_ = 0;
            return;
            }
            case 255: {
            int recoveredValue177 = this.spr_u2540__uFE3B__uFEFF__u2014_();
            int recoveredValue178 = recoveredValue177;
            if (!(recoveredValue177 != 254)) {
               com.spire.presentation.packages.sprszca recoveredValue179 = com.spire.presentation.packages.sprszca.spr_u2542__u00A9_();
               ((com.spire.presentation.packages.sprduga)(this)).spr_u00B6_ = recoveredValue179;
               return;
            }
            ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_ = 0;
            return;
            }
            default: {
            joinrecoveredValue180: {
      if (recoveredValue9 != 0) {
               
               break joinrecoveredValue180;
            } else {
               com.spire.presentation.packages.sprszca recoveredValue182 = com.spire.presentation.packages.sprduga.spr_u2026_;
               ((com.spire.presentation.packages.sprduga)(this)).spr_u00B6_ = recoveredValue182;
               
               break joinrecoveredValue180;
            }
            }
            ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_ = 0;
            return;
            }
         }
      }
   }

   private int spr_u2018__u2022__uFEFF__u2014_() {
      looprecoveredValue0: while (true) {
         int recoveredValue1 = this.spr_u2540__uFE3B__uFEFF__u2014_();
         int recoveredValue2 = recoveredValue1;
         char recoveredValue3 = (char)(recoveredValue1);
         switch (recoveredValue3) {
            case 9: case 10: case 13: case 32: {
            continue looprecoveredValue0;
            }
            default: {
            return (int)(recoveredValue2);
            }
         }
      }
   }

   private int spr_u2540__uFE3B__uFEFF__u2014_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprduga)(this)).spr_u201D_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_;
      if (!(recoveredValue0 <= recoveredValue1)) {
         byte[] recoveredValue2 = ((com.spire.presentation.packages.sprduga)(this)).spr_u2018_;
         int recoveredValue3 = ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_;
         int recoveredValue4 = (recoveredValue3 + 1);
         ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_ = recoveredValue4;
         byte recoveredValue5 = recoveredValue2[recoveredValue3];
         int recoveredValue6 = (recoveredValue5 & 255);
         return (int)(recoveredValue6);
      }
      byte[] recoveredValue7 = ((com.spire.presentation.packages.sprduga)(this)).spr_u2018_;
      int recoveredValue8 = recoveredValue7.length;
      int recoveredValue9 = (recoveredValue8 * 2);
      byte[] recoveredValue10 = new byte[recoveredValue9];
      byte[] recoveredValue11 = recoveredValue10;
      byte[] recoveredValue12 = ((com.spire.presentation.packages.sprduga)(this)).spr_u2018_;
      com.spire.presentation.packages.sprvvja recoveredValue13 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue12));
      com.spire.presentation.packages.sprvvja recoveredValue14 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue11));
      int recoveredValue15 = ((com.spire.presentation.packages.sprduga)(this)).spr_u201D_;
      com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue13), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue14), (int)(0), (int)(recoveredValue15));
      com.spire.presentation.packages.spreen recoveredValue16 = ((com.spire.presentation.packages.sprduga)(this)).spr_u201C_;
      int recoveredValue17 = ((com.spire.presentation.packages.sprduga)(this)).spr_u201D_;
      byte[] recoveredValue18 = ((com.spire.presentation.packages.sprduga)(this)).spr_u2018_;
      int recoveredValue19 = recoveredValue18.length;
      int recoveredValue20 = ((com.spire.presentation.packages.spreen)(recoveredValue16)).spr_u2586__u00AC_((byte[])(recoveredValue11), (int)(recoveredValue17), (int)(recoveredValue19));
      int recoveredValue21 = recoveredValue20;
      if (recoveredValue20 == -1) {
         return (int)(-1);
      } else {
         if (!(recoveredValue21 != 0)) {
            return (int)(-1);
         }
         int recoveredValue22 = ((com.spire.presentation.packages.sprduga)(this)).spr_u201D_;
         int recoveredValue23 = (recoveredValue22 + recoveredValue21);
         ((com.spire.presentation.packages.sprduga)(this)).spr_u201D_ = recoveredValue23;
         ((com.spire.presentation.packages.sprduga)(this)).spr_u2018_ = recoveredValue11;
         byte[] recoveredValue24 = ((com.spire.presentation.packages.sprduga)(this)).spr_u2018_;
         int recoveredValue25 = ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_;
         int recoveredValue26 = (recoveredValue25 + 1);
         ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_ = recoveredValue26;
         byte recoveredValue27 = recoveredValue24[recoveredValue25];
         int recoveredValue28 = (recoveredValue27 & 255);
         return (int)(recoveredValue28);
      }
   }

   private java.lang.String spr_u257D__uFE3B__uFEFF__u2014_(int arg0, int arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_;
      int recoveredValue1 = recoveredValue0;
      looprecoveredValue2: while (true) {
         int recoveredValue3 = ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_;
         int recoveredValue4 = (arg0 + arg1);
         if (recoveredValue3 >= recoveredValue4) {
            ((com.spire.presentation.packages.sprduga)(this)).spr_u2031_ = recoveredValue1;
            com.spire.presentation.packages.sprszca recoveredValue5 = com.spire.presentation.packages.sprszca.spr_u2536__u215B_();
            byte[] recoveredValue6 = ((com.spire.presentation.packages.sprduga)(this)).spr_u2018_;
            java.lang.String recoveredValue7 = ((com.spire.presentation.packages.sprszca)(recoveredValue5)).spr_u252C__u215B_((byte[])(recoveredValue6), (int)(arg0), (int)(arg1));
            return (java.lang.String)(recoveredValue7);
         } else {
            int recoveredValue8 = this.spr_u2540__uFE3B__uFEFF__u2014_();
            if (recoveredValue8 >= 0) {
               continue looprecoveredValue2;
            } else {
               return (java.lang.String)(null);
            }
         }
      }
   }
}
