package com.spire.presentation.packages;

public class sprgeda extends sprlwca {
   private int spr_u2020_;
   private boolean spr_u2026_;
   private int spr_u203C_ = 0;
   private byte[] spr_u201D_;
   private byte[] spr_u2031_;

   public sprgeda(sprukha sprukha) {
      super(sprukha);
      this.spr_u2020_ = -1;
      this.spr_u2026_ = false;
      this.spr_u2515__u215C_/* $VF was: spr┕⅜ */();
   }

   @Override
   public void spr_u25CF__u215B_/* $VF was: spr●⅛ */(sprycda sprycda) {
      byte b0 = sprycda.spr_u2026_[sprycda.spr_u2018_++];
      if (this.spr_u2020_ >= 0) {
         this.spr_u2540__u215C_/* $VF was: spr╀⅜ */(sprycda, b0);
      } else if (b0 == 43) {
         this.spr_u2020_ = 0;
         this.spr_u2026_ = true;
      } else if ((b0 & 255) < 127) {
         sprycda.spr_u2527__u215B_/* $VF was: spr┧⅛ */((char)b0);
      } else {
         byte[] abyte = new byte[1];
         boolean flag = true;
         abyte[0] = b0;
         this.spr_u2517__u215C_/* $VF was: spr┗⅜ */(sprycda, abyte, sprycda.spr_u2018_ - 1);
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      super.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_ = 0;
      this.spr_u2020_ = -1;
      this.spr_u2026_ = false;
   }

   @Override
   public int spr_u2503__u2018_/* $VF was: spr┃‘ */(int i) {
      return i == 0 ? 1 : i;
   }

   private void spr_u2540__u215C_(com.spire.presentation.packages.sprycda arg0, byte arg1) {
      int recoveredValue0 = (arg1 & 255);
      if (recoveredValue0 >= 128) {
         ((com.spire.presentation.packages.sprgeda)(this)).spr_u2020_ = -1;
         int recoveredValue1 = (arg1 & 255);
         if (recoveredValue1 == 45) {
            boolean recoveredValue2 = ((com.spire.presentation.packages.sprgeda)(this)).spr_u2026_;
            if ((recoveredValue2 ? 1 : 0) == 0) {
               return;
            } else {
               this.spr_u2516__u215B_((com.spire.presentation.packages.sprycda)(arg0), (int)(43));
               return;
            }
         } else {
            byte[] recoveredValue3 = new byte[1];
            recoveredValue3[0] = arg1;
            int recoveredValue4 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
            int recoveredValue5 = (recoveredValue4 - 1);
            ((com.spire.presentation.packages.sprgeda)(this)).spr_u2517__u215C_((com.spire.presentation.packages.sprycda)(arg0), (byte[])(recoveredValue3), (int)(recoveredValue5));
            return;
         }
      } else {
         byte[] recoveredValue6 = ((com.spire.presentation.packages.sprgeda)(this)).spr_u201D_;
         int recoveredValue7 = (arg1 & 255);
         byte recoveredValue8 = recoveredValue6[recoveredValue7];
         if (recoveredValue8 < 0) {
            ((com.spire.presentation.packages.sprgeda)(this)).spr_u2020_ = -1;
            int recoveredValue9 = (arg1 & 255);
            if (recoveredValue9 == 45) {
               boolean recoveredValue10 = ((com.spire.presentation.packages.sprgeda)(this)).spr_u2026_;
               if ((recoveredValue10 ? 1 : 0) == 0) {
                  return;
               } else {
                  this.spr_u2516__u215B_((com.spire.presentation.packages.sprycda)(arg0), (int)(43));
                  return;
               }
            } else {
               byte[] recoveredValue11 = new byte[1];
               recoveredValue11[0] = arg1;
               int recoveredValue12 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
               int recoveredValue13 = (recoveredValue12 - 1);
               ((com.spire.presentation.packages.sprgeda)(this)).spr_u2517__u215C_((com.spire.presentation.packages.sprycda)(arg0), (byte[])(recoveredValue11), (int)(recoveredValue13));
               return;
            }
         } else {
            ((com.spire.presentation.packages.sprgeda)(this)).spr_u2026_ = ((0 & 1) != 0);
            int recoveredValue14 = ((com.spire.presentation.packages.sprgeda)(this)).spr_u203C_;
            int recoveredValue15 = (recoveredValue14 << 6);
            byte[] recoveredValue16 = ((com.spire.presentation.packages.sprgeda)(this)).spr_u201D_;
            byte recoveredValue17 = recoveredValue16[arg1];
            int recoveredValue18 = (recoveredValue15 | recoveredValue17);
            ((com.spire.presentation.packages.sprgeda)(this)).spr_u203C_ = recoveredValue18;
            int recoveredValue19 = ((com.spire.presentation.packages.sprgeda)(this)).spr_u2020_;
            int recoveredValue20 = (recoveredValue19 + 6);
            ((com.spire.presentation.packages.sprgeda)(this)).spr_u2020_ = recoveredValue20;
            int recoveredValue21 = ((com.spire.presentation.packages.sprgeda)(this)).spr_u2020_;
            if (recoveredValue21 < 16) {
               return;
            } else {
               int recoveredValue22 = ((com.spire.presentation.packages.sprgeda)(this)).spr_u203C_;
               int recoveredValue23 = ((com.spire.presentation.packages.sprgeda)(this)).spr_u2020_;
               int recoveredValue24 = (recoveredValue23 - 16);
               int recoveredValue25 = (recoveredValue22 >> recoveredValue24);
               int recoveredValue26 = (recoveredValue25 & 65535);
               this.spr_u2516__u215B_((com.spire.presentation.packages.sprycda)(arg0), (int)(recoveredValue26));
               int recoveredValue27 = ((com.spire.presentation.packages.sprgeda)(this)).spr_u2020_;
               int recoveredValue28 = (recoveredValue27 - 16);
               ((com.spire.presentation.packages.sprgeda)(this)).spr_u2020_ = recoveredValue28;
               return;
            }
         }
      }
   }

   private void spr_u2516__u215B_(com.spire.presentation.packages.sprycda arg0, int arg1) {
      if (arg1 < 0) {
         return;
      } else {
         char recoveredValue0 = (char)(arg1);
         ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2527__u215B_((char)(recoveredValue0));
         return;
      }
   }

   private void spr_u2515__u215C_() {
      byte[] recoveredValue0 = new byte[64];
      ((com.spire.presentation.packages.sprgeda)(this)).spr_u2031_ = recoveredValue0;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue1);
      int recoveredValue3 = (int)(0);
      looprecoveredValue4: while (true) {
         if (recoveredValue3 >= 64) {
            byte[] recoveredValue5 = new byte[128];
            ((com.spire.presentation.packages.sprgeda)(this)).spr_u201D_ = recoveredValue5;
            int recoveredValue6 = 0;
            int recoveredValue7 = (int)(recoveredValue6);
            int recoveredValue8 = (int)(0);
            looprecoveredValue9: while (true) {
               if (recoveredValue8 >= 128) {
                  int recoveredValue10 = 0;
                  int recoveredValue11 = (int)(recoveredValue10);
                  int recoveredValue12 = (int)(0);
                  looprecoveredValue13: while (true) {
                     if (recoveredValue12 >= 64) {
                        return;
                     } else {
                        byte[] recoveredValue14 = ((com.spire.presentation.packages.sprgeda)(this)).spr_u201D_;
                        byte[] recoveredValue15 = ((com.spire.presentation.packages.sprgeda)(this)).spr_u2031_;
                        byte recoveredValue16 = recoveredValue15[recoveredValue11];
                        byte recoveredValue17 = (byte)(recoveredValue11);
                        int recoveredValue18 = recoveredValue11 + (1);
                        recoveredValue14[recoveredValue16] = recoveredValue17;
                        int recoveredValue19 = (int)(recoveredValue18);
                        int recoveredValue20 = (int)(recoveredValue18);
                        recoveredValue11 = recoveredValue19;
                        recoveredValue12 = recoveredValue20;
                        continue looprecoveredValue13;
                     }
                  }
               } else {
                  byte[] recoveredValue21 = ((com.spire.presentation.packages.sprgeda)(this)).spr_u201D_;
                  int recoveredValue22 = recoveredValue7 + (1);
                  recoveredValue21[recoveredValue7] = (byte)(-1);
                  int recoveredValue23 = (int)(recoveredValue22);
                  int recoveredValue24 = (int)(recoveredValue22);
                  recoveredValue7 = recoveredValue23;
                  recoveredValue8 = recoveredValue24;
                  continue looprecoveredValue9;
               }
            }
         } else {
            byte[] recoveredValue25 = ((com.spire.presentation.packages.sprgeda)(this)).spr_u2031_;
            java.lang.String recoveredValue26 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";
            char recoveredValue27 = ((java.lang.String)(recoveredValue26)).charAt((int)(recoveredValue2));
            byte recoveredValue28 = (byte)(recoveredValue27);
            int recoveredValue29 = recoveredValue2 + (1);
            recoveredValue25[recoveredValue2] = recoveredValue28;
            int recoveredValue30 = (int)(recoveredValue29);
            int recoveredValue31 = (int)(recoveredValue29);
            recoveredValue2 = recoveredValue30;
            recoveredValue3 = recoveredValue31;
            continue looprecoveredValue4;
         }
      }
   }
}
