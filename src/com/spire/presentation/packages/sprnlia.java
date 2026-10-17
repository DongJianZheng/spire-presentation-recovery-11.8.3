package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprhql;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprmbka;
import com.spire.presentation.packages.sprofia;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprrpha;
import com.spire.presentation.packages.sprskia;
import com.spire.presentation.packages.sprufia;
import com.spire.presentation.packages.sprxcja;
import com.spire.presentation.packages.sprxlia;
import com.spire.presentation.packages.sprzea;
import com.spire.presentation.packages.sprzvo;
import com.spire.presentation.packages.sprzxda;
public class sprnlia implements sprzea {
   private byte[] spr_u2018_;
   private int spr_u2020_;
   private static final byte spr_u2026_ = 61;
   private int spr_u203C_;
   private boolean spr_u201D_;
   private byte[] spr_u2031_;

   public sprnlia(int i) {
      this.spr_u203C_ = i;
      byte[] abyte = new byte[4];
      boolean flag = true;
      this.spr_u2018_ = abyte;
      this.spr_u2020_ = 0;
      this.spr_u201D_ = false;
   }

   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (!this.spr_u201D_) {
         if (this.spr_u2018_ != null) {
            sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(this.spr_u2018_, 0, this.spr_u2018_.length);
         }

         if (i) {
            this.spr_u2018_ = null;
         }

         this.spr_u201D_ = true;
      }
   }

   @Override
   public int spr_u2555__u2019_(byte[] arg0, int arg1, int arg2, byte[] arg3, int arg4) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u201D_;
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprofia recoveredValue4 = new com.spire.presentation.packages.sprofia((java.lang.String)((com.spire.presentation.packages.sprhql.spr_u2156__u201C_((java.lang.String)(("awHhedT`\u00111swFkTcHwJ"))))));
         throw recoveredValue4;
      }
      this.spr_u224C__u222E__uFEFF__u2014_((byte[])(arg0), (int)(arg1), (int)(arg2));
      if (arg3 == null) {
         com.spire.presentation.packages.sprrpha recoveredValue8 = new com.spire.presentation.packages.sprrpha((java.lang.String)((com.spire.presentation.packages.sprzvo.spr_u2156__u201C_((java.lang.String)(("(@3E2A\u0005@!S\"G"))))));
         throw recoveredValue8;
      } else {
         if (!(arg4 >= 0)) {
            com.spire.presentation.packages.sprrpha recoveredValue12 = new com.spire.presentation.packages.sprrpha((java.lang.String)((com.spire.presentation.packages.sprzvo.spr_u2156__u201C_((java.lang.String)(("(@3E2A\u0005@!S\"G"))))));
            throw recoveredValue12;
         }
         int recoveredValue13 = 0;
         int recoveredValue14 = (int)(arg1);
         int recoveredValue15 = (int)(arg2);
         int recoveredValue16 = (int)(arg4);
         int recoveredValue17 = (int)(recoveredValue13);
         int recoveredValue18 = (int)(arg2);
         looprecoveredValue19: while (true) {
            if (recoveredValue18 <= 0) {
               return (int)(recoveredValue17);
            } else {
               int recoveredValue20 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2020_;
               if (recoveredValue20 >= 4) {
                  int recoveredValue21 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2020_;
                  if (recoveredValue21 != 4) {
                     int recoveredValue22 = recoveredValue15 + (-1);
                     int recoveredValue23 = (int)(recoveredValue14);
                     int recoveredValue24 = (int)(recoveredValue22);
                     int recoveredValue25 = (int)(recoveredValue16);
                     int recoveredValue26 = (int)(recoveredValue17);
                     int recoveredValue27 = (int)(recoveredValue22);
                     recoveredValue14 = recoveredValue23;
                     recoveredValue15 = recoveredValue24;
                     recoveredValue16 = recoveredValue25;
                     recoveredValue17 = recoveredValue26;
                     recoveredValue18 = recoveredValue27;
                     continue looprecoveredValue19;
                  } else {
                     int recoveredValue28 = recoveredValue16 + (3);
                     int recoveredValue29 = this.spr_u2327__u21A1_((byte[])(arg3), (int)(recoveredValue16));
                     int recoveredValue30 = (recoveredValue17 + recoveredValue29);
                     int recoveredValue31 = recoveredValue30;
                     ((com.spire.presentation.packages.sprnlia)(this)).spr_u2020_ = 0;
                     int recoveredValue32 = recoveredValue15 + (-1);
                     int recoveredValue33 = (int)(recoveredValue14);
                     int recoveredValue34 = (int)(recoveredValue32);
                     int recoveredValue35 = (int)(recoveredValue28);
                     int recoveredValue36 = (int)(recoveredValue31);
                     int recoveredValue37 = (int)(recoveredValue32);
                     recoveredValue14 = recoveredValue33;
                     recoveredValue15 = recoveredValue34;
                     recoveredValue16 = recoveredValue35;
                     recoveredValue17 = recoveredValue36;
                     recoveredValue18 = recoveredValue37;
                     continue looprecoveredValue19;
                  }
               } else {
                  byte recoveredValue38 = arg0[recoveredValue14];
                  byte recoveredValue39 = recoveredValue38;
                  int recoveredValue40 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u203C_;
                  int recoveredValue41 = recoveredValue14 + (1);
                  if (recoveredValue40 != 0) {
                     byte[] recoveredValue42 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2018_;
                     int recoveredValue43 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2020_;
                     int recoveredValue44 = (recoveredValue43 + 1);
                     ((com.spire.presentation.packages.sprnlia)(this)).spr_u2020_ = recoveredValue44;
                     recoveredValue42[recoveredValue43] = recoveredValue39;
                     int recoveredValue45 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2020_;
                     if (recoveredValue45 != 4) {
                        int recoveredValue46 = recoveredValue15 + (-1);
                        int recoveredValue47 = (int)(recoveredValue41);
                        int recoveredValue48 = (int)(recoveredValue46);
                        int recoveredValue49 = (int)(recoveredValue16);
                        int recoveredValue50 = (int)(recoveredValue17);
                        int recoveredValue51 = (int)(recoveredValue46);
                        recoveredValue14 = recoveredValue47;
                        recoveredValue15 = recoveredValue48;
                        recoveredValue16 = recoveredValue49;
                        recoveredValue17 = recoveredValue50;
                        recoveredValue18 = recoveredValue51;
                        continue looprecoveredValue19;
                     } else {
                        int recoveredValue52 = recoveredValue16 + (3);
                        int recoveredValue53 = this.spr_u2327__u21A1_((byte[])(arg3), (int)(recoveredValue16));
                        int recoveredValue54 = (recoveredValue17 + recoveredValue53);
                        int recoveredValue55 = recoveredValue54;
                        ((com.spire.presentation.packages.sprnlia)(this)).spr_u2020_ = 0;
                        int recoveredValue56 = recoveredValue15 + (-1);
                        int recoveredValue57 = (int)(recoveredValue41);
                        int recoveredValue58 = (int)(recoveredValue56);
                        int recoveredValue59 = (int)(recoveredValue52);
                        int recoveredValue60 = (int)(recoveredValue55);
                        int recoveredValue61 = (int)(recoveredValue56);
                        recoveredValue14 = recoveredValue57;
                        recoveredValue15 = recoveredValue58;
                        recoveredValue16 = recoveredValue59;
                        recoveredValue17 = recoveredValue60;
                        recoveredValue18 = recoveredValue61;
                        continue looprecoveredValue19;
                     }
                  } else {
                     int recoveredValue62 = (recoveredValue39 & 255);
                     char recoveredValue63 = (char)(recoveredValue62);
                     boolean recoveredValue64 = com.spire.presentation.packages.sprmbka.spr_u215B__u2446__uFEFF__u2014_((char)(recoveredValue63));
                     if ((recoveredValue64 ? 1 : 0) != 0) {
                        int recoveredValue65 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2020_;
                        if (recoveredValue65 != 4) {
                           int recoveredValue66 = recoveredValue15 + (-1);
                           int recoveredValue67 = (int)(recoveredValue41);
                           int recoveredValue68 = (int)(recoveredValue66);
                           int recoveredValue69 = (int)(recoveredValue16);
                           int recoveredValue70 = (int)(recoveredValue17);
                           int recoveredValue71 = (int)(recoveredValue66);
                           recoveredValue14 = recoveredValue67;
                           recoveredValue15 = recoveredValue68;
                           recoveredValue16 = recoveredValue69;
                           recoveredValue17 = recoveredValue70;
                           recoveredValue18 = recoveredValue71;
                           continue looprecoveredValue19;
                        } else {
                           int recoveredValue72 = recoveredValue16 + (3);
                           int recoveredValue73 = this.spr_u2327__u21A1_((byte[])(arg3), (int)(recoveredValue16));
                           int recoveredValue74 = (recoveredValue17 + recoveredValue73);
                           int recoveredValue75 = recoveredValue74;
                           ((com.spire.presentation.packages.sprnlia)(this)).spr_u2020_ = 0;
                           int recoveredValue76 = recoveredValue15 + (-1);
                           int recoveredValue77 = (int)(recoveredValue41);
                           int recoveredValue78 = (int)(recoveredValue76);
                           int recoveredValue79 = (int)(recoveredValue72);
                           int recoveredValue80 = (int)(recoveredValue75);
                           int recoveredValue81 = (int)(recoveredValue76);
                           recoveredValue14 = recoveredValue77;
                           recoveredValue15 = recoveredValue78;
                           recoveredValue16 = recoveredValue79;
                           recoveredValue17 = recoveredValue80;
                           recoveredValue18 = recoveredValue81;
                           continue looprecoveredValue19;
                        }
                     } else {
                        byte[] recoveredValue82 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2018_;
                        int recoveredValue83 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2020_;
                        int recoveredValue84 = (recoveredValue83 + 1);
                        ((com.spire.presentation.packages.sprnlia)(this)).spr_u2020_ = recoveredValue84;
                        recoveredValue82[recoveredValue83] = recoveredValue39;
                        int recoveredValue85 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2020_;
                        if (recoveredValue85 != 4) {
                           int recoveredValue86 = recoveredValue15 + (-1);
                           int recoveredValue87 = (int)(recoveredValue41);
                           int recoveredValue88 = (int)(recoveredValue86);
                           int recoveredValue89 = (int)(recoveredValue16);
                           int recoveredValue90 = (int)(recoveredValue17);
                           int recoveredValue91 = (int)(recoveredValue86);
                           recoveredValue14 = recoveredValue87;
                           recoveredValue15 = recoveredValue88;
                           recoveredValue16 = recoveredValue89;
                           recoveredValue17 = recoveredValue90;
                           recoveredValue18 = recoveredValue91;
                           continue looprecoveredValue19;
                        } else {
                           int recoveredValue92 = recoveredValue16 + (3);
                           int recoveredValue93 = this.spr_u2327__u21A1_((byte[])(arg3), (int)(recoveredValue16));
                           int recoveredValue94 = (recoveredValue17 + recoveredValue93);
                           int recoveredValue95 = recoveredValue94;
                           ((com.spire.presentation.packages.sprnlia)(this)).spr_u2020_ = 0;
                           int recoveredValue96 = recoveredValue15 + (-1);
                           int recoveredValue97 = (int)(recoveredValue41);
                           int recoveredValue98 = (int)(recoveredValue96);
                           int recoveredValue99 = (int)(recoveredValue92);
                           int recoveredValue100 = (int)(recoveredValue95);
                           int recoveredValue101 = (int)(recoveredValue96);
                           recoveredValue14 = recoveredValue97;
                           recoveredValue15 = recoveredValue98;
                           recoveredValue16 = recoveredValue99;
                           recoveredValue17 = recoveredValue100;
                           recoveredValue18 = recoveredValue101;
                           continue looprecoveredValue19;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public byte[] spr_u222D__u2019_/* $VF was: spr∭’ */(byte[] abyte, int i, int j) {
      if (this.spr_u201D_) {
         throw new sprofia(sprhql.spr_u2156__u201C_/* $VF was: spr⅖“ */("awHhedT`\u00111swFkTcHwJ"));
      }

      this.spr_u224C__u222E__uFEFF__u2014_/* $VF was: spr≌∮﻿— */(abyte, i, j);
      int k = 0;
      int l = 0;
      if (this.spr_u203C_ == 0) {
         int i1 = i;

         int j1;
         for (int i2 = j1 = 0; i2 < j; i2 = ++j1) {
            if (sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */((char)(abyte[i1] & 0xFF))) {
               k++;
            }

            i1++;
         }

         if (k == j) {
            byte[] abyte2 = new byte[0];
            boolean flag2 = true;
            return abyte2;
         }

         i1 = i + j - 1;
         j1 = Math.min(2, j);

         label69:
         while (true) {
            int l1 = j1;

            while (true) {
               if (l1 <= 0) {
                  break label69;
               }

               l1 = abyte[i1] & 255;
               i1--;
               char c0;
               if ((c0 = (char)l1) == '=') {
                  j1--;
                  l++;
                  break;
               }

               if (!sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(c0)) {
                  break label69;
               }

               l1 = j1;
            }
         }
      } else {
         if (abyte[i + j - 1] == 61) {
            l++;
         }

         if (abyte[i + j - 2] == 61) {
            l++;
         }
      }

      if (j < 4 && l < 2) {
         if (this.spr_u2020_ > 2 && this.spr_u2018_[3] == 61) {
            l++;
         }

         if (this.spr_u2020_ > 1 && this.spr_u2018_[2] == 61) {
            l++;
         }
      }

      int k1;
      if ((k1 = (this.spr_u2020_ + j - k >> 2) * 3 - l) <= 0) {
         byte[] abyte4 = new byte[0];
         boolean flag1 = true;
         return abyte4;
      } else {
         byte[] abyte3 = new byte[k1];
         boolean flag = true;
         byte[] abyte1 = abyte3;
         this.spr_u2555__u2019_/* $VF was: spr╕’ */(abyte, i, j, abyte1, 0);
         return abyte3;
      }
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
   }

   public sprnlia() {
      this(0);
   }

   @Override
   public int spr_u2507_/* $VF was: spr┇ */() {
      return 1;
   }

   @Override
   public int spr_u2502_/* $VF was: spr│ */() {
      return 3;
   }

   @Override
   public void dispose() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
      sprxcja.spr_u2526__u232C__uFEFF__u2014_/* $VF was: spr┦⌬﻿— */(this);
   }

   @Override
   public boolean spr_u2500__u2018_/* $VF was: spr─‘ */() {
      return true;
   }

   @Override
   public boolean spr_u25A4__u2018_/* $VF was: spr▤‘ */() {
      return false;
   }

   private /* synthetic */ void spr_u224C__u222E__uFEFF__u2014_(byte[] arg0, int arg1, int arg2) {
        if (arg0 == null) {
            throw new sprkyja(sprzvo.spr_u2156__u201C_((String)"\\)E2A\u0005@!S\"G"));
        }
        if (arg1 < 0) {
            throw new sprawja(sprhql.spr_u2156__u201C_((String)"NkWpSJAcT`S"), sprzvo.spr_u2156__u201C_((String)"\tg\u0005"));
        }
        if (arg2 > arg0.length) {
            throw new sprxlia(new StringBuilder().insert(0, sprhql.spr_u2156__u201C_((String)"NkWpSFHpIq\u0007")).append(sprzxda.spr_u250D__u215E_((String)sprzvo.spr_u2156__u201C_((String)"\bC\"G!Y(B"))).toString());
        }
        if (arg1 > arg0.length - arg2) {
            throw new sprquha(new StringBuilder().insert(0, sprhql.spr_u2156__u201C_((String)"NkWpSJAcT`S\b-UFwFhBqBw\u0007kFhB?\u0007")).append(sprzxda.spr_u250D__u215E_((String)sprzvo.spr_u2156__u201C_((String)"\bC\"G!Y(B"))).toString());
        }
        if (arg2 < 0) {
            throw new sprskia(sprhql.spr_u2156__u201C_((String)"lIuRqdjRkS%\u001b%\u0017"));
        }
    }

   private int spr_u2327__u21A1_(byte[] arg0, int arg1) {
      int recoveredValue0 = 0;
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2018_;
      byte recoveredValue2 = recoveredValue1[3];
      if (recoveredValue2 != 61) {
         byte[] recoveredValue3 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2018_;
         byte recoveredValue4 = recoveredValue3[2];
         if (recoveredValue4 != 61) {
            byte[] recoveredValue5 = com.spire.presentation.packages.sprufia.spr_u2031_;
            ((com.spire.presentation.packages.sprnlia)(this)).spr_u2031_ = recoveredValue5;
            switch (recoveredValue0) {
               case 0: {
               com.spire.presentation.packages.sprnlia recoveredValue6 = (com.spire.presentation.packages.sprnlia)(this);
               looprecoveredValue7: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprnlia recoveredValue8 = (com.spire.presentation.packages.sprnlia)(recoveredValue6);
                     recoveredValue6 = recoveredValue8;
                     continue looprecoveredValue7;
                  } else {
                     byte[] recoveredValue9 = ((com.spire.presentation.packages.sprnlia)(recoveredValue6)).spr_u2018_;
                     byte recoveredValue10 = recoveredValue9[0];
                     byte recoveredValue11 = recoveredValue6.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue10));
                     int recoveredValue12 = (recoveredValue11 & 255);
                     int recoveredValue13 = recoveredValue12;
                     byte[] recoveredValue14 = ((com.spire.presentation.packages.sprnlia)(recoveredValue6)).spr_u2018_;
                     byte recoveredValue15 = recoveredValue14[1];
                     byte recoveredValue16 = recoveredValue6.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue15));
                     int recoveredValue17 = (recoveredValue16 & 255);
                     int recoveredValue18 = recoveredValue17;
                     byte[] recoveredValue19 = ((com.spire.presentation.packages.sprnlia)(recoveredValue6)).spr_u2018_;
                     byte recoveredValue20 = recoveredValue19[2];
                     byte recoveredValue21 = recoveredValue6.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue20));
                     int recoveredValue22 = (recoveredValue21 & 255);
                     int recoveredValue23 = recoveredValue22;
                     byte[] recoveredValue24 = ((com.spire.presentation.packages.sprnlia)(recoveredValue6)).spr_u2018_;
                     byte recoveredValue25 = recoveredValue24[3];
                     byte recoveredValue26 = recoveredValue6.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue25));
                     int recoveredValue27 = (recoveredValue26 & 255);
                     int recoveredValue28 = recoveredValue27;
                     int recoveredValue29 = (recoveredValue13 << 2);
                     int recoveredValue30 = arg1 + (1);
                     int recoveredValue31 = (recoveredValue18 >> 4);
                     int recoveredValue32 = (recoveredValue29 | recoveredValue31);
                     byte recoveredValue33 = (byte)(recoveredValue32);
                     arg0[arg1] = recoveredValue33;
                     int recoveredValue34 = (recoveredValue18 << 4);
                     int recoveredValue35 = recoveredValue30 + (1);
                     int recoveredValue36 = (recoveredValue23 >> 2);
                     int recoveredValue37 = (recoveredValue34 | recoveredValue36);
                     byte recoveredValue38 = (byte)(recoveredValue37);
                     arg0[recoveredValue30] = recoveredValue38;
                     int recoveredValue39 = (recoveredValue23 << 6);
                     int recoveredValue40 = (recoveredValue39 | recoveredValue28);
                     byte recoveredValue41 = (byte)(recoveredValue40);
                     arg0[recoveredValue35] = recoveredValue41;
                     int recoveredValue42 = (3 - recoveredValue0);
                     return (int)(recoveredValue42);
                  }
               }
               }
               case 1: {
               byte[] recoveredValue43 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2018_;
               byte recoveredValue44 = recoveredValue43[0];
               byte recoveredValue45 = this.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue44));
               int recoveredValue46 = (recoveredValue45 & 255);
               int recoveredValue47 = recoveredValue46;
               byte[] recoveredValue48 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2018_;
               byte recoveredValue49 = recoveredValue48[1];
               byte recoveredValue50 = this.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue49));
               int recoveredValue51 = (recoveredValue50 & 255);
               int recoveredValue52 = recoveredValue51;
               byte[] recoveredValue53 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2018_;
               byte recoveredValue54 = recoveredValue53[2];
               byte recoveredValue55 = this.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue54));
               int recoveredValue56 = (recoveredValue55 & 255);
               int recoveredValue57 = recoveredValue56;
               int recoveredValue58 = (recoveredValue47 << 2);
               int recoveredValue59 = arg1 + (1);
               int recoveredValue60 = (recoveredValue52 >> 4);
               int recoveredValue61 = (recoveredValue58 | recoveredValue60);
               byte recoveredValue62 = (byte)(recoveredValue61);
               arg0[arg1] = recoveredValue62;
               int recoveredValue63 = (recoveredValue52 << 4);
               int recoveredValue64 = (recoveredValue57 >> 2);
               int recoveredValue65 = (recoveredValue63 | recoveredValue64);
               byte recoveredValue66 = (byte)(recoveredValue65);
               arg0[recoveredValue59] = recoveredValue66;
               int recoveredValue67 = (3 - recoveredValue0);
               return (int)(recoveredValue67);
               }
               case 2: {
               byte[] recoveredValue68 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2018_;
               byte recoveredValue69 = recoveredValue68[0];
               byte recoveredValue70 = this.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue69));
               int recoveredValue71 = (recoveredValue70 & 255);
               int recoveredValue72 = recoveredValue71;
               byte[] recoveredValue73 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2018_;
               byte recoveredValue74 = recoveredValue73[1];
               byte recoveredValue75 = this.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue74));
               int recoveredValue76 = (recoveredValue75 & 255);
               int recoveredValue77 = recoveredValue76;
               int recoveredValue78 = (recoveredValue72 << 2);
               int recoveredValue79 = (recoveredValue77 >> 4);
               int recoveredValue80 = (recoveredValue78 | recoveredValue79);
               byte recoveredValue81 = (byte)(recoveredValue80);
               arg0[arg1] = recoveredValue81;
               int recoveredValue82 = (3 - recoveredValue0);
               return (int)(recoveredValue82);
               }
               default: {
               int recoveredValue83 = (3 - recoveredValue0);
               return (int)(recoveredValue83);
               }
            }
         } else {
            int recoveredValue84 = recoveredValue0 + (1);
            byte[] recoveredValue85 = com.spire.presentation.packages.sprufia.spr_u2031_;
            ((com.spire.presentation.packages.sprnlia)(this)).spr_u2031_ = recoveredValue85;
            switch (recoveredValue84) {
               case 0: {
               com.spire.presentation.packages.sprnlia recoveredValue86 = (com.spire.presentation.packages.sprnlia)(this);
               looprecoveredValue87: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprnlia recoveredValue88 = (com.spire.presentation.packages.sprnlia)(recoveredValue86);
                     recoveredValue86 = recoveredValue88;
                     continue looprecoveredValue87;
                  } else {
                     byte[] recoveredValue89 = ((com.spire.presentation.packages.sprnlia)(recoveredValue86)).spr_u2018_;
                     byte recoveredValue90 = recoveredValue89[0];
                     byte recoveredValue91 = recoveredValue86.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue90));
                     int recoveredValue92 = (recoveredValue91 & 255);
                     int recoveredValue93 = recoveredValue92;
                     byte[] recoveredValue94 = ((com.spire.presentation.packages.sprnlia)(recoveredValue86)).spr_u2018_;
                     byte recoveredValue95 = recoveredValue94[1];
                     byte recoveredValue96 = recoveredValue86.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue95));
                     int recoveredValue97 = (recoveredValue96 & 255);
                     int recoveredValue98 = recoveredValue97;
                     byte[] recoveredValue99 = ((com.spire.presentation.packages.sprnlia)(recoveredValue86)).spr_u2018_;
                     byte recoveredValue100 = recoveredValue99[2];
                     byte recoveredValue101 = recoveredValue86.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue100));
                     int recoveredValue102 = (recoveredValue101 & 255);
                     int recoveredValue103 = recoveredValue102;
                     byte[] recoveredValue104 = ((com.spire.presentation.packages.sprnlia)(recoveredValue86)).spr_u2018_;
                     byte recoveredValue105 = recoveredValue104[3];
                     byte recoveredValue106 = recoveredValue86.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue105));
                     int recoveredValue107 = (recoveredValue106 & 255);
                     int recoveredValue108 = recoveredValue107;
                     int recoveredValue109 = (recoveredValue93 << 2);
                     int recoveredValue110 = arg1 + (1);
                     int recoveredValue111 = (recoveredValue98 >> 4);
                     int recoveredValue112 = (recoveredValue109 | recoveredValue111);
                     byte recoveredValue113 = (byte)(recoveredValue112);
                     arg0[arg1] = recoveredValue113;
                     int recoveredValue114 = (recoveredValue98 << 4);
                     int recoveredValue115 = recoveredValue110 + (1);
                     int recoveredValue116 = (recoveredValue103 >> 2);
                     int recoveredValue117 = (recoveredValue114 | recoveredValue116);
                     byte recoveredValue118 = (byte)(recoveredValue117);
                     arg0[recoveredValue110] = recoveredValue118;
                     int recoveredValue119 = (recoveredValue103 << 6);
                     int recoveredValue120 = (recoveredValue119 | recoveredValue108);
                     byte recoveredValue121 = (byte)(recoveredValue120);
                     arg0[recoveredValue115] = recoveredValue121;
                     int recoveredValue122 = (3 - recoveredValue84);
                     return (int)(recoveredValue122);
                  }
               }
               }
               case 1: {
               byte[] recoveredValue123 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2018_;
               byte recoveredValue124 = recoveredValue123[0];
               byte recoveredValue125 = this.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue124));
               int recoveredValue126 = (recoveredValue125 & 255);
               int recoveredValue127 = recoveredValue126;
               byte[] recoveredValue128 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2018_;
               byte recoveredValue129 = recoveredValue128[1];
               byte recoveredValue130 = this.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue129));
               int recoveredValue131 = (recoveredValue130 & 255);
               int recoveredValue132 = recoveredValue131;
               byte[] recoveredValue133 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2018_;
               byte recoveredValue134 = recoveredValue133[2];
               byte recoveredValue135 = this.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue134));
               int recoveredValue136 = (recoveredValue135 & 255);
               int recoveredValue137 = recoveredValue136;
               int recoveredValue138 = (recoveredValue127 << 2);
               int recoveredValue139 = arg1 + (1);
               int recoveredValue140 = (recoveredValue132 >> 4);
               int recoveredValue141 = (recoveredValue138 | recoveredValue140);
               byte recoveredValue142 = (byte)(recoveredValue141);
               arg0[arg1] = recoveredValue142;
               int recoveredValue143 = (recoveredValue132 << 4);
               int recoveredValue144 = (recoveredValue137 >> 2);
               int recoveredValue145 = (recoveredValue143 | recoveredValue144);
               byte recoveredValue146 = (byte)(recoveredValue145);
               arg0[recoveredValue139] = recoveredValue146;
               int recoveredValue147 = (3 - recoveredValue84);
               return (int)(recoveredValue147);
               }
               case 2: {
               byte[] recoveredValue148 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2018_;
               byte recoveredValue149 = recoveredValue148[0];
               byte recoveredValue150 = this.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue149));
               int recoveredValue151 = (recoveredValue150 & 255);
               int recoveredValue152 = recoveredValue151;
               byte[] recoveredValue153 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2018_;
               byte recoveredValue154 = recoveredValue153[1];
               byte recoveredValue155 = this.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue154));
               int recoveredValue156 = (recoveredValue155 & 255);
               int recoveredValue157 = recoveredValue156;
               int recoveredValue158 = (recoveredValue152 << 2);
               int recoveredValue159 = (recoveredValue157 >> 4);
               int recoveredValue160 = (recoveredValue158 | recoveredValue159);
               byte recoveredValue161 = (byte)(recoveredValue160);
               arg0[arg1] = recoveredValue161;
               int recoveredValue162 = (3 - recoveredValue84);
               return (int)(recoveredValue162);
               }
               default: {
               int recoveredValue163 = (3 - recoveredValue84);
               return (int)(recoveredValue163);
               }
            }
         }
      } else {
         int recoveredValue164 = recoveredValue0 + (1);
         byte[] recoveredValue165 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2018_;
         byte recoveredValue166 = recoveredValue165[2];
         if (recoveredValue166 != 61) {
            byte[] recoveredValue167 = com.spire.presentation.packages.sprufia.spr_u2031_;
            ((com.spire.presentation.packages.sprnlia)(this)).spr_u2031_ = recoveredValue167;
            switch (recoveredValue164) {
               case 0: {
               com.spire.presentation.packages.sprnlia recoveredValue168 = (com.spire.presentation.packages.sprnlia)(this);
               looprecoveredValue169: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprnlia recoveredValue170 = (com.spire.presentation.packages.sprnlia)(recoveredValue168);
                     recoveredValue168 = recoveredValue170;
                     continue looprecoveredValue169;
                  } else {
                     byte[] recoveredValue171 = ((com.spire.presentation.packages.sprnlia)(recoveredValue168)).spr_u2018_;
                     byte recoveredValue172 = recoveredValue171[0];
                     byte recoveredValue173 = recoveredValue168.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue172));
                     int recoveredValue174 = (recoveredValue173 & 255);
                     int recoveredValue175 = recoveredValue174;
                     byte[] recoveredValue176 = ((com.spire.presentation.packages.sprnlia)(recoveredValue168)).spr_u2018_;
                     byte recoveredValue177 = recoveredValue176[1];
                     byte recoveredValue178 = recoveredValue168.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue177));
                     int recoveredValue179 = (recoveredValue178 & 255);
                     int recoveredValue180 = recoveredValue179;
                     byte[] recoveredValue181 = ((com.spire.presentation.packages.sprnlia)(recoveredValue168)).spr_u2018_;
                     byte recoveredValue182 = recoveredValue181[2];
                     byte recoveredValue183 = recoveredValue168.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue182));
                     int recoveredValue184 = (recoveredValue183 & 255);
                     int recoveredValue185 = recoveredValue184;
                     byte[] recoveredValue186 = ((com.spire.presentation.packages.sprnlia)(recoveredValue168)).spr_u2018_;
                     byte recoveredValue187 = recoveredValue186[3];
                     byte recoveredValue188 = recoveredValue168.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue187));
                     int recoveredValue189 = (recoveredValue188 & 255);
                     int recoveredValue190 = recoveredValue189;
                     int recoveredValue191 = (recoveredValue175 << 2);
                     int recoveredValue192 = arg1 + (1);
                     int recoveredValue193 = (recoveredValue180 >> 4);
                     int recoveredValue194 = (recoveredValue191 | recoveredValue193);
                     byte recoveredValue195 = (byte)(recoveredValue194);
                     arg0[arg1] = recoveredValue195;
                     int recoveredValue196 = (recoveredValue180 << 4);
                     int recoveredValue197 = recoveredValue192 + (1);
                     int recoveredValue198 = (recoveredValue185 >> 2);
                     int recoveredValue199 = (recoveredValue196 | recoveredValue198);
                     byte recoveredValue200 = (byte)(recoveredValue199);
                     arg0[recoveredValue192] = recoveredValue200;
                     int recoveredValue201 = (recoveredValue185 << 6);
                     int recoveredValue202 = (recoveredValue201 | recoveredValue190);
                     byte recoveredValue203 = (byte)(recoveredValue202);
                     arg0[recoveredValue197] = recoveredValue203;
                     int recoveredValue204 = (3 - recoveredValue164);
                     return (int)(recoveredValue204);
                  }
               }
               }
               case 1: {
               byte[] recoveredValue205 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2018_;
               byte recoveredValue206 = recoveredValue205[0];
               byte recoveredValue207 = this.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue206));
               int recoveredValue208 = (recoveredValue207 & 255);
               int recoveredValue209 = recoveredValue208;
               byte[] recoveredValue210 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2018_;
               byte recoveredValue211 = recoveredValue210[1];
               byte recoveredValue212 = this.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue211));
               int recoveredValue213 = (recoveredValue212 & 255);
               int recoveredValue214 = recoveredValue213;
               byte[] recoveredValue215 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2018_;
               byte recoveredValue216 = recoveredValue215[2];
               byte recoveredValue217 = this.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue216));
               int recoveredValue218 = (recoveredValue217 & 255);
               int recoveredValue219 = recoveredValue218;
               int recoveredValue220 = (recoveredValue209 << 2);
               int recoveredValue221 = arg1 + (1);
               int recoveredValue222 = (recoveredValue214 >> 4);
               int recoveredValue223 = (recoveredValue220 | recoveredValue222);
               byte recoveredValue224 = (byte)(recoveredValue223);
               arg0[arg1] = recoveredValue224;
               int recoveredValue225 = (recoveredValue214 << 4);
               int recoveredValue226 = (recoveredValue219 >> 2);
               int recoveredValue227 = (recoveredValue225 | recoveredValue226);
               byte recoveredValue228 = (byte)(recoveredValue227);
               arg0[recoveredValue221] = recoveredValue228;
               int recoveredValue229 = (3 - recoveredValue164);
               return (int)(recoveredValue229);
               }
               case 2: {
               byte[] recoveredValue230 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2018_;
               byte recoveredValue231 = recoveredValue230[0];
               byte recoveredValue232 = this.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue231));
               int recoveredValue233 = (recoveredValue232 & 255);
               int recoveredValue234 = recoveredValue233;
               byte[] recoveredValue235 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2018_;
               byte recoveredValue236 = recoveredValue235[1];
               byte recoveredValue237 = this.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue236));
               int recoveredValue238 = (recoveredValue237 & 255);
               int recoveredValue239 = recoveredValue238;
               int recoveredValue240 = (recoveredValue234 << 2);
               int recoveredValue241 = (recoveredValue239 >> 4);
               int recoveredValue242 = (recoveredValue240 | recoveredValue241);
               byte recoveredValue243 = (byte)(recoveredValue242);
               arg0[arg1] = recoveredValue243;
               int recoveredValue244 = (3 - recoveredValue164);
               return (int)(recoveredValue244);
               }
               default: {
               int recoveredValue245 = (3 - recoveredValue164);
               return (int)(recoveredValue245);
               }
            }
         } else {
            int recoveredValue246 = recoveredValue164 + (1);
            byte[] recoveredValue247 = com.spire.presentation.packages.sprufia.spr_u2031_;
            ((com.spire.presentation.packages.sprnlia)(this)).spr_u2031_ = recoveredValue247;
            switch (recoveredValue246) {
               case 0: {
               com.spire.presentation.packages.sprnlia recoveredValue248 = (com.spire.presentation.packages.sprnlia)(this);
               looprecoveredValue249: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprnlia recoveredValue250 = (com.spire.presentation.packages.sprnlia)(recoveredValue248);
                     recoveredValue248 = recoveredValue250;
                     continue looprecoveredValue249;
                  } else {
                     byte[] recoveredValue251 = ((com.spire.presentation.packages.sprnlia)(recoveredValue248)).spr_u2018_;
                     byte recoveredValue252 = recoveredValue251[0];
                     byte recoveredValue253 = recoveredValue248.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue252));
                     int recoveredValue254 = (recoveredValue253 & 255);
                     int recoveredValue255 = recoveredValue254;
                     byte[] recoveredValue256 = ((com.spire.presentation.packages.sprnlia)(recoveredValue248)).spr_u2018_;
                     byte recoveredValue257 = recoveredValue256[1];
                     byte recoveredValue258 = recoveredValue248.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue257));
                     int recoveredValue259 = (recoveredValue258 & 255);
                     int recoveredValue260 = recoveredValue259;
                     byte[] recoveredValue261 = ((com.spire.presentation.packages.sprnlia)(recoveredValue248)).spr_u2018_;
                     byte recoveredValue262 = recoveredValue261[2];
                     byte recoveredValue263 = recoveredValue248.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue262));
                     int recoveredValue264 = (recoveredValue263 & 255);
                     int recoveredValue265 = recoveredValue264;
                     byte[] recoveredValue266 = ((com.spire.presentation.packages.sprnlia)(recoveredValue248)).spr_u2018_;
                     byte recoveredValue267 = recoveredValue266[3];
                     byte recoveredValue268 = recoveredValue248.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue267));
                     int recoveredValue269 = (recoveredValue268 & 255);
                     int recoveredValue270 = recoveredValue269;
                     int recoveredValue271 = (recoveredValue255 << 2);
                     int recoveredValue272 = arg1 + (1);
                     int recoveredValue273 = (recoveredValue260 >> 4);
                     int recoveredValue274 = (recoveredValue271 | recoveredValue273);
                     byte recoveredValue275 = (byte)(recoveredValue274);
                     arg0[arg1] = recoveredValue275;
                     int recoveredValue276 = (recoveredValue260 << 4);
                     int recoveredValue277 = recoveredValue272 + (1);
                     int recoveredValue278 = (recoveredValue265 >> 2);
                     int recoveredValue279 = (recoveredValue276 | recoveredValue278);
                     byte recoveredValue280 = (byte)(recoveredValue279);
                     arg0[recoveredValue272] = recoveredValue280;
                     int recoveredValue281 = (recoveredValue265 << 6);
                     int recoveredValue282 = (recoveredValue281 | recoveredValue270);
                     byte recoveredValue283 = (byte)(recoveredValue282);
                     arg0[recoveredValue277] = recoveredValue283;
                     int recoveredValue284 = (3 - recoveredValue246);
                     return (int)(recoveredValue284);
                  }
               }
               }
               case 1: {
               byte[] recoveredValue285 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2018_;
               byte recoveredValue286 = recoveredValue285[0];
               byte recoveredValue287 = this.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue286));
               int recoveredValue288 = (recoveredValue287 & 255);
               int recoveredValue289 = recoveredValue288;
               byte[] recoveredValue290 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2018_;
               byte recoveredValue291 = recoveredValue290[1];
               byte recoveredValue292 = this.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue291));
               int recoveredValue293 = (recoveredValue292 & 255);
               int recoveredValue294 = recoveredValue293;
               byte[] recoveredValue295 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2018_;
               byte recoveredValue296 = recoveredValue295[2];
               byte recoveredValue297 = this.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue296));
               int recoveredValue298 = (recoveredValue297 & 255);
               int recoveredValue299 = recoveredValue298;
               int recoveredValue300 = (recoveredValue289 << 2);
               int recoveredValue301 = arg1 + (1);
               int recoveredValue302 = (recoveredValue294 >> 4);
               int recoveredValue303 = (recoveredValue300 | recoveredValue302);
               byte recoveredValue304 = (byte)(recoveredValue303);
               arg0[arg1] = recoveredValue304;
               int recoveredValue305 = (recoveredValue294 << 4);
               int recoveredValue306 = (recoveredValue299 >> 2);
               int recoveredValue307 = (recoveredValue305 | recoveredValue306);
               byte recoveredValue308 = (byte)(recoveredValue307);
               arg0[recoveredValue301] = recoveredValue308;
               int recoveredValue309 = (3 - recoveredValue246);
               return (int)(recoveredValue309);
               }
               case 2: {
               byte[] recoveredValue310 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2018_;
               byte recoveredValue311 = recoveredValue310[0];
               byte recoveredValue312 = this.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue311));
               int recoveredValue313 = (recoveredValue312 & 255);
               int recoveredValue314 = recoveredValue313;
               byte[] recoveredValue315 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2018_;
               byte recoveredValue316 = recoveredValue315[1];
               byte recoveredValue317 = this.spr_u2504__u222E__uFEFF__u2014_((byte)(recoveredValue316));
               int recoveredValue318 = (recoveredValue317 & 255);
               int recoveredValue319 = recoveredValue318;
               int recoveredValue320 = (recoveredValue314 << 2);
               int recoveredValue321 = (recoveredValue319 >> 4);
               int recoveredValue322 = (recoveredValue320 | recoveredValue321);
               byte recoveredValue323 = (byte)(recoveredValue322);
               arg0[arg1] = recoveredValue323;
               int recoveredValue324 = (3 - recoveredValue246);
               return (int)(recoveredValue324);
               }
               default: {
               int recoveredValue325 = (3 - recoveredValue246);
               return (int)(recoveredValue325);
               }
            }
         }
      }
   }

   private byte spr_u2504__u222E__uFEFF__u2014_(byte arg0) {
      int recoveredValue0 = (arg0 & 255);
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2031_;
      int recoveredValue2 = recoveredValue1.length;
      if (!(recoveredValue0 < recoveredValue2)) {
         com.spire.presentation.packages.sprrpha recoveredValue7 = new com.spire.presentation.packages.sprrpha((java.lang.String)((com.spire.presentation.packages.sprzxda.spr_u250D__u215E_((java.lang.String)((com.spire.presentation.packages.sprhql.spr_u2156__u201C_((java.lang.String)(("LIsFiNa\u0007fOdUdDqBw\u0007lI%F%edT`\n3\u0013%TqUlIb\t")))))))));
         throw recoveredValue7;
      }
      byte[] recoveredValue8 = ((com.spire.presentation.packages.sprnlia)(this)).spr_u2031_;
      int recoveredValue9 = (arg0 & 255);
      byte recoveredValue10 = recoveredValue8[recoveredValue9];
      byte recoveredValue11 = recoveredValue10;
      if (!(recoveredValue10 != -1)) {
         com.spire.presentation.packages.sprrpha recoveredValue16 = new com.spire.presentation.packages.sprrpha((java.lang.String)((com.spire.presentation.packages.sprzxda.spr_u250D__u215E_((java.lang.String)((com.spire.presentation.packages.sprzvo.spr_u2156__u201C_((java.lang.String)(("\u000e[1T+\\#\u0015$]&G&V3P5\u0015.[gTgw&F\"\u0018q\u0001gF3G.[ \u001b")))))))));
         throw recoveredValue16;
      }
      return (byte)(recoveredValue11);
   }
}
