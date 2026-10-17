package com.spire.presentation.packages;

@sprtea
public class spryvo {
   private long spr_u00A7_;
   private int spr_u2046_;
   private int spr_u2122_;
   private int[] spr_u2021_;
   private int spr_u2022_;
   private double spr_u00AE_;
   private long spr_u00A9_;
   private int spr_u2019_;
   private static final int spr_u00B6_ = 1;
   private int spr_u201C_;
   private double spr_u2018_;
   private long spr_u2020_;
   private int spr_u2026_;
   private static final int spr_u203C_ = 4;
   private int spr_u201D_;
   private int spr_u2031_ = 32767;

   public boolean spr_u224B__u251C_/* $VF was: spr≋├ */() {
      return this.spr_u2031_ == 2 && this.spr_u2021_.length == 3 && (this.spr_u2021_[0] & 65535) == 16 && (this.spr_u2021_[1] & 65535) == 16 && (this.spr_u2021_[2] & 65535) == 16;
   }

   public int spr_u322E__u20DE__u251B_/* $VF was: spr㈮⃞┛ */() {
      return this.spr_u2031_;
   }

   public static boolean spr_u2508__u251B_/* $VF was: spr┈┛ */(spreen spreen) {
      short short1;
      return (short1 = new sprujo(spreen).spr_u2592__u2503_/* $VF was: spr▒┃ */()) == 18761 || short1 == 19789;
   }

   @sprtea
   public int spr_u2444__u251C_/* $VF was: spr⑄├ */() {
      return this.spr_u2046_;
   }

   public int spr_u3004__u2517_/* $VF was: spr〄┗ */() {
      return this.spr_u2026_ == 0 ? 1 : this.spr_u2026_;
   }

   public double spr_u250A__u251B_/* $VF was: spr┊┛ */() {
      return this.spr_u00AE_;
   }

   public spryvo(byte[] abyte) {
      this(new sprpdja(abyte));
   }

   public spryvo(sprmzo sprmzo) {
      this.spr_u2046_ = 2;
      this.spr_u2019_ = 1;
      this.spr_u2022_ = 1;
      this.spr_u201D_ = 1;
      this.spr_u2122_ = 1;
      this.spr_u201C_ = 4;
      int[] aint = new int[1];
      boolean flag = true;
      aint[0] = 0;
      this.spr_u2021_ = aint;
      this.spr_u2020_ = sprmzo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
      this.spr_u2122__u251B_/* $VF was: spr™┛ */(sprmzo);
   }

   public int spr_u2541__u251B_/* $VF was: spr╁┛ */() {
      return (this.spr_u00A7_ & 4294967295L) != 0L ? (int)(this.spr_u00A7_ & 4294967295L) : 100;
   }

