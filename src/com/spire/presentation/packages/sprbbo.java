package com.spire.presentation.packages;

@sprtea
public class sprbbo extends sprjun {
   private sprpdja spr_u2021_;
   private byte[] spr_u2022_;
   private static final int spr_u00AE_ = 12;
   private static final int spr_u00A9_ = 257;
   private int[] spr_u2019_;
   private sprczn spr_u00B6_;
   private int[] spr_u201C_;
   private static final int spr_u2018_ = 256;
   private static final int spr_u2020_ = 5021;
   private int spr_u2026_;
   private int spr_u203C_;
   private static final int spr_u201D_ = -1;
   private int spr_u2031_;

   public sprbbo(spreen spreen, int i, int j, int k, int l) {
      this(spreen);
      if (i != 1) {
         this.spr_u00B6_ = new sprczn(i, j, k, l);
      } else {
         this.spr_u00B6_ = null;
      }
   }

   public sprbbo(spreen spreen) {
      super(spreen);
      int[] aint1 = new int[5021];
      boolean flag2 = true;
      this.spr_u2019_ = aint1;
      int[] aint = new int[5021];
      boolean flag1 = true;
      this.spr_u201C_ = aint;
      byte[] abyte = new byte[5021];
      boolean flag = true;
      this.spr_u2022_ = abyte;
   }

   @Override
   public void spr_u215F__u00A9_(byte[] arg0, int arg1, int arg2) {
      com.spire.presentation.packages.sprczn recoveredValue0 = this.spr_u00B6_;
      if (recoveredValue0 == null) {
         com.spire.presentation.packages.sprpdja recoveredValue2 = new com.spire.presentation.packages.sprpdja((byte[])(arg0), (int)(arg1), (int)(arg2));
         this.spr_u2021_ = recoveredValue2;
         this.spr_uFE3C__u250D_();
         this.spr_u203C__u2510_();
         this.spr_u25D0__u2510_();
         return;
      } else {
         com.spire.presentation.packages.sprczn recoveredValue3 = this.spr_u00B6_;
         com.spire.presentation.packages.sprpdja recoveredValue5 = new com.spire.presentation.packages.sprpdja((byte[])(arg0), (int)(arg1), (int)(arg2));
         com.spire.presentation.packages.sprpdja recoveredValue6 = ((com.spire.presentation.packages.sprczn)(recoveredValue3)).spr_u215E__u250C_((com.spire.presentation.packages.sprpdja)(recoveredValue5));
         this.spr_u2021_ = recoveredValue6;
         com.spire.presentation.packages.sprpdja recoveredValue7 = this.spr_u2021_;
         ((com.spire.presentation.packages.sprpdja)(recoveredValue7)).spr_u25CF__u2501_((long)(0L));
         this.spr_uFE3C__u250D_();
         this.spr_u203C__u2510_();
         this.spr_u25D0__u2510_();
         return;
      }
   }

   private void spr_uFE3C__u250D_() {
      this.spr_u2026_ = 0;
      this.spr_u203C_ = 128;
      this.spr_u2031_ = 9;
      return;
   }

