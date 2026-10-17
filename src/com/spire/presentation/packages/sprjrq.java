package com.spire.presentation.packages;

public class sprjrq extends sprcsq {
   private sprewq spr_u201C_;
   private int spr_u2018_;
   private int spr_u2020_;
   private sprwvn spr_u2026_;
   private byte[] spr_u203C_;
   private sprvjq spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public void spr_u25A6__u252F_(int arg0) {
      int recoveredValue0 = 0;
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprmuq)(this)).spr_u00B6_;
      byte recoveredValue2 = recoveredValue1[arg0];
      byte recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprewq recoveredValue4 = ((com.spire.presentation.packages.sprjrq)(this)).spr_u201C_;
      joinrecoveredValue5: {
if (recoveredValue4 != null) {
         
         break joinrecoveredValue5;
      } else {
         com.spire.presentation.packages.sprwoq recoveredValue7 = ((com.spire.presentation.packages.sprjrq)(this)).spr_u2531__u00AC_();
         boolean recoveredValue8 = ((com.spire.presentation.packages.sprwoq)(recoveredValue7)).spr_u2327__u252F_();
         if ((recoveredValue8 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprewq recoveredValue13 = new com.spire.presentation.packages.sprewq((int)(((((((com.spire.presentation.packages.sprmuq)(this)).spr_u00B6_).length) - arg0))));
            ((com.spire.presentation.packages.sprjrq)(this)).spr_u201C_ = recoveredValue13;
            
            break joinrecoveredValue5;
         } else {
            com.spire.presentation.packages.sprewq recoveredValue20 = new com.spire.presentation.packages.sprewq((int)(((((((com.spire.presentation.packages.sprmuq)(this)).spr_u00B6_).length) - ((arg0 / 2))))));
            ((com.spire.presentation.packages.sprjrq)(this)).spr_u201C_ = recoveredValue20;
            
            break joinrecoveredValue5;
         }
      }
      }
      com.spire.presentation.packages.sprwoq recoveredValue22 = ((com.spire.presentation.packages.sprjrq)(this)).spr_u2531__u00AC_();
      boolean recoveredValue23 = ((com.spire.presentation.packages.sprwoq)(recoveredValue22)).spr_u2327__u252F_();
      int recoveredValue129;
      int recoveredValue130;
      int recoveredValue131;
      joinrecoveredValue24: {
if ((recoveredValue23 ? 1 : 0) == 0) {
         int recoveredValue25 = ((com.spire.presentation.packages.sprjrq)(this)).spr_u2018_;
         if (recoveredValue25 > 0) {
            int recoveredValue26 = 1;
            recoveredValue129 = (int)(recoveredValue26);
recoveredValue130 = (int)(recoveredValue3);
recoveredValue131 = (int)(recoveredValue26);
            break joinrecoveredValue24;
         } else {
            com.spire.presentation.packages.sprwvn recoveredValue28 = ((com.spire.presentation.packages.sprjrq)(this)).spr_u2026_;
            int recoveredValue29 = ((com.spire.presentation.packages.sprwvn)(recoveredValue28)).size();
            int recoveredValue58;
            joinrecoveredValue30: {
      if (recoveredValue29 != 0) {
               com.spire.presentation.packages.sprwvn recoveredValue31 = ((com.spire.presentation.packages.sprjrq)(this)).spr_u2026_;
               int recoveredValue32 = ((com.spire.presentation.packages.sprwvn)(recoveredValue31)).size();
               if (recoveredValue32 != 1) {
                  recoveredValue58 = (int)(recoveredValue0);
                  break joinrecoveredValue30;
               } else {
                  byte[] recoveredValue34 = ((com.spire.presentation.packages.sprmuq)(this)).spr_u00B6_;
                  byte recoveredValue35 = recoveredValue34[arg0];
                  if (recoveredValue35 == 2) {
                     recoveredValue58 = (int)(recoveredValue0);
                     break joinrecoveredValue30;
                  } else {
                     byte[] recoveredValue37 = ((com.spire.presentation.packages.sprmuq)(this)).spr_u00B6_;
                     byte recoveredValue38 = recoveredValue37[arg0];
                     if (recoveredValue38 == 1) {
                        recoveredValue58 = (int)(recoveredValue0);
                        break joinrecoveredValue30;
                     } else {
                        ((com.spire.presentation.packages.sprjrq)(this)).spr_u2018_ = 2147483647;
                        int recoveredValue40 = 1;
                        recoveredValue58 = (int)(recoveredValue40);
                        break joinrecoveredValue30;
                     }
                  }
               }
            } else {
               byte[] recoveredValue42 = ((com.spire.presentation.packages.sprmuq)(this)).spr_u00B6_;
               byte recoveredValue43 = recoveredValue42[arg0];
               int recoveredValue44 = (recoveredValue43 & 255);
               if (recoveredValue44 != 128) {
                  ((com.spire.presentation.packages.sprjrq)(this)).spr_u2018_ = 2147483647;
                  int recoveredValue45 = 1;
                  recoveredValue58 = (int)(recoveredValue45);
                  break joinrecoveredValue30;
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue47 = ((com.spire.presentation.packages.sprjrq)(this)).spr_u2026_;
                  int recoveredValue48 = ((com.spire.presentation.packages.sprwvn)(recoveredValue47)).size();
                  if (recoveredValue48 != 1) {
                     recoveredValue58 = (int)(recoveredValue0);
                     break joinrecoveredValue30;
                  } else {
                     byte[] recoveredValue50 = ((com.spire.presentation.packages.sprmuq)(this)).spr_u00B6_;
                     byte recoveredValue51 = recoveredValue50[arg0];
                     if (recoveredValue51 == 2) {
                        recoveredValue58 = (int)(recoveredValue0);
                        break joinrecoveredValue30;
                     } else {
                        byte[] recoveredValue53 = ((com.spire.presentation.packages.sprmuq)(this)).spr_u00B6_;
                        byte recoveredValue54 = recoveredValue53[arg0];
                        if (recoveredValue54 == 1) {
                           recoveredValue58 = (int)(recoveredValue0);
                           break joinrecoveredValue30;
                        } else {
                           ((com.spire.presentation.packages.sprjrq)(this)).spr_u2018_ = 2147483647;
                           int recoveredValue56 = 1;
                           recoveredValue58 = (int)(recoveredValue56);
                           break joinrecoveredValue30;
                        }
                     }
                  }
               }
            }
            }
            com.spire.presentation.packages.sprwvn recoveredValue59 = ((com.spire.presentation.packages.sprjrq)(this)).spr_u2026_;
            byte[] recoveredValue60 = ((com.spire.presentation.packages.sprmuq)(this)).spr_u00B6_;
            byte recoveredValue61 = recoveredValue60[arg0];
            java.lang.Byte recoveredValue62 = java.lang.Byte.valueOf((byte)(recoveredValue61));
            int recoveredValue63 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue59), (java.lang.Object)(recoveredValue62));
            com.spire.presentation.packages.sprwvn recoveredValue64 = ((com.spire.presentation.packages.sprjrq)(this)).spr_u2026_;
            int recoveredValue65 = ((com.spire.presentation.packages.sprwvn)(recoveredValue64)).size();
            if (recoveredValue65 != 6) {
               recoveredValue129 = (int)(recoveredValue58);
recoveredValue130 = (int)(recoveredValue3);
recoveredValue131 = (int)(recoveredValue58);
               break joinrecoveredValue24;
            } else {
               com.spire.presentation.packages.sprwvn recoveredValue67 = ((com.spire.presentation.packages.sprjrq)(this)).spr_u2026_;
               java.lang.Object recoveredValue68 = ((com.spire.presentation.packages.sprwvn)(recoveredValue67)).get((int)(5));
               java.lang.Byte recoveredValue69 = (java.lang.Byte)((java.lang.Object)(recoveredValue68));
               byte recoveredValue70 = ((java.lang.Byte)(recoveredValue69)).byteValue();
               int recoveredValue71 = (recoveredValue70 & 255);
               int recoveredValue72 = (recoveredValue71 << 24);
               ((com.spire.presentation.packages.sprjrq)(this)).spr_u2018_ = recoveredValue72;
               int recoveredValue73 = ((com.spire.presentation.packages.sprjrq)(this)).spr_u2018_;
               com.spire.presentation.packages.sprwvn recoveredValue74 = ((com.spire.presentation.packages.sprjrq)(this)).spr_u2026_;
               java.lang.Object recoveredValue75 = ((com.spire.presentation.packages.sprwvn)(recoveredValue74)).get((int)(4));
               java.lang.Byte recoveredValue76 = (java.lang.Byte)((java.lang.Object)(recoveredValue75));
               byte recoveredValue77 = ((java.lang.Byte)(recoveredValue76)).byteValue();
               int recoveredValue78 = (recoveredValue77 & 255);
               int recoveredValue79 = (recoveredValue78 << 16);
               int recoveredValue80 = (recoveredValue73 + recoveredValue79);
               ((com.spire.presentation.packages.sprjrq)(this)).spr_u2018_ = recoveredValue80;
               int recoveredValue81 = ((com.spire.presentation.packages.sprjrq)(this)).spr_u2018_;
               com.spire.presentation.packages.sprwvn recoveredValue82 = ((com.spire.presentation.packages.sprjrq)(this)).spr_u2026_;
               java.lang.Object recoveredValue83 = ((com.spire.presentation.packages.sprwvn)(recoveredValue82)).get((int)(3));
               java.lang.Byte recoveredValue84 = (java.lang.Byte)((java.lang.Object)(recoveredValue83));
               byte recoveredValue85 = ((java.lang.Byte)(recoveredValue84)).byteValue();
               int recoveredValue86 = (recoveredValue85 & 255);
               int recoveredValue87 = (recoveredValue86 << 8);
               int recoveredValue88 = (recoveredValue81 + recoveredValue87);
               ((com.spire.presentation.packages.sprjrq)(this)).spr_u2018_ = recoveredValue88;
               int recoveredValue89 = ((com.spire.presentation.packages.sprjrq)(this)).spr_u2018_;
               com.spire.presentation.packages.sprwvn recoveredValue90 = ((com.spire.presentation.packages.sprjrq)(this)).spr_u2026_;
               java.lang.Object recoveredValue91 = ((com.spire.presentation.packages.sprwvn)(recoveredValue90)).get((int)(2));
               java.lang.Byte recoveredValue92 = (java.lang.Byte)((java.lang.Object)(recoveredValue91));
               byte recoveredValue93 = ((java.lang.Byte)(recoveredValue92)).byteValue();
               int recoveredValue94 = (recoveredValue93 & 255);
               int recoveredValue95 = (recoveredValue89 + recoveredValue94);
               ((com.spire.presentation.packages.sprjrq)(this)).spr_u2018_ = recoveredValue95;
               com.spire.presentation.packages.sprwvn recoveredValue96 = ((com.spire.presentation.packages.sprjrq)(this)).spr_u2026_;
               ((com.spire.presentation.packages.sprwvn)(recoveredValue96)).clear();
               recoveredValue129 = (int)(recoveredValue58);
recoveredValue130 = (int)(recoveredValue3);
recoveredValue131 = (int)(recoveredValue58);
               break joinrecoveredValue24;
            }
         }
      } else {
         int recoveredValue98 = 0;
         byte[] recoveredValue99 = new byte[1];
         recoveredValue99[0] = (byte)(recoveredValue98);
         byte[] recoveredValue100 = recoveredValue99;
         byte[] recoveredValue101 = ((com.spire.presentation.packages.sprmuq)(this)).spr_u00B6_;
         byte recoveredValue102 = recoveredValue101[arg0];
         boolean recoveredValue103 = this.spr_u2504__u252F_((byte)(recoveredValue102), (byte[])(recoveredValue100));
         boolean recoveredValue104 = recoveredValue103;
         byte recoveredValue105 = recoveredValue100[0];
         byte recoveredValue106 = recoveredValue105;
         int recoveredValue126;
         int recoveredValue127;
         joinrecoveredValue107: {
   if ((recoveredValue104 ? 1 : 0) == 0) {
            recoveredValue126 = (int)(recoveredValue0);
   recoveredValue127 = (int)(recoveredValue3);
            break joinrecoveredValue107;
         } else {
            byte[] recoveredValue109 = ((com.spire.presentation.packages.sprjrq)(this)).spr_u203C_;
            int recoveredValue110 = ((com.spire.presentation.packages.sprjrq)(this)).spr_u2020_;
            int recoveredValue111 = (recoveredValue110 + 1);
            ((com.spire.presentation.packages.sprjrq)(this)).spr_u2020_ = recoveredValue111;
            recoveredValue109[recoveredValue110] = recoveredValue106;
            int recoveredValue112 = ((com.spire.presentation.packages.sprjrq)(this)).spr_u2020_;
            if (recoveredValue112 < 2) {
               recoveredValue126 = (int)(recoveredValue0);
   recoveredValue127 = (int)(recoveredValue3);
               break joinrecoveredValue107;
            } else {
               byte[] recoveredValue114 = ((com.spire.presentation.packages.sprjrq)(this)).spr_u203C_;
               byte recoveredValue115 = recoveredValue114[0];
               int recoveredValue116 = (recoveredValue115 & 255);
               int recoveredValue117 = (16 * recoveredValue116);
               byte[] recoveredValue118 = ((com.spire.presentation.packages.sprjrq)(this)).spr_u203C_;
               byte recoveredValue119 = recoveredValue118[1];
               int recoveredValue120 = (recoveredValue119 & 255);
               int recoveredValue121 = (recoveredValue117 + recoveredValue120);
               byte recoveredValue122 = (byte)(recoveredValue121);
               byte recoveredValue123 = recoveredValue122;
               int recoveredValue124 = 1;
               ((com.spire.presentation.packages.sprjrq)(this)).spr_u2020_ = 0;
               recoveredValue126 = (int)(recoveredValue124);
   recoveredValue127 = (int)(recoveredValue123);
               break joinrecoveredValue107;
            }
         }
         }
         recoveredValue129 = (int)(recoveredValue126);
recoveredValue130 = (int)(recoveredValue127);
recoveredValue131 = (int)(recoveredValue126);
         break joinrecoveredValue24;
      }
      }
      joinrecoveredValue132: {
if (recoveredValue131 == 0) {
         
         break joinrecoveredValue132;
      } else {
         com.spire.presentation.packages.sprewq recoveredValue134 = ((com.spire.presentation.packages.sprjrq)(this)).spr_u201C_;
         com.spire.presentation.packages.sprvjq recoveredValue135 = ((com.spire.presentation.packages.sprjrq)(this)).spr_u201D_;
         byte recoveredValue136 = ((com.spire.presentation.packages.sprvjq)(recoveredValue135)).spr_u25A0__u252F_((byte)((byte)(recoveredValue130)));
         ((com.spire.presentation.packages.sprewq)(recoveredValue134)).spr_u2587__u252C_((byte)(recoveredValue136));
         com.spire.presentation.packages.sprwoq recoveredValue137 = ((com.spire.presentation.packages.sprjrq)(this)).spr_u2531__u00AC_();
         boolean recoveredValue138 = ((com.spire.presentation.packages.sprwoq)(recoveredValue137)).spr_u2327__u252F_();
         if ((recoveredValue138 ? 1 : 0) != 0) {
            
            break joinrecoveredValue132;
         } else {
            int recoveredValue140 = ((com.spire.presentation.packages.sprjrq)(this)).spr_u2018_;
            int recoveredValue141 = (recoveredValue140 - 1);
            ((com.spire.presentation.packages.sprjrq)(this)).spr_u2018_ = recoveredValue141;
            
            break joinrecoveredValue132;
         }
      }
      }
      super.spr_u25A6__u252F_((int)(arg0));
      return;
   }

   public sprjrq(sprwoq sprwoq, sprcsq sprcsq) {
      super(sprwoq, sprcsq);
      byte[] abyte1 = new byte[2];
      boolean flag2 = true;
      this.spr_u203C_ = abyte1;
      byte[][] abyte = new byte[3][];
      boolean flag = true;
      abyte[0] = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */()
         .spr_u2557__u2513_/* $VF was: spr╗┓ */(spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005/\u0014(\u00034\u0012<\u000f6\u0003z\u0003?\u001e?\u0005P"));
      abyte[1] = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */()
         .spr_u2557__u2513_/* $VF was: spr╗┓ */(sprrbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011@\u0000G\u0017[\u0006S\u001bY\u0017\u0015\u0017P\nP\u00118x"));
      abyte[2] = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */()
         .spr_u2557__u2513_/* $VF was: spr╗┓ */(spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005/\u0014(\u00034\u0012<\u000f6\u0003z\u0003?\u001e?\u0005W"));
      super.spr_u2018_ = abyte;
      abyte = new byte[1][];
      boolean flag1 = true;
      abyte[0] = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */()
         .spr_u2557__u2513_/* $VF was: spr╗┓ */(sprrbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0005B\u0005B\u0005B\u0005B\u0005B\u0005B\u0005B\u0005B\u0005B"));
      super.spr_u2026_ = abyte;
      this.spr_u2026_ = new sprwvn(6);
   }

   public byte[] spr_u2582__u2530_/* $VF was: spr▂┰ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2122__u2530_/* $VF was: spr™┰ */() {
      this.spr_u201D_ = new sprvjq(sprorq.spr_u2026_);
      this.spr_u2018_ = 0;
      this.spr_u201C_ = null;
      super.spr_u2122__u2530_/* $VF was: spr™┰ */();
   }

   @Override
   public void spr_u00AC__u252E_/* $VF was: spr¬┮ */() {
      byte[] abyte = new byte[this.spr_u201C_.spr_u00A9__u252C_/* $VF was: spr©┬ */()];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      System.arraycopy(this.spr_u201C_.spr_u2157__uFE3B_/* $VF was: spr⅗︻ */(), 0, this.spr_u2031_, 0, this.spr_u201C_.spr_u00A9__u252C_/* $VF was: spr©┬ */());
      this.spr_u201C_ = null;
      super.spr_u00AC__u252E_/* $VF was: spr¬┮ */();
   }

   private boolean spr_u2504__u252F_(byte arg0, byte[] arg1) {
      arg1[0] = arg0;
      byte recoveredValue0 = arg1[0];
      int recoveredValue1 = (recoveredValue0 & 255);
      if (recoveredValue1 < 48) {
         byte recoveredValue2 = arg1[0];
         int recoveredValue3 = (recoveredValue2 & 255);
         if (recoveredValue3 < 65) {
            byte recoveredValue4 = arg1[0];
            int recoveredValue5 = (recoveredValue4 & 255);
            if (recoveredValue5 < 97) {
               return ((0 & 1) != 0);
            } else {
               byte recoveredValue6 = arg1[0];
               int recoveredValue7 = (recoveredValue6 & 255);
               if (recoveredValue7 > 102) {
                  return ((0 & 1) != 0);
               } else {
                  byte recoveredValue8 = arg1[0];
                  int recoveredValue9 = (recoveredValue8 & 255);
                  int recoveredValue10 = (recoveredValue9 - 87);
                  byte recoveredValue11 = (byte)(recoveredValue10);
                  arg1[0] = recoveredValue11;
                  return ((1 & 1) != 0);
               }
            }
         } else {
            byte recoveredValue12 = arg1[0];
            int recoveredValue13 = (recoveredValue12 & 255);
            if (recoveredValue13 > 70) {
               byte recoveredValue14 = arg1[0];
               int recoveredValue15 = (recoveredValue14 & 255);
               if (recoveredValue15 < 97) {
                  return ((0 & 1) != 0);
               } else {
                  byte recoveredValue16 = arg1[0];
                  int recoveredValue17 = (recoveredValue16 & 255);
                  if (recoveredValue17 > 102) {
                     return ((0 & 1) != 0);
                  } else {
                     byte recoveredValue18 = arg1[0];
                     int recoveredValue19 = (recoveredValue18 & 255);
                     int recoveredValue20 = (recoveredValue19 - 87);
                     byte recoveredValue21 = (byte)(recoveredValue20);
                     arg1[0] = recoveredValue21;
                     return ((1 & 1) != 0);
                  }
               }
            } else {
               byte recoveredValue22 = arg1[0];
               int recoveredValue23 = (recoveredValue22 & 255);
               int recoveredValue24 = (recoveredValue23 - 55);
               byte recoveredValue25 = (byte)(recoveredValue24);
               arg1[0] = recoveredValue25;
               return ((1 & 1) != 0);
            }
         }
      } else {
         byte recoveredValue26 = arg1[0];
         int recoveredValue27 = (recoveredValue26 & 255);
         if (recoveredValue27 > 57) {
            byte recoveredValue28 = arg1[0];
            int recoveredValue29 = (recoveredValue28 & 255);
            if (recoveredValue29 < 65) {
               byte recoveredValue30 = arg1[0];
               int recoveredValue31 = (recoveredValue30 & 255);
               if (recoveredValue31 < 97) {
                  return ((0 & 1) != 0);
               } else {
                  byte recoveredValue32 = arg1[0];
                  int recoveredValue33 = (recoveredValue32 & 255);
                  if (recoveredValue33 > 102) {
                     return ((0 & 1) != 0);
                  } else {
                     byte recoveredValue34 = arg1[0];
                     int recoveredValue35 = (recoveredValue34 & 255);
                     int recoveredValue36 = (recoveredValue35 - 87);
                     byte recoveredValue37 = (byte)(recoveredValue36);
                     arg1[0] = recoveredValue37;
                     return ((1 & 1) != 0);
                  }
               }
            } else {
               byte recoveredValue38 = arg1[0];
               int recoveredValue39 = (recoveredValue38 & 255);
               if (recoveredValue39 > 70) {
                  byte recoveredValue40 = arg1[0];
                  int recoveredValue41 = (recoveredValue40 & 255);
                  if (recoveredValue41 < 97) {
                     return ((0 & 1) != 0);
                  } else {
                     byte recoveredValue42 = arg1[0];
                     int recoveredValue43 = (recoveredValue42 & 255);
                     if (recoveredValue43 > 102) {
                        return ((0 & 1) != 0);
                     } else {
                        byte recoveredValue44 = arg1[0];
                        int recoveredValue45 = (recoveredValue44 & 255);
                        int recoveredValue46 = (recoveredValue45 - 87);
                        byte recoveredValue47 = (byte)(recoveredValue46);
                        arg1[0] = recoveredValue47;
                        return ((1 & 1) != 0);
                     }
                  }
               } else {
                  byte recoveredValue48 = arg1[0];
                  int recoveredValue49 = (recoveredValue48 & 255);
                  int recoveredValue50 = (recoveredValue49 - 55);
                  byte recoveredValue51 = (byte)(recoveredValue50);
                  arg1[0] = recoveredValue51;
                  return ((1 & 1) != 0);
               }
            }
         } else {
            byte recoveredValue52 = arg1[0];
            int recoveredValue53 = (recoveredValue52 & 255);
            int recoveredValue54 = (recoveredValue53 - 48);
            byte recoveredValue55 = (byte)(recoveredValue54);
            arg1[0] = recoveredValue55;
            return ((1 & 1) != 0);
         }
      }
   }
}
