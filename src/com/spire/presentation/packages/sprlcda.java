package com.spire.presentation.packages;

public class sprlcda extends sprlwca {
   public sprlcda(sprukha sprukha) {
      super(sprukha);
   }

   @Override
   public int spr_u2503__u2018_/* $VF was: spr┃‘ */(int i) {
      if (i < 0) {
         throw new sprawja(sprxyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("RZDFsLEMD"), sprnuc.spr_u2156__u201C_/* $VF was: spr⅖“ */("zyZ;ZsSw@\u007fBs\u0014xA{VsF6FsEc]dQr\u001a"));
      } else {
         return i + 1;
      }
   }

   @Override
   public void spr_u25CF__u215B_/* $VF was: spr●⅛ */(sprycda sprycda) {
      byte b0;
      if ((b0 = sprycda.spr_u2026_[sprycda.spr_u2018_++]) >= 0) {
         sprycda.spr_u2031_[sprycda.spr_u2020_++] = (char)b0;
      } else if (b0 >> 5 == -2 && (b0 & 30) != 0) {
         this.spr_u2553__u215B_/* $VF was: spr╓⅛ */(sprycda, b0);
      } else if (b0 >> 4 == -2) {
         this.spr_u2505__u215B_/* $VF was: spr┅⅛ */(sprycda, b0);
      } else if (b0 >> 3 == -2 && (b0 & 15) <= 4) {
         this.spr_u233E__u215C_/* $VF was: spr⌾⅜ */(sprycda, b0);
      } else {
         this.spr_u2541__u215C_/* $VF was: spr╁⅜ */(sprycda, 1);
      }
   }