   private void spr_u25D0__u2510_() {
      int recoveredValue0 = 258;
      com.spire.presentation.packages.sprpdja recoveredValue1 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2021_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprpdja)(recoveredValue1)).spr_u2501__u00A9_();
      int recoveredValue3 = recoveredValue2;
      if (recoveredValue2 != -1) {
         this.spr_u25D1__u2510_((int)(256));
         int recoveredValue4 = (int)(recoveredValue3);
         int recoveredValue5 = (int)(recoveredValue0);
         looprecoveredValue6: while (true) {
            com.spire.presentation.packages.sprpdja recoveredValue7 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2021_;
            int recoveredValue8 = ((com.spire.presentation.packages.sprpdja)(recoveredValue7)).spr_u2501__u00A9_();
            int recoveredValue9 = recoveredValue8;
            if (recoveredValue8 == -1) {
               this.spr_u25D1__u2510_((int)(recoveredValue4));
               this.spr_u25D1__u2510_((int)(257));
               this.spr_u2536__u2510_();
               return;
            } else {
               int recoveredValue10 = this.spr_u2535__u2510_((int)(recoveredValue4), (int)(recoveredValue9));
               int recoveredValue11 = recoveredValue10;
               int recoveredValue12 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2031_;
               int recoveredValue13 = (1 << recoveredValue12);
               if (recoveredValue5 != recoveredValue13) {
                  int[] recoveredValue14 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2019_;
                  int recoveredValue15 = recoveredValue14[recoveredValue11];
                  if (recoveredValue15 == -1) {
                     int[] recoveredValue16 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2019_;
                     recoveredValue16[recoveredValue11] = recoveredValue5;
                     int[] recoveredValue17 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u201C_;
                     int recoveredValue18 = recoveredValue5 + (1);
                     recoveredValue17[recoveredValue11] = recoveredValue4;
                     byte[] recoveredValue19 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2022_;
                     byte recoveredValue20 = (byte)(recoveredValue9);
                     recoveredValue19[recoveredValue11] = recoveredValue20;
                     this.spr_u25D1__u2510_((int)(recoveredValue4));
                     int recoveredValue21 = recoveredValue9;
                     int recoveredValue22 = (int)(recoveredValue21);
                     int recoveredValue23 = (int)(recoveredValue18);
                     recoveredValue4 = recoveredValue22;
                     recoveredValue5 = recoveredValue23;
                     continue looprecoveredValue6;
                  } else {
                     int[] recoveredValue24 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2019_;
                     int recoveredValue25 = recoveredValue24[recoveredValue11];
                     int recoveredValue26 = recoveredValue25;
                     int recoveredValue27 = (int)(recoveredValue26);
                     int recoveredValue28 = (int)(recoveredValue5);
                     recoveredValue4 = recoveredValue27;
                     recoveredValue5 = recoveredValue28;
                     continue looprecoveredValue6;
                  }
               } else {
                  int recoveredValue29 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2031_;
                  if (recoveredValue29 >= 12) {
                     int recoveredValue30 = 258;
                     this.spr_u203C__u2510_();
                     this.spr_u25D1__u2510_((int)(256));
                     ((com.spire.presentation.packages.sprbbo)(this)).spr_u2031_ = 9;
                     int[] recoveredValue31 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2019_;
                     int recoveredValue32 = recoveredValue31[recoveredValue11];
                     if (recoveredValue32 == -1) {
                        int[] recoveredValue33 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2019_;
                        recoveredValue33[recoveredValue11] = recoveredValue30;
                        int[] recoveredValue34 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u201C_;
                        int recoveredValue35 = recoveredValue30 + (1);
                        recoveredValue34[recoveredValue11] = recoveredValue4;
                        byte[] recoveredValue36 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2022_;
                        byte recoveredValue37 = (byte)(recoveredValue9);
                        recoveredValue36[recoveredValue11] = recoveredValue37;
                        this.spr_u25D1__u2510_((int)(recoveredValue4));
                        int recoveredValue38 = recoveredValue9;
                        int recoveredValue39 = (int)(recoveredValue38);
                        int recoveredValue40 = (int)(recoveredValue35);
                        recoveredValue4 = recoveredValue39;
                        recoveredValue5 = recoveredValue40;
                        continue looprecoveredValue6;
                     } else {
                        int[] recoveredValue41 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2019_;
                        int recoveredValue42 = recoveredValue41[recoveredValue11];
                        int recoveredValue43 = recoveredValue42;
                        int recoveredValue44 = (int)(recoveredValue43);
                        int recoveredValue45 = (int)(recoveredValue30);
                        recoveredValue4 = recoveredValue44;
                        recoveredValue5 = recoveredValue45;
                        continue looprecoveredValue6;
                     }
                  } else {
                     int recoveredValue46 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2031_;
                     int recoveredValue47 = (recoveredValue46 + 1);
                     ((com.spire.presentation.packages.sprbbo)(this)).spr_u2031_ = recoveredValue47;
                     int[] recoveredValue48 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2019_;
                     int recoveredValue49 = recoveredValue48[recoveredValue11];
                     if (recoveredValue49 == -1) {
                        int[] recoveredValue50 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2019_;
                        recoveredValue50[recoveredValue11] = recoveredValue5;
                        int[] recoveredValue51 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u201C_;
                        int recoveredValue52 = recoveredValue5 + (1);
                        recoveredValue51[recoveredValue11] = recoveredValue4;
                        byte[] recoveredValue53 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2022_;
                        byte recoveredValue54 = (byte)(recoveredValue9);
                        recoveredValue53[recoveredValue11] = recoveredValue54;
                        this.spr_u25D1__u2510_((int)(recoveredValue4));
                        int recoveredValue55 = recoveredValue9;
                        int recoveredValue56 = (int)(recoveredValue55);
                        int recoveredValue57 = (int)(recoveredValue52);
                        recoveredValue4 = recoveredValue56;
                        recoveredValue5 = recoveredValue57;
                        continue looprecoveredValue6;
                     } else {
                        int[] recoveredValue58 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2019_;
                        int recoveredValue59 = recoveredValue58[recoveredValue11];
                        int recoveredValue60 = recoveredValue59;
                        int recoveredValue61 = (int)(recoveredValue60);
                        int recoveredValue62 = (int)(recoveredValue5);
                        recoveredValue4 = recoveredValue61;
                        recoveredValue5 = recoveredValue62;
                        continue looprecoveredValue6;
                     }
                  }
               }
            }
         }
      } else {
         int recoveredValue63 = 257;
         this.spr_u25D1__u2510_((int)(256));
         int recoveredValue64 = (int)(recoveredValue63);
         int recoveredValue65 = (int)(recoveredValue0);
         looprecoveredValue66: while (true) {
            com.spire.presentation.packages.sprpdja recoveredValue67 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2021_;
            int recoveredValue68 = ((com.spire.presentation.packages.sprpdja)(recoveredValue67)).spr_u2501__u00A9_();
            int recoveredValue69 = recoveredValue68;
            if (recoveredValue68 == -1) {
               this.spr_u25D1__u2510_((int)(recoveredValue64));
               this.spr_u25D1__u2510_((int)(257));
               this.spr_u2536__u2510_();
               return;
            } else {
               int recoveredValue70 = this.spr_u2535__u2510_((int)(recoveredValue64), (int)(recoveredValue69));
               int recoveredValue71 = recoveredValue70;
               int recoveredValue72 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2031_;
               int recoveredValue73 = (1 << recoveredValue72);
               if (recoveredValue65 != recoveredValue73) {
                  int[] recoveredValue74 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2019_;
                  int recoveredValue75 = recoveredValue74[recoveredValue71];
                  if (recoveredValue75 == -1) {
                     int[] recoveredValue76 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2019_;
                     recoveredValue76[recoveredValue71] = recoveredValue65;
                     int[] recoveredValue77 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u201C_;
                     int recoveredValue78 = recoveredValue65 + (1);
                     recoveredValue77[recoveredValue71] = recoveredValue64;
                     byte[] recoveredValue79 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2022_;
                     byte recoveredValue80 = (byte)(recoveredValue69);
                     recoveredValue79[recoveredValue71] = recoveredValue80;
                     this.spr_u25D1__u2510_((int)(recoveredValue64));
                     int recoveredValue81 = recoveredValue69;
                     int recoveredValue82 = (int)(recoveredValue81);
                     int recoveredValue83 = (int)(recoveredValue78);
                     recoveredValue64 = recoveredValue82;
                     recoveredValue65 = recoveredValue83;
                     continue looprecoveredValue66;
                  } else {
                     int[] recoveredValue84 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2019_;
                     int recoveredValue85 = recoveredValue84[recoveredValue71];
                     int recoveredValue86 = recoveredValue85;
                     int recoveredValue87 = (int)(recoveredValue86);
                     int recoveredValue88 = (int)(recoveredValue65);
                     recoveredValue64 = recoveredValue87;
                     recoveredValue65 = recoveredValue88;
                     continue looprecoveredValue66;
                  }
               } else {
                  int recoveredValue89 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2031_;
                  if (recoveredValue89 >= 12) {
                     int recoveredValue90 = 258;
                     this.spr_u203C__u2510_();
                     this.spr_u25D1__u2510_((int)(256));
                     ((com.spire.presentation.packages.sprbbo)(this)).spr_u2031_ = 9;
                     int[] recoveredValue91 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2019_;
                     int recoveredValue92 = recoveredValue91[recoveredValue71];
                     if (recoveredValue92 == -1) {
                        int[] recoveredValue93 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2019_;
                        recoveredValue93[recoveredValue71] = recoveredValue90;
                        int[] recoveredValue94 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u201C_;
                        int recoveredValue95 = recoveredValue90 + (1);
                        recoveredValue94[recoveredValue71] = recoveredValue64;
                        byte[] recoveredValue96 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2022_;
                        byte recoveredValue97 = (byte)(recoveredValue69);
                        recoveredValue96[recoveredValue71] = recoveredValue97;
                        this.spr_u25D1__u2510_((int)(recoveredValue64));
                        int recoveredValue98 = recoveredValue69;
                        int recoveredValue99 = (int)(recoveredValue98);
                        int recoveredValue100 = (int)(recoveredValue95);
                        recoveredValue64 = recoveredValue99;
                        recoveredValue65 = recoveredValue100;
                        continue looprecoveredValue66;
                     } else {
                        int[] recoveredValue101 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2019_;
                        int recoveredValue102 = recoveredValue101[recoveredValue71];
                        int recoveredValue103 = recoveredValue102;
                        int recoveredValue104 = (int)(recoveredValue103);
                        int recoveredValue105 = (int)(recoveredValue90);
                        recoveredValue64 = recoveredValue104;
                        recoveredValue65 = recoveredValue105;
                        continue looprecoveredValue66;
                     }
                  } else {
                     int recoveredValue106 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2031_;
                     int recoveredValue107 = (recoveredValue106 + 1);
                     ((com.spire.presentation.packages.sprbbo)(this)).spr_u2031_ = recoveredValue107;
                     int[] recoveredValue108 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2019_;
                     int recoveredValue109 = recoveredValue108[recoveredValue71];
                     if (recoveredValue109 == -1) {
                        int[] recoveredValue110 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2019_;
                        recoveredValue110[recoveredValue71] = recoveredValue65;
                        int[] recoveredValue111 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u201C_;
                        int recoveredValue112 = recoveredValue65 + (1);
                        recoveredValue111[recoveredValue71] = recoveredValue64;
                        byte[] recoveredValue113 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2022_;
                        byte recoveredValue114 = (byte)(recoveredValue69);
                        recoveredValue113[recoveredValue71] = recoveredValue114;
                        this.spr_u25D1__u2510_((int)(recoveredValue64));
                        int recoveredValue115 = recoveredValue69;
                        int recoveredValue116 = (int)(recoveredValue115);
                        int recoveredValue117 = (int)(recoveredValue112);
                        recoveredValue64 = recoveredValue116;
                        recoveredValue65 = recoveredValue117;
                        continue looprecoveredValue66;
                     } else {
                        int[] recoveredValue118 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2019_;
                        int recoveredValue119 = recoveredValue118[recoveredValue71];
                        int recoveredValue120 = recoveredValue119;
                        int recoveredValue121 = (int)(recoveredValue120);
                        int recoveredValue122 = (int)(recoveredValue65);
                        recoveredValue64 = recoveredValue121;
                        recoveredValue65 = recoveredValue122;
                        continue looprecoveredValue66;
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u203C__u2510_() {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int[] recoveredValue4 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2019_;
         int recoveredValue5 = recoveredValue4.length;
         if (recoveredValue2 >= recoveredValue5) {
            return;
         } else {
            int[] recoveredValue6 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2019_;
            int recoveredValue7 = recoveredValue1 + (1);
            recoveredValue6[recoveredValue1] = -1;
            int recoveredValue8 = (int)(recoveredValue7);
            int recoveredValue9 = (int)(recoveredValue7);
            recoveredValue1 = recoveredValue8;
            recoveredValue2 = recoveredValue9;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u2536__u2510_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u203C_;
      if (recoveredValue0 == 128) {
         return;
      } else {
         com.spire.presentation.packages.spreen recoveredValue1 = super.spr_u233C_();
         int recoveredValue2 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2026_;
         byte recoveredValue3 = (byte)(recoveredValue2);
         ((com.spire.presentation.packages.spreen)(recoveredValue1)).spr_u00AE__u2503_((byte)(recoveredValue3));
         return;
      }
   }

   private void spr_u25D1__u2510_(int arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2031_;
      int recoveredValue1 = (recoveredValue0 - 1);
      int recoveredValue2 = (1 << recoveredValue1);
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(recoveredValue2);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 == 0) {
            return;
         } else {
            int recoveredValue7 = (recoveredValue4 & arg0);
            if (recoveredValue7 == 0) {
               this.spr_u2504__u250D_((boolean)(((0 & 1) != 0)));
               int recoveredValue8 = (recoveredValue4 >> 1);
               int recoveredValue9 = recoveredValue8;
               int recoveredValue10 = (int)(recoveredValue9);
               int recoveredValue11 = (int)(recoveredValue8);
               recoveredValue4 = recoveredValue10;
               recoveredValue5 = recoveredValue11;
               continue looprecoveredValue6;
            } else {
               this.spr_u2504__u250D_((boolean)(((1 & 1) != 0)));
               int recoveredValue12 = (recoveredValue4 >> 1);
               int recoveredValue13 = recoveredValue12;
               int recoveredValue14 = (int)(recoveredValue13);
               int recoveredValue15 = (int)(recoveredValue12);
               recoveredValue4 = recoveredValue14;
               recoveredValue5 = recoveredValue15;
               continue looprecoveredValue6;
            }
         }
      }
   }

   private void spr_u2504__u250D_(boolean arg0) {
      if ((arg0 ? 1 : 0) == 0) {
         int recoveredValue0 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u203C_;
         int recoveredValue1 = (recoveredValue0 >> 1);
         ((com.spire.presentation.packages.sprbbo)(this)).spr_u203C_ = recoveredValue1;
         int recoveredValue2 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u203C_;
         if (recoveredValue2 != 0) {
            return;
         } else {
            com.spire.presentation.packages.spreen recoveredValue3 = super.spr_u233C_();
            int recoveredValue4 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2026_;
            byte recoveredValue5 = (byte)(recoveredValue4);
            ((com.spire.presentation.packages.spreen)(recoveredValue3)).spr_u00AE__u2503_((byte)(recoveredValue5));
            ((com.spire.presentation.packages.sprbbo)(this)).spr_u2026_ = 0;
            ((com.spire.presentation.packages.sprbbo)(this)).spr_u203C_ = 128;
            return;
         }
      } else {
         int recoveredValue6 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2026_;
         int recoveredValue7 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u203C_;
         int recoveredValue8 = (recoveredValue6 | recoveredValue7);
         ((com.spire.presentation.packages.sprbbo)(this)).spr_u2026_ = recoveredValue8;
         int recoveredValue9 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u203C_;
         int recoveredValue10 = (recoveredValue9 >> 1);
         ((com.spire.presentation.packages.sprbbo)(this)).spr_u203C_ = recoveredValue10;
         int recoveredValue11 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u203C_;
         if (recoveredValue11 != 0) {
            return;
         } else {
            com.spire.presentation.packages.spreen recoveredValue12 = super.spr_u233C_();
            int recoveredValue13 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2026_;
            byte recoveredValue14 = (byte)(recoveredValue13);
            ((com.spire.presentation.packages.spreen)(recoveredValue12)).spr_u00AE__u2503_((byte)(recoveredValue14));
            ((com.spire.presentation.packages.sprbbo)(this)).spr_u2026_ = 0;
            ((com.spire.presentation.packages.sprbbo)(this)).spr_u203C_ = 128;
            return;
         }
      }
   }

   private int spr_u2535__u2510_(int arg0, int arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2031_;
      int recoveredValue1 = (recoveredValue0 - 8);
      int recoveredValue2 = (arg1 << recoveredValue1);
      int recoveredValue3 = (recoveredValue2 ^ arg0);
      int recoveredValue4 = recoveredValue3;
      if (recoveredValue3 != 0) {
         int recoveredValue5 = (5021 - recoveredValue4);
         int recoveredValue6 = recoveredValue5;
         int recoveredValue7 = (int)(recoveredValue4);
         looprecoveredValue8: while (true) {
            int recoveredValue9 = (int)(recoveredValue7);
            com.spire.presentation.packages.sprbbo recoveredValue10 = (com.spire.presentation.packages.sprbbo)(this);
            looprecoveredValue11: while (true) {
               int[] recoveredValue12 = ((com.spire.presentation.packages.sprbbo)(recoveredValue10)).spr_u2019_;
               int recoveredValue13 = recoveredValue12[recoveredValue9];
               if (recoveredValue13 == -1) {
                  return (int)(recoveredValue9);
               } else {
                  int[] recoveredValue14 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u201C_;
                  int recoveredValue15 = recoveredValue14[recoveredValue9];
                  if (recoveredValue15 != arg0) {
                     int recoveredValue16 = (recoveredValue9 - recoveredValue6);
                     int recoveredValue17 = recoveredValue16;
                     if (recoveredValue16 >= 0) {
                        int recoveredValue18 = (int)(recoveredValue17);
                        recoveredValue7 = recoveredValue18;
                        continue looprecoveredValue8;
                     } else {
                        int recoveredValue19 = recoveredValue17 + (5021);
                        int recoveredValue20 = (int)(recoveredValue19);
                        com.spire.presentation.packages.sprbbo recoveredValue21 = (com.spire.presentation.packages.sprbbo)(this);
                        recoveredValue9 = recoveredValue20;
                        recoveredValue10 = recoveredValue21;
                        continue looprecoveredValue11;
                     }
                  } else {
                     byte[] recoveredValue22 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2022_;
                     byte recoveredValue23 = recoveredValue22[recoveredValue9];
                     byte recoveredValue24 = (byte)(arg1);
                     if (recoveredValue23 != recoveredValue24) {
                        int recoveredValue25 = (recoveredValue9 - recoveredValue6);
                        int recoveredValue26 = recoveredValue25;
                        if (recoveredValue25 >= 0) {
                           int recoveredValue27 = (int)(recoveredValue26);
                           recoveredValue7 = recoveredValue27;
                           continue looprecoveredValue8;
                        } else {
                           int recoveredValue28 = recoveredValue26 + (5021);
                           int recoveredValue29 = (int)(recoveredValue28);
                           com.spire.presentation.packages.sprbbo recoveredValue30 = (com.spire.presentation.packages.sprbbo)(this);
                           recoveredValue9 = recoveredValue29;
                           recoveredValue10 = recoveredValue30;
                           continue looprecoveredValue11;
                        }
                     } else {
                        return (int)(recoveredValue9);
                     }
                  }
               }
            }
         }
      } else {
         int recoveredValue31 = 1;
         int recoveredValue32 = (int)(recoveredValue4);
         looprecoveredValue33: while (true) {
            int recoveredValue34 = (int)(recoveredValue32);
            com.spire.presentation.packages.sprbbo recoveredValue35 = (com.spire.presentation.packages.sprbbo)(this);
            looprecoveredValue36: while (true) {
               int[] recoveredValue37 = ((com.spire.presentation.packages.sprbbo)(recoveredValue35)).spr_u2019_;
               int recoveredValue38 = recoveredValue37[recoveredValue34];
               if (recoveredValue38 == -1) {
                  return (int)(recoveredValue34);
               } else {
                  int[] recoveredValue39 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u201C_;
                  int recoveredValue40 = recoveredValue39[recoveredValue34];
                  if (recoveredValue40 != arg0) {
                     int recoveredValue41 = (recoveredValue34 - recoveredValue31);
                     int recoveredValue42 = recoveredValue41;
                     if (recoveredValue41 >= 0) {
                        int recoveredValue43 = (int)(recoveredValue42);
                        recoveredValue32 = recoveredValue43;
                        continue looprecoveredValue33;
                     } else {
                        int recoveredValue44 = recoveredValue42 + (5021);
                        int recoveredValue45 = (int)(recoveredValue44);
                        com.spire.presentation.packages.sprbbo recoveredValue46 = (com.spire.presentation.packages.sprbbo)(this);
                        recoveredValue34 = recoveredValue45;
                        recoveredValue35 = recoveredValue46;
                        continue looprecoveredValue36;
                     }
                  } else {
                     byte[] recoveredValue47 = ((com.spire.presentation.packages.sprbbo)(this)).spr_u2022_;
                     byte recoveredValue48 = recoveredValue47[recoveredValue34];
                     byte recoveredValue49 = (byte)(arg1);
                     if (recoveredValue48 != recoveredValue49) {
                        int recoveredValue50 = (recoveredValue34 - recoveredValue31);
                        int recoveredValue51 = recoveredValue50;
                        if (recoveredValue50 >= 0) {
                           int recoveredValue52 = (int)(recoveredValue51);
                           recoveredValue32 = recoveredValue52;
                           continue looprecoveredValue33;
                        } else {
                           int recoveredValue53 = recoveredValue51 + (5021);
                           int recoveredValue54 = (int)(recoveredValue53);
                           com.spire.presentation.packages.sprbbo recoveredValue55 = (com.spire.presentation.packages.sprbbo)(this);
                           recoveredValue34 = recoveredValue54;
                           recoveredValue35 = recoveredValue55;
                           continue looprecoveredValue36;
                        }
                     } else {
                        return (int)(recoveredValue34);
                     }
                  }
               }
            }
         }
      }
   }
}
