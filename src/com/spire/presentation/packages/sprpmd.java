package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprpmd implements sprh {
   public static final String spr_u2019_ = "org.bouncycastle.pkcs1.strict";
   private static final int spr_u00B6_ = 10;
   private byte[] spr_u201C_;
   private boolean spr_u2018_;
   private int spr_u2020_ = -1;
   private boolean spr_u2026_;
   private sprh spr_u203C_;
   private SecureRandom spr_u201D_;
   private boolean spr_u2031_;

   public sprh spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u203C_;
   }

   public sprpmd(sprh sprh, int i) {
      this.spr_u201C_ = null;
      this.spr_u203C_ = sprh;
      this.spr_u2031_ = this.spr_u215F__u06E9_/* $VF was: spr⅟۩ */();
      this.spr_u2020_ = i;
   }

   public sprpmd(sprh sprh, byte[] abyte) {
      this.spr_u201C_ = null;
      this.spr_u203C_ = sprh;
      this.spr_u2031_ = this.spr_u215F__u06E9_/* $VF was: spr⅟۩ */();
      this.spr_u201C_ = abyte;
      this.spr_u2020_ = abyte.length;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      sprhgb sprhgb;
      sprpmd sprpmd;
      if (sprt instanceof spraed) {
         spraed spraed = (spraed)sprt;
         this.spr_u201D_ = spraed.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
         sprhgb = (sprhgb)spraed.spr_u25D1_/* $VF was: spr◑ */();
         sprpmd = this;
      } else {
         this.spr_u201D_ = new SecureRandom();
         sprhgb = (sprhgb)sprt;
         sprpmd = this;
      }

      sprpmd.spr_u203C_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprt);
      this.spr_u2026_ = sprhgb.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */();
      this.spr_u2018_ = (boolean)i;
   }

   public sprpmd(sprh sprh) {
      this.spr_u201C_ = null;
      this.spr_u203C_ = sprh;
      this.spr_u2031_ = this.spr_u215F__u06E9_/* $VF was: spr⅟۩ */();
   }

   @Override
   public byte[] spr_u250A_(byte[] arg0, int arg1, int arg2) throws com.spire.presentation.packages.sprpjd {
      boolean recoveredValue0 = this.spr_u2018_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         byte[] recoveredValue1 = this.spr_u258F__u06E9_((byte[])(arg0), (int)(arg1), (int)(arg2));
         return (byte[])(recoveredValue1);
      } else {
         byte[] recoveredValue2 = this.spr_u2591__u06E9_((byte[])(arg0), (int)(arg1), (int)(arg2));
         return (byte[])(recoveredValue2);
      }
   }

   @Override
   public int spr_u2507_/* $VF was: spr┇ */() {
      int i = this.spr_u203C_.spr_u2507_/* $VF was: spr┇ */();
      return this.spr_u2018_ ? i - 10 : i;
   }

   @Override
   public int spr_u2502_/* $VF was: spr│ */() {
      int i = this.spr_u203C_.spr_u2502_/* $VF was: spr│ */();
      return this.spr_u2018_ ? i : i - 10;
   }

   private boolean spr_u215F__u06E9_() {
      com.spire.presentation.packages.sprped recoveredValue1 = new com.spire.presentation.packages.sprped((com.spire.presentation.packages.sprpmd)(this));
      java.lang.Object recoveredValue2 = java.security.AccessController.doPrivileged((java.security.PrivilegedAction)(recoveredValue1));
      java.lang.String recoveredValue3 = (java.lang.String)((java.lang.Object)(recoveredValue2));
      java.lang.String recoveredValue4 = recoveredValue3;
      if (recoveredValue3 == null) {
         return ((1 & 1) != 0);
      } else {
         java.lang.String recoveredValue5 = "true";
         boolean recoveredValue6 = ((java.lang.String)(recoveredValue4)).equals((java.lang.Object)(recoveredValue5));
         if (!((recoveredValue6 ? 1 : 0) == 0)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
   }

   private byte[] spr_u2591__u06E9_(byte[] arg0, int arg1, int arg2) throws com.spire.presentation.packages.sprpjd {
      int recoveredValue0 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u2507_();
      if (!(arg2 <= recoveredValue0)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spryno.spr_u2156__u201C_((java.lang.String)(("z(c3gfw'g'32|)3*r4t#"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprh recoveredValue5 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u203C_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprh)(recoveredValue5)).spr_u2507_();
      byte[] recoveredValue7 = new byte[recoveredValue6];
      byte[] recoveredValue8 = recoveredValue7;
      boolean recoveredValue9 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u2026_;
      if ((recoveredValue9 ? 1 : 0) == 0) {
         java.security.SecureRandom recoveredValue10 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u201D_;
         ((java.security.SecureRandom)(recoveredValue10)).nextBytes((byte[])(recoveredValue8));
         recoveredValue8[0] = (byte)(2);
         int recoveredValue11 = 1;
         int recoveredValue12 = (int)(recoveredValue11);
         int recoveredValue13 = (int)(1);
         looprecoveredValue14: while (true) {
            int recoveredValue15 = recoveredValue8.length;
            int recoveredValue16 = (recoveredValue15 - arg2);
            int recoveredValue17 = (recoveredValue16 - 1);
            if (recoveredValue13 == recoveredValue17) {
               int recoveredValue18 = recoveredValue8.length;
               int recoveredValue19 = (recoveredValue18 - arg2);
               int recoveredValue20 = (recoveredValue19 - 1);
               recoveredValue8[recoveredValue20] = (byte)(0);
               int recoveredValue21 = recoveredValue8.length;
               int recoveredValue22 = (recoveredValue21 - arg2);
               java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(arg1), (java.lang.Object)(recoveredValue8), (int)(recoveredValue22), (int)(arg2));
               com.spire.presentation.packages.sprh recoveredValue23 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u203C_;
               int recoveredValue24 = recoveredValue8.length;
               byte[] recoveredValue25 = ((com.spire.presentation.packages.sprh)(recoveredValue23)).spr_u250A_((byte[])(recoveredValue8), (int)(0), (int)(recoveredValue24));
               return (byte[])(recoveredValue25);
            } else {
               byte[] recoveredValue26 = (byte[])(recoveredValue8);
               looprecoveredValue27: while (true) {
                  byte recoveredValue28 = recoveredValue26[recoveredValue12];
                  if (recoveredValue28 != 0) {
                     int recoveredValue29 = recoveredValue12 + (1);
                     int recoveredValue30 = (int)(recoveredValue29);
                     int recoveredValue31 = (int)(recoveredValue29);
                     recoveredValue12 = recoveredValue30;
                     recoveredValue13 = recoveredValue31;
                     continue looprecoveredValue14;
                  } else {
                     java.security.SecureRandom recoveredValue32 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u201D_;
                     int recoveredValue33 = ((java.security.SecureRandom)(recoveredValue32)).nextInt();
                     byte recoveredValue34 = (byte)(recoveredValue33);
                     recoveredValue8[recoveredValue12] = recoveredValue34;
                     byte[] recoveredValue35 = (byte[])(recoveredValue8);
                     recoveredValue26 = recoveredValue35;
                     continue looprecoveredValue27;
                  }
               }
            }
         }
      } else {
         recoveredValue8[0] = (byte)(1);
         int recoveredValue36 = 1;
         int recoveredValue37 = (int)(recoveredValue36);
         int recoveredValue38 = (int)(1);
         looprecoveredValue39: while (true) {
            int recoveredValue40 = recoveredValue8.length;
            int recoveredValue41 = (recoveredValue40 - arg2);
            int recoveredValue42 = (recoveredValue41 - 1);
            if (recoveredValue38 == recoveredValue42) {
               int recoveredValue43 = recoveredValue8.length;
               int recoveredValue44 = (recoveredValue43 - arg2);
               int recoveredValue45 = (recoveredValue44 - 1);
               recoveredValue8[recoveredValue45] = (byte)(0);
               int recoveredValue46 = recoveredValue8.length;
               int recoveredValue47 = (recoveredValue46 - arg2);
               java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(arg1), (java.lang.Object)(recoveredValue8), (int)(recoveredValue47), (int)(arg2));
               com.spire.presentation.packages.sprh recoveredValue48 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u203C_;
               int recoveredValue49 = recoveredValue8.length;
               byte[] recoveredValue50 = ((com.spire.presentation.packages.sprh)(recoveredValue48)).spr_u250A_((byte[])(recoveredValue8), (int)(0), (int)(recoveredValue49));
               return (byte[])(recoveredValue50);
            } else {
               int recoveredValue51 = recoveredValue37 + (1);
               recoveredValue8[recoveredValue37] = (byte)(-1);
               int recoveredValue52 = (int)(recoveredValue51);
               int recoveredValue53 = (int)(recoveredValue51);
               recoveredValue37 = recoveredValue52;
               recoveredValue38 = recoveredValue53;
               continue looprecoveredValue39;
            }
         }
      }
   }

   private byte[] spr_u258F__u06E9_(byte[] arg0, int arg1, int arg2) throws com.spire.presentation.packages.sprpjd {
      int recoveredValue0 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u2020_;
      if (!(recoveredValue0 == -1)) {
         byte[] recoveredValue1 = this.spr_u251A__u21A1_((byte[])(arg0), (int)(arg1), (int)(arg2));
         return (byte[])(recoveredValue1);
      }
      com.spire.presentation.packages.sprh recoveredValue2 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u203C_;
      byte[] recoveredValue3 = ((com.spire.presentation.packages.sprh)(recoveredValue2)).spr_u250A_((byte[])(arg0), (int)(arg1), (int)(arg2));
      byte[] recoveredValue4 = recoveredValue3;
      int recoveredValue5 = recoveredValue3.length;
      int recoveredValue6 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u2502_();
      if (!(recoveredValue5 >= recoveredValue6)) {
         com.spire.presentation.packages.sprpjd recoveredValue10 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.spryno.spr_u2156__u201C_((java.lang.String)(("$\u007f)p-32a3}%r2v\""))))));
         throw recoveredValue10;
      }
      byte recoveredValue11 = recoveredValue4[0];
      byte recoveredValue12 = recoveredValue11;
      boolean recoveredValue13 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u2026_;
      if ((recoveredValue13 ? 1 : 0) == 0) {
         if (!(recoveredValue12 == 1)) {
            com.spire.presentation.packages.sprpjd recoveredValue17 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.spryno.spr_u2156__u201C_((java.lang.String)(("f(x(|1}fq*|%xfg?c#"))))));
            throw recoveredValue17;
         }
         boolean recoveredValue18 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u2031_;
         if ((recoveredValue18 ? 1 : 0) == 0) {
            int recoveredValue19 = 1;
            int recoveredValue20 = (int)(recoveredValue19);
            int recoveredValue21 = (int)(1);
            looprecoveredValue22: while (true) {
               int recoveredValue23 = recoveredValue4.length;
               if (recoveredValue21 == recoveredValue23) {
                  int recoveredValue24 = recoveredValue20 + (1);
                  int recoveredValue25 = recoveredValue4.length;
                  if (recoveredValue24 > recoveredValue25) {
                     com.spire.presentation.packages.sprpjd recoveredValue29 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprmis.spr_u2156__u201C_((java.lang.String)(("\u00063H8\t(\t|\u00012H>\u00043\u000b7"))))));
                     throw recoveredValue29;
                  } else {
                     if (!(recoveredValue24 >= 10)) {
                        com.spire.presentation.packages.sprpjd recoveredValue33 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprmis.spr_u2156__u201C_((java.lang.String)(("\u00063H8\t(\t|\u00012H>\u00043\u000b7"))))));
                        throw recoveredValue33;
                     }
                     int recoveredValue34 = recoveredValue4.length;
                     int recoveredValue35 = (recoveredValue34 - recoveredValue24);
                     byte[] recoveredValue36 = new byte[recoveredValue35];
                     byte[] recoveredValue37 = recoveredValue36;
                     int recoveredValue38 = recoveredValue37.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue4), (int)(recoveredValue24), (java.lang.Object)(recoveredValue37), (int)(0), (int)(recoveredValue38));
                     return (byte[])(recoveredValue37);
                  }
               } else {
                  byte recoveredValue39 = recoveredValue4[recoveredValue20];
                  byte recoveredValue40 = recoveredValue39;
                  if (recoveredValue39 != 0) {
                     if (recoveredValue12 != 1) {
                        int recoveredValue41 = recoveredValue20 + (1);
                        int recoveredValue42 = (int)(recoveredValue41);
                        int recoveredValue43 = (int)(recoveredValue41);
                        recoveredValue20 = recoveredValue42;
                        recoveredValue21 = recoveredValue43;
                        continue looprecoveredValue22;
                     } else {
                        if (!(recoveredValue40 == -1)) {
                           com.spire.presentation.packages.sprpjd recoveredValue47 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.spryno.spr_u2156__u201C_((java.lang.String)(("$\u007f)p-36r\"w/}!3/}%|4a#p2"))))));
                           throw recoveredValue47;
                        }
                        int recoveredValue48 = recoveredValue20 + (1);
                        int recoveredValue49 = (int)(recoveredValue48);
                        int recoveredValue50 = (int)(recoveredValue48);
                        recoveredValue20 = recoveredValue49;
                        recoveredValue21 = recoveredValue50;
                        continue looprecoveredValue22;
                     }
                  } else {
                     int recoveredValue51 = recoveredValue20 + (1);
                     int recoveredValue52 = recoveredValue4.length;
                     if (recoveredValue51 > recoveredValue52) {
                        com.spire.presentation.packages.sprpjd recoveredValue56 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprmis.spr_u2156__u201C_((java.lang.String)(("\u00063H8\t(\t|\u00012H>\u00043\u000b7"))))));
                        throw recoveredValue56;
                     } else {
                        if (!(recoveredValue51 >= 10)) {
                           com.spire.presentation.packages.sprpjd recoveredValue60 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprmis.spr_u2156__u201C_((java.lang.String)(("\u00063H8\t(\t|\u00012H>\u00043\u000b7"))))));
                           throw recoveredValue60;
                        }
                        int recoveredValue61 = recoveredValue4.length;
                        int recoveredValue62 = (recoveredValue61 - recoveredValue51);
                        byte[] recoveredValue63 = new byte[recoveredValue62];
                        byte[] recoveredValue64 = recoveredValue63;
                        int recoveredValue65 = recoveredValue64.length;
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue4), (int)(recoveredValue51), (java.lang.Object)(recoveredValue64), (int)(0), (int)(recoveredValue65));
                        return (byte[])(recoveredValue64);
                     }
                  }
               }
            }
         } else {
            int recoveredValue66 = recoveredValue4.length;
            com.spire.presentation.packages.sprh recoveredValue67 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u203C_;
            int recoveredValue68 = ((com.spire.presentation.packages.sprh)(recoveredValue67)).spr_u2502_();
            if (!(recoveredValue66 == recoveredValue68)) {
               com.spire.presentation.packages.sprpjd recoveredValue72 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprmis.spr_u2156__u201C_((java.lang.String)(("\n0\u0007?\u0003|\u00012\u000b3\u001a.\r?\u001c|\u001b5\u00129"))))));
               throw recoveredValue72;
            }
            int recoveredValue73 = 1;
            int recoveredValue74 = (int)(recoveredValue73);
            int recoveredValue75 = (int)(1);
            looprecoveredValue76: while (true) {
               int recoveredValue77 = recoveredValue4.length;
               if (recoveredValue75 == recoveredValue77) {
                  int recoveredValue78 = recoveredValue74 + (1);
                  int recoveredValue79 = recoveredValue4.length;
                  if (recoveredValue78 > recoveredValue79) {
                     com.spire.presentation.packages.sprpjd recoveredValue83 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprmis.spr_u2156__u201C_((java.lang.String)(("\u00063H8\t(\t|\u00012H>\u00043\u000b7"))))));
                     throw recoveredValue83;
                  } else {
                     if (!(recoveredValue78 >= 10)) {
                        com.spire.presentation.packages.sprpjd recoveredValue87 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprmis.spr_u2156__u201C_((java.lang.String)(("\u00063H8\t(\t|\u00012H>\u00043\u000b7"))))));
                        throw recoveredValue87;
                     }
                     int recoveredValue88 = recoveredValue4.length;
                     int recoveredValue89 = (recoveredValue88 - recoveredValue78);
                     byte[] recoveredValue90 = new byte[recoveredValue89];
                     byte[] recoveredValue91 = recoveredValue90;
                     int recoveredValue92 = recoveredValue91.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue4), (int)(recoveredValue78), (java.lang.Object)(recoveredValue91), (int)(0), (int)(recoveredValue92));
                     return (byte[])(recoveredValue91);
                  }
               } else {
                  byte recoveredValue93 = recoveredValue4[recoveredValue74];
                  byte recoveredValue94 = recoveredValue93;
                  if (recoveredValue93 != 0) {
                     if (recoveredValue12 != 1) {
                        int recoveredValue95 = recoveredValue74 + (1);
                        int recoveredValue96 = (int)(recoveredValue95);
                        int recoveredValue97 = (int)(recoveredValue95);
                        recoveredValue74 = recoveredValue96;
                        recoveredValue75 = recoveredValue97;
                        continue looprecoveredValue76;
                     } else {
                        if (!(recoveredValue94 == -1)) {
                           com.spire.presentation.packages.sprpjd recoveredValue101 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.spryno.spr_u2156__u201C_((java.lang.String)(("$\u007f)p-36r\"w/}!3/}%|4a#p2"))))));
                           throw recoveredValue101;
                        }
                        int recoveredValue102 = recoveredValue74 + (1);
                        int recoveredValue103 = (int)(recoveredValue102);
                        int recoveredValue104 = (int)(recoveredValue102);
                        recoveredValue74 = recoveredValue103;
                        recoveredValue75 = recoveredValue104;
                        continue looprecoveredValue76;
                     }
                  } else {
                     int recoveredValue105 = recoveredValue74 + (1);
                     int recoveredValue106 = recoveredValue4.length;
                     if (recoveredValue105 > recoveredValue106) {
                        com.spire.presentation.packages.sprpjd recoveredValue110 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprmis.spr_u2156__u201C_((java.lang.String)(("\u00063H8\t(\t|\u00012H>\u00043\u000b7"))))));
                        throw recoveredValue110;
                     } else {
                        if (!(recoveredValue105 >= 10)) {
                           com.spire.presentation.packages.sprpjd recoveredValue114 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprmis.spr_u2156__u201C_((java.lang.String)(("\u00063H8\t(\t|\u00012H>\u00043\u000b7"))))));
                           throw recoveredValue114;
                        }
                        int recoveredValue115 = recoveredValue4.length;
                        int recoveredValue116 = (recoveredValue115 - recoveredValue105);
                        byte[] recoveredValue117 = new byte[recoveredValue116];
                        byte[] recoveredValue118 = recoveredValue117;
                        int recoveredValue119 = recoveredValue118.length;
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue4), (int)(recoveredValue105), (java.lang.Object)(recoveredValue118), (int)(0), (int)(recoveredValue119));
                        return (byte[])(recoveredValue118);
                     }
                  }
               }
            }
         }
      } else {
         if (!(recoveredValue12 == 2)) {
            com.spire.presentation.packages.sprpjd recoveredValue123 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprmis.spr_u2156__u201C_((java.lang.String)(("\u001d2\u00032\u0007+\u0006|\n0\u0007?\u0003|\u001c%\u00189"))))));
            throw recoveredValue123;
         }
         boolean recoveredValue124 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u2031_;
         if ((recoveredValue124 ? 1 : 0) == 0) {
            int recoveredValue125 = 1;
            int recoveredValue126 = (int)(recoveredValue125);
            int recoveredValue127 = (int)(1);
            looprecoveredValue128: while (true) {
               int recoveredValue129 = recoveredValue4.length;
               if (recoveredValue127 == recoveredValue129) {
                  int recoveredValue130 = recoveredValue126 + (1);
                  int recoveredValue131 = recoveredValue4.length;
                  if (recoveredValue130 > recoveredValue131) {
                     com.spire.presentation.packages.sprpjd recoveredValue135 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprmis.spr_u2156__u201C_((java.lang.String)(("\u00063H8\t(\t|\u00012H>\u00043\u000b7"))))));
                     throw recoveredValue135;
                  } else {
                     if (!(recoveredValue130 >= 10)) {
                        com.spire.presentation.packages.sprpjd recoveredValue139 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprmis.spr_u2156__u201C_((java.lang.String)(("\u00063H8\t(\t|\u00012H>\u00043\u000b7"))))));
                        throw recoveredValue139;
                     }
                     int recoveredValue140 = recoveredValue4.length;
                     int recoveredValue141 = (recoveredValue140 - recoveredValue130);
                     byte[] recoveredValue142 = new byte[recoveredValue141];
                     byte[] recoveredValue143 = recoveredValue142;
                     int recoveredValue144 = recoveredValue143.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue4), (int)(recoveredValue130), (java.lang.Object)(recoveredValue143), (int)(0), (int)(recoveredValue144));
                     return (byte[])(recoveredValue143);
                  }
               } else {
                  byte recoveredValue145 = recoveredValue4[recoveredValue126];
                  byte recoveredValue146 = recoveredValue145;
                  if (recoveredValue145 != 0) {
                     if (recoveredValue12 != 1) {
                        int recoveredValue147 = recoveredValue126 + (1);
                        int recoveredValue148 = (int)(recoveredValue147);
                        int recoveredValue149 = (int)(recoveredValue147);
                        recoveredValue126 = recoveredValue148;
                        recoveredValue127 = recoveredValue149;
                        continue looprecoveredValue128;
                     } else {
                        if (!(recoveredValue146 == -1)) {
                           com.spire.presentation.packages.sprpjd recoveredValue153 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.spryno.spr_u2156__u201C_((java.lang.String)(("$\u007f)p-36r\"w/}!3/}%|4a#p2"))))));
                           throw recoveredValue153;
                        }
                        int recoveredValue154 = recoveredValue126 + (1);
                        int recoveredValue155 = (int)(recoveredValue154);
                        int recoveredValue156 = (int)(recoveredValue154);
                        recoveredValue126 = recoveredValue155;
                        recoveredValue127 = recoveredValue156;
                        continue looprecoveredValue128;
                     }
                  } else {
                     int recoveredValue157 = recoveredValue126 + (1);
                     int recoveredValue158 = recoveredValue4.length;
                     if (recoveredValue157 > recoveredValue158) {
                        com.spire.presentation.packages.sprpjd recoveredValue162 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprmis.spr_u2156__u201C_((java.lang.String)(("\u00063H8\t(\t|\u00012H>\u00043\u000b7"))))));
                        throw recoveredValue162;
                     } else {
                        if (!(recoveredValue157 >= 10)) {
                           com.spire.presentation.packages.sprpjd recoveredValue166 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprmis.spr_u2156__u201C_((java.lang.String)(("\u00063H8\t(\t|\u00012H>\u00043\u000b7"))))));
                           throw recoveredValue166;
                        }
                        int recoveredValue167 = recoveredValue4.length;
                        int recoveredValue168 = (recoveredValue167 - recoveredValue157);
                        byte[] recoveredValue169 = new byte[recoveredValue168];
                        byte[] recoveredValue170 = recoveredValue169;
                        int recoveredValue171 = recoveredValue170.length;
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue4), (int)(recoveredValue157), (java.lang.Object)(recoveredValue170), (int)(0), (int)(recoveredValue171));
                        return (byte[])(recoveredValue170);
                     }
                  }
               }
            }
         } else {
            int recoveredValue172 = recoveredValue4.length;
            com.spire.presentation.packages.sprh recoveredValue173 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u203C_;
            int recoveredValue174 = ((com.spire.presentation.packages.sprh)(recoveredValue173)).spr_u2502_();
            if (!(recoveredValue172 == recoveredValue174)) {
               com.spire.presentation.packages.sprpjd recoveredValue178 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprmis.spr_u2156__u201C_((java.lang.String)(("\n0\u0007?\u0003|\u00012\u000b3\u001a.\r?\u001c|\u001b5\u00129"))))));
               throw recoveredValue178;
            }
            int recoveredValue179 = 1;
            int recoveredValue180 = (int)(recoveredValue179);
            int recoveredValue181 = (int)(1);
            looprecoveredValue182: while (true) {
               int recoveredValue183 = recoveredValue4.length;
               if (recoveredValue181 == recoveredValue183) {
                  int recoveredValue184 = recoveredValue180 + (1);
                  int recoveredValue185 = recoveredValue4.length;
                  if (recoveredValue184 > recoveredValue185) {
                     com.spire.presentation.packages.sprpjd recoveredValue189 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprmis.spr_u2156__u201C_((java.lang.String)(("\u00063H8\t(\t|\u00012H>\u00043\u000b7"))))));
                     throw recoveredValue189;
                  } else {
                     if (!(recoveredValue184 >= 10)) {
                        com.spire.presentation.packages.sprpjd recoveredValue193 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprmis.spr_u2156__u201C_((java.lang.String)(("\u00063H8\t(\t|\u00012H>\u00043\u000b7"))))));
                        throw recoveredValue193;
                     }
                     int recoveredValue194 = recoveredValue4.length;
                     int recoveredValue195 = (recoveredValue194 - recoveredValue184);
                     byte[] recoveredValue196 = new byte[recoveredValue195];
                     byte[] recoveredValue197 = recoveredValue196;
                     int recoveredValue198 = recoveredValue197.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue4), (int)(recoveredValue184), (java.lang.Object)(recoveredValue197), (int)(0), (int)(recoveredValue198));
                     return (byte[])(recoveredValue197);
                  }
               } else {
                  byte recoveredValue199 = recoveredValue4[recoveredValue180];
                  byte recoveredValue200 = recoveredValue199;
                  if (recoveredValue199 != 0) {
                     if (recoveredValue12 != 1) {
                        int recoveredValue201 = recoveredValue180 + (1);
                        int recoveredValue202 = (int)(recoveredValue201);
                        int recoveredValue203 = (int)(recoveredValue201);
                        recoveredValue180 = recoveredValue202;
                        recoveredValue181 = recoveredValue203;
                        continue looprecoveredValue182;
                     } else {
                        if (!(recoveredValue200 == -1)) {
                           com.spire.presentation.packages.sprpjd recoveredValue207 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.spryno.spr_u2156__u201C_((java.lang.String)(("$\u007f)p-36r\"w/}!3/}%|4a#p2"))))));
                           throw recoveredValue207;
                        }
                        int recoveredValue208 = recoveredValue180 + (1);
                        int recoveredValue209 = (int)(recoveredValue208);
                        int recoveredValue210 = (int)(recoveredValue208);
                        recoveredValue180 = recoveredValue209;
                        recoveredValue181 = recoveredValue210;
                        continue looprecoveredValue182;
                     }
                  } else {
                     int recoveredValue211 = recoveredValue180 + (1);
                     int recoveredValue212 = recoveredValue4.length;
                     if (recoveredValue211 > recoveredValue212) {
                        com.spire.presentation.packages.sprpjd recoveredValue216 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprmis.spr_u2156__u201C_((java.lang.String)(("\u00063H8\t(\t|\u00012H>\u00043\u000b7"))))));
                        throw recoveredValue216;
                     } else {
                        if (!(recoveredValue211 >= 10)) {
                           com.spire.presentation.packages.sprpjd recoveredValue220 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprmis.spr_u2156__u201C_((java.lang.String)(("\u00063H8\t(\t|\u00012H>\u00043\u000b7"))))));
                           throw recoveredValue220;
                        }
                        int recoveredValue221 = recoveredValue4.length;
                        int recoveredValue222 = (recoveredValue221 - recoveredValue211);
                        byte[] recoveredValue223 = new byte[recoveredValue222];
                        byte[] recoveredValue224 = recoveredValue223;
                        int recoveredValue225 = recoveredValue224.length;
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue4), (int)(recoveredValue211), (java.lang.Object)(recoveredValue224), (int)(0), (int)(recoveredValue225));
                        return (byte[])(recoveredValue224);
                     }
                  }
               }
            }
         }
      }
   }

   private byte[] spr_u251A__u21A1_(byte[] arg0, int arg1, int arg2) throws com.spire.presentation.packages.sprpjd {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u2026_;
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         com.spire.presentation.packages.sprpjd recoveredValue4 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprmis.spr_u2156__u201C_((java.lang.String)(("\u001b3\u001a.\u0011pH(\u00005\u001b|\u00059\u001c4\u00078H5\u001b|\u00072\u0004%H:\u0007.H8\r?\u001a%\u0018(\u00013\u0006pH2\u0007(H:\u0007.H/\u0001;\u00065\u0006;"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprh recoveredValue5 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u203C_;
      byte[] recoveredValue6 = ((com.spire.presentation.packages.sprh)(recoveredValue5)).spr_u250A_((byte[])(arg0), (int)(arg1), (int)(arg2));
      byte[] recoveredValue7 = recoveredValue6;
      java.lang.Object recoveredValue8 = null;
      byte[] recoveredValue9 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u201C_;
      byte[] recoveredValue19;
      joinrecoveredValue10: {
if (recoveredValue9 != null) {
         byte[] recoveredValue11 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u201C_;
         byte[] recoveredValue12 = recoveredValue11;
         recoveredValue19 = (byte[])(recoveredValue12);
         break joinrecoveredValue10;
      } else {
         int recoveredValue14 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u2020_;
         byte[] recoveredValue15 = new byte[recoveredValue14];
         byte[] recoveredValue16 = recoveredValue15;
         java.security.SecureRandom recoveredValue17 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u201D_;
         ((java.security.SecureRandom)(recoveredValue17)).nextBytes((byte[])(recoveredValue16));
         recoveredValue19 = (byte[])(recoveredValue16);
         break joinrecoveredValue10;
      }
      }
      int recoveredValue20 = recoveredValue7.length;
      int recoveredValue21 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u2502_();
      if (!(recoveredValue20 >= recoveredValue21)) {
         com.spire.presentation.packages.sprpjd recoveredValue25 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.spryno.spr_u2156__u201C_((java.lang.String)(("$\u007f)p-32a3}%r2v\""))))));
         throw recoveredValue25;
      }
      boolean recoveredValue26 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u2031_;
      if ((recoveredValue26 ? 1 : 0) == 0) {
         int recoveredValue27 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u2020_;
         int recoveredValue28 = com.spire.presentation.packages.sprpmd.spr_u2583__u06E9_((byte[])(recoveredValue7), (int)(recoveredValue27));
         int recoveredValue29 = recoveredValue28;
         int recoveredValue30 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u2020_;
         byte[] recoveredValue31 = new byte[recoveredValue30];
         byte[] recoveredValue32 = recoveredValue31;
         int recoveredValue33 = 0;
         int recoveredValue34 = (int)(recoveredValue33);
         int recoveredValue35 = (int)(0);
         looprecoveredValue36: while (true) {
            int recoveredValue37 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u2020_;
            if (recoveredValue35 >= recoveredValue37) {
               return (byte[])(recoveredValue32);
            } else {
               int recoveredValue38 = recoveredValue7.length;
               int recoveredValue39 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u2020_;
               int recoveredValue40 = (recoveredValue38 - recoveredValue39);
               int recoveredValue41 = (recoveredValue34 + recoveredValue40);
               byte recoveredValue42 = recoveredValue7[recoveredValue41];
               int recoveredValue43 = (recoveredValue29 ^ -1);
               int recoveredValue44 = (recoveredValue42 & recoveredValue43);
               byte recoveredValue45 = recoveredValue19[recoveredValue34];
               int recoveredValue46 = (recoveredValue45 & recoveredValue29);
               int recoveredValue47 = (recoveredValue44 | recoveredValue46);
               byte recoveredValue48 = (byte)(recoveredValue47);
               int recoveredValue49 = recoveredValue34 + (1);
               recoveredValue32[recoveredValue34] = recoveredValue48;
               int recoveredValue50 = (int)(recoveredValue49);
               int recoveredValue51 = (int)(recoveredValue49);
               recoveredValue34 = recoveredValue50;
               recoveredValue35 = recoveredValue51;
               continue looprecoveredValue36;
            }
         }
      } else {
         int recoveredValue52 = recoveredValue7.length;
         com.spire.presentation.packages.sprh recoveredValue53 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u203C_;
         int recoveredValue54 = ((com.spire.presentation.packages.sprh)(recoveredValue53)).spr_u2502_();
         if (!(recoveredValue52 == recoveredValue54)) {
            com.spire.presentation.packages.sprpjd recoveredValue58 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprmis.spr_u2156__u201C_((java.lang.String)(("\n0\u0007?\u0003|\u00012\u000b3\u001a.\r?\u001c|\u001b5\u00129"))))));
            throw recoveredValue58;
         }
         int recoveredValue59 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u2020_;
         int recoveredValue60 = com.spire.presentation.packages.sprpmd.spr_u2583__u06E9_((byte[])(recoveredValue7), (int)(recoveredValue59));
         int recoveredValue61 = recoveredValue60;
         int recoveredValue62 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u2020_;
         byte[] recoveredValue63 = new byte[recoveredValue62];
         byte[] recoveredValue64 = recoveredValue63;
         int recoveredValue65 = 0;
         int recoveredValue66 = (int)(recoveredValue65);
         int recoveredValue67 = (int)(0);
         looprecoveredValue68: while (true) {
            int recoveredValue69 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u2020_;
            if (recoveredValue67 >= recoveredValue69) {
               return (byte[])(recoveredValue64);
            } else {
               int recoveredValue70 = recoveredValue7.length;
               int recoveredValue71 = ((com.spire.presentation.packages.sprpmd)(this)).spr_u2020_;
               int recoveredValue72 = (recoveredValue70 - recoveredValue71);
               int recoveredValue73 = (recoveredValue66 + recoveredValue72);
               byte recoveredValue74 = recoveredValue7[recoveredValue73];
               int recoveredValue75 = (recoveredValue61 ^ -1);
               int recoveredValue76 = (recoveredValue74 & recoveredValue75);
               byte recoveredValue77 = recoveredValue19[recoveredValue66];
               int recoveredValue78 = (recoveredValue77 & recoveredValue61);
               int recoveredValue79 = (recoveredValue76 | recoveredValue78);
               byte recoveredValue80 = (byte)(recoveredValue79);
               int recoveredValue81 = recoveredValue66 + (1);
               recoveredValue64[recoveredValue66] = recoveredValue80;
               int recoveredValue82 = (int)(recoveredValue81);
               int recoveredValue83 = (int)(recoveredValue81);
               recoveredValue66 = recoveredValue82;
               recoveredValue67 = recoveredValue83;
               continue looprecoveredValue68;
            }
         }
      }
   }

   private static int spr_u2583__u06E9_(byte[] arg0, int arg1) {
      int recoveredValue0 = 0;
      byte recoveredValue1 = arg0[0];
      int recoveredValue2 = (recoveredValue1 ^ 2);
      int recoveredValue3 = (0 | recoveredValue2);
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = arg0.length;
      int recoveredValue6 = (arg1 + 1);
      int recoveredValue7 = (recoveredValue5 - recoveredValue6);
      int recoveredValue8 = recoveredValue7;
      int recoveredValue9 = 1;
      int recoveredValue10 = (int)(recoveredValue4);
      int recoveredValue11 = (int)(recoveredValue9);
      int recoveredValue12 = (int)(1);
      looprecoveredValue13: while (true) {
         if (recoveredValue12 >= recoveredValue8) {
            int recoveredValue14 = arg0.length;
            int recoveredValue15 = (arg1 + 1);
            int recoveredValue16 = (recoveredValue14 - recoveredValue15);
            byte recoveredValue17 = arg0[recoveredValue16];
            int recoveredValue18 = (recoveredValue10 | recoveredValue17);
            int recoveredValue19 = recoveredValue18;
            int recoveredValue20 = (recoveredValue18 >> 1);
            int recoveredValue21 = (recoveredValue18 | recoveredValue20);
            int recoveredValue22 = recoveredValue21;
            int recoveredValue23 = (recoveredValue21 >> 2);
            int recoveredValue24 = (recoveredValue21 | recoveredValue23);
            int recoveredValue25 = recoveredValue24;
            int recoveredValue26 = (recoveredValue24 >> 4);
            int recoveredValue27 = (recoveredValue24 | recoveredValue26);
            int recoveredValue28 = recoveredValue27;
            int recoveredValue29 = (recoveredValue27 & 1);
            int recoveredValue30 = (recoveredValue29 - 1);
            int recoveredValue31 = (recoveredValue30 ^ -1);
            return (int)(recoveredValue31);
         } else {
            byte recoveredValue32 = arg0[recoveredValue11];
            byte recoveredValue33 = recoveredValue32;
            int recoveredValue34 = (recoveredValue32 >> 1);
            int recoveredValue35 = (recoveredValue32 | recoveredValue34);
            int recoveredValue36 = recoveredValue35;
            int recoveredValue37 = (recoveredValue35 >> 2);
            int recoveredValue38 = (recoveredValue35 | recoveredValue37);
            int recoveredValue39 = recoveredValue38;
            int recoveredValue40 = (recoveredValue38 >> 4);
            int recoveredValue41 = (recoveredValue38 | recoveredValue40);
            int recoveredValue42 = recoveredValue41;
            int recoveredValue43 = (recoveredValue42 & 1);
            int recoveredValue44 = recoveredValue11 + (1);
            int recoveredValue45 = (recoveredValue43 - 1);
            int recoveredValue46 = (recoveredValue10 | recoveredValue45);
            int recoveredValue47 = recoveredValue46;
            int recoveredValue48 = (int)(recoveredValue47);
            int recoveredValue49 = (int)(recoveredValue44);
            int recoveredValue50 = (int)(recoveredValue44);
            recoveredValue10 = recoveredValue48;
            recoveredValue11 = recoveredValue49;
            recoveredValue12 = recoveredValue50;
            continue looprecoveredValue13;
         }
      }
   }
}