   private void spr_u233E__u215C_(com.spire.presentation.packages.sprycda arg0, int arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u203C_;
      int recoveredValue2 = (recoveredValue1 - 1);
      if (recoveredValue0 > recoveredValue2) {
         int recoveredValue3 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
         int recoveredValue4 = (recoveredValue3 - 1);
         ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_ = recoveredValue4;
         ((com.spire.presentation.packages.sprlcda)(this)).spr_u244A__u215B_((com.spire.presentation.packages.sprycda)(arg0));
         return;
      } else {
         byte[] recoveredValue5 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2026_;
         int recoveredValue6 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
         byte recoveredValue7 = recoveredValue5[recoveredValue6];
         byte recoveredValue8 = recoveredValue7;
         int recoveredValue9 = (recoveredValue7 & 192);
         if (recoveredValue9 == 128) {
            int recoveredValue10 = (arg1 << 6);
            int recoveredValue11 = (recoveredValue8 & 63);
            int recoveredValue12 = (recoveredValue10 | recoveredValue11);
            int recoveredValue13 = recoveredValue12;
            int recoveredValue14 = (recoveredValue12 & 496);
            int recoveredValue15 = recoveredValue14;
            if (recoveredValue14 < 16) {
               int recoveredValue16 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
               int recoveredValue17 = (recoveredValue16 + 1);
               ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_ = recoveredValue17;
               ((com.spire.presentation.packages.sprlcda)(this)).spr_u2541__u215C_((com.spire.presentation.packages.sprycda)(arg0), (int)(2));
               return;
            } else {
               if (recoveredValue15 <= 256) {
                  int recoveredValue18 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
                  int recoveredValue19 = (recoveredValue18 + 1);
                  ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_ = recoveredValue19;
                  int recoveredValue20 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
                  int recoveredValue21 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u203C_;
                  int recoveredValue22 = (recoveredValue21 - 1);
                  if (recoveredValue20 > recoveredValue22) {
                     int recoveredValue23 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
                     int recoveredValue24 = (recoveredValue23 - 2);
                     ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_ = recoveredValue24;
                     ((com.spire.presentation.packages.sprlcda)(this)).spr_u244A__u215B_((com.spire.presentation.packages.sprycda)(arg0));
                     return;
                  } else {
                     byte[] recoveredValue25 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2026_;
                     int recoveredValue26 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
                     byte recoveredValue27 = recoveredValue25[recoveredValue26];
                     byte recoveredValue28 = recoveredValue27;
                     int recoveredValue29 = (recoveredValue27 & 192);
                     if (recoveredValue29 == 128) {
                        int recoveredValue30 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
                        int recoveredValue31 = (recoveredValue30 + 1);
                        ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_ = recoveredValue31;
                        int recoveredValue32 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
                        int recoveredValue33 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u203C_;
                        int recoveredValue34 = (recoveredValue33 - 1);
                        if (recoveredValue32 > recoveredValue34) {
                           int recoveredValue35 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
                           int recoveredValue36 = (recoveredValue35 - 3);
                           ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_ = recoveredValue36;
                           ((com.spire.presentation.packages.sprlcda)(this)).spr_u244A__u215B_((com.spire.presentation.packages.sprycda)(arg0));
                           return;
                        } else {
                           byte[] recoveredValue37 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2026_;
                           int recoveredValue38 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
                           byte recoveredValue39 = recoveredValue37[recoveredValue38];
                           byte recoveredValue40 = recoveredValue39;
                           int recoveredValue41 = (recoveredValue39 & 192);
                           if (recoveredValue41 == 128) {
                              int recoveredValue42 = (arg1 << 18);
                              int recoveredValue43 = (recoveredValue8 << 12);
                              int recoveredValue44 = (recoveredValue42 ^ recoveredValue43);
                              int recoveredValue45 = (recoveredValue28 << 6);
                              int recoveredValue46 = (recoveredValue44 ^ recoveredValue45);
                              int recoveredValue47 = (recoveredValue40 ^ 3678080);
                              int recoveredValue48 = (recoveredValue46 ^ recoveredValue47);
                              int recoveredValue49 = recoveredValue48;
                              char recoveredValue50 = com.spire.presentation.packages.sprlcda.spr_u2551__u215C_((int)(recoveredValue49));
                              ((com.spire.presentation.packages.sprlcda)(this)).spr_u2584__u215B_((com.spire.presentation.packages.sprycda)(arg0), (char)(recoveredValue50));
                              char recoveredValue51 = com.spire.presentation.packages.sprlcda.spr_u2522__u215C_((int)(recoveredValue49));
                              ((com.spire.presentation.packages.sprlcda)(this)).spr_u2584__u215B_((com.spire.presentation.packages.sprycda)(arg0), (char)(recoveredValue51));
                              int recoveredValue52 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
                              int recoveredValue53 = (recoveredValue52 + 1);
                              ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_ = recoveredValue53;
                              return;
                           } else {
                              ((com.spire.presentation.packages.sprlcda)(this)).spr_u2541__u215C_((com.spire.presentation.packages.sprycda)(arg0), (int)(3));
                              return;
                           }
                        }
                     } else {
                        ((com.spire.presentation.packages.sprlcda)(this)).spr_u2541__u215C_((com.spire.presentation.packages.sprycda)(arg0), (int)(2));
                        return;
                     }
                  }
               } else {
                  int recoveredValue54 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
                  int recoveredValue55 = (recoveredValue54 + 1);
                  ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_ = recoveredValue55;
                  ((com.spire.presentation.packages.sprlcda)(this)).spr_u2541__u215C_((com.spire.presentation.packages.sprycda)(arg0), (int)(2));
                  return;
               }
            }
         } else {
            ((com.spire.presentation.packages.sprlcda)(this)).spr_u2541__u215C_((com.spire.presentation.packages.sprycda)(arg0), (int)(1));
            return;
         }
      }
   }

