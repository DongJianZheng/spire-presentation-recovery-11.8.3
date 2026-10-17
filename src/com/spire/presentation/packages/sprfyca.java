package com.spire.presentation.packages;

public class sprfyca extends sprnbda {
   private boolean spr_u00A9_;
   private final int spr_u2019_;
   private static final String spr_u00B6_ = "!\"#$%&*;<=>@[]^_`{|}";
   private byte[] spr_u201C_;
   public static final String spr_u2018_ = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";
   private boolean[] spr_u2020_;
   private static final String spr_u2026_ = "\t\n\r '(),-./0123456789:?ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
   private final int spr_u203C_ = -1;
   public int spr_u201D_;
   public int spr_u2031_;

   @Override
   public void spr_u2109__u2159_(com.spire.presentation.packages.sprtuca arg0) {
      this.spr_u232B__u215C_((com.spire.presentation.packages.sprtuca)(arg0));
      return;
   }

   @Override
   public void spr_u215B__u215A_(com.spire.presentation.packages.sprtuca arg0) {
      char[] recoveredValue0 = ((com.spire.presentation.packages.sprtuca)(arg0)).spr_u2018_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprtuca)(arg0)).spr_u2020_;
      int recoveredValue2 = (recoveredValue1 + 1);
      ((com.spire.presentation.packages.sprtuca)(arg0)).spr_u2020_ = recoveredValue2;
      char recoveredValue3 = recoveredValue0[recoveredValue1];
      char recoveredValue4 = recoveredValue3;
      boolean recoveredValue5 = this.spr_u2504__u215B_((char)(recoveredValue4));
      if ((recoveredValue5 ? 1 : 0) == 0) {
         this.spr_u2510__u215B_((com.spire.presentation.packages.sprtuca)(arg0), (char)(recoveredValue4));
         return;
      } else {
         this.spr_u233C__u215C_((com.spire.presentation.packages.sprtuca)(arg0), (char)(recoveredValue4));
         return;
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_ = 0;
      this.spr_u201D_ = -1;
   }

   @Override
   public int spr_u21A1__u215B_/* $VF was: spr↡⅛ */(int i) {
      if (i < 0) {
         throw new sprawja(
            sprkop.spr_u2156__u201C_/* $VF was: spr⅖“ */("O:M o=Y<X"),
            sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */(">p\u001e2\u001ez\u0017~\u0004v\u0006zPq\u0005r\u0012z\u0002?\u0002z\u0001j\u0019m\u0015{^")
         );
      } else {
         return i * 3 + 2;
      }
   }

   @Override
   public int spr_u251D__u2018_/* $VF was: spr┝‘ */(char[] achar, int i, int j, boolean k) {
      byte[] abyte1 = new byte[this.spr_u21A1__u215B_/* $VF was: spr↡⅛ */(j)];
      boolean flag = true;
      byte[] abyte = abyte1;
      return this.spr_u2243__u2019_/* $VF was: spr≃’ */(achar, i, j, abyte, 0, (boolean)k);
   }

   public sprfyca(boolean i, sprwko sprwko) {
      super(sprwko);
      this.spr_u2019_ = 0;
      this.spr_u2031_ = 0;
      this.spr_u201D_ = -1;
      this.spr_u00A9_ = (boolean)i;
      this.spr_u2515__u215C_/* $VF was: spr┕⅜ */();
   }

   private void spr_u233C__u215C_(com.spire.presentation.packages.sprtuca arg0, char arg1) {
      int recoveredValue0 = this.spr_u201D_;
      if (recoveredValue0 < 0) {
         byte recoveredValue1 = (byte)(arg1);
         ((com.spire.presentation.packages.sprtuca)(arg0)).spr_u25A0__u215B_((byte)(recoveredValue1));
         return;
      } else {
         this.spr_u2519__u215C_((com.spire.presentation.packages.sprtuca)(arg0));
         byte recoveredValue2 = (byte)(arg1);
         ((com.spire.presentation.packages.sprtuca)(arg0)).spr_u25A0__u215B_((byte)(recoveredValue2));
         return;
      }
   }

   private boolean spr_u2504__u215B_(char arg0) {
      if (arg0 >= 128) {
         return ((0 & 1) != 0);
      } else {
         boolean[] recoveredValue0 = this.spr_u2020_;
         boolean recoveredValue1 = recoveredValue0[arg0];
         if ((recoveredValue1 ? 1 : 0) == 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   private void spr_u2519__u215C_(com.spire.presentation.packages.sprtuca arg0) {
      int recoveredValue0 = this.spr_u201D_;
      if (recoveredValue0 <= 0) {
         this.spr_u250C__u215B_((com.spire.presentation.packages.sprtuca)(arg0));
         return;
      } else {
         this.spr_u2520__u215B_((com.spire.presentation.packages.sprtuca)(arg0));
         this.spr_u250C__u215B_((com.spire.presentation.packages.sprtuca)(arg0));
         return;
      }
   }

   private void spr_u2520__u215B_(com.spire.presentation.packages.sprtuca arg0) {
      byte[] recoveredValue0 = this.spr_u201C_;
      int recoveredValue1 = this.spr_u2031_;
      int recoveredValue2 = this.spr_u201D_;
      int recoveredValue3 = (6 - recoveredValue2);
      int recoveredValue4 = (recoveredValue1 << recoveredValue3);
      int recoveredValue5 = (recoveredValue4 & 63);
      byte recoveredValue6 = recoveredValue0[recoveredValue5];
      ((com.spire.presentation.packages.sprtuca)(arg0)).spr_u25A0__u215B_((byte)(recoveredValue6));
      this.spr_u201D_ = 0;
      return;
   }

   private void spr_u250C__u215B_(com.spire.presentation.packages.sprtuca arg0) {
      ((com.spire.presentation.packages.sprtuca)(arg0)).spr_u25A0__u215B_((byte)((byte)(45)));
      this.spr_u201D_ = -1;
      return;
   }

   private void spr_u232B__u215C_(com.spire.presentation.packages.sprtuca arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprfyca)(this)).spr_u201D_;
      if (recoveredValue0 < 0) {
         return;
      } else {
         boolean recoveredValue1 = ((com.spire.presentation.packages.sprtuca)(arg0)).spr_u2031_;
         if ((recoveredValue1 ? 1 : 0) == 0) {
            return;
         } else {
            this.spr_u2519__u215C_((com.spire.presentation.packages.sprtuca)(arg0));
            ((com.spire.presentation.packages.sprfyca)(this)).spr_u2031_ = 0;
            return;
         }
      }
   }

   private void spr_u2515__u215C_() {
      byte[] recoveredValue0 = new byte[64];
      ((com.spire.presentation.packages.sprfyca)(this)).spr_u201C_ = recoveredValue0;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue1);
      int recoveredValue3 = (int)(0);
      looprecoveredValue4: while (true) {
         if (recoveredValue3 >= 64) {
            boolean[] recoveredValue5 = new boolean[128];
            ((com.spire.presentation.packages.sprfyca)(this)).spr_u2020_ = recoveredValue5;
            java.lang.String recoveredValue6 = "\t\n\r '(),-./0123456789:?ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
            int recoveredValue7 = ((java.lang.String)(recoveredValue6)).length();
            int recoveredValue8 = recoveredValue7;
            int recoveredValue9 = 0;
            int recoveredValue10 = (int)(recoveredValue9);
            int recoveredValue11 = (int)(0);
            looprecoveredValue12: while (true) {
               if (recoveredValue11 >= recoveredValue8) {
                  boolean recoveredValue13 = ((com.spire.presentation.packages.sprfyca)(this)).spr_u00A9_;
                  if ((recoveredValue13 ? 1 : 0) == 0) {
                     return;
                  } else {
                     java.lang.String recoveredValue14 = "!\"#$%&*;<=>@[]^_`{|}";
                     int recoveredValue15 = ((java.lang.String)(recoveredValue14)).length();
                     int recoveredValue16 = recoveredValue15;
                     int recoveredValue17 = 0;
                     int recoveredValue18 = (int)(recoveredValue17);
                     int recoveredValue19 = (int)(0);
                     looprecoveredValue20: while (true) {
                        if (recoveredValue19 >= recoveredValue16) {
                           return;
                        } else {
                           boolean[] recoveredValue21 = ((com.spire.presentation.packages.sprfyca)(this)).spr_u2020_;
                           java.lang.String recoveredValue22 = "!\"#$%&*;<=>@[]^_`{|}";
                           char recoveredValue23 = ((java.lang.String)(recoveredValue22)).charAt((int)(recoveredValue18));
                           int recoveredValue24 = recoveredValue18 + (1);
                           recoveredValue21[recoveredValue23] = ((1 & 1) != 0);
                           int recoveredValue25 = (int)(recoveredValue24);
                           int recoveredValue26 = (int)(recoveredValue24);
                           recoveredValue18 = recoveredValue25;
                           recoveredValue19 = recoveredValue26;
                           continue looprecoveredValue20;
                        }
                     }
                  }
               } else {
                  boolean[] recoveredValue27 = ((com.spire.presentation.packages.sprfyca)(this)).spr_u2020_;
                  java.lang.String recoveredValue28 = "\t\n\r '(),-./0123456789:?ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
                  char recoveredValue29 = ((java.lang.String)(recoveredValue28)).charAt((int)(recoveredValue10));
                  int recoveredValue30 = recoveredValue10 + (1);
                  recoveredValue27[recoveredValue29] = ((1 & 1) != 0);
                  int recoveredValue31 = (int)(recoveredValue30);
                  int recoveredValue32 = (int)(recoveredValue30);
                  recoveredValue10 = recoveredValue31;
                  recoveredValue11 = recoveredValue32;
                  continue looprecoveredValue12;
               }
            }
         } else {
            byte[] recoveredValue33 = ((com.spire.presentation.packages.sprfyca)(this)).spr_u201C_;
            java.lang.String recoveredValue34 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";
            char recoveredValue35 = ((java.lang.String)(recoveredValue34)).charAt((int)(recoveredValue2));
            byte recoveredValue36 = (byte)(recoveredValue35);
            int recoveredValue37 = recoveredValue2 + (1);
            recoveredValue33[recoveredValue2] = recoveredValue36;
            int recoveredValue38 = (int)(recoveredValue37);
            int recoveredValue39 = (int)(recoveredValue37);
            recoveredValue2 = recoveredValue38;
            recoveredValue3 = recoveredValue39;
            continue looprecoveredValue4;
         }
      }
   }

   private void spr_u2510__u215B_(com.spire.presentation.packages.sprtuca arg0, char arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprfyca)(this)).spr_u201D_;
      if (recoveredValue0 >= 0) {
         int recoveredValue1 = ((com.spire.presentation.packages.sprfyca)(this)).spr_u201D_;
         if (recoveredValue1 >= 0) {
            int recoveredValue2 = ((com.spire.presentation.packages.sprfyca)(this)).spr_u2031_;
            int recoveredValue3 = (recoveredValue2 << 16);
            int recoveredValue4 = (recoveredValue3 | arg1);
            ((com.spire.presentation.packages.sprfyca)(this)).spr_u2031_ = recoveredValue4;
            int recoveredValue5 = ((com.spire.presentation.packages.sprfyca)(this)).spr_u201D_;
            int recoveredValue6 = (recoveredValue5 + 16);
            ((com.spire.presentation.packages.sprfyca)(this)).spr_u201D_ = recoveredValue6;
            com.spire.presentation.packages.sprfyca recoveredValue7 = (com.spire.presentation.packages.sprfyca)(this);
            looprecoveredValue8: while (true) {
               int recoveredValue9 = ((com.spire.presentation.packages.sprfyca)(recoveredValue7)).spr_u201D_;
               if (recoveredValue9 < 6) {
                  return;
               } else {
                  int recoveredValue10 = ((com.spire.presentation.packages.sprfyca)(this)).spr_u201D_;
                  int recoveredValue11 = (recoveredValue10 - 6);
                  ((com.spire.presentation.packages.sprfyca)(this)).spr_u201D_ = recoveredValue11;
                  this.spr_u2158__u215B_((com.spire.presentation.packages.sprtuca)(arg0));
                  com.spire.presentation.packages.sprfyca recoveredValue12 = (com.spire.presentation.packages.sprfyca)(this);
                  recoveredValue7 = recoveredValue12;
                  continue looprecoveredValue8;
               }
            }
         } else {
            this.spr_u2503__u215B_((com.spire.presentation.packages.sprtuca)(arg0));
            int recoveredValue13 = ((com.spire.presentation.packages.sprfyca)(this)).spr_u2031_;
            int recoveredValue14 = (recoveredValue13 << 16);
            int recoveredValue15 = (recoveredValue14 | arg1);
            ((com.spire.presentation.packages.sprfyca)(this)).spr_u2031_ = recoveredValue15;
            int recoveredValue16 = ((com.spire.presentation.packages.sprfyca)(this)).spr_u201D_;
            int recoveredValue17 = (recoveredValue16 + 16);
            ((com.spire.presentation.packages.sprfyca)(this)).spr_u201D_ = recoveredValue17;
            com.spire.presentation.packages.sprfyca recoveredValue18 = (com.spire.presentation.packages.sprfyca)(this);
            looprecoveredValue19: while (true) {
               int recoveredValue20 = ((com.spire.presentation.packages.sprfyca)(recoveredValue18)).spr_u201D_;
               if (recoveredValue20 < 6) {
                  return;
               } else {
                  int recoveredValue21 = ((com.spire.presentation.packages.sprfyca)(this)).spr_u201D_;
                  int recoveredValue22 = (recoveredValue21 - 6);
                  ((com.spire.presentation.packages.sprfyca)(this)).spr_u201D_ = recoveredValue22;
                  this.spr_u2158__u215B_((com.spire.presentation.packages.sprtuca)(arg0));
                  com.spire.presentation.packages.sprfyca recoveredValue23 = (com.spire.presentation.packages.sprfyca)(this);
                  recoveredValue18 = recoveredValue23;
                  continue looprecoveredValue19;
               }
            }
         }
      } else {
         if (arg1 != 43) {
            int recoveredValue24 = ((com.spire.presentation.packages.sprfyca)(this)).spr_u201D_;
            if (recoveredValue24 >= 0) {
               int recoveredValue25 = ((com.spire.presentation.packages.sprfyca)(this)).spr_u2031_;
               int recoveredValue26 = (recoveredValue25 << 16);
               int recoveredValue27 = (recoveredValue26 | arg1);
               ((com.spire.presentation.packages.sprfyca)(this)).spr_u2031_ = recoveredValue27;
               int recoveredValue28 = ((com.spire.presentation.packages.sprfyca)(this)).spr_u201D_;
               int recoveredValue29 = (recoveredValue28 + 16);
               ((com.spire.presentation.packages.sprfyca)(this)).spr_u201D_ = recoveredValue29;
               com.spire.presentation.packages.sprfyca recoveredValue30 = (com.spire.presentation.packages.sprfyca)(this);
               looprecoveredValue31: while (true) {
                  int recoveredValue32 = ((com.spire.presentation.packages.sprfyca)(recoveredValue30)).spr_u201D_;
                  if (recoveredValue32 < 6) {
                     return;
                  } else {
                     int recoveredValue33 = ((com.spire.presentation.packages.sprfyca)(this)).spr_u201D_;
                     int recoveredValue34 = (recoveredValue33 - 6);
                     ((com.spire.presentation.packages.sprfyca)(this)).spr_u201D_ = recoveredValue34;
                     this.spr_u2158__u215B_((com.spire.presentation.packages.sprtuca)(arg0));
                     com.spire.presentation.packages.sprfyca recoveredValue35 = (com.spire.presentation.packages.sprfyca)(this);
                     recoveredValue30 = recoveredValue35;
                     continue looprecoveredValue31;
                  }
               }
            } else {
               this.spr_u2503__u215B_((com.spire.presentation.packages.sprtuca)(arg0));
               int recoveredValue36 = ((com.spire.presentation.packages.sprfyca)(this)).spr_u2031_;
               int recoveredValue37 = (recoveredValue36 << 16);
               int recoveredValue38 = (recoveredValue37 | arg1);
               ((com.spire.presentation.packages.sprfyca)(this)).spr_u2031_ = recoveredValue38;
               int recoveredValue39 = ((com.spire.presentation.packages.sprfyca)(this)).spr_u201D_;
               int recoveredValue40 = (recoveredValue39 + 16);
               ((com.spire.presentation.packages.sprfyca)(this)).spr_u201D_ = recoveredValue40;
               com.spire.presentation.packages.sprfyca recoveredValue41 = (com.spire.presentation.packages.sprfyca)(this);
               looprecoveredValue42: while (true) {
                  int recoveredValue43 = ((com.spire.presentation.packages.sprfyca)(recoveredValue41)).spr_u201D_;
                  if (recoveredValue43 < 6) {
                     return;
                  } else {
                     int recoveredValue44 = ((com.spire.presentation.packages.sprfyca)(this)).spr_u201D_;
                     int recoveredValue45 = (recoveredValue44 - 6);
                     ((com.spire.presentation.packages.sprfyca)(this)).spr_u201D_ = recoveredValue45;
                     this.spr_u2158__u215B_((com.spire.presentation.packages.sprtuca)(arg0));
                     com.spire.presentation.packages.sprfyca recoveredValue46 = (com.spire.presentation.packages.sprfyca)(this);
                     recoveredValue41 = recoveredValue46;
                     continue looprecoveredValue42;
                  }
               }
            }
         } else {
            this.spr_u2503__u215B_((com.spire.presentation.packages.sprtuca)(arg0));
            this.spr_u250C__u215B_((com.spire.presentation.packages.sprtuca)(arg0));
            return;
         }
      }
   }

   private void spr_u2158__u215B_(com.spire.presentation.packages.sprtuca arg0) {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprfyca)(this)).spr_u201C_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprfyca)(this)).spr_u2031_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprfyca)(this)).spr_u201D_;
      int recoveredValue3 = (recoveredValue1 >> recoveredValue2);
      int recoveredValue4 = (recoveredValue3 & 63);
      byte recoveredValue5 = recoveredValue0[recoveredValue4];
      ((com.spire.presentation.packages.sprtuca)(arg0)).spr_u25A0__u215B_((byte)(recoveredValue5));
      return;
   }

   private void spr_u2503__u215B_(com.spire.presentation.packages.sprtuca arg0) {
      ((com.spire.presentation.packages.sprtuca)(arg0)).spr_u25A0__u215B_((byte)((byte)(43)));
      ((com.spire.presentation.packages.sprfyca)(this)).spr_u201D_ = 0;
      return;
   }
}
