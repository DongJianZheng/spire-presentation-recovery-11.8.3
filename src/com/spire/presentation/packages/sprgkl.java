package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprgkl implements sprwn {
   private boolean spr_u00AE_;
   private SecureRandom spr_u00A9_;
   private boolean spr_u2019_;
   private int spr_u00B6_ = -1;
   private sprwn spr_u201C_;
   private byte[] spr_u2018_ = null;
   private byte[] spr_u2020_;
   public static final String spr_u2026_ = "com.spire.psmodel.security.pkcs1.not_strict";
   private boolean spr_u203C_;
   /** @deprecated */
   public static final String spr_u201D_ = "com.spire.psmodel.security.pkcs1.strict";
   private static final int spr_u2031_ = 10;

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      spryye spryye;
      sprgkl sprgkl;
      if (sprbj instanceof sprbgk) {
         sprbgk sprbgk = (sprbgk)sprbj;
         this.spr_u00A9_ = sprbgk.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
         spryye = (spryye)sprbgk.spr_u25D1_/* $VF was: spr◑ */();
         sprgkl = this;
      } else {
         if (!(spryye = (spryye)sprbj).spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */() && i) {
            this.spr_u00A9_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
         }

         sprgkl = this;
      }

      sprgkl.spr_u201C_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprbj);
      this.spr_u203C_ = spryye.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */();
      this.spr_u00AE_ = (boolean)i;
      byte[] abyte = new byte[this.spr_u201C_.spr_u2502_/* $VF was: spr│ */()];
      boolean flag = true;
      this.spr_u2020_ = abyte;
      if (this.spr_u00B6_ > 0 && this.spr_u2018_ == null && this.spr_u00A9_ == null) {
         throw new IllegalArgumentException(sprbrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("ORISNYX\u001cXY[ICNOO\nNKRNSG"));
      }
   }

   public sprwn spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u201C_;
   }

   public sprgkl(sprwn sprwn, int i) {
      this.spr_u201C_ = sprwn;
      this.spr_u2019_ = this.spr_u215F__u06E9_/* $VF was: spr⅟۩ */();
      this.spr_u00B6_ = i;
   }

   @Override
   public byte[] spr_u250A_(byte[] arg0, int arg1, int arg2) throws com.spire.presentation.packages.sprull {
      boolean recoveredValue0 = this.spr_u00AE_;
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
      int i = this.spr_u201C_.spr_u2507_/* $VF was: spr┇ */();
      return this.spr_u00AE_ ? i - 10 : i;
   }

   public sprgkl(sprwn sprwn) {
      this.spr_u201C_ = sprwn;
      this.spr_u2019_ = this.spr_u215F__u06E9_/* $VF was: spr⅟۩ */();
   }

   public sprgkl(sprwn sprwn, byte[] abyte) {
      this.spr_u201C_ = sprwn;
      this.spr_u2019_ = this.spr_u215F__u06E9_/* $VF was: spr⅟۩ */();
      this.spr_u2018_ = abyte;
      this.spr_u00B6_ = abyte.length;
   }

   @Override
   public int spr_u2502_/* $VF was: spr│ */() {
      int i = this.spr_u201C_.spr_u2502_/* $VF was: spr│ */();
      return this.spr_u00AE_ ? i : i - 10;
   }

   private boolean spr_u215F__u06E9_() {
      if (sprjcf.spr_u2102__u222C_("com.spire.psmodel.security.pkcs1.not_strict", true)) {
         return false;
      } else {
         return !sprjcf.spr_u2102__u222C_("com.spire.psmodel.security.pkcs1.strict", false);
      }
   }

   private byte[] spr_u258F__u06E9_(byte[] arg0, int arg1, int arg2) throws com.spire.presentation.packages.sprull {
      int recoveredValue0 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
      if (!(recoveredValue0 == -1)) {
         byte[] recoveredValue1 = this.spr_u251A__u21A1_((byte[])(arg0), (int)(arg1), (int)(arg2));
         return (byte[])(recoveredValue1);
      }
      com.spire.presentation.packages.sprwn recoveredValue2 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u201C_;
      byte[] recoveredValue3 = ((com.spire.presentation.packages.sprwn)(recoveredValue2)).spr_u250A_((byte[])(arg0), (int)(arg1), (int)(arg2));
      byte[] recoveredValue4 = recoveredValue3;
      boolean recoveredValue5 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u2019_;
      int recoveredValue6 = recoveredValue4.length;
      com.spire.presentation.packages.sprwn recoveredValue7 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u201C_;
      int recoveredValue8 = ((com.spire.presentation.packages.sprwn)(recoveredValue7)).spr_u2502_();
      if (recoveredValue6 == recoveredValue8) {
         int recoveredValue9 = ((recoveredValue5 ? 1 : 0) & 0);
         int recoveredValue10 = recoveredValue9;
         int recoveredValue11 = recoveredValue4.length;
         int recoveredValue12 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u2502_();
         if (recoveredValue11 >= recoveredValue12) {
            byte[] recoveredValue13 = recoveredValue4;
            byte recoveredValue14 = recoveredValue4[0];
            byte recoveredValue15 = recoveredValue14;
            boolean recoveredValue16 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u203C_;
            if ((recoveredValue16 ? 1 : 0) == 0) {
               if (recoveredValue15 == 1) {
                  int recoveredValue17 = 0;
                  int recoveredValue18 = this.spr_u224B__u244A_((byte)(recoveredValue15), (byte[])(recoveredValue13));
                  int recoveredValue19 = recoveredValue18;
                  int recoveredValue20 = recoveredValue19 + (1);
                  if (recoveredValue20 >= 10) {
                     int recoveredValue21 = (recoveredValue17 | 0);
                     if (!(recoveredValue21 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue13), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue25 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue25;
                     }
                     if (!(recoveredValue10 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue13), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue29 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue29;
                     }
                     int recoveredValue30 = recoveredValue13.length;
                     int recoveredValue31 = (recoveredValue30 - recoveredValue20);
                     byte[] recoveredValue32 = new byte[recoveredValue31];
                     byte[] recoveredValue33 = recoveredValue32;
                     int recoveredValue34 = recoveredValue33.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue13), (int)(recoveredValue20), (java.lang.Object)(recoveredValue33), (int)(0), (int)(recoveredValue34));
                     return (byte[])(recoveredValue33);
                  } else {
                     int recoveredValue35 = (recoveredValue17 | 1);
                     if (!(recoveredValue35 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue13), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue39 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue39;
                     }
                     if (!(recoveredValue10 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue13), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue43 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue43;
                     }
                     int recoveredValue44 = recoveredValue13.length;
                     int recoveredValue45 = (recoveredValue44 - recoveredValue20);
                     byte[] recoveredValue46 = new byte[recoveredValue45];
                     byte[] recoveredValue47 = recoveredValue46;
                     int recoveredValue48 = recoveredValue47.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue13), (int)(recoveredValue20), (java.lang.Object)(recoveredValue47), (int)(0), (int)(recoveredValue48));
                     return (byte[])(recoveredValue47);
                  }
               } else {
                  int recoveredValue49 = 1;
                  int recoveredValue50 = this.spr_u224B__u244A_((byte)(recoveredValue15), (byte[])(recoveredValue13));
                  int recoveredValue51 = recoveredValue50;
                  int recoveredValue52 = recoveredValue51 + (1);
                  if (recoveredValue52 >= 10) {
                     int recoveredValue53 = (recoveredValue49 | 0);
                     if (!(recoveredValue53 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue13), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue57 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue57;
                     }
                     if (!(recoveredValue10 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue13), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue61 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue61;
                     }
                     int recoveredValue62 = recoveredValue13.length;
                     int recoveredValue63 = (recoveredValue62 - recoveredValue52);
                     byte[] recoveredValue64 = new byte[recoveredValue63];
                     byte[] recoveredValue65 = recoveredValue64;
                     int recoveredValue66 = recoveredValue65.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue13), (int)(recoveredValue52), (java.lang.Object)(recoveredValue65), (int)(0), (int)(recoveredValue66));
                     return (byte[])(recoveredValue65);
                  } else {
                     int recoveredValue67 = (recoveredValue49 | 1);
                     if (!(recoveredValue67 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue13), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue71 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue71;
                     }
                     if (!(recoveredValue10 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue13), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue75 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue75;
                     }
                     int recoveredValue76 = recoveredValue13.length;
                     int recoveredValue77 = (recoveredValue76 - recoveredValue52);
                     byte[] recoveredValue78 = new byte[recoveredValue77];
                     byte[] recoveredValue79 = recoveredValue78;
                     int recoveredValue80 = recoveredValue79.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue13), (int)(recoveredValue52), (java.lang.Object)(recoveredValue79), (int)(0), (int)(recoveredValue80));
                     return (byte[])(recoveredValue79);
                  }
               }
            } else {
               if (recoveredValue15 == 2) {
                  int recoveredValue81 = 0;
                  int recoveredValue82 = this.spr_u224B__u244A_((byte)(recoveredValue15), (byte[])(recoveredValue13));
                  int recoveredValue83 = recoveredValue82;
                  int recoveredValue84 = recoveredValue83 + (1);
                  if (recoveredValue84 >= 10) {
                     int recoveredValue85 = (recoveredValue81 | 0);
                     if (!(recoveredValue85 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue13), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue89 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue89;
                     }
                     if (!(recoveredValue10 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue13), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue93 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue93;
                     }
                     int recoveredValue94 = recoveredValue13.length;
                     int recoveredValue95 = (recoveredValue94 - recoveredValue84);
                     byte[] recoveredValue96 = new byte[recoveredValue95];
                     byte[] recoveredValue97 = recoveredValue96;
                     int recoveredValue98 = recoveredValue97.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue13), (int)(recoveredValue84), (java.lang.Object)(recoveredValue97), (int)(0), (int)(recoveredValue98));
                     return (byte[])(recoveredValue97);
                  } else {
                     int recoveredValue99 = (recoveredValue81 | 1);
                     if (!(recoveredValue99 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue13), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue103 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue103;
                     }
                     if (!(recoveredValue10 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue13), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue107 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue107;
                     }
                     int recoveredValue108 = recoveredValue13.length;
                     int recoveredValue109 = (recoveredValue108 - recoveredValue84);
                     byte[] recoveredValue110 = new byte[recoveredValue109];
                     byte[] recoveredValue111 = recoveredValue110;
                     int recoveredValue112 = recoveredValue111.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue13), (int)(recoveredValue84), (java.lang.Object)(recoveredValue111), (int)(0), (int)(recoveredValue112));
                     return (byte[])(recoveredValue111);
                  }
               } else {
                  int recoveredValue113 = 1;
                  int recoveredValue114 = this.spr_u224B__u244A_((byte)(recoveredValue15), (byte[])(recoveredValue13));
                  int recoveredValue115 = recoveredValue114;
                  int recoveredValue116 = recoveredValue115 + (1);
                  if (recoveredValue116 >= 10) {
                     int recoveredValue117 = (recoveredValue113 | 0);
                     if (!(recoveredValue117 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue13), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue121 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue121;
                     }
                     if (!(recoveredValue10 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue13), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue125 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue125;
                     }
                     int recoveredValue126 = recoveredValue13.length;
                     int recoveredValue127 = (recoveredValue126 - recoveredValue116);
                     byte[] recoveredValue128 = new byte[recoveredValue127];
                     byte[] recoveredValue129 = recoveredValue128;
                     int recoveredValue130 = recoveredValue129.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue13), (int)(recoveredValue116), (java.lang.Object)(recoveredValue129), (int)(0), (int)(recoveredValue130));
                     return (byte[])(recoveredValue129);
                  } else {
                     int recoveredValue131 = (recoveredValue113 | 1);
                     if (!(recoveredValue131 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue13), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue135 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue135;
                     }
                     if (!(recoveredValue10 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue13), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue139 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue139;
                     }
                     int recoveredValue140 = recoveredValue13.length;
                     int recoveredValue141 = (recoveredValue140 - recoveredValue116);
                     byte[] recoveredValue142 = new byte[recoveredValue141];
                     byte[] recoveredValue143 = recoveredValue142;
                     int recoveredValue144 = recoveredValue143.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue13), (int)(recoveredValue116), (java.lang.Object)(recoveredValue143), (int)(0), (int)(recoveredValue144));
                     return (byte[])(recoveredValue143);
                  }
               }
            }
         } else {
            byte[] recoveredValue145 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u2020_;
            byte[] recoveredValue146 = recoveredValue145;
            byte recoveredValue147 = recoveredValue145[0];
            byte recoveredValue148 = recoveredValue147;
            boolean recoveredValue149 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u203C_;
            if ((recoveredValue149 ? 1 : 0) == 0) {
               if (recoveredValue148 == 1) {
                  int recoveredValue150 = 0;
                  int recoveredValue151 = this.spr_u224B__u244A_((byte)(recoveredValue148), (byte[])(recoveredValue146));
                  int recoveredValue152 = recoveredValue151;
                  int recoveredValue153 = recoveredValue152 + (1);
                  if (recoveredValue153 >= 10) {
                     int recoveredValue154 = (recoveredValue150 | 0);
                     if (!(recoveredValue154 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue146), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue158 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue158;
                     }
                     if (!(recoveredValue10 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue146), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue162 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue162;
                     }
                     int recoveredValue163 = recoveredValue146.length;
                     int recoveredValue164 = (recoveredValue163 - recoveredValue153);
                     byte[] recoveredValue165 = new byte[recoveredValue164];
                     byte[] recoveredValue166 = recoveredValue165;
                     int recoveredValue167 = recoveredValue166.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue146), (int)(recoveredValue153), (java.lang.Object)(recoveredValue166), (int)(0), (int)(recoveredValue167));
                     return (byte[])(recoveredValue166);
                  } else {
                     int recoveredValue168 = (recoveredValue150 | 1);
                     if (!(recoveredValue168 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue146), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue172 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue172;
                     }
                     if (!(recoveredValue10 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue146), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue176 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue176;
                     }
                     int recoveredValue177 = recoveredValue146.length;
                     int recoveredValue178 = (recoveredValue177 - recoveredValue153);
                     byte[] recoveredValue179 = new byte[recoveredValue178];
                     byte[] recoveredValue180 = recoveredValue179;
                     int recoveredValue181 = recoveredValue180.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue146), (int)(recoveredValue153), (java.lang.Object)(recoveredValue180), (int)(0), (int)(recoveredValue181));
                     return (byte[])(recoveredValue180);
                  }
               } else {
                  int recoveredValue182 = 1;
                  int recoveredValue183 = this.spr_u224B__u244A_((byte)(recoveredValue148), (byte[])(recoveredValue146));
                  int recoveredValue184 = recoveredValue183;
                  int recoveredValue185 = recoveredValue184 + (1);
                  if (recoveredValue185 >= 10) {
                     int recoveredValue186 = (recoveredValue182 | 0);
                     if (!(recoveredValue186 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue146), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue190 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue190;
                     }
                     if (!(recoveredValue10 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue146), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue194 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue194;
                     }
                     int recoveredValue195 = recoveredValue146.length;
                     int recoveredValue196 = (recoveredValue195 - recoveredValue185);
                     byte[] recoveredValue197 = new byte[recoveredValue196];
                     byte[] recoveredValue198 = recoveredValue197;
                     int recoveredValue199 = recoveredValue198.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue146), (int)(recoveredValue185), (java.lang.Object)(recoveredValue198), (int)(0), (int)(recoveredValue199));
                     return (byte[])(recoveredValue198);
                  } else {
                     int recoveredValue200 = (recoveredValue182 | 1);
                     if (!(recoveredValue200 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue146), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue204 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue204;
                     }
                     if (!(recoveredValue10 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue146), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue208 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue208;
                     }
                     int recoveredValue209 = recoveredValue146.length;
                     int recoveredValue210 = (recoveredValue209 - recoveredValue185);
                     byte[] recoveredValue211 = new byte[recoveredValue210];
                     byte[] recoveredValue212 = recoveredValue211;
                     int recoveredValue213 = recoveredValue212.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue146), (int)(recoveredValue185), (java.lang.Object)(recoveredValue212), (int)(0), (int)(recoveredValue213));
                     return (byte[])(recoveredValue212);
                  }
               }
            } else {
               if (recoveredValue148 == 2) {
                  int recoveredValue214 = 0;
                  int recoveredValue215 = this.spr_u224B__u244A_((byte)(recoveredValue148), (byte[])(recoveredValue146));
                  int recoveredValue216 = recoveredValue215;
                  int recoveredValue217 = recoveredValue216 + (1);
                  if (recoveredValue217 >= 10) {
                     int recoveredValue218 = (recoveredValue214 | 0);
                     if (!(recoveredValue218 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue146), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue222 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue222;
                     }
                     if (!(recoveredValue10 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue146), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue226 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue226;
                     }
                     int recoveredValue227 = recoveredValue146.length;
                     int recoveredValue228 = (recoveredValue227 - recoveredValue217);
                     byte[] recoveredValue229 = new byte[recoveredValue228];
                     byte[] recoveredValue230 = recoveredValue229;
                     int recoveredValue231 = recoveredValue230.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue146), (int)(recoveredValue217), (java.lang.Object)(recoveredValue230), (int)(0), (int)(recoveredValue231));
                     return (byte[])(recoveredValue230);
                  } else {
                     int recoveredValue232 = (recoveredValue214 | 1);
                     if (!(recoveredValue232 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue146), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue236 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue236;
                     }
                     if (!(recoveredValue10 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue146), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue240 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue240;
                     }
                     int recoveredValue241 = recoveredValue146.length;
                     int recoveredValue242 = (recoveredValue241 - recoveredValue217);
                     byte[] recoveredValue243 = new byte[recoveredValue242];
                     byte[] recoveredValue244 = recoveredValue243;
                     int recoveredValue245 = recoveredValue244.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue146), (int)(recoveredValue217), (java.lang.Object)(recoveredValue244), (int)(0), (int)(recoveredValue245));
                     return (byte[])(recoveredValue244);
                  }
               } else {
                  int recoveredValue246 = 1;
                  int recoveredValue247 = this.spr_u224B__u244A_((byte)(recoveredValue148), (byte[])(recoveredValue146));
                  int recoveredValue248 = recoveredValue247;
                  int recoveredValue249 = recoveredValue248 + (1);
                  if (recoveredValue249 >= 10) {
                     int recoveredValue250 = (recoveredValue246 | 0);
                     if (!(recoveredValue250 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue146), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue254 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue254;
                     }
                     if (!(recoveredValue10 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue146), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue258 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue258;
                     }
                     int recoveredValue259 = recoveredValue146.length;
                     int recoveredValue260 = (recoveredValue259 - recoveredValue249);
                     byte[] recoveredValue261 = new byte[recoveredValue260];
                     byte[] recoveredValue262 = recoveredValue261;
                     int recoveredValue263 = recoveredValue262.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue146), (int)(recoveredValue249), (java.lang.Object)(recoveredValue262), (int)(0), (int)(recoveredValue263));
                     return (byte[])(recoveredValue262);
                  } else {
                     int recoveredValue264 = (recoveredValue246 | 1);
                     if (!(recoveredValue264 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue146), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue268 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue268;
                     }
                     if (!(recoveredValue10 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue146), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue272 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue272;
                     }
                     int recoveredValue273 = recoveredValue146.length;
                     int recoveredValue274 = (recoveredValue273 - recoveredValue249);
                     byte[] recoveredValue275 = new byte[recoveredValue274];
                     byte[] recoveredValue276 = recoveredValue275;
                     int recoveredValue277 = recoveredValue276.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue146), (int)(recoveredValue249), (java.lang.Object)(recoveredValue276), (int)(0), (int)(recoveredValue277));
                     return (byte[])(recoveredValue276);
                  }
               }
            }
         }
      } else {
         int recoveredValue278 = ((recoveredValue5 ? 1 : 0) & 1);
         int recoveredValue279 = recoveredValue278;
         int recoveredValue280 = recoveredValue4.length;
         int recoveredValue281 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u2502_();
         if (recoveredValue280 >= recoveredValue281) {
            byte[] recoveredValue282 = recoveredValue4;
            byte recoveredValue283 = recoveredValue4[0];
            byte recoveredValue284 = recoveredValue283;
            boolean recoveredValue285 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u203C_;
            if ((recoveredValue285 ? 1 : 0) == 0) {
               if (recoveredValue284 == 1) {
                  int recoveredValue286 = 0;
                  int recoveredValue287 = this.spr_u224B__u244A_((byte)(recoveredValue284), (byte[])(recoveredValue282));
                  int recoveredValue288 = recoveredValue287;
                  int recoveredValue289 = recoveredValue288 + (1);
                  if (recoveredValue289 >= 10) {
                     int recoveredValue290 = (recoveredValue286 | 0);
                     if (!(recoveredValue290 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue282), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue294 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue294;
                     }
                     if (!(recoveredValue279 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue282), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue298 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue298;
                     }
                     int recoveredValue299 = recoveredValue282.length;
                     int recoveredValue300 = (recoveredValue299 - recoveredValue289);
                     byte[] recoveredValue301 = new byte[recoveredValue300];
                     byte[] recoveredValue302 = recoveredValue301;
                     int recoveredValue303 = recoveredValue302.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue282), (int)(recoveredValue289), (java.lang.Object)(recoveredValue302), (int)(0), (int)(recoveredValue303));
                     return (byte[])(recoveredValue302);
                  } else {
                     int recoveredValue304 = (recoveredValue286 | 1);
                     if (!(recoveredValue304 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue282), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue308 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue308;
                     }
                     if (!(recoveredValue279 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue282), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue312 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue312;
                     }
                     int recoveredValue313 = recoveredValue282.length;
                     int recoveredValue314 = (recoveredValue313 - recoveredValue289);
                     byte[] recoveredValue315 = new byte[recoveredValue314];
                     byte[] recoveredValue316 = recoveredValue315;
                     int recoveredValue317 = recoveredValue316.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue282), (int)(recoveredValue289), (java.lang.Object)(recoveredValue316), (int)(0), (int)(recoveredValue317));
                     return (byte[])(recoveredValue316);
                  }
               } else {
                  int recoveredValue318 = 1;
                  int recoveredValue319 = this.spr_u224B__u244A_((byte)(recoveredValue284), (byte[])(recoveredValue282));
                  int recoveredValue320 = recoveredValue319;
                  int recoveredValue321 = recoveredValue320 + (1);
                  if (recoveredValue321 >= 10) {
                     int recoveredValue322 = (recoveredValue318 | 0);
                     if (!(recoveredValue322 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue282), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue326 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue326;
                     }
                     if (!(recoveredValue279 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue282), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue330 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue330;
                     }
                     int recoveredValue331 = recoveredValue282.length;
                     int recoveredValue332 = (recoveredValue331 - recoveredValue321);
                     byte[] recoveredValue333 = new byte[recoveredValue332];
                     byte[] recoveredValue334 = recoveredValue333;
                     int recoveredValue335 = recoveredValue334.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue282), (int)(recoveredValue321), (java.lang.Object)(recoveredValue334), (int)(0), (int)(recoveredValue335));
                     return (byte[])(recoveredValue334);
                  } else {
                     int recoveredValue336 = (recoveredValue318 | 1);
                     if (!(recoveredValue336 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue282), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue340 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue340;
                     }
                     if (!(recoveredValue279 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue282), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue344 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue344;
                     }
                     int recoveredValue345 = recoveredValue282.length;
                     int recoveredValue346 = (recoveredValue345 - recoveredValue321);
                     byte[] recoveredValue347 = new byte[recoveredValue346];
                     byte[] recoveredValue348 = recoveredValue347;
                     int recoveredValue349 = recoveredValue348.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue282), (int)(recoveredValue321), (java.lang.Object)(recoveredValue348), (int)(0), (int)(recoveredValue349));
                     return (byte[])(recoveredValue348);
                  }
               }
            } else {
               if (recoveredValue284 == 2) {
                  int recoveredValue350 = 0;
                  int recoveredValue351 = this.spr_u224B__u244A_((byte)(recoveredValue284), (byte[])(recoveredValue282));
                  int recoveredValue352 = recoveredValue351;
                  int recoveredValue353 = recoveredValue352 + (1);
                  if (recoveredValue353 >= 10) {
                     int recoveredValue354 = (recoveredValue350 | 0);
                     if (!(recoveredValue354 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue282), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue358 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue358;
                     }
                     if (!(recoveredValue279 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue282), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue362 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue362;
                     }
                     int recoveredValue363 = recoveredValue282.length;
                     int recoveredValue364 = (recoveredValue363 - recoveredValue353);
                     byte[] recoveredValue365 = new byte[recoveredValue364];
                     byte[] recoveredValue366 = recoveredValue365;
                     int recoveredValue367 = recoveredValue366.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue282), (int)(recoveredValue353), (java.lang.Object)(recoveredValue366), (int)(0), (int)(recoveredValue367));
                     return (byte[])(recoveredValue366);
                  } else {
                     int recoveredValue368 = (recoveredValue350 | 1);
                     if (!(recoveredValue368 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue282), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue372 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue372;
                     }
                     if (!(recoveredValue279 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue282), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue376 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue376;
                     }
                     int recoveredValue377 = recoveredValue282.length;
                     int recoveredValue378 = (recoveredValue377 - recoveredValue353);
                     byte[] recoveredValue379 = new byte[recoveredValue378];
                     byte[] recoveredValue380 = recoveredValue379;
                     int recoveredValue381 = recoveredValue380.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue282), (int)(recoveredValue353), (java.lang.Object)(recoveredValue380), (int)(0), (int)(recoveredValue381));
                     return (byte[])(recoveredValue380);
                  }
               } else {
                  int recoveredValue382 = 1;
                  int recoveredValue383 = this.spr_u224B__u244A_((byte)(recoveredValue284), (byte[])(recoveredValue282));
                  int recoveredValue384 = recoveredValue383;
                  int recoveredValue385 = recoveredValue384 + (1);
                  if (recoveredValue385 >= 10) {
                     int recoveredValue386 = (recoveredValue382 | 0);
                     if (!(recoveredValue386 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue282), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue390 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue390;
                     }
                     if (!(recoveredValue279 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue282), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue394 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue394;
                     }
                     int recoveredValue395 = recoveredValue282.length;
                     int recoveredValue396 = (recoveredValue395 - recoveredValue385);
                     byte[] recoveredValue397 = new byte[recoveredValue396];
                     byte[] recoveredValue398 = recoveredValue397;
                     int recoveredValue399 = recoveredValue398.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue282), (int)(recoveredValue385), (java.lang.Object)(recoveredValue398), (int)(0), (int)(recoveredValue399));
                     return (byte[])(recoveredValue398);
                  } else {
                     int recoveredValue400 = (recoveredValue382 | 1);
                     if (!(recoveredValue400 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue282), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue404 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue404;
                     }
                     if (!(recoveredValue279 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue282), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue408 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue408;
                     }
                     int recoveredValue409 = recoveredValue282.length;
                     int recoveredValue410 = (recoveredValue409 - recoveredValue385);
                     byte[] recoveredValue411 = new byte[recoveredValue410];
                     byte[] recoveredValue412 = recoveredValue411;
                     int recoveredValue413 = recoveredValue412.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue282), (int)(recoveredValue385), (java.lang.Object)(recoveredValue412), (int)(0), (int)(recoveredValue413));
                     return (byte[])(recoveredValue412);
                  }
               }
            }
         } else {
            byte[] recoveredValue414 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u2020_;
            byte[] recoveredValue415 = recoveredValue414;
            byte recoveredValue416 = recoveredValue414[0];
            byte recoveredValue417 = recoveredValue416;
            boolean recoveredValue418 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u203C_;
            if ((recoveredValue418 ? 1 : 0) == 0) {
               if (recoveredValue417 == 1) {
                  int recoveredValue419 = 0;
                  int recoveredValue420 = this.spr_u224B__u244A_((byte)(recoveredValue417), (byte[])(recoveredValue415));
                  int recoveredValue421 = recoveredValue420;
                  int recoveredValue422 = recoveredValue421 + (1);
                  if (recoveredValue422 >= 10) {
                     int recoveredValue423 = (recoveredValue419 | 0);
                     if (!(recoveredValue423 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue415), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue427 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue427;
                     }
                     if (!(recoveredValue279 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue415), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue431 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue431;
                     }
                     int recoveredValue432 = recoveredValue415.length;
                     int recoveredValue433 = (recoveredValue432 - recoveredValue422);
                     byte[] recoveredValue434 = new byte[recoveredValue433];
                     byte[] recoveredValue435 = recoveredValue434;
                     int recoveredValue436 = recoveredValue435.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue415), (int)(recoveredValue422), (java.lang.Object)(recoveredValue435), (int)(0), (int)(recoveredValue436));
                     return (byte[])(recoveredValue435);
                  } else {
                     int recoveredValue437 = (recoveredValue419 | 1);
                     if (!(recoveredValue437 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue415), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue441 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue441;
                     }
                     if (!(recoveredValue279 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue415), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue445 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue445;
                     }
                     int recoveredValue446 = recoveredValue415.length;
                     int recoveredValue447 = (recoveredValue446 - recoveredValue422);
                     byte[] recoveredValue448 = new byte[recoveredValue447];
                     byte[] recoveredValue449 = recoveredValue448;
                     int recoveredValue450 = recoveredValue449.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue415), (int)(recoveredValue422), (java.lang.Object)(recoveredValue449), (int)(0), (int)(recoveredValue450));
                     return (byte[])(recoveredValue449);
                  }
               } else {
                  int recoveredValue451 = 1;
                  int recoveredValue452 = this.spr_u224B__u244A_((byte)(recoveredValue417), (byte[])(recoveredValue415));
                  int recoveredValue453 = recoveredValue452;
                  int recoveredValue454 = recoveredValue453 + (1);
                  if (recoveredValue454 >= 10) {
                     int recoveredValue455 = (recoveredValue451 | 0);
                     if (!(recoveredValue455 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue415), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue459 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue459;
                     }
                     if (!(recoveredValue279 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue415), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue463 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue463;
                     }
                     int recoveredValue464 = recoveredValue415.length;
                     int recoveredValue465 = (recoveredValue464 - recoveredValue454);
                     byte[] recoveredValue466 = new byte[recoveredValue465];
                     byte[] recoveredValue467 = recoveredValue466;
                     int recoveredValue468 = recoveredValue467.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue415), (int)(recoveredValue454), (java.lang.Object)(recoveredValue467), (int)(0), (int)(recoveredValue468));
                     return (byte[])(recoveredValue467);
                  } else {
                     int recoveredValue469 = (recoveredValue451 | 1);
                     if (!(recoveredValue469 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue415), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue473 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue473;
                     }
                     if (!(recoveredValue279 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue415), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue477 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue477;
                     }
                     int recoveredValue478 = recoveredValue415.length;
                     int recoveredValue479 = (recoveredValue478 - recoveredValue454);
                     byte[] recoveredValue480 = new byte[recoveredValue479];
                     byte[] recoveredValue481 = recoveredValue480;
                     int recoveredValue482 = recoveredValue481.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue415), (int)(recoveredValue454), (java.lang.Object)(recoveredValue481), (int)(0), (int)(recoveredValue482));
                     return (byte[])(recoveredValue481);
                  }
               }
            } else {
               if (recoveredValue417 == 2) {
                  int recoveredValue483 = 0;
                  int recoveredValue484 = this.spr_u224B__u244A_((byte)(recoveredValue417), (byte[])(recoveredValue415));
                  int recoveredValue485 = recoveredValue484;
                  int recoveredValue486 = recoveredValue485 + (1);
                  if (recoveredValue486 >= 10) {
                     int recoveredValue487 = (recoveredValue483 | 0);
                     if (!(recoveredValue487 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue415), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue491 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue491;
                     }
                     if (!(recoveredValue279 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue415), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue495 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue495;
                     }
                     int recoveredValue496 = recoveredValue415.length;
                     int recoveredValue497 = (recoveredValue496 - recoveredValue486);
                     byte[] recoveredValue498 = new byte[recoveredValue497];
                     byte[] recoveredValue499 = recoveredValue498;
                     int recoveredValue500 = recoveredValue499.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue415), (int)(recoveredValue486), (java.lang.Object)(recoveredValue499), (int)(0), (int)(recoveredValue500));
                     return (byte[])(recoveredValue499);
                  } else {
                     int recoveredValue501 = (recoveredValue483 | 1);
                     if (!(recoveredValue501 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue415), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue505 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue505;
                     }
                     if (!(recoveredValue279 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue415), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue509 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue509;
                     }
                     int recoveredValue510 = recoveredValue415.length;
                     int recoveredValue511 = (recoveredValue510 - recoveredValue486);
                     byte[] recoveredValue512 = new byte[recoveredValue511];
                     byte[] recoveredValue513 = recoveredValue512;
                     int recoveredValue514 = recoveredValue513.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue415), (int)(recoveredValue486), (java.lang.Object)(recoveredValue513), (int)(0), (int)(recoveredValue514));
                     return (byte[])(recoveredValue513);
                  }
               } else {
                  int recoveredValue515 = 1;
                  int recoveredValue516 = this.spr_u224B__u244A_((byte)(recoveredValue417), (byte[])(recoveredValue415));
                  int recoveredValue517 = recoveredValue516;
                  int recoveredValue518 = recoveredValue517 + (1);
                  if (recoveredValue518 >= 10) {
                     int recoveredValue519 = (recoveredValue515 | 0);
                     if (!(recoveredValue519 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue415), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue523 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue523;
                     }
                     if (!(recoveredValue279 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue415), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue527 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue527;
                     }
                     int recoveredValue528 = recoveredValue415.length;
                     int recoveredValue529 = (recoveredValue528 - recoveredValue518);
                     byte[] recoveredValue530 = new byte[recoveredValue529];
                     byte[] recoveredValue531 = recoveredValue530;
                     int recoveredValue532 = recoveredValue531.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue415), (int)(recoveredValue518), (java.lang.Object)(recoveredValue531), (int)(0), (int)(recoveredValue532));
                     return (byte[])(recoveredValue531);
                  } else {
                     int recoveredValue533 = (recoveredValue515 | 1);
                     if (!(recoveredValue533 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue415), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue537 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprbrp.spr_u2156__u201C_((java.lang.String)(("HPE_A\u001cCRISXNO_^"))))));
                        throw recoveredValue537;
                     }
                     if (!(recoveredValue279 == 0)) {
                        com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue415), (byte)((byte)(0)));
                        com.spire.presentation.packages.sprull recoveredValue541 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u001f\u001e\u0012\u0011\u0016R\u0014\u001c\u001e\u001d\u000f\u0000\u0018\u0011\tR\u000e\u001b\u0007\u0017"))))));
                        throw recoveredValue541;
                     }
                     int recoveredValue542 = recoveredValue415.length;
                     int recoveredValue543 = (recoveredValue542 - recoveredValue518);
                     byte[] recoveredValue544 = new byte[recoveredValue543];
                     byte[] recoveredValue545 = recoveredValue544;
                     int recoveredValue546 = recoveredValue545.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue415), (int)(recoveredValue518), (java.lang.Object)(recoveredValue545), (int)(0), (int)(recoveredValue546));
                     return (byte[])(recoveredValue545);
                  }
               }
            }
         }
      }
   }

   private byte[] spr_u2591__u06E9_(byte[] arg0, int arg1, int arg2) throws com.spire.presentation.packages.sprull {
      int recoveredValue0 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u2507_();
      if (!(arg2 <= recoveredValue0)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u0014\u001c\r\u0007\tR\u0019\u0013\t\u0013]\u0006\u0012\u001d]\u001e\u001c\u0000\u001a\u0017"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprwn recoveredValue5 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u201C_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprwn)(recoveredValue5)).spr_u2507_();
      byte[] recoveredValue7 = new byte[recoveredValue6];
      byte[] recoveredValue8 = recoveredValue7;
      boolean recoveredValue9 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u203C_;
      if ((recoveredValue9 ? 1 : 0) == 0) {
         java.security.SecureRandom recoveredValue10 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00A9_;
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
               com.spire.presentation.packages.sprwn recoveredValue23 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u201C_;
               int recoveredValue24 = recoveredValue8.length;
               byte[] recoveredValue25 = ((com.spire.presentation.packages.sprwn)(recoveredValue23)).spr_u250A_((byte[])(recoveredValue8), (int)(0), (int)(recoveredValue24));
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
                     java.security.SecureRandom recoveredValue32 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00A9_;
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
               com.spire.presentation.packages.sprwn recoveredValue48 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u201C_;
               int recoveredValue49 = recoveredValue8.length;
               byte[] recoveredValue50 = ((com.spire.presentation.packages.sprwn)(recoveredValue48)).spr_u250A_((byte[])(recoveredValue8), (int)(0), (int)(recoveredValue49));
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

   private int spr_u224B__u244A_(byte arg0, byte[] arg1) throws com.spire.presentation.packages.sprull {
      int recoveredValue0 = -1;
      int recoveredValue1 = 0;
      int recoveredValue2 = 1;
      int recoveredValue3 = (int)(recoveredValue0);
      int recoveredValue4 = (int)(recoveredValue1);
      int recoveredValue5 = (int)(recoveredValue2);
      int recoveredValue6 = (int)(1);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = arg1.length;
         if (recoveredValue6 == recoveredValue8) {
            if (recoveredValue4 == 0) {
               return (int)(recoveredValue3);
            } else {
               return (int)(-1);
            }
         } else {
            byte recoveredValue9 = arg1[recoveredValue5];
            byte recoveredValue10 = recoveredValue9;
            if (recoveredValue9 != 0) {
               if (recoveredValue3 >= 0) {
                  int recoveredValue11 = (0 & 0);
                  if (recoveredValue11 == 0) {
                     if (arg0 != 1) {
                        if (recoveredValue3 >= 0) {
                           int recoveredValue12 = (0 & 0);
                           if (recoveredValue10 == -1) {
                              int recoveredValue13 = (recoveredValue12 & 0);
                              int recoveredValue14 = recoveredValue5 + (1);
                              int recoveredValue15 = (recoveredValue4 | recoveredValue13);
                              int recoveredValue16 = recoveredValue15;
                              int recoveredValue17 = (int)(recoveredValue3);
                              int recoveredValue18 = (int)(recoveredValue16);
                              int recoveredValue19 = (int)(recoveredValue14);
                              int recoveredValue20 = (int)(recoveredValue14);
                              recoveredValue3 = recoveredValue17;
                              recoveredValue4 = recoveredValue18;
                              recoveredValue5 = recoveredValue19;
                              recoveredValue6 = recoveredValue20;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue21 = (recoveredValue12 & 1);
                              int recoveredValue22 = recoveredValue5 + (1);
                              int recoveredValue23 = (recoveredValue4 | recoveredValue21);
                              int recoveredValue24 = recoveredValue23;
                              int recoveredValue25 = (int)(recoveredValue3);
                              int recoveredValue26 = (int)(recoveredValue24);
                              int recoveredValue27 = (int)(recoveredValue22);
                              int recoveredValue28 = (int)(recoveredValue22);
                              recoveredValue3 = recoveredValue25;
                              recoveredValue4 = recoveredValue26;
                              recoveredValue5 = recoveredValue27;
                              recoveredValue6 = recoveredValue28;
                              continue looprecoveredValue7;
                           }
                        } else {
                           int recoveredValue29 = (0 & 1);
                           if (recoveredValue10 == -1) {
                              int recoveredValue30 = (recoveredValue29 & 0);
                              int recoveredValue31 = recoveredValue5 + (1);
                              int recoveredValue32 = (recoveredValue4 | recoveredValue30);
                              int recoveredValue33 = recoveredValue32;
                              int recoveredValue34 = (int)(recoveredValue3);
                              int recoveredValue35 = (int)(recoveredValue33);
                              int recoveredValue36 = (int)(recoveredValue31);
                              int recoveredValue37 = (int)(recoveredValue31);
                              recoveredValue3 = recoveredValue34;
                              recoveredValue4 = recoveredValue35;
                              recoveredValue5 = recoveredValue36;
                              recoveredValue6 = recoveredValue37;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue38 = (recoveredValue29 & 1);
                              int recoveredValue39 = recoveredValue5 + (1);
                              int recoveredValue40 = (recoveredValue4 | recoveredValue38);
                              int recoveredValue41 = recoveredValue40;
                              int recoveredValue42 = (int)(recoveredValue3);
                              int recoveredValue43 = (int)(recoveredValue41);
                              int recoveredValue44 = (int)(recoveredValue39);
                              int recoveredValue45 = (int)(recoveredValue39);
                              recoveredValue3 = recoveredValue42;
                              recoveredValue4 = recoveredValue43;
                              recoveredValue5 = recoveredValue44;
                              recoveredValue6 = recoveredValue45;
                              continue looprecoveredValue7;
                           }
                        }
                     } else {
                        if (recoveredValue3 >= 0) {
                           int recoveredValue46 = (1 & 0);
                           if (recoveredValue10 == -1) {
                              int recoveredValue47 = (recoveredValue46 & 0);
                              int recoveredValue48 = recoveredValue5 + (1);
                              int recoveredValue49 = (recoveredValue4 | recoveredValue47);
                              int recoveredValue50 = recoveredValue49;
                              int recoveredValue51 = (int)(recoveredValue3);
                              int recoveredValue52 = (int)(recoveredValue50);
                              int recoveredValue53 = (int)(recoveredValue48);
                              int recoveredValue54 = (int)(recoveredValue48);
                              recoveredValue3 = recoveredValue51;
                              recoveredValue4 = recoveredValue52;
                              recoveredValue5 = recoveredValue53;
                              recoveredValue6 = recoveredValue54;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue55 = (recoveredValue46 & 1);
                              int recoveredValue56 = recoveredValue5 + (1);
                              int recoveredValue57 = (recoveredValue4 | recoveredValue55);
                              int recoveredValue58 = recoveredValue57;
                              int recoveredValue59 = (int)(recoveredValue3);
                              int recoveredValue60 = (int)(recoveredValue58);
                              int recoveredValue61 = (int)(recoveredValue56);
                              int recoveredValue62 = (int)(recoveredValue56);
                              recoveredValue3 = recoveredValue59;
                              recoveredValue4 = recoveredValue60;
                              recoveredValue5 = recoveredValue61;
                              recoveredValue6 = recoveredValue62;
                              continue looprecoveredValue7;
                           }
                        } else {
                           int recoveredValue63 = (1 & 1);
                           if (recoveredValue10 == -1) {
                              int recoveredValue64 = (recoveredValue63 & 0);
                              int recoveredValue65 = recoveredValue5 + (1);
                              int recoveredValue66 = (recoveredValue4 | recoveredValue64);
                              int recoveredValue67 = recoveredValue66;
                              int recoveredValue68 = (int)(recoveredValue3);
                              int recoveredValue69 = (int)(recoveredValue67);
                              int recoveredValue70 = (int)(recoveredValue65);
                              int recoveredValue71 = (int)(recoveredValue65);
                              recoveredValue3 = recoveredValue68;
                              recoveredValue4 = recoveredValue69;
                              recoveredValue5 = recoveredValue70;
                              recoveredValue6 = recoveredValue71;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue72 = (recoveredValue63 & 1);
                              int recoveredValue73 = recoveredValue5 + (1);
                              int recoveredValue74 = (recoveredValue4 | recoveredValue72);
                              int recoveredValue75 = recoveredValue74;
                              int recoveredValue76 = (int)(recoveredValue3);
                              int recoveredValue77 = (int)(recoveredValue75);
                              int recoveredValue78 = (int)(recoveredValue73);
                              int recoveredValue79 = (int)(recoveredValue73);
                              recoveredValue3 = recoveredValue76;
                              recoveredValue4 = recoveredValue77;
                              recoveredValue5 = recoveredValue78;
                              recoveredValue6 = recoveredValue79;
                              continue looprecoveredValue7;
                           }
                        }
                     }
                  } else {
                     int recoveredValue80 = recoveredValue5;
                     if (arg0 != 1) {
                        if (recoveredValue80 >= 0) {
                           int recoveredValue81 = (0 & 0);
                           if (recoveredValue10 == -1) {
                              int recoveredValue82 = (recoveredValue81 & 0);
                              int recoveredValue83 = recoveredValue5 + (1);
                              int recoveredValue84 = (recoveredValue4 | recoveredValue82);
                              int recoveredValue85 = recoveredValue84;
                              int recoveredValue86 = (int)(recoveredValue80);
                              int recoveredValue87 = (int)(recoveredValue85);
                              int recoveredValue88 = (int)(recoveredValue83);
                              int recoveredValue89 = (int)(recoveredValue83);
                              recoveredValue3 = recoveredValue86;
                              recoveredValue4 = recoveredValue87;
                              recoveredValue5 = recoveredValue88;
                              recoveredValue6 = recoveredValue89;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue90 = (recoveredValue81 & 1);
                              int recoveredValue91 = recoveredValue5 + (1);
                              int recoveredValue92 = (recoveredValue4 | recoveredValue90);
                              int recoveredValue93 = recoveredValue92;
                              int recoveredValue94 = (int)(recoveredValue80);
                              int recoveredValue95 = (int)(recoveredValue93);
                              int recoveredValue96 = (int)(recoveredValue91);
                              int recoveredValue97 = (int)(recoveredValue91);
                              recoveredValue3 = recoveredValue94;
                              recoveredValue4 = recoveredValue95;
                              recoveredValue5 = recoveredValue96;
                              recoveredValue6 = recoveredValue97;
                              continue looprecoveredValue7;
                           }
                        } else {
                           int recoveredValue98 = (0 & 1);
                           if (recoveredValue10 == -1) {
                              int recoveredValue99 = (recoveredValue98 & 0);
                              int recoveredValue100 = recoveredValue5 + (1);
                              int recoveredValue101 = (recoveredValue4 | recoveredValue99);
                              int recoveredValue102 = recoveredValue101;
                              int recoveredValue103 = (int)(recoveredValue80);
                              int recoveredValue104 = (int)(recoveredValue102);
                              int recoveredValue105 = (int)(recoveredValue100);
                              int recoveredValue106 = (int)(recoveredValue100);
                              recoveredValue3 = recoveredValue103;
                              recoveredValue4 = recoveredValue104;
                              recoveredValue5 = recoveredValue105;
                              recoveredValue6 = recoveredValue106;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue107 = (recoveredValue98 & 1);
                              int recoveredValue108 = recoveredValue5 + (1);
                              int recoveredValue109 = (recoveredValue4 | recoveredValue107);
                              int recoveredValue110 = recoveredValue109;
                              int recoveredValue111 = (int)(recoveredValue80);
                              int recoveredValue112 = (int)(recoveredValue110);
                              int recoveredValue113 = (int)(recoveredValue108);
                              int recoveredValue114 = (int)(recoveredValue108);
                              recoveredValue3 = recoveredValue111;
                              recoveredValue4 = recoveredValue112;
                              recoveredValue5 = recoveredValue113;
                              recoveredValue6 = recoveredValue114;
                              continue looprecoveredValue7;
                           }
                        }
                     } else {
                        if (recoveredValue80 >= 0) {
                           int recoveredValue115 = (1 & 0);
                           if (recoveredValue10 == -1) {
                              int recoveredValue116 = (recoveredValue115 & 0);
                              int recoveredValue117 = recoveredValue5 + (1);
                              int recoveredValue118 = (recoveredValue4 | recoveredValue116);
                              int recoveredValue119 = recoveredValue118;
                              int recoveredValue120 = (int)(recoveredValue80);
                              int recoveredValue121 = (int)(recoveredValue119);
                              int recoveredValue122 = (int)(recoveredValue117);
                              int recoveredValue123 = (int)(recoveredValue117);
                              recoveredValue3 = recoveredValue120;
                              recoveredValue4 = recoveredValue121;
                              recoveredValue5 = recoveredValue122;
                              recoveredValue6 = recoveredValue123;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue124 = (recoveredValue115 & 1);
                              int recoveredValue125 = recoveredValue5 + (1);
                              int recoveredValue126 = (recoveredValue4 | recoveredValue124);
                              int recoveredValue127 = recoveredValue126;
                              int recoveredValue128 = (int)(recoveredValue80);
                              int recoveredValue129 = (int)(recoveredValue127);
                              int recoveredValue130 = (int)(recoveredValue125);
                              int recoveredValue131 = (int)(recoveredValue125);
                              recoveredValue3 = recoveredValue128;
                              recoveredValue4 = recoveredValue129;
                              recoveredValue5 = recoveredValue130;
                              recoveredValue6 = recoveredValue131;
                              continue looprecoveredValue7;
                           }
                        } else {
                           int recoveredValue132 = (1 & 1);
                           if (recoveredValue10 == -1) {
                              int recoveredValue133 = (recoveredValue132 & 0);
                              int recoveredValue134 = recoveredValue5 + (1);
                              int recoveredValue135 = (recoveredValue4 | recoveredValue133);
                              int recoveredValue136 = recoveredValue135;
                              int recoveredValue137 = (int)(recoveredValue80);
                              int recoveredValue138 = (int)(recoveredValue136);
                              int recoveredValue139 = (int)(recoveredValue134);
                              int recoveredValue140 = (int)(recoveredValue134);
                              recoveredValue3 = recoveredValue137;
                              recoveredValue4 = recoveredValue138;
                              recoveredValue5 = recoveredValue139;
                              recoveredValue6 = recoveredValue140;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue141 = (recoveredValue132 & 1);
                              int recoveredValue142 = recoveredValue5 + (1);
                              int recoveredValue143 = (recoveredValue4 | recoveredValue141);
                              int recoveredValue144 = recoveredValue143;
                              int recoveredValue145 = (int)(recoveredValue80);
                              int recoveredValue146 = (int)(recoveredValue144);
                              int recoveredValue147 = (int)(recoveredValue142);
                              int recoveredValue148 = (int)(recoveredValue142);
                              recoveredValue3 = recoveredValue145;
                              recoveredValue4 = recoveredValue146;
                              recoveredValue5 = recoveredValue147;
                              recoveredValue6 = recoveredValue148;
                              continue looprecoveredValue7;
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue149 = (0 & 1);
                  if (recoveredValue149 == 0) {
                     if (arg0 != 1) {
                        if (recoveredValue3 >= 0) {
                           int recoveredValue150 = (0 & 0);
                           if (recoveredValue10 == -1) {
                              int recoveredValue151 = (recoveredValue150 & 0);
                              int recoveredValue152 = recoveredValue5 + (1);
                              int recoveredValue153 = (recoveredValue4 | recoveredValue151);
                              int recoveredValue154 = recoveredValue153;
                              int recoveredValue155 = (int)(recoveredValue3);
                              int recoveredValue156 = (int)(recoveredValue154);
                              int recoveredValue157 = (int)(recoveredValue152);
                              int recoveredValue158 = (int)(recoveredValue152);
                              recoveredValue3 = recoveredValue155;
                              recoveredValue4 = recoveredValue156;
                              recoveredValue5 = recoveredValue157;
                              recoveredValue6 = recoveredValue158;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue159 = (recoveredValue150 & 1);
                              int recoveredValue160 = recoveredValue5 + (1);
                              int recoveredValue161 = (recoveredValue4 | recoveredValue159);
                              int recoveredValue162 = recoveredValue161;
                              int recoveredValue163 = (int)(recoveredValue3);
                              int recoveredValue164 = (int)(recoveredValue162);
                              int recoveredValue165 = (int)(recoveredValue160);
                              int recoveredValue166 = (int)(recoveredValue160);
                              recoveredValue3 = recoveredValue163;
                              recoveredValue4 = recoveredValue164;
                              recoveredValue5 = recoveredValue165;
                              recoveredValue6 = recoveredValue166;
                              continue looprecoveredValue7;
                           }
                        } else {
                           int recoveredValue167 = (0 & 1);
                           if (recoveredValue10 == -1) {
                              int recoveredValue168 = (recoveredValue167 & 0);
                              int recoveredValue169 = recoveredValue5 + (1);
                              int recoveredValue170 = (recoveredValue4 | recoveredValue168);
                              int recoveredValue171 = recoveredValue170;
                              int recoveredValue172 = (int)(recoveredValue3);
                              int recoveredValue173 = (int)(recoveredValue171);
                              int recoveredValue174 = (int)(recoveredValue169);
                              int recoveredValue175 = (int)(recoveredValue169);
                              recoveredValue3 = recoveredValue172;
                              recoveredValue4 = recoveredValue173;
                              recoveredValue5 = recoveredValue174;
                              recoveredValue6 = recoveredValue175;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue176 = (recoveredValue167 & 1);
                              int recoveredValue177 = recoveredValue5 + (1);
                              int recoveredValue178 = (recoveredValue4 | recoveredValue176);
                              int recoveredValue179 = recoveredValue178;
                              int recoveredValue180 = (int)(recoveredValue3);
                              int recoveredValue181 = (int)(recoveredValue179);
                              int recoveredValue182 = (int)(recoveredValue177);
                              int recoveredValue183 = (int)(recoveredValue177);
                              recoveredValue3 = recoveredValue180;
                              recoveredValue4 = recoveredValue181;
                              recoveredValue5 = recoveredValue182;
                              recoveredValue6 = recoveredValue183;
                              continue looprecoveredValue7;
                           }
                        }
                     } else {
                        if (recoveredValue3 >= 0) {
                           int recoveredValue184 = (1 & 0);
                           if (recoveredValue10 == -1) {
                              int recoveredValue185 = (recoveredValue184 & 0);
                              int recoveredValue186 = recoveredValue5 + (1);
                              int recoveredValue187 = (recoveredValue4 | recoveredValue185);
                              int recoveredValue188 = recoveredValue187;
                              int recoveredValue189 = (int)(recoveredValue3);
                              int recoveredValue190 = (int)(recoveredValue188);
                              int recoveredValue191 = (int)(recoveredValue186);
                              int recoveredValue192 = (int)(recoveredValue186);
                              recoveredValue3 = recoveredValue189;
                              recoveredValue4 = recoveredValue190;
                              recoveredValue5 = recoveredValue191;
                              recoveredValue6 = recoveredValue192;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue193 = (recoveredValue184 & 1);
                              int recoveredValue194 = recoveredValue5 + (1);
                              int recoveredValue195 = (recoveredValue4 | recoveredValue193);
                              int recoveredValue196 = recoveredValue195;
                              int recoveredValue197 = (int)(recoveredValue3);
                              int recoveredValue198 = (int)(recoveredValue196);
                              int recoveredValue199 = (int)(recoveredValue194);
                              int recoveredValue200 = (int)(recoveredValue194);
                              recoveredValue3 = recoveredValue197;
                              recoveredValue4 = recoveredValue198;
                              recoveredValue5 = recoveredValue199;
                              recoveredValue6 = recoveredValue200;
                              continue looprecoveredValue7;
                           }
                        } else {
                           int recoveredValue201 = (1 & 1);
                           if (recoveredValue10 == -1) {
                              int recoveredValue202 = (recoveredValue201 & 0);
                              int recoveredValue203 = recoveredValue5 + (1);
                              int recoveredValue204 = (recoveredValue4 | recoveredValue202);
                              int recoveredValue205 = recoveredValue204;
                              int recoveredValue206 = (int)(recoveredValue3);
                              int recoveredValue207 = (int)(recoveredValue205);
                              int recoveredValue208 = (int)(recoveredValue203);
                              int recoveredValue209 = (int)(recoveredValue203);
                              recoveredValue3 = recoveredValue206;
                              recoveredValue4 = recoveredValue207;
                              recoveredValue5 = recoveredValue208;
                              recoveredValue6 = recoveredValue209;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue210 = (recoveredValue201 & 1);
                              int recoveredValue211 = recoveredValue5 + (1);
                              int recoveredValue212 = (recoveredValue4 | recoveredValue210);
                              int recoveredValue213 = recoveredValue212;
                              int recoveredValue214 = (int)(recoveredValue3);
                              int recoveredValue215 = (int)(recoveredValue213);
                              int recoveredValue216 = (int)(recoveredValue211);
                              int recoveredValue217 = (int)(recoveredValue211);
                              recoveredValue3 = recoveredValue214;
                              recoveredValue4 = recoveredValue215;
                              recoveredValue5 = recoveredValue216;
                              recoveredValue6 = recoveredValue217;
                              continue looprecoveredValue7;
                           }
                        }
                     }
                  } else {
                     int recoveredValue218 = recoveredValue5;
                     if (arg0 != 1) {
                        if (recoveredValue218 >= 0) {
                           int recoveredValue219 = (0 & 0);
                           if (recoveredValue10 == -1) {
                              int recoveredValue220 = (recoveredValue219 & 0);
                              int recoveredValue221 = recoveredValue5 + (1);
                              int recoveredValue222 = (recoveredValue4 | recoveredValue220);
                              int recoveredValue223 = recoveredValue222;
                              int recoveredValue224 = (int)(recoveredValue218);
                              int recoveredValue225 = (int)(recoveredValue223);
                              int recoveredValue226 = (int)(recoveredValue221);
                              int recoveredValue227 = (int)(recoveredValue221);
                              recoveredValue3 = recoveredValue224;
                              recoveredValue4 = recoveredValue225;
                              recoveredValue5 = recoveredValue226;
                              recoveredValue6 = recoveredValue227;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue228 = (recoveredValue219 & 1);
                              int recoveredValue229 = recoveredValue5 + (1);
                              int recoveredValue230 = (recoveredValue4 | recoveredValue228);
                              int recoveredValue231 = recoveredValue230;
                              int recoveredValue232 = (int)(recoveredValue218);
                              int recoveredValue233 = (int)(recoveredValue231);
                              int recoveredValue234 = (int)(recoveredValue229);
                              int recoveredValue235 = (int)(recoveredValue229);
                              recoveredValue3 = recoveredValue232;
                              recoveredValue4 = recoveredValue233;
                              recoveredValue5 = recoveredValue234;
                              recoveredValue6 = recoveredValue235;
                              continue looprecoveredValue7;
                           }
                        } else {
                           int recoveredValue236 = (0 & 1);
                           if (recoveredValue10 == -1) {
                              int recoveredValue237 = (recoveredValue236 & 0);
                              int recoveredValue238 = recoveredValue5 + (1);
                              int recoveredValue239 = (recoveredValue4 | recoveredValue237);
                              int recoveredValue240 = recoveredValue239;
                              int recoveredValue241 = (int)(recoveredValue218);
                              int recoveredValue242 = (int)(recoveredValue240);
                              int recoveredValue243 = (int)(recoveredValue238);
                              int recoveredValue244 = (int)(recoveredValue238);
                              recoveredValue3 = recoveredValue241;
                              recoveredValue4 = recoveredValue242;
                              recoveredValue5 = recoveredValue243;
                              recoveredValue6 = recoveredValue244;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue245 = (recoveredValue236 & 1);
                              int recoveredValue246 = recoveredValue5 + (1);
                              int recoveredValue247 = (recoveredValue4 | recoveredValue245);
                              int recoveredValue248 = recoveredValue247;
                              int recoveredValue249 = (int)(recoveredValue218);
                              int recoveredValue250 = (int)(recoveredValue248);
                              int recoveredValue251 = (int)(recoveredValue246);
                              int recoveredValue252 = (int)(recoveredValue246);
                              recoveredValue3 = recoveredValue249;
                              recoveredValue4 = recoveredValue250;
                              recoveredValue5 = recoveredValue251;
                              recoveredValue6 = recoveredValue252;
                              continue looprecoveredValue7;
                           }
                        }
                     } else {
                        if (recoveredValue218 >= 0) {
                           int recoveredValue253 = (1 & 0);
                           if (recoveredValue10 == -1) {
                              int recoveredValue254 = (recoveredValue253 & 0);
                              int recoveredValue255 = recoveredValue5 + (1);
                              int recoveredValue256 = (recoveredValue4 | recoveredValue254);
                              int recoveredValue257 = recoveredValue256;
                              int recoveredValue258 = (int)(recoveredValue218);
                              int recoveredValue259 = (int)(recoveredValue257);
                              int recoveredValue260 = (int)(recoveredValue255);
                              int recoveredValue261 = (int)(recoveredValue255);
                              recoveredValue3 = recoveredValue258;
                              recoveredValue4 = recoveredValue259;
                              recoveredValue5 = recoveredValue260;
                              recoveredValue6 = recoveredValue261;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue262 = (recoveredValue253 & 1);
                              int recoveredValue263 = recoveredValue5 + (1);
                              int recoveredValue264 = (recoveredValue4 | recoveredValue262);
                              int recoveredValue265 = recoveredValue264;
                              int recoveredValue266 = (int)(recoveredValue218);
                              int recoveredValue267 = (int)(recoveredValue265);
                              int recoveredValue268 = (int)(recoveredValue263);
                              int recoveredValue269 = (int)(recoveredValue263);
                              recoveredValue3 = recoveredValue266;
                              recoveredValue4 = recoveredValue267;
                              recoveredValue5 = recoveredValue268;
                              recoveredValue6 = recoveredValue269;
                              continue looprecoveredValue7;
                           }
                        } else {
                           int recoveredValue270 = (1 & 1);
                           if (recoveredValue10 == -1) {
                              int recoveredValue271 = (recoveredValue270 & 0);
                              int recoveredValue272 = recoveredValue5 + (1);
                              int recoveredValue273 = (recoveredValue4 | recoveredValue271);
                              int recoveredValue274 = recoveredValue273;
                              int recoveredValue275 = (int)(recoveredValue218);
                              int recoveredValue276 = (int)(recoveredValue274);
                              int recoveredValue277 = (int)(recoveredValue272);
                              int recoveredValue278 = (int)(recoveredValue272);
                              recoveredValue3 = recoveredValue275;
                              recoveredValue4 = recoveredValue276;
                              recoveredValue5 = recoveredValue277;
                              recoveredValue6 = recoveredValue278;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue279 = (recoveredValue270 & 1);
                              int recoveredValue280 = recoveredValue5 + (1);
                              int recoveredValue281 = (recoveredValue4 | recoveredValue279);
                              int recoveredValue282 = recoveredValue281;
                              int recoveredValue283 = (int)(recoveredValue218);
                              int recoveredValue284 = (int)(recoveredValue282);
                              int recoveredValue285 = (int)(recoveredValue280);
                              int recoveredValue286 = (int)(recoveredValue280);
                              recoveredValue3 = recoveredValue283;
                              recoveredValue4 = recoveredValue284;
                              recoveredValue5 = recoveredValue285;
                              recoveredValue6 = recoveredValue286;
                              continue looprecoveredValue7;
                           }
                        }
                     }
                  }
               }
            } else {
               if (recoveredValue3 >= 0) {
                  int recoveredValue287 = (1 & 0);
                  if (recoveredValue287 == 0) {
                     if (arg0 != 1) {
                        if (recoveredValue3 >= 0) {
                           int recoveredValue288 = (0 & 0);
                           if (recoveredValue10 == -1) {
                              int recoveredValue289 = (recoveredValue288 & 0);
                              int recoveredValue290 = recoveredValue5 + (1);
                              int recoveredValue291 = (recoveredValue4 | recoveredValue289);
                              int recoveredValue292 = recoveredValue291;
                              int recoveredValue293 = (int)(recoveredValue3);
                              int recoveredValue294 = (int)(recoveredValue292);
                              int recoveredValue295 = (int)(recoveredValue290);
                              int recoveredValue296 = (int)(recoveredValue290);
                              recoveredValue3 = recoveredValue293;
                              recoveredValue4 = recoveredValue294;
                              recoveredValue5 = recoveredValue295;
                              recoveredValue6 = recoveredValue296;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue297 = (recoveredValue288 & 1);
                              int recoveredValue298 = recoveredValue5 + (1);
                              int recoveredValue299 = (recoveredValue4 | recoveredValue297);
                              int recoveredValue300 = recoveredValue299;
                              int recoveredValue301 = (int)(recoveredValue3);
                              int recoveredValue302 = (int)(recoveredValue300);
                              int recoveredValue303 = (int)(recoveredValue298);
                              int recoveredValue304 = (int)(recoveredValue298);
                              recoveredValue3 = recoveredValue301;
                              recoveredValue4 = recoveredValue302;
                              recoveredValue5 = recoveredValue303;
                              recoveredValue6 = recoveredValue304;
                              continue looprecoveredValue7;
                           }
                        } else {
                           int recoveredValue305 = (0 & 1);
                           if (recoveredValue10 == -1) {
                              int recoveredValue306 = (recoveredValue305 & 0);
                              int recoveredValue307 = recoveredValue5 + (1);
                              int recoveredValue308 = (recoveredValue4 | recoveredValue306);
                              int recoveredValue309 = recoveredValue308;
                              int recoveredValue310 = (int)(recoveredValue3);
                              int recoveredValue311 = (int)(recoveredValue309);
                              int recoveredValue312 = (int)(recoveredValue307);
                              int recoveredValue313 = (int)(recoveredValue307);
                              recoveredValue3 = recoveredValue310;
                              recoveredValue4 = recoveredValue311;
                              recoveredValue5 = recoveredValue312;
                              recoveredValue6 = recoveredValue313;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue314 = (recoveredValue305 & 1);
                              int recoveredValue315 = recoveredValue5 + (1);
                              int recoveredValue316 = (recoveredValue4 | recoveredValue314);
                              int recoveredValue317 = recoveredValue316;
                              int recoveredValue318 = (int)(recoveredValue3);
                              int recoveredValue319 = (int)(recoveredValue317);
                              int recoveredValue320 = (int)(recoveredValue315);
                              int recoveredValue321 = (int)(recoveredValue315);
                              recoveredValue3 = recoveredValue318;
                              recoveredValue4 = recoveredValue319;
                              recoveredValue5 = recoveredValue320;
                              recoveredValue6 = recoveredValue321;
                              continue looprecoveredValue7;
                           }
                        }
                     } else {
                        if (recoveredValue3 >= 0) {
                           int recoveredValue322 = (1 & 0);
                           if (recoveredValue10 == -1) {
                              int recoveredValue323 = (recoveredValue322 & 0);
                              int recoveredValue324 = recoveredValue5 + (1);
                              int recoveredValue325 = (recoveredValue4 | recoveredValue323);
                              int recoveredValue326 = recoveredValue325;
                              int recoveredValue327 = (int)(recoveredValue3);
                              int recoveredValue328 = (int)(recoveredValue326);
                              int recoveredValue329 = (int)(recoveredValue324);
                              int recoveredValue330 = (int)(recoveredValue324);
                              recoveredValue3 = recoveredValue327;
                              recoveredValue4 = recoveredValue328;
                              recoveredValue5 = recoveredValue329;
                              recoveredValue6 = recoveredValue330;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue331 = (recoveredValue322 & 1);
                              int recoveredValue332 = recoveredValue5 + (1);
                              int recoveredValue333 = (recoveredValue4 | recoveredValue331);
                              int recoveredValue334 = recoveredValue333;
                              int recoveredValue335 = (int)(recoveredValue3);
                              int recoveredValue336 = (int)(recoveredValue334);
                              int recoveredValue337 = (int)(recoveredValue332);
                              int recoveredValue338 = (int)(recoveredValue332);
                              recoveredValue3 = recoveredValue335;
                              recoveredValue4 = recoveredValue336;
                              recoveredValue5 = recoveredValue337;
                              recoveredValue6 = recoveredValue338;
                              continue looprecoveredValue7;
                           }
                        } else {
                           int recoveredValue339 = (1 & 1);
                           if (recoveredValue10 == -1) {
                              int recoveredValue340 = (recoveredValue339 & 0);
                              int recoveredValue341 = recoveredValue5 + (1);
                              int recoveredValue342 = (recoveredValue4 | recoveredValue340);
                              int recoveredValue343 = recoveredValue342;
                              int recoveredValue344 = (int)(recoveredValue3);
                              int recoveredValue345 = (int)(recoveredValue343);
                              int recoveredValue346 = (int)(recoveredValue341);
                              int recoveredValue347 = (int)(recoveredValue341);
                              recoveredValue3 = recoveredValue344;
                              recoveredValue4 = recoveredValue345;
                              recoveredValue5 = recoveredValue346;
                              recoveredValue6 = recoveredValue347;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue348 = (recoveredValue339 & 1);
                              int recoveredValue349 = recoveredValue5 + (1);
                              int recoveredValue350 = (recoveredValue4 | recoveredValue348);
                              int recoveredValue351 = recoveredValue350;
                              int recoveredValue352 = (int)(recoveredValue3);
                              int recoveredValue353 = (int)(recoveredValue351);
                              int recoveredValue354 = (int)(recoveredValue349);
                              int recoveredValue355 = (int)(recoveredValue349);
                              recoveredValue3 = recoveredValue352;
                              recoveredValue4 = recoveredValue353;
                              recoveredValue5 = recoveredValue354;
                              recoveredValue6 = recoveredValue355;
                              continue looprecoveredValue7;
                           }
                        }
                     }
                  } else {
                     int recoveredValue356 = recoveredValue5;
                     if (arg0 != 1) {
                        if (recoveredValue356 >= 0) {
                           int recoveredValue357 = (0 & 0);
                           if (recoveredValue10 == -1) {
                              int recoveredValue358 = (recoveredValue357 & 0);
                              int recoveredValue359 = recoveredValue5 + (1);
                              int recoveredValue360 = (recoveredValue4 | recoveredValue358);
                              int recoveredValue361 = recoveredValue360;
                              int recoveredValue362 = (int)(recoveredValue356);
                              int recoveredValue363 = (int)(recoveredValue361);
                              int recoveredValue364 = (int)(recoveredValue359);
                              int recoveredValue365 = (int)(recoveredValue359);
                              recoveredValue3 = recoveredValue362;
                              recoveredValue4 = recoveredValue363;
                              recoveredValue5 = recoveredValue364;
                              recoveredValue6 = recoveredValue365;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue366 = (recoveredValue357 & 1);
                              int recoveredValue367 = recoveredValue5 + (1);
                              int recoveredValue368 = (recoveredValue4 | recoveredValue366);
                              int recoveredValue369 = recoveredValue368;
                              int recoveredValue370 = (int)(recoveredValue356);
                              int recoveredValue371 = (int)(recoveredValue369);
                              int recoveredValue372 = (int)(recoveredValue367);
                              int recoveredValue373 = (int)(recoveredValue367);
                              recoveredValue3 = recoveredValue370;
                              recoveredValue4 = recoveredValue371;
                              recoveredValue5 = recoveredValue372;
                              recoveredValue6 = recoveredValue373;
                              continue looprecoveredValue7;
                           }
                        } else {
                           int recoveredValue374 = (0 & 1);
                           if (recoveredValue10 == -1) {
                              int recoveredValue375 = (recoveredValue374 & 0);
                              int recoveredValue376 = recoveredValue5 + (1);
                              int recoveredValue377 = (recoveredValue4 | recoveredValue375);
                              int recoveredValue378 = recoveredValue377;
                              int recoveredValue379 = (int)(recoveredValue356);
                              int recoveredValue380 = (int)(recoveredValue378);
                              int recoveredValue381 = (int)(recoveredValue376);
                              int recoveredValue382 = (int)(recoveredValue376);
                              recoveredValue3 = recoveredValue379;
                              recoveredValue4 = recoveredValue380;
                              recoveredValue5 = recoveredValue381;
                              recoveredValue6 = recoveredValue382;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue383 = (recoveredValue374 & 1);
                              int recoveredValue384 = recoveredValue5 + (1);
                              int recoveredValue385 = (recoveredValue4 | recoveredValue383);
                              int recoveredValue386 = recoveredValue385;
                              int recoveredValue387 = (int)(recoveredValue356);
                              int recoveredValue388 = (int)(recoveredValue386);
                              int recoveredValue389 = (int)(recoveredValue384);
                              int recoveredValue390 = (int)(recoveredValue384);
                              recoveredValue3 = recoveredValue387;
                              recoveredValue4 = recoveredValue388;
                              recoveredValue5 = recoveredValue389;
                              recoveredValue6 = recoveredValue390;
                              continue looprecoveredValue7;
                           }
                        }
                     } else {
                        if (recoveredValue356 >= 0) {
                           int recoveredValue391 = (1 & 0);
                           if (recoveredValue10 == -1) {
                              int recoveredValue392 = (recoveredValue391 & 0);
                              int recoveredValue393 = recoveredValue5 + (1);
                              int recoveredValue394 = (recoveredValue4 | recoveredValue392);
                              int recoveredValue395 = recoveredValue394;
                              int recoveredValue396 = (int)(recoveredValue356);
                              int recoveredValue397 = (int)(recoveredValue395);
                              int recoveredValue398 = (int)(recoveredValue393);
                              int recoveredValue399 = (int)(recoveredValue393);
                              recoveredValue3 = recoveredValue396;
                              recoveredValue4 = recoveredValue397;
                              recoveredValue5 = recoveredValue398;
                              recoveredValue6 = recoveredValue399;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue400 = (recoveredValue391 & 1);
                              int recoveredValue401 = recoveredValue5 + (1);
                              int recoveredValue402 = (recoveredValue4 | recoveredValue400);
                              int recoveredValue403 = recoveredValue402;
                              int recoveredValue404 = (int)(recoveredValue356);
                              int recoveredValue405 = (int)(recoveredValue403);
                              int recoveredValue406 = (int)(recoveredValue401);
                              int recoveredValue407 = (int)(recoveredValue401);
                              recoveredValue3 = recoveredValue404;
                              recoveredValue4 = recoveredValue405;
                              recoveredValue5 = recoveredValue406;
                              recoveredValue6 = recoveredValue407;
                              continue looprecoveredValue7;
                           }
                        } else {
                           int recoveredValue408 = (1 & 1);
                           if (recoveredValue10 == -1) {
                              int recoveredValue409 = (recoveredValue408 & 0);
                              int recoveredValue410 = recoveredValue5 + (1);
                              int recoveredValue411 = (recoveredValue4 | recoveredValue409);
                              int recoveredValue412 = recoveredValue411;
                              int recoveredValue413 = (int)(recoveredValue356);
                              int recoveredValue414 = (int)(recoveredValue412);
                              int recoveredValue415 = (int)(recoveredValue410);
                              int recoveredValue416 = (int)(recoveredValue410);
                              recoveredValue3 = recoveredValue413;
                              recoveredValue4 = recoveredValue414;
                              recoveredValue5 = recoveredValue415;
                              recoveredValue6 = recoveredValue416;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue417 = (recoveredValue408 & 1);
                              int recoveredValue418 = recoveredValue5 + (1);
                              int recoveredValue419 = (recoveredValue4 | recoveredValue417);
                              int recoveredValue420 = recoveredValue419;
                              int recoveredValue421 = (int)(recoveredValue356);
                              int recoveredValue422 = (int)(recoveredValue420);
                              int recoveredValue423 = (int)(recoveredValue418);
                              int recoveredValue424 = (int)(recoveredValue418);
                              recoveredValue3 = recoveredValue421;
                              recoveredValue4 = recoveredValue422;
                              recoveredValue5 = recoveredValue423;
                              recoveredValue6 = recoveredValue424;
                              continue looprecoveredValue7;
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue425 = (1 & 1);
                  if (recoveredValue425 == 0) {
                     if (arg0 != 1) {
                        if (recoveredValue3 >= 0) {
                           int recoveredValue426 = (0 & 0);
                           if (recoveredValue10 == -1) {
                              int recoveredValue427 = (recoveredValue426 & 0);
                              int recoveredValue428 = recoveredValue5 + (1);
                              int recoveredValue429 = (recoveredValue4 | recoveredValue427);
                              int recoveredValue430 = recoveredValue429;
                              int recoveredValue431 = (int)(recoveredValue3);
                              int recoveredValue432 = (int)(recoveredValue430);
                              int recoveredValue433 = (int)(recoveredValue428);
                              int recoveredValue434 = (int)(recoveredValue428);
                              recoveredValue3 = recoveredValue431;
                              recoveredValue4 = recoveredValue432;
                              recoveredValue5 = recoveredValue433;
                              recoveredValue6 = recoveredValue434;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue435 = (recoveredValue426 & 1);
                              int recoveredValue436 = recoveredValue5 + (1);
                              int recoveredValue437 = (recoveredValue4 | recoveredValue435);
                              int recoveredValue438 = recoveredValue437;
                              int recoveredValue439 = (int)(recoveredValue3);
                              int recoveredValue440 = (int)(recoveredValue438);
                              int recoveredValue441 = (int)(recoveredValue436);
                              int recoveredValue442 = (int)(recoveredValue436);
                              recoveredValue3 = recoveredValue439;
                              recoveredValue4 = recoveredValue440;
                              recoveredValue5 = recoveredValue441;
                              recoveredValue6 = recoveredValue442;
                              continue looprecoveredValue7;
                           }
                        } else {
                           int recoveredValue443 = (0 & 1);
                           if (recoveredValue10 == -1) {
                              int recoveredValue444 = (recoveredValue443 & 0);
                              int recoveredValue445 = recoveredValue5 + (1);
                              int recoveredValue446 = (recoveredValue4 | recoveredValue444);
                              int recoveredValue447 = recoveredValue446;
                              int recoveredValue448 = (int)(recoveredValue3);
                              int recoveredValue449 = (int)(recoveredValue447);
                              int recoveredValue450 = (int)(recoveredValue445);
                              int recoveredValue451 = (int)(recoveredValue445);
                              recoveredValue3 = recoveredValue448;
                              recoveredValue4 = recoveredValue449;
                              recoveredValue5 = recoveredValue450;
                              recoveredValue6 = recoveredValue451;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue452 = (recoveredValue443 & 1);
                              int recoveredValue453 = recoveredValue5 + (1);
                              int recoveredValue454 = (recoveredValue4 | recoveredValue452);
                              int recoveredValue455 = recoveredValue454;
                              int recoveredValue456 = (int)(recoveredValue3);
                              int recoveredValue457 = (int)(recoveredValue455);
                              int recoveredValue458 = (int)(recoveredValue453);
                              int recoveredValue459 = (int)(recoveredValue453);
                              recoveredValue3 = recoveredValue456;
                              recoveredValue4 = recoveredValue457;
                              recoveredValue5 = recoveredValue458;
                              recoveredValue6 = recoveredValue459;
                              continue looprecoveredValue7;
                           }
                        }
                     } else {
                        if (recoveredValue3 >= 0) {
                           int recoveredValue460 = (1 & 0);
                           if (recoveredValue10 == -1) {
                              int recoveredValue461 = (recoveredValue460 & 0);
                              int recoveredValue462 = recoveredValue5 + (1);
                              int recoveredValue463 = (recoveredValue4 | recoveredValue461);
                              int recoveredValue464 = recoveredValue463;
                              int recoveredValue465 = (int)(recoveredValue3);
                              int recoveredValue466 = (int)(recoveredValue464);
                              int recoveredValue467 = (int)(recoveredValue462);
                              int recoveredValue468 = (int)(recoveredValue462);
                              recoveredValue3 = recoveredValue465;
                              recoveredValue4 = recoveredValue466;
                              recoveredValue5 = recoveredValue467;
                              recoveredValue6 = recoveredValue468;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue469 = (recoveredValue460 & 1);
                              int recoveredValue470 = recoveredValue5 + (1);
                              int recoveredValue471 = (recoveredValue4 | recoveredValue469);
                              int recoveredValue472 = recoveredValue471;
                              int recoveredValue473 = (int)(recoveredValue3);
                              int recoveredValue474 = (int)(recoveredValue472);
                              int recoveredValue475 = (int)(recoveredValue470);
                              int recoveredValue476 = (int)(recoveredValue470);
                              recoveredValue3 = recoveredValue473;
                              recoveredValue4 = recoveredValue474;
                              recoveredValue5 = recoveredValue475;
                              recoveredValue6 = recoveredValue476;
                              continue looprecoveredValue7;
                           }
                        } else {
                           int recoveredValue477 = (1 & 1);
                           if (recoveredValue10 == -1) {
                              int recoveredValue478 = (recoveredValue477 & 0);
                              int recoveredValue479 = recoveredValue5 + (1);
                              int recoveredValue480 = (recoveredValue4 | recoveredValue478);
                              int recoveredValue481 = recoveredValue480;
                              int recoveredValue482 = (int)(recoveredValue3);
                              int recoveredValue483 = (int)(recoveredValue481);
                              int recoveredValue484 = (int)(recoveredValue479);
                              int recoveredValue485 = (int)(recoveredValue479);
                              recoveredValue3 = recoveredValue482;
                              recoveredValue4 = recoveredValue483;
                              recoveredValue5 = recoveredValue484;
                              recoveredValue6 = recoveredValue485;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue486 = (recoveredValue477 & 1);
                              int recoveredValue487 = recoveredValue5 + (1);
                              int recoveredValue488 = (recoveredValue4 | recoveredValue486);
                              int recoveredValue489 = recoveredValue488;
                              int recoveredValue490 = (int)(recoveredValue3);
                              int recoveredValue491 = (int)(recoveredValue489);
                              int recoveredValue492 = (int)(recoveredValue487);
                              int recoveredValue493 = (int)(recoveredValue487);
                              recoveredValue3 = recoveredValue490;
                              recoveredValue4 = recoveredValue491;
                              recoveredValue5 = recoveredValue492;
                              recoveredValue6 = recoveredValue493;
                              continue looprecoveredValue7;
                           }
                        }
                     }
                  } else {
                     int recoveredValue494 = recoveredValue5;
                     if (arg0 != 1) {
                        if (recoveredValue494 >= 0) {
                           int recoveredValue495 = (0 & 0);
                           if (recoveredValue10 == -1) {
                              int recoveredValue496 = (recoveredValue495 & 0);
                              int recoveredValue497 = recoveredValue5 + (1);
                              int recoveredValue498 = (recoveredValue4 | recoveredValue496);
                              int recoveredValue499 = recoveredValue498;
                              int recoveredValue500 = (int)(recoveredValue494);
                              int recoveredValue501 = (int)(recoveredValue499);
                              int recoveredValue502 = (int)(recoveredValue497);
                              int recoveredValue503 = (int)(recoveredValue497);
                              recoveredValue3 = recoveredValue500;
                              recoveredValue4 = recoveredValue501;
                              recoveredValue5 = recoveredValue502;
                              recoveredValue6 = recoveredValue503;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue504 = (recoveredValue495 & 1);
                              int recoveredValue505 = recoveredValue5 + (1);
                              int recoveredValue506 = (recoveredValue4 | recoveredValue504);
                              int recoveredValue507 = recoveredValue506;
                              int recoveredValue508 = (int)(recoveredValue494);
                              int recoveredValue509 = (int)(recoveredValue507);
                              int recoveredValue510 = (int)(recoveredValue505);
                              int recoveredValue511 = (int)(recoveredValue505);
                              recoveredValue3 = recoveredValue508;
                              recoveredValue4 = recoveredValue509;
                              recoveredValue5 = recoveredValue510;
                              recoveredValue6 = recoveredValue511;
                              continue looprecoveredValue7;
                           }
                        } else {
                           int recoveredValue512 = (0 & 1);
                           if (recoveredValue10 == -1) {
                              int recoveredValue513 = (recoveredValue512 & 0);
                              int recoveredValue514 = recoveredValue5 + (1);
                              int recoveredValue515 = (recoveredValue4 | recoveredValue513);
                              int recoveredValue516 = recoveredValue515;
                              int recoveredValue517 = (int)(recoveredValue494);
                              int recoveredValue518 = (int)(recoveredValue516);
                              int recoveredValue519 = (int)(recoveredValue514);
                              int recoveredValue520 = (int)(recoveredValue514);
                              recoveredValue3 = recoveredValue517;
                              recoveredValue4 = recoveredValue518;
                              recoveredValue5 = recoveredValue519;
                              recoveredValue6 = recoveredValue520;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue521 = (recoveredValue512 & 1);
                              int recoveredValue522 = recoveredValue5 + (1);
                              int recoveredValue523 = (recoveredValue4 | recoveredValue521);
                              int recoveredValue524 = recoveredValue523;
                              int recoveredValue525 = (int)(recoveredValue494);
                              int recoveredValue526 = (int)(recoveredValue524);
                              int recoveredValue527 = (int)(recoveredValue522);
                              int recoveredValue528 = (int)(recoveredValue522);
                              recoveredValue3 = recoveredValue525;
                              recoveredValue4 = recoveredValue526;
                              recoveredValue5 = recoveredValue527;
                              recoveredValue6 = recoveredValue528;
                              continue looprecoveredValue7;
                           }
                        }
                     } else {
                        if (recoveredValue494 >= 0) {
                           int recoveredValue529 = (1 & 0);
                           if (recoveredValue10 == -1) {
                              int recoveredValue530 = (recoveredValue529 & 0);
                              int recoveredValue531 = recoveredValue5 + (1);
                              int recoveredValue532 = (recoveredValue4 | recoveredValue530);
                              int recoveredValue533 = recoveredValue532;
                              int recoveredValue534 = (int)(recoveredValue494);
                              int recoveredValue535 = (int)(recoveredValue533);
                              int recoveredValue536 = (int)(recoveredValue531);
                              int recoveredValue537 = (int)(recoveredValue531);
                              recoveredValue3 = recoveredValue534;
                              recoveredValue4 = recoveredValue535;
                              recoveredValue5 = recoveredValue536;
                              recoveredValue6 = recoveredValue537;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue538 = (recoveredValue529 & 1);
                              int recoveredValue539 = recoveredValue5 + (1);
                              int recoveredValue540 = (recoveredValue4 | recoveredValue538);
                              int recoveredValue541 = recoveredValue540;
                              int recoveredValue542 = (int)(recoveredValue494);
                              int recoveredValue543 = (int)(recoveredValue541);
                              int recoveredValue544 = (int)(recoveredValue539);
                              int recoveredValue545 = (int)(recoveredValue539);
                              recoveredValue3 = recoveredValue542;
                              recoveredValue4 = recoveredValue543;
                              recoveredValue5 = recoveredValue544;
                              recoveredValue6 = recoveredValue545;
                              continue looprecoveredValue7;
                           }
                        } else {
                           int recoveredValue546 = (1 & 1);
                           if (recoveredValue10 == -1) {
                              int recoveredValue547 = (recoveredValue546 & 0);
                              int recoveredValue548 = recoveredValue5 + (1);
                              int recoveredValue549 = (recoveredValue4 | recoveredValue547);
                              int recoveredValue550 = recoveredValue549;
                              int recoveredValue551 = (int)(recoveredValue494);
                              int recoveredValue552 = (int)(recoveredValue550);
                              int recoveredValue553 = (int)(recoveredValue548);
                              int recoveredValue554 = (int)(recoveredValue548);
                              recoveredValue3 = recoveredValue551;
                              recoveredValue4 = recoveredValue552;
                              recoveredValue5 = recoveredValue553;
                              recoveredValue6 = recoveredValue554;
                              continue looprecoveredValue7;
                           } else {
                              int recoveredValue555 = (recoveredValue546 & 1);
                              int recoveredValue556 = recoveredValue5 + (1);
                              int recoveredValue557 = (recoveredValue4 | recoveredValue555);
                              int recoveredValue558 = recoveredValue557;
                              int recoveredValue559 = (int)(recoveredValue494);
                              int recoveredValue560 = (int)(recoveredValue558);
                              int recoveredValue561 = (int)(recoveredValue556);
                              int recoveredValue562 = (int)(recoveredValue556);
                              recoveredValue3 = recoveredValue559;
                              recoveredValue4 = recoveredValue560;
                              recoveredValue5 = recoveredValue561;
                              recoveredValue6 = recoveredValue562;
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

   private byte[] spr_u251A__u21A1_(byte[] arg0, int arg1, int arg2) throws com.spire.presentation.packages.sprull {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u203C_;
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         com.spire.presentation.packages.sprull recoveredValue4 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spriifa.spr_u2156__u201C_((java.lang.String)(("\u000e\u001d\u000f\u0000\u0004^]\u0006\u0015\u001b\u000eR\u0010\u0017\t\u001a\u0012\u0016]\u001b\u000eR\u0012\u001c\u0011\u000b]\u0014\u0012\u0000]\u0016\u0018\u0011\u000f\u000b\r\u0006\u0014\u001d\u0013^]\u001c\u0012\u0006]\u0014\u0012\u0000]\u0001\u0014\u0015\u0013\u001b\u0013\u0015"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprwn recoveredValue5 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u201C_;
      byte[] recoveredValue6 = ((com.spire.presentation.packages.sprwn)(recoveredValue5)).spr_u250A_((byte[])(arg0), (int)(arg1), (int)(arg2));
      byte[] recoveredValue7 = recoveredValue6;
      byte[] recoveredValue8 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u2018_;
      if (recoveredValue8 != null) {
         byte[] recoveredValue9 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u2018_;
         byte[] recoveredValue10 = recoveredValue9;
         boolean recoveredValue11 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u2019_;
         int recoveredValue12 = recoveredValue7.length;
         com.spire.presentation.packages.sprwn recoveredValue13 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u201C_;
         int recoveredValue14 = ((com.spire.presentation.packages.sprwn)(recoveredValue13)).spr_u2502_();
         if (recoveredValue12 == recoveredValue14) {
            int recoveredValue15 = ((recoveredValue11 ? 1 : 0) & 0);
            if (recoveredValue15 == 0) {
               byte[] recoveredValue16 = recoveredValue7;
               int recoveredValue17 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
               int recoveredValue18 = com.spire.presentation.packages.sprgkl.spr_u2583__u06E9_((byte[])(recoveredValue16), (int)(recoveredValue17));
               int recoveredValue19 = recoveredValue18;
               int recoveredValue20 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
               byte[] recoveredValue21 = new byte[recoveredValue20];
               byte[] recoveredValue22 = recoveredValue21;
               int recoveredValue23 = 0;
               int recoveredValue24 = (int)(recoveredValue23);
               int recoveredValue25 = (int)(0);
               looprecoveredValue26: while (true) {
                  int recoveredValue27 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
                  if (recoveredValue25 >= recoveredValue27) {
                     com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue16), (byte)((byte)(0)));
                     return (byte[])(recoveredValue22);
                  } else {
                     int recoveredValue28 = recoveredValue16.length;
                     int recoveredValue29 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
                     int recoveredValue30 = (recoveredValue28 - recoveredValue29);
                     int recoveredValue31 = (recoveredValue24 + recoveredValue30);
                     byte recoveredValue32 = recoveredValue16[recoveredValue31];
                     int recoveredValue33 = (recoveredValue19 ^ -1);
                     int recoveredValue34 = (recoveredValue32 & recoveredValue33);
                     byte recoveredValue35 = recoveredValue10[recoveredValue24];
                     int recoveredValue36 = (recoveredValue35 & recoveredValue19);
                     int recoveredValue37 = (recoveredValue34 | recoveredValue36);
                     byte recoveredValue38 = (byte)(recoveredValue37);
                     int recoveredValue39 = recoveredValue24 + (1);
                     recoveredValue22[recoveredValue24] = recoveredValue38;
                     int recoveredValue40 = (int)(recoveredValue39);
                     int recoveredValue41 = (int)(recoveredValue39);
                     recoveredValue24 = recoveredValue40;
                     recoveredValue25 = recoveredValue41;
                     continue looprecoveredValue26;
                  }
               }
            } else {
               byte[] recoveredValue42 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u2020_;
               byte[] recoveredValue43 = recoveredValue42;
               int recoveredValue44 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
               int recoveredValue45 = com.spire.presentation.packages.sprgkl.spr_u2583__u06E9_((byte[])(recoveredValue43), (int)(recoveredValue44));
               int recoveredValue46 = recoveredValue45;
               int recoveredValue47 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
               byte[] recoveredValue48 = new byte[recoveredValue47];
               byte[] recoveredValue49 = recoveredValue48;
               int recoveredValue50 = 0;
               int recoveredValue51 = (int)(recoveredValue50);
               int recoveredValue52 = (int)(0);
               looprecoveredValue53: while (true) {
                  int recoveredValue54 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
                  if (recoveredValue52 >= recoveredValue54) {
                     com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue43), (byte)((byte)(0)));
                     return (byte[])(recoveredValue49);
                  } else {
                     int recoveredValue55 = recoveredValue43.length;
                     int recoveredValue56 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
                     int recoveredValue57 = (recoveredValue55 - recoveredValue56);
                     int recoveredValue58 = (recoveredValue51 + recoveredValue57);
                     byte recoveredValue59 = recoveredValue43[recoveredValue58];
                     int recoveredValue60 = (recoveredValue46 ^ -1);
                     int recoveredValue61 = (recoveredValue59 & recoveredValue60);
                     byte recoveredValue62 = recoveredValue10[recoveredValue51];
                     int recoveredValue63 = (recoveredValue62 & recoveredValue46);
                     int recoveredValue64 = (recoveredValue61 | recoveredValue63);
                     byte recoveredValue65 = (byte)(recoveredValue64);
                     int recoveredValue66 = recoveredValue51 + (1);
                     recoveredValue49[recoveredValue51] = recoveredValue65;
                     int recoveredValue67 = (int)(recoveredValue66);
                     int recoveredValue68 = (int)(recoveredValue66);
                     recoveredValue51 = recoveredValue67;
                     recoveredValue52 = recoveredValue68;
                     continue looprecoveredValue53;
                  }
               }
            }
         } else {
            int recoveredValue69 = ((recoveredValue11 ? 1 : 0) & 1);
            if (recoveredValue69 == 0) {
               byte[] recoveredValue70 = recoveredValue7;
               int recoveredValue71 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
               int recoveredValue72 = com.spire.presentation.packages.sprgkl.spr_u2583__u06E9_((byte[])(recoveredValue70), (int)(recoveredValue71));
               int recoveredValue73 = recoveredValue72;
               int recoveredValue74 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
               byte[] recoveredValue75 = new byte[recoveredValue74];
               byte[] recoveredValue76 = recoveredValue75;
               int recoveredValue77 = 0;
               int recoveredValue78 = (int)(recoveredValue77);
               int recoveredValue79 = (int)(0);
               looprecoveredValue80: while (true) {
                  int recoveredValue81 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
                  if (recoveredValue79 >= recoveredValue81) {
                     com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue70), (byte)((byte)(0)));
                     return (byte[])(recoveredValue76);
                  } else {
                     int recoveredValue82 = recoveredValue70.length;
                     int recoveredValue83 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
                     int recoveredValue84 = (recoveredValue82 - recoveredValue83);
                     int recoveredValue85 = (recoveredValue78 + recoveredValue84);
                     byte recoveredValue86 = recoveredValue70[recoveredValue85];
                     int recoveredValue87 = (recoveredValue73 ^ -1);
                     int recoveredValue88 = (recoveredValue86 & recoveredValue87);
                     byte recoveredValue89 = recoveredValue10[recoveredValue78];
                     int recoveredValue90 = (recoveredValue89 & recoveredValue73);
                     int recoveredValue91 = (recoveredValue88 | recoveredValue90);
                     byte recoveredValue92 = (byte)(recoveredValue91);
                     int recoveredValue93 = recoveredValue78 + (1);
                     recoveredValue76[recoveredValue78] = recoveredValue92;
                     int recoveredValue94 = (int)(recoveredValue93);
                     int recoveredValue95 = (int)(recoveredValue93);
                     recoveredValue78 = recoveredValue94;
                     recoveredValue79 = recoveredValue95;
                     continue looprecoveredValue80;
                  }
               }
            } else {
               byte[] recoveredValue96 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u2020_;
               byte[] recoveredValue97 = recoveredValue96;
               int recoveredValue98 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
               int recoveredValue99 = com.spire.presentation.packages.sprgkl.spr_u2583__u06E9_((byte[])(recoveredValue97), (int)(recoveredValue98));
               int recoveredValue100 = recoveredValue99;
               int recoveredValue101 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
               byte[] recoveredValue102 = new byte[recoveredValue101];
               byte[] recoveredValue103 = recoveredValue102;
               int recoveredValue104 = 0;
               int recoveredValue105 = (int)(recoveredValue104);
               int recoveredValue106 = (int)(0);
               looprecoveredValue107: while (true) {
                  int recoveredValue108 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
                  if (recoveredValue106 >= recoveredValue108) {
                     com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue97), (byte)((byte)(0)));
                     return (byte[])(recoveredValue103);
                  } else {
                     int recoveredValue109 = recoveredValue97.length;
                     int recoveredValue110 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
                     int recoveredValue111 = (recoveredValue109 - recoveredValue110);
                     int recoveredValue112 = (recoveredValue105 + recoveredValue111);
                     byte recoveredValue113 = recoveredValue97[recoveredValue112];
                     int recoveredValue114 = (recoveredValue100 ^ -1);
                     int recoveredValue115 = (recoveredValue113 & recoveredValue114);
                     byte recoveredValue116 = recoveredValue10[recoveredValue105];
                     int recoveredValue117 = (recoveredValue116 & recoveredValue100);
                     int recoveredValue118 = (recoveredValue115 | recoveredValue117);
                     byte recoveredValue119 = (byte)(recoveredValue118);
                     int recoveredValue120 = recoveredValue105 + (1);
                     recoveredValue103[recoveredValue105] = recoveredValue119;
                     int recoveredValue121 = (int)(recoveredValue120);
                     int recoveredValue122 = (int)(recoveredValue120);
                     recoveredValue105 = recoveredValue121;
                     recoveredValue106 = recoveredValue122;
                     continue looprecoveredValue107;
                  }
               }
            }
         }
      } else {
         int recoveredValue123 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
         byte[] recoveredValue124 = new byte[recoveredValue123];
         byte[] recoveredValue125 = recoveredValue124;
         java.security.SecureRandom recoveredValue126 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00A9_;
         ((java.security.SecureRandom)(recoveredValue126)).nextBytes((byte[])(recoveredValue125));
         boolean recoveredValue127 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u2019_;
         int recoveredValue128 = recoveredValue7.length;
         com.spire.presentation.packages.sprwn recoveredValue129 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u201C_;
         int recoveredValue130 = ((com.spire.presentation.packages.sprwn)(recoveredValue129)).spr_u2502_();
         if (recoveredValue128 == recoveredValue130) {
            int recoveredValue131 = ((recoveredValue127 ? 1 : 0) & 0);
            if (recoveredValue131 == 0) {
               byte[] recoveredValue132 = recoveredValue7;
               int recoveredValue133 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
               int recoveredValue134 = com.spire.presentation.packages.sprgkl.spr_u2583__u06E9_((byte[])(recoveredValue132), (int)(recoveredValue133));
               int recoveredValue135 = recoveredValue134;
               int recoveredValue136 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
               byte[] recoveredValue137 = new byte[recoveredValue136];
               byte[] recoveredValue138 = recoveredValue137;
               int recoveredValue139 = 0;
               int recoveredValue140 = (int)(recoveredValue139);
               int recoveredValue141 = (int)(0);
               looprecoveredValue142: while (true) {
                  int recoveredValue143 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
                  if (recoveredValue141 >= recoveredValue143) {
                     com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue132), (byte)((byte)(0)));
                     return (byte[])(recoveredValue138);
                  } else {
                     int recoveredValue144 = recoveredValue132.length;
                     int recoveredValue145 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
                     int recoveredValue146 = (recoveredValue144 - recoveredValue145);
                     int recoveredValue147 = (recoveredValue140 + recoveredValue146);
                     byte recoveredValue148 = recoveredValue132[recoveredValue147];
                     int recoveredValue149 = (recoveredValue135 ^ -1);
                     int recoveredValue150 = (recoveredValue148 & recoveredValue149);
                     byte recoveredValue151 = recoveredValue125[recoveredValue140];
                     int recoveredValue152 = (recoveredValue151 & recoveredValue135);
                     int recoveredValue153 = (recoveredValue150 | recoveredValue152);
                     byte recoveredValue154 = (byte)(recoveredValue153);
                     int recoveredValue155 = recoveredValue140 + (1);
                     recoveredValue138[recoveredValue140] = recoveredValue154;
                     int recoveredValue156 = (int)(recoveredValue155);
                     int recoveredValue157 = (int)(recoveredValue155);
                     recoveredValue140 = recoveredValue156;
                     recoveredValue141 = recoveredValue157;
                     continue looprecoveredValue142;
                  }
               }
            } else {
               byte[] recoveredValue158 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u2020_;
               byte[] recoveredValue159 = recoveredValue158;
               int recoveredValue160 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
               int recoveredValue161 = com.spire.presentation.packages.sprgkl.spr_u2583__u06E9_((byte[])(recoveredValue159), (int)(recoveredValue160));
               int recoveredValue162 = recoveredValue161;
               int recoveredValue163 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
               byte[] recoveredValue164 = new byte[recoveredValue163];
               byte[] recoveredValue165 = recoveredValue164;
               int recoveredValue166 = 0;
               int recoveredValue167 = (int)(recoveredValue166);
               int recoveredValue168 = (int)(0);
               looprecoveredValue169: while (true) {
                  int recoveredValue170 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
                  if (recoveredValue168 >= recoveredValue170) {
                     com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue159), (byte)((byte)(0)));
                     return (byte[])(recoveredValue165);
                  } else {
                     int recoveredValue171 = recoveredValue159.length;
                     int recoveredValue172 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
                     int recoveredValue173 = (recoveredValue171 - recoveredValue172);
                     int recoveredValue174 = (recoveredValue167 + recoveredValue173);
                     byte recoveredValue175 = recoveredValue159[recoveredValue174];
                     int recoveredValue176 = (recoveredValue162 ^ -1);
                     int recoveredValue177 = (recoveredValue175 & recoveredValue176);
                     byte recoveredValue178 = recoveredValue125[recoveredValue167];
                     int recoveredValue179 = (recoveredValue178 & recoveredValue162);
                     int recoveredValue180 = (recoveredValue177 | recoveredValue179);
                     byte recoveredValue181 = (byte)(recoveredValue180);
                     int recoveredValue182 = recoveredValue167 + (1);
                     recoveredValue165[recoveredValue167] = recoveredValue181;
                     int recoveredValue183 = (int)(recoveredValue182);
                     int recoveredValue184 = (int)(recoveredValue182);
                     recoveredValue167 = recoveredValue183;
                     recoveredValue168 = recoveredValue184;
                     continue looprecoveredValue169;
                  }
               }
            }
         } else {
            int recoveredValue185 = ((recoveredValue127 ? 1 : 0) & 1);
            if (recoveredValue185 == 0) {
               byte[] recoveredValue186 = recoveredValue7;
               int recoveredValue187 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
               int recoveredValue188 = com.spire.presentation.packages.sprgkl.spr_u2583__u06E9_((byte[])(recoveredValue186), (int)(recoveredValue187));
               int recoveredValue189 = recoveredValue188;
               int recoveredValue190 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
               byte[] recoveredValue191 = new byte[recoveredValue190];
               byte[] recoveredValue192 = recoveredValue191;
               int recoveredValue193 = 0;
               int recoveredValue194 = (int)(recoveredValue193);
               int recoveredValue195 = (int)(0);
               looprecoveredValue196: while (true) {
                  int recoveredValue197 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
                  if (recoveredValue195 >= recoveredValue197) {
                     com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue186), (byte)((byte)(0)));
                     return (byte[])(recoveredValue192);
                  } else {
                     int recoveredValue198 = recoveredValue186.length;
                     int recoveredValue199 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
                     int recoveredValue200 = (recoveredValue198 - recoveredValue199);
                     int recoveredValue201 = (recoveredValue194 + recoveredValue200);
                     byte recoveredValue202 = recoveredValue186[recoveredValue201];
                     int recoveredValue203 = (recoveredValue189 ^ -1);
                     int recoveredValue204 = (recoveredValue202 & recoveredValue203);
                     byte recoveredValue205 = recoveredValue125[recoveredValue194];
                     int recoveredValue206 = (recoveredValue205 & recoveredValue189);
                     int recoveredValue207 = (recoveredValue204 | recoveredValue206);
                     byte recoveredValue208 = (byte)(recoveredValue207);
                     int recoveredValue209 = recoveredValue194 + (1);
                     recoveredValue192[recoveredValue194] = recoveredValue208;
                     int recoveredValue210 = (int)(recoveredValue209);
                     int recoveredValue211 = (int)(recoveredValue209);
                     recoveredValue194 = recoveredValue210;
                     recoveredValue195 = recoveredValue211;
                     continue looprecoveredValue196;
                  }
               }
            } else {
               byte[] recoveredValue212 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u2020_;
               byte[] recoveredValue213 = recoveredValue212;
               int recoveredValue214 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
               int recoveredValue215 = com.spire.presentation.packages.sprgkl.spr_u2583__u06E9_((byte[])(recoveredValue213), (int)(recoveredValue214));
               int recoveredValue216 = recoveredValue215;
               int recoveredValue217 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
               byte[] recoveredValue218 = new byte[recoveredValue217];
               byte[] recoveredValue219 = recoveredValue218;
               int recoveredValue220 = 0;
               int recoveredValue221 = (int)(recoveredValue220);
               int recoveredValue222 = (int)(0);
               looprecoveredValue223: while (true) {
                  int recoveredValue224 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
                  if (recoveredValue222 >= recoveredValue224) {
                     com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue213), (byte)((byte)(0)));
                     return (byte[])(recoveredValue219);
                  } else {
                     int recoveredValue225 = recoveredValue213.length;
                     int recoveredValue226 = ((com.spire.presentation.packages.sprgkl)(this)).spr_u00B6_;
                     int recoveredValue227 = (recoveredValue225 - recoveredValue226);
                     int recoveredValue228 = (recoveredValue221 + recoveredValue227);
                     byte recoveredValue229 = recoveredValue213[recoveredValue228];
                     int recoveredValue230 = (recoveredValue216 ^ -1);
                     int recoveredValue231 = (recoveredValue229 & recoveredValue230);
                     byte recoveredValue232 = recoveredValue125[recoveredValue221];
                     int recoveredValue233 = (recoveredValue232 & recoveredValue216);
                     int recoveredValue234 = (recoveredValue231 | recoveredValue233);
                     byte recoveredValue235 = (byte)(recoveredValue234);
                     int recoveredValue236 = recoveredValue221 + (1);
                     recoveredValue219[recoveredValue221] = recoveredValue235;
                     int recoveredValue237 = (int)(recoveredValue236);
                     int recoveredValue238 = (int)(recoveredValue236);
                     recoveredValue221 = recoveredValue237;
                     recoveredValue222 = recoveredValue238;
                     continue looprecoveredValue223;
                  }
               }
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