   private void spr_u2505__u215B_(com.spire.presentation.packages.sprycda arg0, int arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u203C_;
      int recoveredValue2 = (recoveredValue1 - 1);
      if (recoveredValue0 > recoveredValue2) {
         int recoveredValue3 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
         int recoveredValue4 = (recoveredValue3 - 1);
         ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_ = recoveredValue4;
         ((com.spire.presentation.packages.sprlcda)(this)).spr_u244A__u215B_((com.spire.presentation.packages.sprycda)(arg0));
         return;
      } else {
         byte[] recoveredValue5 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2026_;
         int recoveredValue6 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
         byte recoveredValue7 = recoveredValue5[recoveredValue6];
         byte recoveredValue8 = recoveredValue7;
         int recoveredValue9 = (recoveredValue7 & 192);
         if (recoveredValue9 == 128) {
            if (arg1 != -32) {
               int recoveredValue10 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
               int recoveredValue11 = (recoveredValue10 + 1);
               ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_ = recoveredValue11;
               int recoveredValue12 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
               int recoveredValue13 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u203C_;
               int recoveredValue14 = (recoveredValue13 - 1);
               if (recoveredValue12 > recoveredValue14) {
                  int recoveredValue15 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
                  int recoveredValue16 = (recoveredValue15 - 2);
                  ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_ = recoveredValue16;
                  ((com.spire.presentation.packages.sprlcda)(this)).spr_u244A__u215B_((com.spire.presentation.packages.sprycda)(arg0));
                  return;
               } else {
                  byte[] recoveredValue17 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2026_;
                  int recoveredValue18 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
                  byte recoveredValue19 = recoveredValue17[recoveredValue18];
                  byte recoveredValue20 = recoveredValue19;
                  int recoveredValue21 = (recoveredValue19 & 192);
                  if (recoveredValue21 == 128) {
                     int recoveredValue22 = (arg1 << 12);
                     int recoveredValue23 = (recoveredValue8 << 6);
                     int recoveredValue24 = (recoveredValue22 ^ recoveredValue23);
                     int recoveredValue25 = (recoveredValue20 ^ -123008);
                     int recoveredValue26 = (recoveredValue24 ^ recoveredValue25);
                     char recoveredValue27 = (char)(recoveredValue26);
                     char recoveredValue28 = recoveredValue27;
                     boolean recoveredValue29 = ((com.spire.presentation.packages.sprlcda)(this)).spr_u2109__u252A_((char)(recoveredValue28));
                     if ((recoveredValue29 ? 1 : 0) == 0) {
                        ((com.spire.presentation.packages.sprlcda)(this)).spr_u2584__u215B_((com.spire.presentation.packages.sprycda)(arg0), (char)(recoveredValue28));
                        int recoveredValue30 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
                        int recoveredValue31 = (recoveredValue30 + 1);
                        ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_ = recoveredValue31;
                        return;
                     } else {
                        ((com.spire.presentation.packages.sprlcda)(this)).spr_u2541__u215C_((com.spire.presentation.packages.sprycda)(arg0), (int)(2));
                        return;
                     }
                  } else {
                     ((com.spire.presentation.packages.sprlcda)(this)).spr_u2541__u215C_((com.spire.presentation.packages.sprycda)(arg0), (int)(2));
                     return;
                  }
               }
            } else {
               int recoveredValue32 = (recoveredValue8 & 224);
               if (recoveredValue32 != 128) {
                  int recoveredValue33 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
                  int recoveredValue34 = (recoveredValue33 + 1);
                  ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_ = recoveredValue34;
                  int recoveredValue35 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
                  int recoveredValue36 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u203C_;
                  int recoveredValue37 = (recoveredValue36 - 1);
                  if (recoveredValue35 > recoveredValue37) {
                     int recoveredValue38 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
                     int recoveredValue39 = (recoveredValue38 - 2);
                     ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_ = recoveredValue39;
                     ((com.spire.presentation.packages.sprlcda)(this)).spr_u244A__u215B_((com.spire.presentation.packages.sprycda)(arg0));
                     return;
                  } else {
                     byte[] recoveredValue40 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2026_;
                     int recoveredValue41 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
                     byte recoveredValue42 = recoveredValue40[recoveredValue41];
                     byte recoveredValue43 = recoveredValue42;
                     int recoveredValue44 = (recoveredValue42 & 192);
                     if (recoveredValue44 == 128) {
                        int recoveredValue45 = (arg1 << 12);
                        int recoveredValue46 = (recoveredValue8 << 6);
                        int recoveredValue47 = (recoveredValue45 ^ recoveredValue46);
                        int recoveredValue48 = (recoveredValue43 ^ -123008);
                        int recoveredValue49 = (recoveredValue47 ^ recoveredValue48);
                        char recoveredValue50 = (char)(recoveredValue49);
                        char recoveredValue51 = recoveredValue50;
                        boolean recoveredValue52 = ((com.spire.presentation.packages.sprlcda)(this)).spr_u2109__u252A_((char)(recoveredValue51));
                        if ((recoveredValue52 ? 1 : 0) == 0) {
                           ((com.spire.presentation.packages.sprlcda)(this)).spr_u2584__u215B_((com.spire.presentation.packages.sprycda)(arg0), (char)(recoveredValue51));
                           int recoveredValue53 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
                           int recoveredValue54 = (recoveredValue53 + 1);
                           ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_ = recoveredValue54;
                           return;
                        } else {
                           ((com.spire.presentation.packages.sprlcda)(this)).spr_u2541__u215C_((com.spire.presentation.packages.sprycda)(arg0), (int)(2));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.packages.sprlcda)(this)).spr_u2541__u215C_((com.spire.presentation.packages.sprycda)(arg0), (int)(2));
                        return;
                     }
                  }
               } else {
                  int recoveredValue55 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
                  int recoveredValue56 = (recoveredValue55 + 1);
                  ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_ = recoveredValue56;
                  ((com.spire.presentation.packages.sprlcda)(this)).spr_u2541__u215C_((com.spire.presentation.packages.sprycda)(arg0), (int)(2));
                  return;
               }
            }
         } else {
            ((com.spire.presentation.packages.sprlcda)(this)).spr_u2541__u215C_((com.spire.presentation.packages.sprycda)(arg0), (int)(1));
            return;
         }
      }
   }

   private void spr_u2553__u215B_(com.spire.presentation.packages.sprycda arg0, int arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u203C_;
      int recoveredValue2 = (recoveredValue1 - 1);
      if (recoveredValue0 > recoveredValue2) {
         int recoveredValue3 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
         int recoveredValue4 = (recoveredValue3 - 1);
         ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_ = recoveredValue4;
         ((com.spire.presentation.packages.sprlcda)(this)).spr_u244A__u215B_((com.spire.presentation.packages.sprycda)(arg0));
         return;
      } else {
         byte[] recoveredValue5 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2026_;
         int recoveredValue6 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
         byte recoveredValue7 = recoveredValue5[recoveredValue6];
         byte recoveredValue8 = recoveredValue7;
         int recoveredValue9 = (recoveredValue7 & 192);
         if (recoveredValue9 == 128) {
            int recoveredValue10 = (arg1 << 6);
            int recoveredValue11 = (recoveredValue10 ^ recoveredValue8);
            int recoveredValue12 = (recoveredValue11 ^ 3968);
            char recoveredValue13 = (char)(recoveredValue12);
            char recoveredValue14 = recoveredValue13;
            ((com.spire.presentation.packages.sprlcda)(this)).spr_u2584__u215B_((com.spire.presentation.packages.sprycda)(arg0), (char)(recoveredValue14));
            int recoveredValue15 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
            int recoveredValue16 = (recoveredValue15 + 1);
            ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_ = recoveredValue16;
            return;
         } else {
            ((com.spire.presentation.packages.sprlcda)(this)).spr_u2541__u215C_((com.spire.presentation.packages.sprycda)(arg0), (int)(1));
            return;
         }
      }
   }
}
