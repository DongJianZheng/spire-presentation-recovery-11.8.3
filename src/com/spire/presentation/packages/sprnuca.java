package com.spire.presentation.packages;


import com.spire.presentation.packages.spramja;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprjdda;
import com.spire.presentation.packages.sprlcia;
import com.spire.presentation.packages.sprmmia;
import com.spire.presentation.packages.sprpjd;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprvvja;
public class sprnuca extends spreen {
   private boolean spr_u2018_;
   public sprjdda spr_u2020_;
   public spreen spr_u2026_;
   private int spr_u203C_;
   private byte[] spr_u201D_;
   public sprjdda spr_u2031_;

   @Override
   public void spr_u00AE__u2503_/* $VF was: spr®┃ */(byte i) {
      if (this.spr_u2031_ == null) {
         this.spr_u2026_.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)i);
      } else {
         byte[] abyte;
         if ((abyte = this.spr_u2031_.spr_u2019__u21A0_/* $VF was: spr’↠ */((byte)i)) != null) {
            this.spr_u2026_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
         }
      }
   }

   public sprjdda spr_u2019__u215B_/* $VF was: spr’⅛ */() {
      return this.spr_u2020_;
   }

   @Override
   public final void spr_u25CF__u2501_/* $VF was: spr●━ */(long i) {
      throw new sprmmia();
   }

   @Override
   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) {
      if (this.spr_u2020_ == null) {
         return this.spr_u2026_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, j);
      }

      int k;
      int i1 = k = 0;

      while (i1 < j) {
         if ((this.spr_u201D_ == null || this.spr_u203C_ >= this.spr_u201D_.length) && !this.spr_u250A__u215A_/* $VF was: spr┊⅚ */()) {
            return k;
         }

         int l = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(j - k, this.spr_u201D_.length - this.spr_u203C_);
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_), this.spr_u203C_, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i + k, l);
         this.spr_u203C_ += l;
         i1 = k += l;
      }

      return k;
   }

   public sprjdda spr_u3028__u215A_/* $VF was: spr〨⅚ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean spr_u2046__u2502_/* $VF was: spr⁆│ */() {
      return false;
   }

      public sprnuca(com.spire.presentation.packages.spreen arg0, com.spire.presentation.packages.sprjdda arg1, com.spire.presentation.packages.sprjdda arg2) {
      super();
      this.spr_u2026_ = arg0;
      if (arg1 == null) {
         if (arg2 == null) {
            return;
         } else {
            this.spr_u2031_ = arg2;
            return;
         }
      } else {
         this.spr_u2020_ = arg1;
         this.spr_u201D_ = null;
         if (arg2 == null) {
            return;
         } else {
            this.spr_u2031_ = arg2;
            return;
         }
      }
   }


   @Override
   public void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) {
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(abyte != null);
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(0 <= i && i <= abyte.length);
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(j >= 0);
      int k = i + j;
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(0 <= k && k <= abyte.length);
      if (this.spr_u2031_ == null) {
         this.spr_u2026_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, i, j);
      } else {
         byte[] abyte1;
         if ((abyte1 = this.spr_u2031_.spr_u2520__u21A1_/* $VF was: spr┠↡ */(abyte, i, j)) != null) {
            this.spr_u2026_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte1, 0, abyte1.length);
         }
      }
   }

   @Override
   public final long spr_u25A6_/* $VF was: spr▦ */() {
      throw new sprmmia();
   }

   @Override
   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
      this.spr_u2026_.spr_u222D__u00AE_/* $VF was: spr∭® */();
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      if (this.spr_u2031_ != null) {
         byte[] abyte = this.spr_u2031_.spr_u253F__u2046_/* $VF was: spr┿⁆ */();
         this.spr_u2026_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
         this.spr_u2026_.spr_u222D__u00AE_/* $VF was: spr∭® */();
      }

      this.spr_u2026_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   @Override
   public final void spr_u215C__u2501_/* $VF was: spr⅜━ */(long i) {
      throw new sprmmia();
   }

   @Override
   public boolean spr_u251D__u2502_/* $VF was: spr┝│ */() {
      return this.spr_u2026_.spr_u251D__u2502_/* $VF was: spr┝│ */() && this.spr_u2020_ != null;
   }

   @Override
   public int spr_u2501__u00A9_/* $VF was: spr━© */() {
      if (this.spr_u2020_ == null) {
         return this.spr_u2026_.spr_u2501__u00A9_/* $VF was: spr━© */();
      } else {
         return (this.spr_u201D_ == null || this.spr_u203C_ >= this.spr_u201D_.length) && !this.spr_u250A__u215A_/* $VF was: spr┊⅚ */()
            ? -1
            : spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u201D_[this.spr_u203C_++], 6);
      }
   }

   @Override
   public boolean spr_u201D__u2502_/* $VF was: spr”│ */() {
      return this.spr_u2026_.spr_u201D__u2502_/* $VF was: spr”│ */() && this.spr_u2031_ != null;
   }

   @Override
   public final long spr_u2509__u2502_/* $VF was: spr┉│ */(long i, int j) {
      throw new sprmmia();
   }

   @Override
   public final long spr_u2031__u2013_/* $VF was: spr‱– */() {
      throw new sprmmia();
   }

   private boolean spr_u250A__u215A_() {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2018_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         ((com.spire.presentation.packages.sprnuca)(this)).spr_u203C_ = 0;
         looprecoveredValue1: while (true) {
            byte[] recoveredValue2 = this.spr_u2018__u215A_();
            ((com.spire.presentation.packages.sprnuca)(this)).spr_u201D_ = recoveredValue2;
            boolean recoveredValue3 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2018_;
            if ((recoveredValue3 ? 1 : 0) != 0) {
               byte[] recoveredValue4 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u201D_;
               if (recoveredValue4 == null) {
                  return ((0 & 1) != 0);
               } else {
                  return ((1 & 1) != 0);
               }
            } else {
               byte[] recoveredValue5 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u201D_;
               if (recoveredValue5 == null) {
                  continue looprecoveredValue1;
               } else {
                  byte[] recoveredValue6 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u201D_;
                  if (recoveredValue6 == null) {
                     return ((0 & 1) != 0);
                  } else {
                     return ((1 & 1) != 0);
                  }
               }
            }
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   private byte[] spr_u2018__u215A_() {
      com.spire.presentation.packages.sprjdda recoveredValue0 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2020_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprjdda)(recoveredValue0)).spr_u257C_();
      int recoveredValue2 = recoveredValue1;
      if (recoveredValue1 != 0) {
         int recoveredValue3 = recoveredValue2;
         byte[] recoveredValue4 = new byte[recoveredValue3];
         byte[] recoveredValue5 = recoveredValue4;
         int recoveredValue6 = 0;
         int recoveredValue7 = (int)(recoveredValue6);
         looprecoveredValue8: while (true) {
            com.spire.presentation.packages.spreen recoveredValue9 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2026_;
            int recoveredValue10 = recoveredValue5.length;
            int recoveredValue11 = (recoveredValue10 - recoveredValue7);
            int recoveredValue12 = ((com.spire.presentation.packages.spreen)(recoveredValue9)).spr_u2586__u00AC_((byte[])(recoveredValue5), (int)(recoveredValue7), (int)(recoveredValue11));
            int recoveredValue13 = recoveredValue12;
            if (recoveredValue12 >= 1) {
               int recoveredValue14 = (recoveredValue7 + recoveredValue13);
               int recoveredValue15 = recoveredValue14;
               int recoveredValue16 = recoveredValue5.length;
               if (recoveredValue14 < recoveredValue16) {
                  int recoveredValue17 = (int)(recoveredValue15);
                  recoveredValue7 = recoveredValue17;
                  continue looprecoveredValue8;
               } else {
                  boolean recoveredValue18 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2018_;
                  if ((recoveredValue18 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                     byte[] recoveredValue19 = new byte[0];
                     byte[] recoveredValue20 = recoveredValue19;
                     byte[] recoveredValue36;
                     tryExitrecoveredValue21: {
               try {
                        boolean recoveredValue22 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2018_;
                        if ((recoveredValue22 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprjdda recoveredValue23 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2020_;
                           int recoveredValue24 = recoveredValue5.length;
                           byte[] recoveredValue25 = ((com.spire.presentation.packages.sprjdda)(recoveredValue23)).spr_u2520__u21A1_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue24));
                           byte[] recoveredValue26 = recoveredValue25;
                           recoveredValue36 = (byte[])(recoveredValue26);
                           break tryExitrecoveredValue21;
                        } else {
                           com.spire.presentation.packages.sprjdda recoveredValue28 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2020_;
                           byte[] recoveredValue29 = ((com.spire.presentation.packages.sprjdda)(recoveredValue28)).spr_u2543__u2013_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue15));
                           byte[] recoveredValue30 = recoveredValue29;
                           recoveredValue36 = (byte[])(recoveredValue30);
                           break tryExitrecoveredValue21;
                        }
                     } catch (com.spire.presentation.packages.sprpjd recoveredValue32) {
                        com.spire.presentation.packages.sprlcia recoveredValue35 = new com.spire.presentation.packages.sprlcia((java.lang.String)((((com.spire.presentation.packages.sprpjd)(recoveredValue32)).getMessage())));
                        throw recoveredValue35;
                     }
                     }
                     if (recoveredValue36 == null) {
                        return (byte[])(recoveredValue36);
                     } else {
                        int recoveredValue37 = recoveredValue36.length;
                        if (recoveredValue37 != 0) {
                           return (byte[])(recoveredValue36);
                        } else {
                           java.lang.Object recoveredValue38 = null;
                           return (byte[])((byte[])(recoveredValue38));
                        }
                     }
                  } else {
                     int recoveredValue39 = recoveredValue5.length;
                     if (recoveredValue15 != recoveredValue39) {
                        com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((0 & 1) != 0)));
                        byte[] recoveredValue40 = new byte[0];
                        byte[] recoveredValue41 = recoveredValue40;
                        byte[] recoveredValue57;
                        tryExitrecoveredValue42: {
                  try {
                           boolean recoveredValue43 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2018_;
                           if ((recoveredValue43 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.sprjdda recoveredValue44 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2020_;
                              int recoveredValue45 = recoveredValue5.length;
                              byte[] recoveredValue46 = ((com.spire.presentation.packages.sprjdda)(recoveredValue44)).spr_u2520__u21A1_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue45));
                              byte[] recoveredValue47 = recoveredValue46;
                              recoveredValue57 = (byte[])(recoveredValue47);
                              break tryExitrecoveredValue42;
                           } else {
                              com.spire.presentation.packages.sprjdda recoveredValue49 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2020_;
                              byte[] recoveredValue50 = ((com.spire.presentation.packages.sprjdda)(recoveredValue49)).spr_u2543__u2013_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue15));
                              byte[] recoveredValue51 = recoveredValue50;
                              recoveredValue57 = (byte[])(recoveredValue51);
                              break tryExitrecoveredValue42;
                           }
                        } catch (com.spire.presentation.packages.sprpjd recoveredValue53) {
                           com.spire.presentation.packages.sprlcia recoveredValue56 = new com.spire.presentation.packages.sprlcia((java.lang.String)((((com.spire.presentation.packages.sprpjd)(recoveredValue53)).getMessage())));
                           throw recoveredValue56;
                        }
                        }
                        if (recoveredValue57 == null) {
                           return (byte[])(recoveredValue57);
                        } else {
                           int recoveredValue58 = recoveredValue57.length;
                           if (recoveredValue58 != 0) {
                              return (byte[])(recoveredValue57);
                           } else {
                              java.lang.Object recoveredValue59 = null;
                              return (byte[])((byte[])(recoveredValue59));
                           }
                        }
                     } else {
                        com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                        byte[] recoveredValue60 = new byte[0];
                        byte[] recoveredValue61 = recoveredValue60;
                        byte[] recoveredValue77;
                        tryExitrecoveredValue62: {
                  try {
                           boolean recoveredValue63 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2018_;
                           if ((recoveredValue63 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.sprjdda recoveredValue64 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2020_;
                              int recoveredValue65 = recoveredValue5.length;
                              byte[] recoveredValue66 = ((com.spire.presentation.packages.sprjdda)(recoveredValue64)).spr_u2520__u21A1_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue65));
                              byte[] recoveredValue67 = recoveredValue66;
                              recoveredValue77 = (byte[])(recoveredValue67);
                              break tryExitrecoveredValue62;
                           } else {
                              com.spire.presentation.packages.sprjdda recoveredValue69 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2020_;
                              byte[] recoveredValue70 = ((com.spire.presentation.packages.sprjdda)(recoveredValue69)).spr_u2543__u2013_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue15));
                              byte[] recoveredValue71 = recoveredValue70;
                              recoveredValue77 = (byte[])(recoveredValue71);
                              break tryExitrecoveredValue62;
                           }
                        } catch (com.spire.presentation.packages.sprpjd recoveredValue73) {
                           com.spire.presentation.packages.sprlcia recoveredValue76 = new com.spire.presentation.packages.sprlcia((java.lang.String)((((com.spire.presentation.packages.sprpjd)(recoveredValue73)).getMessage())));
                           throw recoveredValue76;
                        }
                        }
                        if (recoveredValue77 == null) {
                           return (byte[])(recoveredValue77);
                        } else {
                           int recoveredValue78 = recoveredValue77.length;
                           if (recoveredValue78 != 0) {
                              return (byte[])(recoveredValue77);
                           } else {
                              java.lang.Object recoveredValue79 = null;
                              return (byte[])((byte[])(recoveredValue79));
                           }
                        }
                     }
                  }
               }
            } else {
               ((com.spire.presentation.packages.sprnuca)(this)).spr_u2018_ = ((1 & 1) != 0);
               boolean recoveredValue80 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2018_;
               if ((recoveredValue80 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                  byte[] recoveredValue81 = new byte[0];
                  byte[] recoveredValue82 = recoveredValue81;
                  byte[] recoveredValue98;
                  tryExitrecoveredValue83: {
            try {
                     boolean recoveredValue84 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2018_;
                     if ((recoveredValue84 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprjdda recoveredValue85 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2020_;
                        int recoveredValue86 = recoveredValue5.length;
                        byte[] recoveredValue87 = ((com.spire.presentation.packages.sprjdda)(recoveredValue85)).spr_u2520__u21A1_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue86));
                        byte[] recoveredValue88 = recoveredValue87;
                        recoveredValue98 = (byte[])(recoveredValue88);
                        break tryExitrecoveredValue83;
                     } else {
                        com.spire.presentation.packages.sprjdda recoveredValue90 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2020_;
                        byte[] recoveredValue91 = ((com.spire.presentation.packages.sprjdda)(recoveredValue90)).spr_u2543__u2013_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue7));
                        byte[] recoveredValue92 = recoveredValue91;
                        recoveredValue98 = (byte[])(recoveredValue92);
                        break tryExitrecoveredValue83;
                     }
                  } catch (com.spire.presentation.packages.sprpjd recoveredValue94) {
                     com.spire.presentation.packages.sprlcia recoveredValue97 = new com.spire.presentation.packages.sprlcia((java.lang.String)((((com.spire.presentation.packages.sprpjd)(recoveredValue94)).getMessage())));
                     throw recoveredValue97;
                  }
                  }
                  if (recoveredValue98 == null) {
                     return (byte[])(recoveredValue98);
                  } else {
                     int recoveredValue99 = recoveredValue98.length;
                     if (recoveredValue99 != 0) {
                        return (byte[])(recoveredValue98);
                     } else {
                        java.lang.Object recoveredValue100 = null;
                        return (byte[])((byte[])(recoveredValue100));
                     }
                  }
               } else {
                  int recoveredValue101 = recoveredValue5.length;
                  if (recoveredValue7 != recoveredValue101) {
                     com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((0 & 1) != 0)));
                     byte[] recoveredValue102 = new byte[0];
                     byte[] recoveredValue103 = recoveredValue102;
                     byte[] recoveredValue119;
                     tryExitrecoveredValue104: {
               try {
                        boolean recoveredValue105 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2018_;
                        if ((recoveredValue105 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprjdda recoveredValue106 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2020_;
                           int recoveredValue107 = recoveredValue5.length;
                           byte[] recoveredValue108 = ((com.spire.presentation.packages.sprjdda)(recoveredValue106)).spr_u2520__u21A1_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue107));
                           byte[] recoveredValue109 = recoveredValue108;
                           recoveredValue119 = (byte[])(recoveredValue109);
                           break tryExitrecoveredValue104;
                        } else {
                           com.spire.presentation.packages.sprjdda recoveredValue111 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2020_;
                           byte[] recoveredValue112 = ((com.spire.presentation.packages.sprjdda)(recoveredValue111)).spr_u2543__u2013_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue7));
                           byte[] recoveredValue113 = recoveredValue112;
                           recoveredValue119 = (byte[])(recoveredValue113);
                           break tryExitrecoveredValue104;
                        }
                     } catch (com.spire.presentation.packages.sprpjd recoveredValue115) {
                        com.spire.presentation.packages.sprlcia recoveredValue118 = new com.spire.presentation.packages.sprlcia((java.lang.String)((((com.spire.presentation.packages.sprpjd)(recoveredValue115)).getMessage())));
                        throw recoveredValue118;
                     }
                     }
                     if (recoveredValue119 == null) {
                        return (byte[])(recoveredValue119);
                     } else {
                        int recoveredValue120 = recoveredValue119.length;
                        if (recoveredValue120 != 0) {
                           return (byte[])(recoveredValue119);
                        } else {
                           java.lang.Object recoveredValue121 = null;
                           return (byte[])((byte[])(recoveredValue121));
                        }
                     }
                  } else {
                     com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                     byte[] recoveredValue122 = new byte[0];
                     byte[] recoveredValue123 = recoveredValue122;
                     byte[] recoveredValue139;
                     tryExitrecoveredValue124: {
               try {
                        boolean recoveredValue125 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2018_;
                        if ((recoveredValue125 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprjdda recoveredValue126 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2020_;
                           int recoveredValue127 = recoveredValue5.length;
                           byte[] recoveredValue128 = ((com.spire.presentation.packages.sprjdda)(recoveredValue126)).spr_u2520__u21A1_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue127));
                           byte[] recoveredValue129 = recoveredValue128;
                           recoveredValue139 = (byte[])(recoveredValue129);
                           break tryExitrecoveredValue124;
                        } else {
                           com.spire.presentation.packages.sprjdda recoveredValue131 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2020_;
                           byte[] recoveredValue132 = ((com.spire.presentation.packages.sprjdda)(recoveredValue131)).spr_u2543__u2013_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue7));
                           byte[] recoveredValue133 = recoveredValue132;
                           recoveredValue139 = (byte[])(recoveredValue133);
                           break tryExitrecoveredValue124;
                        }
                     } catch (com.spire.presentation.packages.sprpjd recoveredValue135) {
                        com.spire.presentation.packages.sprlcia recoveredValue138 = new com.spire.presentation.packages.sprlcia((java.lang.String)((((com.spire.presentation.packages.sprpjd)(recoveredValue135)).getMessage())));
                        throw recoveredValue138;
                     }
                     }
                     if (recoveredValue139 == null) {
                        return (byte[])(recoveredValue139);
                     } else {
                        int recoveredValue140 = recoveredValue139.length;
                        if (recoveredValue140 != 0) {
                           return (byte[])(recoveredValue139);
                        } else {
                           java.lang.Object recoveredValue141 = null;
                           return (byte[])((byte[])(recoveredValue141));
                        }
                     }
                  }
               }
            }
         }
      } else {
         int recoveredValue142 = 256;
         byte[] recoveredValue143 = new byte[recoveredValue142];
         byte[] recoveredValue144 = recoveredValue143;
         int recoveredValue145 = 0;
         int recoveredValue146 = (int)(recoveredValue145);
         looprecoveredValue147: while (true) {
            com.spire.presentation.packages.spreen recoveredValue148 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2026_;
            int recoveredValue149 = recoveredValue144.length;
            int recoveredValue150 = (recoveredValue149 - recoveredValue146);
            int recoveredValue151 = ((com.spire.presentation.packages.spreen)(recoveredValue148)).spr_u2586__u00AC_((byte[])(recoveredValue144), (int)(recoveredValue146), (int)(recoveredValue150));
            int recoveredValue152 = recoveredValue151;
            if (recoveredValue151 >= 1) {
               int recoveredValue153 = (recoveredValue146 + recoveredValue152);
               int recoveredValue154 = recoveredValue153;
               int recoveredValue155 = recoveredValue144.length;
               if (recoveredValue153 < recoveredValue155) {
                  int recoveredValue156 = (int)(recoveredValue154);
                  recoveredValue146 = recoveredValue156;
                  continue looprecoveredValue147;
               } else {
                  boolean recoveredValue157 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2018_;
                  if ((recoveredValue157 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                     byte[] recoveredValue158 = new byte[0];
                     byte[] recoveredValue159 = recoveredValue158;
                     byte[] recoveredValue175;
                     tryExitrecoveredValue160: {
               try {
                        boolean recoveredValue161 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2018_;
                        if ((recoveredValue161 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprjdda recoveredValue162 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2020_;
                           int recoveredValue163 = recoveredValue144.length;
                           byte[] recoveredValue164 = ((com.spire.presentation.packages.sprjdda)(recoveredValue162)).spr_u2520__u21A1_((byte[])(recoveredValue144), (int)(0), (int)(recoveredValue163));
                           byte[] recoveredValue165 = recoveredValue164;
                           recoveredValue175 = (byte[])(recoveredValue165);
                           break tryExitrecoveredValue160;
                        } else {
                           com.spire.presentation.packages.sprjdda recoveredValue167 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2020_;
                           byte[] recoveredValue168 = ((com.spire.presentation.packages.sprjdda)(recoveredValue167)).spr_u2543__u2013_((byte[])(recoveredValue144), (int)(0), (int)(recoveredValue154));
                           byte[] recoveredValue169 = recoveredValue168;
                           recoveredValue175 = (byte[])(recoveredValue169);
                           break tryExitrecoveredValue160;
                        }
                     } catch (com.spire.presentation.packages.sprpjd recoveredValue171) {
                        com.spire.presentation.packages.sprlcia recoveredValue174 = new com.spire.presentation.packages.sprlcia((java.lang.String)((((com.spire.presentation.packages.sprpjd)(recoveredValue171)).getMessage())));
                        throw recoveredValue174;
                     }
                     }
                     if (recoveredValue175 == null) {
                        return (byte[])(recoveredValue175);
                     } else {
                        int recoveredValue176 = recoveredValue175.length;
                        if (recoveredValue176 != 0) {
                           return (byte[])(recoveredValue175);
                        } else {
                           java.lang.Object recoveredValue177 = null;
                           return (byte[])((byte[])(recoveredValue177));
                        }
                     }
                  } else {
                     int recoveredValue178 = recoveredValue144.length;
                     if (recoveredValue154 != recoveredValue178) {
                        com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((0 & 1) != 0)));
                        byte[] recoveredValue179 = new byte[0];
                        byte[] recoveredValue180 = recoveredValue179;
                        byte[] recoveredValue196;
                        tryExitrecoveredValue181: {
                  try {
                           boolean recoveredValue182 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2018_;
                           if ((recoveredValue182 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.sprjdda recoveredValue183 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2020_;
                              int recoveredValue184 = recoveredValue144.length;
                              byte[] recoveredValue185 = ((com.spire.presentation.packages.sprjdda)(recoveredValue183)).spr_u2520__u21A1_((byte[])(recoveredValue144), (int)(0), (int)(recoveredValue184));
                              byte[] recoveredValue186 = recoveredValue185;
                              recoveredValue196 = (byte[])(recoveredValue186);
                              break tryExitrecoveredValue181;
                           } else {
                              com.spire.presentation.packages.sprjdda recoveredValue188 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2020_;
                              byte[] recoveredValue189 = ((com.spire.presentation.packages.sprjdda)(recoveredValue188)).spr_u2543__u2013_((byte[])(recoveredValue144), (int)(0), (int)(recoveredValue154));
                              byte[] recoveredValue190 = recoveredValue189;
                              recoveredValue196 = (byte[])(recoveredValue190);
                              break tryExitrecoveredValue181;
                           }
                        } catch (com.spire.presentation.packages.sprpjd recoveredValue192) {
                           com.spire.presentation.packages.sprlcia recoveredValue195 = new com.spire.presentation.packages.sprlcia((java.lang.String)((((com.spire.presentation.packages.sprpjd)(recoveredValue192)).getMessage())));
                           throw recoveredValue195;
                        }
                        }
                        if (recoveredValue196 == null) {
                           return (byte[])(recoveredValue196);
                        } else {
                           int recoveredValue197 = recoveredValue196.length;
                           if (recoveredValue197 != 0) {
                              return (byte[])(recoveredValue196);
                           } else {
                              java.lang.Object recoveredValue198 = null;
                              return (byte[])((byte[])(recoveredValue198));
                           }
                        }
                     } else {
                        com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                        byte[] recoveredValue199 = new byte[0];
                        byte[] recoveredValue200 = recoveredValue199;
                        byte[] recoveredValue216;
                        tryExitrecoveredValue201: {
                  try {
                           boolean recoveredValue202 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2018_;
                           if ((recoveredValue202 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.sprjdda recoveredValue203 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2020_;
                              int recoveredValue204 = recoveredValue144.length;
                              byte[] recoveredValue205 = ((com.spire.presentation.packages.sprjdda)(recoveredValue203)).spr_u2520__u21A1_((byte[])(recoveredValue144), (int)(0), (int)(recoveredValue204));
                              byte[] recoveredValue206 = recoveredValue205;
                              recoveredValue216 = (byte[])(recoveredValue206);
                              break tryExitrecoveredValue201;
                           } else {
                              com.spire.presentation.packages.sprjdda recoveredValue208 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2020_;
                              byte[] recoveredValue209 = ((com.spire.presentation.packages.sprjdda)(recoveredValue208)).spr_u2543__u2013_((byte[])(recoveredValue144), (int)(0), (int)(recoveredValue154));
                              byte[] recoveredValue210 = recoveredValue209;
                              recoveredValue216 = (byte[])(recoveredValue210);
                              break tryExitrecoveredValue201;
                           }
                        } catch (com.spire.presentation.packages.sprpjd recoveredValue212) {
                           com.spire.presentation.packages.sprlcia recoveredValue215 = new com.spire.presentation.packages.sprlcia((java.lang.String)((((com.spire.presentation.packages.sprpjd)(recoveredValue212)).getMessage())));
                           throw recoveredValue215;
                        }
                        }
                        if (recoveredValue216 == null) {
                           return (byte[])(recoveredValue216);
                        } else {
                           int recoveredValue217 = recoveredValue216.length;
                           if (recoveredValue217 != 0) {
                              return (byte[])(recoveredValue216);
                           } else {
                              java.lang.Object recoveredValue218 = null;
                              return (byte[])((byte[])(recoveredValue218));
                           }
                        }
                     }
                  }
               }
            } else {
               ((com.spire.presentation.packages.sprnuca)(this)).spr_u2018_ = ((1 & 1) != 0);
               boolean recoveredValue219 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2018_;
               if ((recoveredValue219 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                  byte[] recoveredValue220 = new byte[0];
                  byte[] recoveredValue221 = recoveredValue220;
                  byte[] recoveredValue237;
                  tryExitrecoveredValue222: {
            try {
                     boolean recoveredValue223 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2018_;
                     if ((recoveredValue223 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprjdda recoveredValue224 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2020_;
                        int recoveredValue225 = recoveredValue144.length;
                        byte[] recoveredValue226 = ((com.spire.presentation.packages.sprjdda)(recoveredValue224)).spr_u2520__u21A1_((byte[])(recoveredValue144), (int)(0), (int)(recoveredValue225));
                        byte[] recoveredValue227 = recoveredValue226;
                        recoveredValue237 = (byte[])(recoveredValue227);
                        break tryExitrecoveredValue222;
                     } else {
                        com.spire.presentation.packages.sprjdda recoveredValue229 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2020_;
                        byte[] recoveredValue230 = ((com.spire.presentation.packages.sprjdda)(recoveredValue229)).spr_u2543__u2013_((byte[])(recoveredValue144), (int)(0), (int)(recoveredValue146));
                        byte[] recoveredValue231 = recoveredValue230;
                        recoveredValue237 = (byte[])(recoveredValue231);
                        break tryExitrecoveredValue222;
                     }
                  } catch (com.spire.presentation.packages.sprpjd recoveredValue233) {
                     com.spire.presentation.packages.sprlcia recoveredValue236 = new com.spire.presentation.packages.sprlcia((java.lang.String)((((com.spire.presentation.packages.sprpjd)(recoveredValue233)).getMessage())));
                     throw recoveredValue236;
                  }
                  }
                  if (recoveredValue237 == null) {
                     return (byte[])(recoveredValue237);
                  } else {
                     int recoveredValue238 = recoveredValue237.length;
                     if (recoveredValue238 != 0) {
                        return (byte[])(recoveredValue237);
                     } else {
                        java.lang.Object recoveredValue239 = null;
                        return (byte[])((byte[])(recoveredValue239));
                     }
                  }
               } else {
                  int recoveredValue240 = recoveredValue144.length;
                  if (recoveredValue146 != recoveredValue240) {
                     com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((0 & 1) != 0)));
                     byte[] recoveredValue241 = new byte[0];
                     byte[] recoveredValue242 = recoveredValue241;
                     byte[] recoveredValue258;
                     tryExitrecoveredValue243: {
               try {
                        boolean recoveredValue244 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2018_;
                        if ((recoveredValue244 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprjdda recoveredValue245 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2020_;
                           int recoveredValue246 = recoveredValue144.length;
                           byte[] recoveredValue247 = ((com.spire.presentation.packages.sprjdda)(recoveredValue245)).spr_u2520__u21A1_((byte[])(recoveredValue144), (int)(0), (int)(recoveredValue246));
                           byte[] recoveredValue248 = recoveredValue247;
                           recoveredValue258 = (byte[])(recoveredValue248);
                           break tryExitrecoveredValue243;
                        } else {
                           com.spire.presentation.packages.sprjdda recoveredValue250 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2020_;
                           byte[] recoveredValue251 = ((com.spire.presentation.packages.sprjdda)(recoveredValue250)).spr_u2543__u2013_((byte[])(recoveredValue144), (int)(0), (int)(recoveredValue146));
                           byte[] recoveredValue252 = recoveredValue251;
                           recoveredValue258 = (byte[])(recoveredValue252);
                           break tryExitrecoveredValue243;
                        }
                     } catch (com.spire.presentation.packages.sprpjd recoveredValue254) {
                        com.spire.presentation.packages.sprlcia recoveredValue257 = new com.spire.presentation.packages.sprlcia((java.lang.String)((((com.spire.presentation.packages.sprpjd)(recoveredValue254)).getMessage())));
                        throw recoveredValue257;
                     }
                     }
                     if (recoveredValue258 == null) {
                        return (byte[])(recoveredValue258);
                     } else {
                        int recoveredValue259 = recoveredValue258.length;
                        if (recoveredValue259 != 0) {
                           return (byte[])(recoveredValue258);
                        } else {
                           java.lang.Object recoveredValue260 = null;
                           return (byte[])((byte[])(recoveredValue260));
                        }
                     }
                  } else {
                     com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                     byte[] recoveredValue261 = new byte[0];
                     byte[] recoveredValue262 = recoveredValue261;
                     byte[] recoveredValue278;
                     tryExitrecoveredValue263: {
               try {
                        boolean recoveredValue264 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2018_;
                        if ((recoveredValue264 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprjdda recoveredValue265 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2020_;
                           int recoveredValue266 = recoveredValue144.length;
                           byte[] recoveredValue267 = ((com.spire.presentation.packages.sprjdda)(recoveredValue265)).spr_u2520__u21A1_((byte[])(recoveredValue144), (int)(0), (int)(recoveredValue266));
                           byte[] recoveredValue268 = recoveredValue267;
                           recoveredValue278 = (byte[])(recoveredValue268);
                           break tryExitrecoveredValue263;
                        } else {
                           com.spire.presentation.packages.sprjdda recoveredValue270 = ((com.spire.presentation.packages.sprnuca)(this)).spr_u2020_;
                           byte[] recoveredValue271 = ((com.spire.presentation.packages.sprjdda)(recoveredValue270)).spr_u2543__u2013_((byte[])(recoveredValue144), (int)(0), (int)(recoveredValue146));
                           byte[] recoveredValue272 = recoveredValue271;
                           recoveredValue278 = (byte[])(recoveredValue272);
                           break tryExitrecoveredValue263;
                        }
                     } catch (com.spire.presentation.packages.sprpjd recoveredValue274) {
                        com.spire.presentation.packages.sprlcia recoveredValue277 = new com.spire.presentation.packages.sprlcia((java.lang.String)((((com.spire.presentation.packages.sprpjd)(recoveredValue274)).getMessage())));
                        throw recoveredValue277;
                     }
                     }
                     if (recoveredValue278 == null) {
                        return (byte[])(recoveredValue278);
                     } else {
                        int recoveredValue279 = recoveredValue278.length;
                        if (recoveredValue279 != 0) {
                           return (byte[])(recoveredValue278);
                        } else {
                           java.lang.Object recoveredValue280 = null;
                           return (byte[])((byte[])(recoveredValue280));
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