   public static boolean spr_u2018__u251B_/* $VF was: spr‘┛ */(byte[] abyte) {
      sprpdja sprpdja = new sprpdja(abyte);

      try {
         return spr_u2508__u251B_/* $VF was: spr┈┛ */(sprpdja);
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   public spryvo(spreen spreen) {
      this(new sprmzo(spreen));
   }

   public double spr_u246B__u251C_/* $VF was: spr⑫├ */() {
      return this.spr_u2018_;
   }

   public int spr_u257E__u251B_/* $VF was: spr╾┛ */() {
      return (this.spr_u00A9_ & 4294967295L) != 0L ? (int)(this.spr_u00A9_ & 4294967295L) : 100;
   }

   public boolean spr_u2121__u251B_/* $VF was: spr℡┛ */() {
      if (this.spr_u2046_ != 1 && this.spr_u2046_ != 2 && this.spr_u2046_ != 3) {
         return false;
      }

      switch (this.spr_u322E__u20DE__u251B_/* $VF was: spr㈮⃞┛ */()) {
         case 0:
         case 1:

            return this.spr_u2545__u251B_/* $VF was: spr╅┛ */() || this.spr_u253C__u251B_/* $VF was: spr┼┛ */();
         case 2:
            return this.spr_u2534__u251B_/* $VF was: spr┴┛ */();
         case 3:
            return this.spr_uFE34__u251C_/* $VF was: spr︴├ */();
         case 4:
         default:
            return false;
         case 5:
            return this.spr_u2506__u251B_/* $VF was: spr┆┛ */();
      }
   }

   public int spr_u2503__uFEFF__u2014_/* $VF was: spr┃﻿— */() {
      return this.spr_u2019_;
   }

   private boolean spr_u253C__u251B_() {
      int[] recoveredValue0 = this.spr_u2021_;
      int recoveredValue1 = recoveredValue0[0];
      int recoveredValue2 = (recoveredValue1 & 65535);
      if (recoveredValue2 == 4) {
         int recoveredValue3 = 1;
         if (recoveredValue3 == 0) {
            return ((0 & 1) != 0);
         } else {
            boolean recoveredValue4 = this.spr_u2582__u251B_();
            if ((recoveredValue4 ? 1 : 0) == 0) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         }
      } else {
         int[] recoveredValue5 = this.spr_u2021_;
         int recoveredValue6 = recoveredValue5[0];
         int recoveredValue7 = (recoveredValue6 & 65535);
         if (recoveredValue7 == 8) {
            int recoveredValue8 = 1;
            if (recoveredValue8 == 0) {
               return ((0 & 1) != 0);
            } else {
               boolean recoveredValue9 = this.spr_u2582__u251B_();
               if ((recoveredValue9 ? 1 : 0) == 0) {
                  return ((0 & 1) != 0);
               } else {
                  return ((1 & 1) != 0);
               }
            }
         } else {
            int[] recoveredValue10 = this.spr_u2021_;
            int recoveredValue11 = recoveredValue10[0];
            int recoveredValue12 = (recoveredValue11 & 65535);
            if (recoveredValue12 != 16) {
               int recoveredValue13 = 0;
               if (recoveredValue13 == 0) {
                  return ((0 & 1) != 0);
               } else {
                  boolean recoveredValue14 = this.spr_u2582__u251B_();
                  if ((recoveredValue14 ? 1 : 0) == 0) {
                     return ((0 & 1) != 0);
                  } else {
                     return ((1 & 1) != 0);
                  }
               }
            } else {
               int recoveredValue15 = 1;
               if (recoveredValue15 == 0) {
                  return ((0 & 1) != 0);
               } else {
                  boolean recoveredValue16 = this.spr_u2582__u251B_();
                  if ((recoveredValue16 ? 1 : 0) == 0) {
                     return ((0 & 1) != 0);
                  } else {
                     return ((1 & 1) != 0);
                  }
               }
            }
         }
      }
   }

   private boolean spr_u2545__u251B_() {
      int[] recoveredValue0 = this.spr_u2021_;
      int recoveredValue1 = recoveredValue0[0];
      int recoveredValue2 = (recoveredValue1 & 65535);
      if (recoveredValue2 != 0) {
         return ((0 & 1) != 0);
      } else {
         boolean recoveredValue3 = this.spr_u203B__u251B_();
         if ((recoveredValue3 ? 1 : 0) == 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   private boolean spr_u2534__u251B_() {
      int recoveredValue0 = this.spr_u2022_;
      if (recoveredValue0 == 1) {
         boolean recoveredValue1 = this.spr_u2449__u251B_();
         if ((recoveredValue1 ? 1 : 0) != 0) {
            boolean recoveredValue2 = this.spr_u06E9__u251B_();
            return recoveredValue2;
         } else {
            return ((0 & 1) != 0);
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   private boolean spr_u2506__u251B_() {
      int recoveredValue0 = this.spr_u2022_;
      if (recoveredValue0 == 1) {
         boolean recoveredValue1 = this.spr_u2476__u251B_();
         if ((recoveredValue1 ? 1 : 0) != 0) {
            boolean recoveredValue2 = this.spr_u2326__u251C_();
            if ((recoveredValue2 ? 1 : 0) != 0) {
               boolean recoveredValue3 = this.spr_u06E9__u251B_();
               return recoveredValue3;
            } else {
               return ((0 & 1) != 0);
            }
         } else {
            return ((0 & 1) != 0);
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   private boolean spr_uFE34__u251C_() {
      int[] recoveredValue0 = this.spr_u2021_;
      int recoveredValue1 = recoveredValue0[0];
      int recoveredValue2 = (recoveredValue1 & 65535);
      if (recoveredValue2 == 1) {
         int recoveredValue3 = 1;
         if (recoveredValue3 == 0) {
            return ((0 & 1) != 0);
         } else {
            boolean recoveredValue4 = this.spr_u201D__u251B_();
            if ((recoveredValue4 ? 1 : 0) == 0) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         }
      } else {
         int[] recoveredValue5 = this.spr_u2021_;
         int recoveredValue6 = recoveredValue5[0];
         int recoveredValue7 = (recoveredValue6 & 65535);
         if (recoveredValue7 == 4) {
            int recoveredValue8 = 1;
            if (recoveredValue8 == 0) {
               return ((0 & 1) != 0);
            } else {
               boolean recoveredValue9 = this.spr_u201D__u251B_();
               if ((recoveredValue9 ? 1 : 0) == 0) {
                  return ((0 & 1) != 0);
               } else {
                  return ((1 & 1) != 0);
               }
            }
         } else {
            int[] recoveredValue10 = this.spr_u2021_;
            int recoveredValue11 = recoveredValue10[0];
            int recoveredValue12 = (recoveredValue11 & 65535);
            if (recoveredValue12 != 8) {
               int recoveredValue13 = 0;
               if (recoveredValue13 == 0) {
                  return ((0 & 1) != 0);
               } else {
                  boolean recoveredValue14 = this.spr_u201D__u251B_();
                  if ((recoveredValue14 ? 1 : 0) == 0) {
                     return ((0 & 1) != 0);
                  } else {
                     return ((1 & 1) != 0);
                  }
               }
            } else {
               int recoveredValue15 = 1;
               if (recoveredValue15 == 0) {
                  return ((0 & 1) != 0);
               } else {
                  boolean recoveredValue16 = this.spr_u201D__u251B_();
                  if ((recoveredValue16 ? 1 : 0) == 0) {
                     return ((0 & 1) != 0);
                  } else {
                     return ((1 & 1) != 0);
                  }
               }
            }
         }
      }
   }

   private boolean spr_u2326__u251C_() {
      int recoveredValue0 = this.spr_u201D_;
      if (recoveredValue0 != 1) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue1 = this.spr_u201C_;
         if (recoveredValue1 != 4) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   private boolean spr_u06E9__u251B_() {
      int[] recoveredValue0 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2021_;
      int recoveredValue1 = recoveredValue0.length;
      int recoveredValue2 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2122_;
      int recoveredValue3 = (recoveredValue2 & 65535);
      if (recoveredValue1 == recoveredValue3) {
         int[] recoveredValue4 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2021_;
         int recoveredValue5 = recoveredValue4[0];
         int recoveredValue6 = (recoveredValue5 & 65535);
         if (recoveredValue6 == 8) {
            int recoveredValue7 = 1;
            int recoveredValue8 = 0;
            int recoveredValue9 = (int)(recoveredValue7);
            int recoveredValue10 = (int)(recoveredValue8);
            int recoveredValue11 = (int)(0);
            looprecoveredValue12: while (true) {
               int[] recoveredValue13 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2021_;
               int recoveredValue14 = recoveredValue13.length;
               if (recoveredValue11 >= recoveredValue14) {
                  return ((recoveredValue9 & 1) != 0);
               } else {
                  if (recoveredValue9 == 0) {
                     int recoveredValue15 = 0;
                     int recoveredValue16 = recoveredValue10 + (1);
                     int recoveredValue17 = (int)(recoveredValue15);
                     int recoveredValue18 = (int)(recoveredValue16);
                     int recoveredValue19 = (int)(recoveredValue16);
                     recoveredValue9 = recoveredValue17;
                     recoveredValue10 = recoveredValue18;
                     recoveredValue11 = recoveredValue19;
                     continue looprecoveredValue12;
                  } else {
                     int[] recoveredValue20 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2021_;
                     int recoveredValue21 = recoveredValue20[recoveredValue10];
                     int[] recoveredValue22 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2021_;
                     int recoveredValue23 = recoveredValue22[0];
                     if (recoveredValue21 != recoveredValue23) {
                        int recoveredValue24 = 0;
                        int recoveredValue25 = recoveredValue10 + (1);
                        int recoveredValue26 = (int)(recoveredValue24);
                        int recoveredValue27 = (int)(recoveredValue25);
                        int recoveredValue28 = (int)(recoveredValue25);
                        recoveredValue9 = recoveredValue26;
                        recoveredValue10 = recoveredValue27;
                        recoveredValue11 = recoveredValue28;
                        continue looprecoveredValue12;
                     } else {
                        int recoveredValue29 = 1;
                        int recoveredValue30 = recoveredValue10 + (1);
                        int recoveredValue31 = (int)(recoveredValue29);
                        int recoveredValue32 = (int)(recoveredValue30);
                        int recoveredValue33 = (int)(recoveredValue30);
                        recoveredValue9 = recoveredValue31;
                        recoveredValue10 = recoveredValue32;
                        recoveredValue11 = recoveredValue33;
                        continue looprecoveredValue12;
                     }
                  }
               }
            }
         } else {
            int[] recoveredValue34 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2021_;
            int recoveredValue35 = recoveredValue34[0];
            int recoveredValue36 = (recoveredValue35 & 65535);
            if (recoveredValue36 != 16) {
               int recoveredValue37 = 0;
               int recoveredValue38 = 0;
               int recoveredValue39 = (int)(recoveredValue37);
               int recoveredValue40 = (int)(recoveredValue38);
               int recoveredValue41 = (int)(0);
               looprecoveredValue42: while (true) {
                  int[] recoveredValue43 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2021_;
                  int recoveredValue44 = recoveredValue43.length;
                  if (recoveredValue41 >= recoveredValue44) {
                     return ((recoveredValue39 & 1) != 0);
                  } else {
                     if (recoveredValue39 == 0) {
                        int recoveredValue45 = 0;
                        int recoveredValue46 = recoveredValue40 + (1);
                        int recoveredValue47 = (int)(recoveredValue45);
                        int recoveredValue48 = (int)(recoveredValue46);
                        int recoveredValue49 = (int)(recoveredValue46);
                        recoveredValue39 = recoveredValue47;
                        recoveredValue40 = recoveredValue48;
                        recoveredValue41 = recoveredValue49;
                        continue looprecoveredValue42;
                     } else {
                        int[] recoveredValue50 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2021_;
                        int recoveredValue51 = recoveredValue50[recoveredValue40];
                        int[] recoveredValue52 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2021_;
                        int recoveredValue53 = recoveredValue52[0];
                        if (recoveredValue51 != recoveredValue53) {
                           int recoveredValue54 = 0;
                           int recoveredValue55 = recoveredValue40 + (1);
                           int recoveredValue56 = (int)(recoveredValue54);
                           int recoveredValue57 = (int)(recoveredValue55);
                           int recoveredValue58 = (int)(recoveredValue55);
                           recoveredValue39 = recoveredValue56;
                           recoveredValue40 = recoveredValue57;
                           recoveredValue41 = recoveredValue58;
                           continue looprecoveredValue42;
                        } else {
                           int recoveredValue59 = 1;
                           int recoveredValue60 = recoveredValue40 + (1);
                           int recoveredValue61 = (int)(recoveredValue59);
                           int recoveredValue62 = (int)(recoveredValue60);
                           int recoveredValue63 = (int)(recoveredValue60);
                           recoveredValue39 = recoveredValue61;
                           recoveredValue40 = recoveredValue62;
                           recoveredValue41 = recoveredValue63;
                           continue looprecoveredValue42;
                        }
                     }
                  }
               }
            } else {
               int recoveredValue64 = 1;
               int recoveredValue65 = 0;
               int recoveredValue66 = (int)(recoveredValue64);
               int recoveredValue67 = (int)(recoveredValue65);
               int recoveredValue68 = (int)(0);
               looprecoveredValue69: while (true) {
                  int[] recoveredValue70 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2021_;
                  int recoveredValue71 = recoveredValue70.length;
                  if (recoveredValue68 >= recoveredValue71) {
                     return ((recoveredValue66 & 1) != 0);
                  } else {
                     if (recoveredValue66 == 0) {
                        int recoveredValue72 = 0;
                        int recoveredValue73 = recoveredValue67 + (1);
                        int recoveredValue74 = (int)(recoveredValue72);
                        int recoveredValue75 = (int)(recoveredValue73);
                        int recoveredValue76 = (int)(recoveredValue73);
                        recoveredValue66 = recoveredValue74;
                        recoveredValue67 = recoveredValue75;
                        recoveredValue68 = recoveredValue76;
                        continue looprecoveredValue69;
                     } else {
                        int[] recoveredValue77 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2021_;
                        int recoveredValue78 = recoveredValue77[recoveredValue67];
                        int[] recoveredValue79 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2021_;
                        int recoveredValue80 = recoveredValue79[0];
                        if (recoveredValue78 != recoveredValue80) {
                           int recoveredValue81 = 0;
                           int recoveredValue82 = recoveredValue67 + (1);
                           int recoveredValue83 = (int)(recoveredValue81);
                           int recoveredValue84 = (int)(recoveredValue82);
                           int recoveredValue85 = (int)(recoveredValue82);
                           recoveredValue66 = recoveredValue83;
                           recoveredValue67 = recoveredValue84;
                           recoveredValue68 = recoveredValue85;
                           continue looprecoveredValue69;
                        } else {
                           int recoveredValue86 = 1;
                           int recoveredValue87 = recoveredValue67 + (1);
                           int recoveredValue88 = (int)(recoveredValue86);
                           int recoveredValue89 = (int)(recoveredValue87);
                           int recoveredValue90 = (int)(recoveredValue87);
                           recoveredValue66 = recoveredValue88;
                           recoveredValue67 = recoveredValue89;
                           recoveredValue68 = recoveredValue90;
                           continue looprecoveredValue69;
                        }
                     }
                  }
               }
            }
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   private boolean spr_u201D__u251B_() {
      int recoveredValue0 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2019_;
      switch (recoveredValue0) {
         case 1: case 5: case 32773: {
         int recoveredValue1 = (int)(1);
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               int recoveredValue3 = (int)(recoveredValue1);
               recoveredValue1 = recoveredValue3;
               continue looprecoveredValue2;
            } else {
               return ((recoveredValue1 & 1) != 0);
            }
         }
         }
         default: {
         return ((0 & 1) != 0);
         }
      }
   }

   private boolean spr_u2449__u251B_() {
      int recoveredValue0 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2019_;
      switch (recoveredValue0) {
         case 1: case 5: case 6: case 32773: {
         int recoveredValue1 = (int)(1);
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               int recoveredValue3 = (int)(recoveredValue1);
               recoveredValue1 = recoveredValue3;
               continue looprecoveredValue2;
            } else {
               return ((recoveredValue1 & 1) != 0);
            }
         }
         }
         default: {
         return ((0 & 1) != 0);
         }
      }
   }

   private boolean spr_u2582__u251B_() {
      int recoveredValue0 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2019_;
      switch (recoveredValue0) {
         case 1: case 2: case 32773: {
         int recoveredValue1 = (int)(1);
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               int recoveredValue3 = (int)(recoveredValue1);
               recoveredValue1 = recoveredValue3;
               continue looprecoveredValue2;
            } else {
               return ((recoveredValue1 & 1) != 0);
            }
         }
         }
         default: {
         return ((0 & 1) != 0);
         }
      }
   }

   private boolean spr_u203B__u251B_() {
      int recoveredValue0 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2019_;
      switch (recoveredValue0) {
         case 1: case 2: case 3: case 4: case 5: case 32773: {
         int recoveredValue1 = (int)(1);
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               int recoveredValue3 = (int)(recoveredValue1);
               recoveredValue1 = recoveredValue3;
               continue looprecoveredValue2;
            } else {
               return ((recoveredValue1 & 1) != 0);
            }
         }
         }
         default: {
         return ((0 & 1) != 0);
         }
      }
   }

   private boolean spr_u2476__u251B_() {
      int recoveredValue0 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2019_;
      switch (recoveredValue0) {
         case 1: case 5: case 6: case 32773: {
         int recoveredValue1 = (int)(1);
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               int recoveredValue3 = (int)(recoveredValue1);
               recoveredValue1 = recoveredValue3;
               continue looprecoveredValue2;
            } else {
               return ((recoveredValue1 & 1) != 0);
            }
         }
         }
         default: {
         return ((0 & 1) != 0);
         }
      }
   }

   private void spr_u2122__u251B_(com.spire.presentation.packages.sprmzo arg0) {
      short recoveredValue0 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u2592__u2503_();
      int recoveredValue4;
      joinrecoveredValue1: {
if (recoveredValue0 != 19789) {
         recoveredValue4 = (int)(0);
         break joinrecoveredValue1;
      } else {
         recoveredValue4 = (int)(1);
         break joinrecoveredValue1;
      }
      }
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = com.spire.presentation.packages.spryvo.spr_u21C7__u251B_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
      int recoveredValue7 = (recoveredValue6 & 65535);
      if (!(recoveredValue7 == 42)) {
         return;
      }
      long recoveredValue8 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
      long recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.spreen recoveredValue10 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
      long recoveredValue11 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2020_;
      long recoveredValue12 = (recoveredValue9 & 4294967295L);
      long recoveredValue13 = (recoveredValue11 + recoveredValue12);
      ((com.spire.presentation.packages.spreen)(recoveredValue10)).spr_u25CF__u2501_((long)(recoveredValue13));
      int recoveredValue14 = com.spire.presentation.packages.spryvo.spr_u21C7__u251B_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
      int recoveredValue15 = recoveredValue14;
      com.spire.presentation.packages.spreen recoveredValue16 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
      long recoveredValue17 = ((com.spire.presentation.packages.spreen)(recoveredValue16)).spr_u25A6_();
      long recoveredValue18 = recoveredValue17;
      int recoveredValue19 = 0;
      long recoveredValue20 = (long)(recoveredValue18);
      int recoveredValue21 = (int)(recoveredValue19);
      int recoveredValue22 = (int)(0);
      looprecoveredValue23: while (true) {
         int recoveredValue24 = (recoveredValue15 & 65535);
         if (recoveredValue22 >= recoveredValue24) {
            return;
         } else {
            com.spire.presentation.packages.spreen recoveredValue25 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
            ((com.spire.presentation.packages.spreen)(recoveredValue25)).spr_u25CF__u2501_((long)(recoveredValue20));
            long recoveredValue26 = (recoveredValue20 + 12L);
            long recoveredValue27 = recoveredValue26;
            int recoveredValue28 = com.spire.presentation.packages.spryvo.spr_u21C7__u251B_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
            int recoveredValue29 = recoveredValue28;
            int recoveredValue30 = com.spire.presentation.packages.spryvo.spr_u21C7__u251B_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
            int recoveredValue31 = recoveredValue30;
            long recoveredValue32 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
            long recoveredValue33 = recoveredValue32;
            int recoveredValue34 = (recoveredValue31 & 65535);
            joinrecoveredValue35: {
      if (recoveredValue34 == 1) {
               long recoveredValue36 = (recoveredValue33 & 4294967295L);
               int recoveredValue37 = (recoveredValue36 > 4L ? 1 : recoveredValue36 == 4L ? 0 : -1);
               if (recoveredValue37 > 0) {
                  long recoveredValue38 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                  long recoveredValue39 = recoveredValue38;
                  com.spire.presentation.packages.spreen recoveredValue40 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
                  long recoveredValue41 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2020_;
                  long recoveredValue42 = (recoveredValue39 & 4294967295L);
                  long recoveredValue43 = (recoveredValue41 + recoveredValue42);
                  ((com.spire.presentation.packages.spreen)(recoveredValue40)).spr_u25CF__u2501_((long)(recoveredValue43));
                  
                  break joinrecoveredValue35;
               } else {
                  int recoveredValue45 = (recoveredValue31 & 65535);
                  if (recoveredValue45 != 3) {
                     int recoveredValue46 = (recoveredValue31 & 65535);
                     if (recoveredValue46 != 4) {
                        int recoveredValue47 = (recoveredValue31 & 65535);
                        if (recoveredValue47 != 5) {
                           
                           break joinrecoveredValue35;
                        } else {
                           long recoveredValue49 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                           long recoveredValue50 = recoveredValue49;
                           com.spire.presentation.packages.spreen recoveredValue51 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
                           long recoveredValue52 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2020_;
                           long recoveredValue53 = (recoveredValue50 & 4294967295L);
                           long recoveredValue54 = (recoveredValue52 + recoveredValue53);
                           ((com.spire.presentation.packages.spreen)(recoveredValue51)).spr_u25CF__u2501_((long)(recoveredValue54));
                           
                           break joinrecoveredValue35;
                        }
                     } else {
                        long recoveredValue56 = (recoveredValue33 & 4294967295L);
                        int recoveredValue57 = (recoveredValue56 > 1L ? 1 : recoveredValue56 == 1L ? 0 : -1);
                        if (recoveredValue57 > 0) {
                           long recoveredValue58 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                           long recoveredValue59 = recoveredValue58;
                           com.spire.presentation.packages.spreen recoveredValue60 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
                           long recoveredValue61 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2020_;
                           long recoveredValue62 = (recoveredValue59 & 4294967295L);
                           long recoveredValue63 = (recoveredValue61 + recoveredValue62);
                           ((com.spire.presentation.packages.spreen)(recoveredValue60)).spr_u25CF__u2501_((long)(recoveredValue63));
                           
                           break joinrecoveredValue35;
                        } else {
                           int recoveredValue65 = (recoveredValue31 & 65535);
                           if (recoveredValue65 != 5) {
                              
                              break joinrecoveredValue35;
                           } else {
                              long recoveredValue67 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                              long recoveredValue68 = recoveredValue67;
                              com.spire.presentation.packages.spreen recoveredValue69 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
                              long recoveredValue70 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2020_;
                              long recoveredValue71 = (recoveredValue68 & 4294967295L);
                              long recoveredValue72 = (recoveredValue70 + recoveredValue71);
                              ((com.spire.presentation.packages.spreen)(recoveredValue69)).spr_u25CF__u2501_((long)(recoveredValue72));
                              
                              break joinrecoveredValue35;
                           }
                        }
                     }
                  } else {
                     long recoveredValue74 = (recoveredValue33 & 4294967295L);
                     int recoveredValue75 = (recoveredValue74 > 2L ? 1 : recoveredValue74 == 2L ? 0 : -1);
                     if (recoveredValue75 > 0) {
                        long recoveredValue76 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                        long recoveredValue77 = recoveredValue76;
                        com.spire.presentation.packages.spreen recoveredValue78 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
                        long recoveredValue79 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2020_;
                        long recoveredValue80 = (recoveredValue77 & 4294967295L);
                        long recoveredValue81 = (recoveredValue79 + recoveredValue80);
                        ((com.spire.presentation.packages.spreen)(recoveredValue78)).spr_u25CF__u2501_((long)(recoveredValue81));
                        
                        break joinrecoveredValue35;
                     } else {
                        int recoveredValue83 = (recoveredValue31 & 65535);
                        if (recoveredValue83 != 4) {
                           int recoveredValue84 = (recoveredValue31 & 65535);
                           if (recoveredValue84 != 5) {
                              
                              break joinrecoveredValue35;
                           } else {
                              long recoveredValue86 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                              long recoveredValue87 = recoveredValue86;
                              com.spire.presentation.packages.spreen recoveredValue88 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
                              long recoveredValue89 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2020_;
                              long recoveredValue90 = (recoveredValue87 & 4294967295L);
                              long recoveredValue91 = (recoveredValue89 + recoveredValue90);
                              ((com.spire.presentation.packages.spreen)(recoveredValue88)).spr_u25CF__u2501_((long)(recoveredValue91));
                              
                              break joinrecoveredValue35;
                           }
                        } else {
                           long recoveredValue93 = (recoveredValue33 & 4294967295L);
                           int recoveredValue94 = (recoveredValue93 > 1L ? 1 : recoveredValue93 == 1L ? 0 : -1);
                           if (recoveredValue94 > 0) {
                              long recoveredValue95 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                              long recoveredValue96 = recoveredValue95;
                              com.spire.presentation.packages.spreen recoveredValue97 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
                              long recoveredValue98 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2020_;
                              long recoveredValue99 = (recoveredValue96 & 4294967295L);
                              long recoveredValue100 = (recoveredValue98 + recoveredValue99);
                              ((com.spire.presentation.packages.spreen)(recoveredValue97)).spr_u25CF__u2501_((long)(recoveredValue100));
                              
                              break joinrecoveredValue35;
                           } else {
                              int recoveredValue102 = (recoveredValue31 & 65535);
                              if (recoveredValue102 != 5) {
                                 
                                 break joinrecoveredValue35;
                              } else {
                                 long recoveredValue104 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                                 long recoveredValue105 = recoveredValue104;
                                 com.spire.presentation.packages.spreen recoveredValue106 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
                                 long recoveredValue107 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2020_;
                                 long recoveredValue108 = (recoveredValue105 & 4294967295L);
                                 long recoveredValue109 = (recoveredValue107 + recoveredValue108);
                                 ((com.spire.presentation.packages.spreen)(recoveredValue106)).spr_u25CF__u2501_((long)(recoveredValue109));
                                 
                                 break joinrecoveredValue35;
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue111 = (recoveredValue31 & 65535);
               if (recoveredValue111 != 2) {
                  int recoveredValue112 = (recoveredValue31 & 65535);
                  if (recoveredValue112 != 3) {
                     int recoveredValue113 = (recoveredValue31 & 65535);
                     if (recoveredValue113 != 4) {
                        int recoveredValue114 = (recoveredValue31 & 65535);
                        if (recoveredValue114 != 5) {
                           
                           break joinrecoveredValue35;
                        } else {
                           long recoveredValue116 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                           long recoveredValue117 = recoveredValue116;
                           com.spire.presentation.packages.spreen recoveredValue118 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
                           long recoveredValue119 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2020_;
                           long recoveredValue120 = (recoveredValue117 & 4294967295L);
                           long recoveredValue121 = (recoveredValue119 + recoveredValue120);
                           ((com.spire.presentation.packages.spreen)(recoveredValue118)).spr_u25CF__u2501_((long)(recoveredValue121));
                           
                           break joinrecoveredValue35;
                        }
                     } else {
                        long recoveredValue123 = (recoveredValue33 & 4294967295L);
                        int recoveredValue124 = (recoveredValue123 > 1L ? 1 : recoveredValue123 == 1L ? 0 : -1);
                        if (recoveredValue124 > 0) {
                           long recoveredValue125 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                           long recoveredValue126 = recoveredValue125;
                           com.spire.presentation.packages.spreen recoveredValue127 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
                           long recoveredValue128 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2020_;
                           long recoveredValue129 = (recoveredValue126 & 4294967295L);
                           long recoveredValue130 = (recoveredValue128 + recoveredValue129);
                           ((com.spire.presentation.packages.spreen)(recoveredValue127)).spr_u25CF__u2501_((long)(recoveredValue130));
                           
                           break joinrecoveredValue35;
                        } else {
                           int recoveredValue132 = (recoveredValue31 & 65535);
                           if (recoveredValue132 != 5) {
                              
                              break joinrecoveredValue35;
                           } else {
                              long recoveredValue134 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                              long recoveredValue135 = recoveredValue134;
                              com.spire.presentation.packages.spreen recoveredValue136 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
                              long recoveredValue137 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2020_;
                              long recoveredValue138 = (recoveredValue135 & 4294967295L);
                              long recoveredValue139 = (recoveredValue137 + recoveredValue138);
                              ((com.spire.presentation.packages.spreen)(recoveredValue136)).spr_u25CF__u2501_((long)(recoveredValue139));
                              
                              break joinrecoveredValue35;
                           }
                        }
                     }
                  } else {
                     long recoveredValue141 = (recoveredValue33 & 4294967295L);
                     int recoveredValue142 = (recoveredValue141 > 2L ? 1 : recoveredValue141 == 2L ? 0 : -1);
                     if (recoveredValue142 > 0) {
                        long recoveredValue143 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                        long recoveredValue144 = recoveredValue143;
                        com.spire.presentation.packages.spreen recoveredValue145 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
                        long recoveredValue146 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2020_;
                        long recoveredValue147 = (recoveredValue144 & 4294967295L);
                        long recoveredValue148 = (recoveredValue146 + recoveredValue147);
                        ((com.spire.presentation.packages.spreen)(recoveredValue145)).spr_u25CF__u2501_((long)(recoveredValue148));
                        
                        break joinrecoveredValue35;
                     } else {
                        int recoveredValue150 = (recoveredValue31 & 65535);
                        if (recoveredValue150 != 4) {
                           int recoveredValue151 = (recoveredValue31 & 65535);
                           if (recoveredValue151 != 5) {
                              
                              break joinrecoveredValue35;
                           } else {
                              long recoveredValue153 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                              long recoveredValue154 = recoveredValue153;
                              com.spire.presentation.packages.spreen recoveredValue155 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
                              long recoveredValue156 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2020_;
                              long recoveredValue157 = (recoveredValue154 & 4294967295L);
                              long recoveredValue158 = (recoveredValue156 + recoveredValue157);
                              ((com.spire.presentation.packages.spreen)(recoveredValue155)).spr_u25CF__u2501_((long)(recoveredValue158));
                              
                              break joinrecoveredValue35;
                           }
                        } else {
                           long recoveredValue160 = (recoveredValue33 & 4294967295L);
                           int recoveredValue161 = (recoveredValue160 > 1L ? 1 : recoveredValue160 == 1L ? 0 : -1);
                           if (recoveredValue161 > 0) {
                              long recoveredValue162 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                              long recoveredValue163 = recoveredValue162;
                              com.spire.presentation.packages.spreen recoveredValue164 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
                              long recoveredValue165 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2020_;
                              long recoveredValue166 = (recoveredValue163 & 4294967295L);
                              long recoveredValue167 = (recoveredValue165 + recoveredValue166);
                              ((com.spire.presentation.packages.spreen)(recoveredValue164)).spr_u25CF__u2501_((long)(recoveredValue167));
                              
                              break joinrecoveredValue35;
                           } else {
                              int recoveredValue169 = (recoveredValue31 & 65535);
                              if (recoveredValue169 != 5) {
                                 
                                 break joinrecoveredValue35;
                              } else {
                                 long recoveredValue171 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                                 long recoveredValue172 = recoveredValue171;
                                 com.spire.presentation.packages.spreen recoveredValue173 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
                                 long recoveredValue174 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2020_;
                                 long recoveredValue175 = (recoveredValue172 & 4294967295L);
                                 long recoveredValue176 = (recoveredValue174 + recoveredValue175);
                                 ((com.spire.presentation.packages.spreen)(recoveredValue173)).spr_u25CF__u2501_((long)(recoveredValue176));
                                 
                                 break joinrecoveredValue35;
                              }
                           }
                        }
                     }
                  }
               } else {
                  long recoveredValue178 = (recoveredValue33 & 4294967295L);
                  int recoveredValue179 = (recoveredValue178 > 4L ? 1 : recoveredValue178 == 4L ? 0 : -1);
                  if (recoveredValue179 > 0) {
                     long recoveredValue180 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                     long recoveredValue181 = recoveredValue180;
                     com.spire.presentation.packages.spreen recoveredValue182 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
                     long recoveredValue183 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2020_;
                     long recoveredValue184 = (recoveredValue181 & 4294967295L);
                     long recoveredValue185 = (recoveredValue183 + recoveredValue184);
                     ((com.spire.presentation.packages.spreen)(recoveredValue182)).spr_u25CF__u2501_((long)(recoveredValue185));
                     
                     break joinrecoveredValue35;
                  } else {
                     int recoveredValue187 = (recoveredValue31 & 65535);
                     if (recoveredValue187 != 3) {
                        int recoveredValue188 = (recoveredValue31 & 65535);
                        if (recoveredValue188 != 4) {
                           int recoveredValue189 = (recoveredValue31 & 65535);
                           if (recoveredValue189 != 5) {
                              
                              break joinrecoveredValue35;
                           } else {
                              long recoveredValue191 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                              long recoveredValue192 = recoveredValue191;
                              com.spire.presentation.packages.spreen recoveredValue193 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
                              long recoveredValue194 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2020_;
                              long recoveredValue195 = (recoveredValue192 & 4294967295L);
                              long recoveredValue196 = (recoveredValue194 + recoveredValue195);
                              ((com.spire.presentation.packages.spreen)(recoveredValue193)).spr_u25CF__u2501_((long)(recoveredValue196));
                              
                              break joinrecoveredValue35;
                           }
                        } else {
                           long recoveredValue198 = (recoveredValue33 & 4294967295L);
                           int recoveredValue199 = (recoveredValue198 > 1L ? 1 : recoveredValue198 == 1L ? 0 : -1);
                           if (recoveredValue199 > 0) {
                              long recoveredValue200 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                              long recoveredValue201 = recoveredValue200;
                              com.spire.presentation.packages.spreen recoveredValue202 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
                              long recoveredValue203 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2020_;
                              long recoveredValue204 = (recoveredValue201 & 4294967295L);
                              long recoveredValue205 = (recoveredValue203 + recoveredValue204);
                              ((com.spire.presentation.packages.spreen)(recoveredValue202)).spr_u25CF__u2501_((long)(recoveredValue205));
                              
                              break joinrecoveredValue35;
                           } else {
                              int recoveredValue207 = (recoveredValue31 & 65535);
                              if (recoveredValue207 != 5) {
                                 
                                 break joinrecoveredValue35;
                              } else {
                                 long recoveredValue209 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                                 long recoveredValue210 = recoveredValue209;
                                 com.spire.presentation.packages.spreen recoveredValue211 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
                                 long recoveredValue212 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2020_;
                                 long recoveredValue213 = (recoveredValue210 & 4294967295L);
                                 long recoveredValue214 = (recoveredValue212 + recoveredValue213);
                                 ((com.spire.presentation.packages.spreen)(recoveredValue211)).spr_u25CF__u2501_((long)(recoveredValue214));
                                 
                                 break joinrecoveredValue35;
                              }
                           }
                        }
                     } else {
                        long recoveredValue216 = (recoveredValue33 & 4294967295L);
                        int recoveredValue217 = (recoveredValue216 > 2L ? 1 : recoveredValue216 == 2L ? 0 : -1);
                        if (recoveredValue217 > 0) {
                           long recoveredValue218 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                           long recoveredValue219 = recoveredValue218;
                           com.spire.presentation.packages.spreen recoveredValue220 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
                           long recoveredValue221 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2020_;
                           long recoveredValue222 = (recoveredValue219 & 4294967295L);
                           long recoveredValue223 = (recoveredValue221 + recoveredValue222);
                           ((com.spire.presentation.packages.spreen)(recoveredValue220)).spr_u25CF__u2501_((long)(recoveredValue223));
                           
                           break joinrecoveredValue35;
                        } else {
                           int recoveredValue225 = (recoveredValue31 & 65535);
                           if (recoveredValue225 != 4) {
                              int recoveredValue226 = (recoveredValue31 & 65535);
                              if (recoveredValue226 != 5) {
                                 
                                 break joinrecoveredValue35;
                              } else {
                                 long recoveredValue228 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                                 long recoveredValue229 = recoveredValue228;
                                 com.spire.presentation.packages.spreen recoveredValue230 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
                                 long recoveredValue231 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2020_;
                                 long recoveredValue232 = (recoveredValue229 & 4294967295L);
                                 long recoveredValue233 = (recoveredValue231 + recoveredValue232);
                                 ((com.spire.presentation.packages.spreen)(recoveredValue230)).spr_u25CF__u2501_((long)(recoveredValue233));
                                 
                                 break joinrecoveredValue35;
                              }
                           } else {
                              long recoveredValue235 = (recoveredValue33 & 4294967295L);
                              int recoveredValue236 = (recoveredValue235 > 1L ? 1 : recoveredValue235 == 1L ? 0 : -1);
                              if (recoveredValue236 > 0) {
                                 long recoveredValue237 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                                 long recoveredValue238 = recoveredValue237;
                                 com.spire.presentation.packages.spreen recoveredValue239 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
                                 long recoveredValue240 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2020_;
                                 long recoveredValue241 = (recoveredValue238 & 4294967295L);
                                 long recoveredValue242 = (recoveredValue240 + recoveredValue241);
                                 ((com.spire.presentation.packages.spreen)(recoveredValue239)).spr_u25CF__u2501_((long)(recoveredValue242));
                                 
                                 break joinrecoveredValue35;
                              } else {
                                 int recoveredValue244 = (recoveredValue31 & 65535);
                                 if (recoveredValue244 != 5) {
                                    
                                    break joinrecoveredValue35;
                                 } else {
                                    long recoveredValue246 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                                    long recoveredValue247 = recoveredValue246;
                                    com.spire.presentation.packages.spreen recoveredValue248 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u251A__u250B_();
                                    long recoveredValue249 = ((com.spire.presentation.packages.spryvo)(this)).spr_u2020_;
                                    long recoveredValue250 = (recoveredValue247 & 4294967295L);
                                    long recoveredValue251 = (recoveredValue249 + recoveredValue250);
                                    ((com.spire.presentation.packages.spreen)(recoveredValue248)).spr_u25CF__u2501_((long)(recoveredValue251));
                                    
                                    break joinrecoveredValue35;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
            }
            switch (recoveredValue29) {
               case 256: {
               com.spire.presentation.packages.spryvo recoveredValue253 = (com.spire.presentation.packages.spryvo)(this);
               looprecoveredValue254: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.spryvo recoveredValue255 = (com.spire.presentation.packages.spryvo)(recoveredValue253);
                     recoveredValue253 = recoveredValue255;
                     continue looprecoveredValue254;
                  } else {
                     int recoveredValue256 = (recoveredValue31 & 65535);
                     long recoveredValue263;
                     joinrecoveredValue257: {
               if (recoveredValue256 != 3) {
                        long recoveredValue258 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                        recoveredValue263 = (long)(recoveredValue258);
                        break joinrecoveredValue257;
                     } else {
                        int recoveredValue260 = com.spire.presentation.packages.spryvo.spr_u21C7__u251B_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                        long recoveredValue261 = (long)(recoveredValue260);
                        recoveredValue263 = (long)(recoveredValue261);
                        break joinrecoveredValue257;
                     }
                     }
                     ((com.spire.presentation.packages.spryvo)(recoveredValue253)).spr_u00A9_ = recoveredValue263;
                     int recoveredValue264 = recoveredValue21 + (1);
                     long recoveredValue265 = (long)(recoveredValue27);
                     int recoveredValue266 = (int)(recoveredValue264);
                     int recoveredValue267 = (int)(recoveredValue264);
                     recoveredValue20 = recoveredValue265;
                     recoveredValue21 = recoveredValue266;
                     recoveredValue22 = recoveredValue267;
                     continue looprecoveredValue23;
                  }
               }
               }
               case 257: {
               int recoveredValue268 = (recoveredValue31 & 65535);
               long recoveredValue275;
               joinrecoveredValue269: {
         if (recoveredValue268 != 3) {
                  long recoveredValue270 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                  recoveredValue275 = (long)(recoveredValue270);
                  break joinrecoveredValue269;
               } else {
                  int recoveredValue272 = com.spire.presentation.packages.spryvo.spr_u21C7__u251B_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
                  long recoveredValue273 = (long)(recoveredValue272);
                  recoveredValue275 = (long)(recoveredValue273);
                  break joinrecoveredValue269;
               }
               }
               ((com.spire.presentation.packages.spryvo)(this)).spr_u00A7_ = recoveredValue275;
               int recoveredValue276 = recoveredValue21 + (1);
               long recoveredValue277 = (long)(recoveredValue27);
               int recoveredValue278 = (int)(recoveredValue276);
               int recoveredValue279 = (int)(recoveredValue276);
               recoveredValue20 = recoveredValue277;
               recoveredValue21 = recoveredValue278;
               recoveredValue22 = recoveredValue279;
               continue looprecoveredValue23;
               }
               case 258: {
               int[] recoveredValue280 = com.spire.presentation.packages.spryvo.spr_u232D__u251B_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)), (long)(recoveredValue33));
               ((com.spire.presentation.packages.spryvo)(this)).spr_u2021_ = recoveredValue280;
               int recoveredValue281 = recoveredValue21 + (1);
               long recoveredValue282 = (long)(recoveredValue27);
               int recoveredValue283 = (int)(recoveredValue281);
               int recoveredValue284 = (int)(recoveredValue281);
               recoveredValue20 = recoveredValue282;
               recoveredValue21 = recoveredValue283;
               recoveredValue22 = recoveredValue284;
               continue looprecoveredValue23;
               }
               case 259: {
               int recoveredValue285 = com.spire.presentation.packages.spryvo.spr_u21C7__u251B_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
               int recoveredValue286 = (recoveredValue285 & 65535);
               ((com.spire.presentation.packages.spryvo)(this)).spr_u2019_ = recoveredValue286;
               int recoveredValue287 = recoveredValue21 + (1);
               long recoveredValue288 = (long)(recoveredValue27);
               int recoveredValue289 = (int)(recoveredValue287);
               int recoveredValue290 = (int)(recoveredValue287);
               recoveredValue20 = recoveredValue288;
               recoveredValue21 = recoveredValue289;
               recoveredValue22 = recoveredValue290;
               continue looprecoveredValue23;
               }
               case 262: {
               int recoveredValue291 = com.spire.presentation.packages.spryvo.spr_u21C7__u251B_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
               int recoveredValue292 = (recoveredValue291 & 65535);
               ((com.spire.presentation.packages.spryvo)(this)).spr_u2031_ = recoveredValue292;
               int recoveredValue293 = recoveredValue21 + (1);
               long recoveredValue294 = (long)(recoveredValue27);
               int recoveredValue295 = (int)(recoveredValue293);
               int recoveredValue296 = (int)(recoveredValue293);
               recoveredValue20 = recoveredValue294;
               recoveredValue21 = recoveredValue295;
               recoveredValue22 = recoveredValue296;
               continue looprecoveredValue23;
               }
               case 274: {
               int recoveredValue297 = com.spire.presentation.packages.spryvo.spr_u21C7__u251B_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
               ((com.spire.presentation.packages.spryvo)(this)).spr_u2026_ = recoveredValue297;
               int recoveredValue298 = recoveredValue21 + (1);
               long recoveredValue299 = (long)(recoveredValue27);
               int recoveredValue300 = (int)(recoveredValue298);
               int recoveredValue301 = (int)(recoveredValue298);
               recoveredValue20 = recoveredValue299;
               recoveredValue21 = recoveredValue300;
               recoveredValue22 = recoveredValue301;
               continue looprecoveredValue23;
               }
               case 277: {
               int recoveredValue302 = com.spire.presentation.packages.spryvo.spr_u21C7__u251B_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
               ((com.spire.presentation.packages.spryvo)(this)).spr_u2122_ = recoveredValue302;
               int recoveredValue303 = recoveredValue21 + (1);
               long recoveredValue304 = (long)(recoveredValue27);
               int recoveredValue305 = (int)(recoveredValue303);
               int recoveredValue306 = (int)(recoveredValue303);
               recoveredValue20 = recoveredValue304;
               recoveredValue21 = recoveredValue305;
               recoveredValue22 = recoveredValue306;
               continue looprecoveredValue23;
               }
               case 282: {
               double recoveredValue307 = com.spire.presentation.packages.spryvo.spr_u2526__u251B_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
               ((com.spire.presentation.packages.spryvo)(this)).spr_u00AE_ = recoveredValue307;
               int recoveredValue308 = recoveredValue21 + (1);
               long recoveredValue309 = (long)(recoveredValue27);
               int recoveredValue310 = (int)(recoveredValue308);
               int recoveredValue311 = (int)(recoveredValue308);
               recoveredValue20 = recoveredValue309;
               recoveredValue21 = recoveredValue310;
               recoveredValue22 = recoveredValue311;
               continue looprecoveredValue23;
               }
               case 283: {
               double recoveredValue312 = com.spire.presentation.packages.spryvo.spr_u2526__u251B_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
               ((com.spire.presentation.packages.spryvo)(this)).spr_u2018_ = recoveredValue312;
               int recoveredValue313 = recoveredValue21 + (1);
               long recoveredValue314 = (long)(recoveredValue27);
               int recoveredValue315 = (int)(recoveredValue313);
               int recoveredValue316 = (int)(recoveredValue313);
               recoveredValue20 = recoveredValue314;
               recoveredValue21 = recoveredValue315;
               recoveredValue22 = recoveredValue316;
               continue looprecoveredValue23;
               }
               case 284: {
               int recoveredValue317 = com.spire.presentation.packages.spryvo.spr_u21C7__u251B_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
               int recoveredValue318 = (recoveredValue317 & 65535);
               ((com.spire.presentation.packages.spryvo)(this)).spr_u2022_ = recoveredValue318;
               int recoveredValue319 = recoveredValue21 + (1);
               long recoveredValue320 = (long)(recoveredValue27);
               int recoveredValue321 = (int)(recoveredValue319);
               int recoveredValue322 = (int)(recoveredValue319);
               recoveredValue20 = recoveredValue320;
               recoveredValue21 = recoveredValue321;
               recoveredValue22 = recoveredValue322;
               continue looprecoveredValue23;
               }
               case 296: {
               int recoveredValue323 = com.spire.presentation.packages.spryvo.spr_u21C7__u251B_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
               int recoveredValue324 = (recoveredValue323 & 65535);
               ((com.spire.presentation.packages.spryvo)(this)).spr_u2046_ = recoveredValue324;
               int recoveredValue325 = recoveredValue21 + (1);
               long recoveredValue326 = (long)(recoveredValue27);
               int recoveredValue327 = (int)(recoveredValue325);
               int recoveredValue328 = (int)(recoveredValue325);
               recoveredValue20 = recoveredValue326;
               recoveredValue21 = recoveredValue327;
               recoveredValue22 = recoveredValue328;
               continue looprecoveredValue23;
               }
               case 332: {
               int recoveredValue329 = com.spire.presentation.packages.spryvo.spr_u21C7__u251B_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
               int recoveredValue330 = (recoveredValue329 & 65535);
               ((com.spire.presentation.packages.spryvo)(this)).spr_u201D_ = recoveredValue330;
               int recoveredValue331 = recoveredValue21 + (1);
               long recoveredValue332 = (long)(recoveredValue27);
               int recoveredValue333 = (int)(recoveredValue331);
               int recoveredValue334 = (int)(recoveredValue331);
               recoveredValue20 = recoveredValue332;
               recoveredValue21 = recoveredValue333;
               recoveredValue22 = recoveredValue334;
               continue looprecoveredValue23;
               }
               case 334: {
               int recoveredValue335 = com.spire.presentation.packages.spryvo.spr_u21C7__u251B_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(((recoveredValue5 & 1) != 0)));
               ((com.spire.presentation.packages.spryvo)(this)).spr_u201C_ = recoveredValue335;
               int recoveredValue336 = recoveredValue21 + (1);
               long recoveredValue337 = (long)(recoveredValue27);
               int recoveredValue338 = (int)(recoveredValue336);
               int recoveredValue339 = (int)(recoveredValue336);
               recoveredValue20 = recoveredValue337;
               recoveredValue21 = recoveredValue338;
               recoveredValue22 = recoveredValue339;
               continue looprecoveredValue23;
               }
               default: {
               int recoveredValue340 = recoveredValue21 + (1);
               long recoveredValue341 = (long)(recoveredValue27);
               int recoveredValue342 = (int)(recoveredValue340);
               int recoveredValue343 = (int)(recoveredValue340);
               recoveredValue20 = recoveredValue341;
               recoveredValue21 = recoveredValue342;
               recoveredValue22 = recoveredValue343;
               continue looprecoveredValue23;
               }
            }
         }
      }
   }

   private static long spr_u2154__u2517_(com.spire.presentation.packages.sprmzo arg0, boolean arg1) {
      long recoveredValue0 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u00AC__u2518_();
      long recoveredValue1 = recoveredValue0;
      if ((arg1 ? 1 : 0) != 0) {
         return (long)(recoveredValue1);
      } else {
         long recoveredValue2 = com.spire.presentation.packages.sproup.spr_u222D__u252B_((long)(recoveredValue1));
         long recoveredValue3 = recoveredValue2;
         return (long)(recoveredValue3);
      }
   }

   private static int spr_u21C7__u251B_(com.spire.presentation.packages.sprmzo arg0, boolean arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u201C__u2514_();
      int recoveredValue1 = recoveredValue0;
      if ((arg1 ? 1 : 0) != 0) {
         return (int)(recoveredValue1);
      } else {
         int recoveredValue2 = com.spire.presentation.packages.sproup.spr_u2555__u252B_((int)(recoveredValue1));
         int recoveredValue3 = recoveredValue2;
         return (int)(recoveredValue3);
      }
   }

   private static double spr_u2526__u251B_(com.spire.presentation.packages.sprmzo arg0, boolean arg1) {
      long recoveredValue0 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(arg1));
      long recoveredValue1 = recoveredValue0;
      long recoveredValue2 = com.spire.presentation.packages.spryvo.spr_u2154__u2517_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(arg1));
      long recoveredValue3 = recoveredValue2;
      long recoveredValue4 = (recoveredValue2 & 4294967295L);
      int recoveredValue5 = (recoveredValue4 > 0L ? 1 : recoveredValue4 == 0L ? 0 : -1);
      if (!(recoveredValue5 == 0)) {
         long recoveredValue6 = (recoveredValue1 & 4294967295L);
         long recoveredValue7 = (recoveredValue3 & 4294967295L);
         long recoveredValue8 = (recoveredValue6 / recoveredValue7);
         double recoveredValue9 = (double)(recoveredValue8);
         return (double)(recoveredValue9);
      }
      return (double)(0.0D);
   }

   private static int[] spr_u232D__u251B_(com.spire.presentation.packages.sprmzo arg0, boolean arg1, long arg2) {
      long recoveredValue0 = (arg2 & 4294967295L);
      int recoveredValue1 = (int)(recoveredValue0);
      int[] recoveredValue2 = new int[recoveredValue1];
      int[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = recoveredValue3.length;
         if (recoveredValue6 >= recoveredValue8) {
            return (int[])(recoveredValue3);
         } else {
            int recoveredValue9 = com.spire.presentation.packages.spryvo.spr_u21C7__u251B_((com.spire.presentation.packages.sprmzo)(arg0), (boolean)(arg1));
            int recoveredValue10 = recoveredValue5 + (1);
            recoveredValue3[recoveredValue5] = recoveredValue9;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue10);
            recoveredValue5 = recoveredValue11;
            recoveredValue6 = recoveredValue12;
            continue looprecoveredValue7;
         }
      }
   }
}
