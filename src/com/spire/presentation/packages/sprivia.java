package com.spire.presentation.packages;


import com.spire.presentation.packages.spraaea;
import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprbqa;
import com.spire.presentation.packages.sprcqq;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfoia;
import com.spire.presentation.packages.sprgyia;
import com.spire.presentation.packages.sprhria;
import com.spire.presentation.packages.sprkqia;
import com.spire.presentation.packages.sprkua;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprljda;
import com.spire.presentation.packages.sprmja;
import com.spire.presentation.packages.sprofia;
import com.spire.presentation.packages.sprowia;
import com.spire.presentation.packages.sprpoia;
import com.spire.presentation.packages.sprpria;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprriia;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprwpia;
import com.spire.presentation.packages.sprykia;
import com.spire.presentation.packages.sprzwq;
public class sprivia extends sprgyia {
   private sprkqia spr_u2026_;
   private boolean spr_u203C_;
   private boolean spr_u201D_;
   private sprpria spr_u2031_;

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      if (!this.spr_u203C_) {
         this.spr_u203C_ = true;
         super.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }
   }

   @Override
   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(@sprbqa @sprkua byte[] abyte, int i, int j) {
      return this.spr_u2590__u2502_/* $VF was: spr▐│ */(this.spr_u2582__u2502_/* $VF was: spr▂│ */(abyte, i, j, null, null));
   }

   public sprkqia spr_u25A9__u215B_/* $VF was: spr▩⅛ */() {
      return this.spr_u2026_;
   }

   @Override
   public sprmja spr_u2582__u2502_/* $VF was: spr▂│ */(byte[] abyte, int i, int j, sprljda sprljda, Object object) {
      if (this.spr_u203C_) {
         throw new sprofia(sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(this).toString());
      }

      if (abyte == null) {
         throw new sprkyja(sprzwq.spr_u2156__u201C_/* $VF was: spr⅖“ */("=v9e:q"));
      }

      int k = sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte).spr_u2031__u2013_/* $VF was: spr‱– */();
      if (i < 0 || i > k) {
         throw new sprawja(spraaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006 \u000f5\f2I#\u0011%\f#\r5I2\u0001#I5\u0000<\ff\u0006 I$\u001c \u000f#\u001b"));
      }

      if (j >= 0 && i <= k - j) {
         sprowia sprowia = new sprowia();
         sprowia.spr_u2020_ = sprljda;
         sprowia.spr_u00A9_ = object;
         if (this.spr_u201D_) {
            sprowia.spr_u21A0__u222B_/* $VF was: spr↠∫ */();
            return sprowia;
         } else {
            int l = this.spr_u2026_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, j);
            i += l;
            if ((j = j - l) == 0) {
               sprowia.spr_u00B6_ = l;
               sprowia.spr_u21A0__u222B_/* $VF was: spr↠∫ */();
               return sprowia;
            } else if (!this.spr_u2026_.spr_u233A__u2326__uFEFF__u2014_/* $VF was: spr⌺⌦﻿— */()) {
               this.spr_u201D_ = l == 0;
               sprowia.spr_u00B6_ = l;
               sprowia.spr_u21A0__u222B_/* $VF was: spr↠∫ */();
               return sprowia;
            } else {
               byte[] abyte1 = new byte[8192];
               boolean flag = true;
               sprowia.spr_u2019_ = abyte1;
               sprowia.spr_u201D_ = 0;
               sprowia.spr_u00B6_ = 8192;
               sprfoia sprfoia = new sprfoia(abyte, i, j, sprowia);
               sprfoia.spr_u2031_ += l;
               super.spr_u2582__u2502_/* $VF was: spr▂│ */(sprowia.spr_u2019_, sprowia.spr_u201D_, sprowia.spr_u00B6_, new sprwpia(this), sprfoia);
               return sprowia;
            }
         }
      } else {
         throw new sprawja(sprzwq.spr_u2156__u201C_/* $VF was: spr⅖“ */("0e9p:wtp6y:#:{<f:g,#+k:#,j%f\u007fl9#=v9e:q"));
      }
   }

   public sprivia(sprpria sprpria, spreen spreen, byte[] abyte, int i, int j) {
      super(spreen, abyte, i, j);
      this.spr_u2031_ = sprpria;
      sprykia sprykia = (sprykia)sprpria.spr_u2030__uFE3B_/* $VF was: spr‰︻ */().spr_u2540__u201D_/* $VF was: spr╀” */();
      this.spr_u2026_ = new sprkqia(sprykia);
   }

   public void spr_u2511__u2326__uFEFF__u2014_/* $VF was: spr┑⌦﻿— */(sprkqia sprkqia) {
      this.spr_u2026_ = sprkqia;
   }

   @Override
   public int spr_u2590__u2502_/* $VF was: spr▐│ */(sprmja sprmja) {
      if (this.spr_u203C_) {
         throw new sprofia(sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(this).toString());
      }

      sprowia sprowia = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprmja, sprowia.class);
      if (sprmja == null) {
         throw new sprquha(
            spraaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u00070\b*\u0000\"I\u000f(5\u0010(\n\u0014\f5\u001c*\u001d"), sprzwq.spr_u2156__u201C_/* $VF was: spr⅖“ */(">q:p")
         );
      }

      if (!sprmja.spr_u253D__u2018_/* $VF was: spr┽‘ */()) {
         sprmja.spr_u254B__u2019_/* $VF was: spr╋’ */().spr_u2446__u21C7__uFEFF__u2014_/* $VF was: spr⑆⇇﻿— */();
      }

      if (sprowia.spr_u2026_ != null) {
         String[] astring = new String[2];
         boolean flag = true;
         astring[0] = spraaea.spr_u2156__u201C_/* $VF was: spr⅖“ */(" i&f\u00066\f4\b2\u0000)\u0007f\b$\u00064\u001d#\r|I");
         astring[1] = sprowia.spr_u2026_.getMessage();
         throw new sprhria(400, sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
      } else {
         return sprowia.spr_u00B6_;
      }
   }

   public static void spr_u222C__u2326__uFEFF__u2014_(com.spire.presentation.packages.sprivia arg0, com.spire.presentation.packages.sprmja arg1) {
      arg0.spr_u2521__u2327__uFEFF__u2014_((com.spire.presentation.packages.sprmja)(arg1));
      return;
   }

   private void spr_u2521__u2327__uFEFF__u2014_(com.spire.presentation.packages.sprmja arg0) {
      java.lang.Object recoveredValue0 = ((com.spire.presentation.packages.sprmja)(arg0)).spr_u233C__u2019_();
      com.spire.presentation.packages.sprfoia recoveredValue1 = (com.spire.presentation.packages.sprfoia)((java.lang.Object)(recoveredValue0));
      com.spire.presentation.packages.sprfoia recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprowia recoveredValue3 = ((com.spire.presentation.packages.sprfoia)(recoveredValue1)).spr_u2026_;
      com.spire.presentation.packages.sprowia recoveredValue4 = recoveredValue3;
      try {
         int recoveredValue5 = super.spr_u2590__u2502_((com.spire.presentation.packages.sprmja)(arg0));
         int recoveredValue6 = recoveredValue5;
         com.spire.presentation.packages.sprkqia recoveredValue7 = ((com.spire.presentation.packages.sprivia)(this)).spr_u2026_;
         byte[] recoveredValue8 = ((com.spire.presentation.packages.sprowia)(recoveredValue4)).spr_u2019_;
         int recoveredValue9 = ((com.spire.presentation.packages.sprowia)(recoveredValue4)).spr_u201D_;
         ((com.spire.presentation.packages.sprkqia)(recoveredValue7)).spr_u215F__u00A9_((byte[])(recoveredValue8), (int)(recoveredValue9), (int)(recoveredValue6));
         com.spire.presentation.packages.sprkqia recoveredValue10 = ((com.spire.presentation.packages.sprivia)(this)).spr_u2026_;
         byte[] recoveredValue11 = ((com.spire.presentation.packages.sprfoia)(recoveredValue2)).spr_u2020_;
         int recoveredValue12 = ((com.spire.presentation.packages.sprfoia)(recoveredValue2)).spr_u201D_;
         int recoveredValue13 = ((com.spire.presentation.packages.sprfoia)(recoveredValue2)).spr_u203C_;
         int recoveredValue14 = ((com.spire.presentation.packages.sprkqia)(recoveredValue10)).spr_u2586__u00AC_((byte[])(recoveredValue11), (int)(recoveredValue12), (int)(recoveredValue13));
         int recoveredValue15 = recoveredValue14;
         int recoveredValue16 = ((com.spire.presentation.packages.sprfoia)(recoveredValue2)).spr_u201D_;
         int recoveredValue17 = (recoveredValue16 + recoveredValue15);
         ((com.spire.presentation.packages.sprfoia)(recoveredValue2)).spr_u201D_ = recoveredValue17;
         int recoveredValue18 = ((com.spire.presentation.packages.sprfoia)(recoveredValue2)).spr_u203C_;
         int recoveredValue19 = (recoveredValue18 - recoveredValue15);
         ((com.spire.presentation.packages.sprfoia)(recoveredValue2)).spr_u203C_ = recoveredValue19;
         int recoveredValue20 = ((com.spire.presentation.packages.sprfoia)(recoveredValue2)).spr_u203C_;
         if (recoveredValue20 == 0) {
            com.spire.presentation.packages.sprkqia recoveredValue21 = ((com.spire.presentation.packages.sprivia)(this)).spr_u2026_;
            boolean recoveredValue22 = ((com.spire.presentation.packages.sprkqia)(recoveredValue21)).spr_u233A__u2326__uFEFF__u2014_();
            if ((recoveredValue22 ? 1 : 0) != 0) {
               ((com.spire.presentation.packages.sprivia)(this)).spr_u201D_ = ((0 & 1) != 0);
               int recoveredValue23 = ((com.spire.presentation.packages.sprfoia)(recoveredValue2)).spr_u2031_;
               int recoveredValue24 = ((com.spire.presentation.packages.sprfoia)(recoveredValue2)).spr_u203C_;
               int recoveredValue25 = (recoveredValue23 - recoveredValue24);
               ((com.spire.presentation.packages.sprowia)(recoveredValue4)).spr_u00B6_ = recoveredValue25;
               ((com.spire.presentation.packages.sprowia)(recoveredValue4)).spr_u21A0__u222B_();
               return;
            } else {
               if (recoveredValue15 != 0) {
                  ((com.spire.presentation.packages.sprivia)(this)).spr_u201D_ = ((0 & 1) != 0);
                  int recoveredValue26 = ((com.spire.presentation.packages.sprfoia)(recoveredValue2)).spr_u2031_;
                  int recoveredValue27 = ((com.spire.presentation.packages.sprfoia)(recoveredValue2)).spr_u203C_;
                  int recoveredValue28 = (recoveredValue26 - recoveredValue27);
                  ((com.spire.presentation.packages.sprowia)(recoveredValue4)).spr_u00B6_ = recoveredValue28;
                  ((com.spire.presentation.packages.sprowia)(recoveredValue4)).spr_u21A0__u222B_();
                  return;
               } else {
                  ((com.spire.presentation.packages.sprivia)(this)).spr_u201D_ = ((1 & 1) != 0);
                  int recoveredValue29 = ((com.spire.presentation.packages.sprfoia)(recoveredValue2)).spr_u2031_;
                  int recoveredValue30 = ((com.spire.presentation.packages.sprfoia)(recoveredValue2)).spr_u203C_;
                  int recoveredValue31 = (recoveredValue29 - recoveredValue30);
                  ((com.spire.presentation.packages.sprowia)(recoveredValue4)).spr_u00B6_ = recoveredValue31;
                  ((com.spire.presentation.packages.sprowia)(recoveredValue4)).spr_u21A0__u222B_();
                  return;
               }
            }
         } else {
            com.spire.presentation.packages.sprkqia recoveredValue32 = ((com.spire.presentation.packages.sprivia)(this)).spr_u2026_;
            boolean recoveredValue33 = ((com.spire.presentation.packages.sprkqia)(recoveredValue32)).spr_u233A__u2326__uFEFF__u2014_();
            if ((recoveredValue33 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprkqia recoveredValue34 = ((com.spire.presentation.packages.sprivia)(this)).spr_u2026_;
               boolean recoveredValue35 = ((com.spire.presentation.packages.sprkqia)(recoveredValue34)).spr_u233A__u2326__uFEFF__u2014_();
               if ((recoveredValue35 ? 1 : 0) != 0) {
                  ((com.spire.presentation.packages.sprivia)(this)).spr_u201D_ = ((0 & 1) != 0);
                  int recoveredValue36 = ((com.spire.presentation.packages.sprfoia)(recoveredValue2)).spr_u2031_;
                  int recoveredValue37 = ((com.spire.presentation.packages.sprfoia)(recoveredValue2)).spr_u203C_;
                  int recoveredValue38 = (recoveredValue36 - recoveredValue37);
                  ((com.spire.presentation.packages.sprowia)(recoveredValue4)).spr_u00B6_ = recoveredValue38;
                  ((com.spire.presentation.packages.sprowia)(recoveredValue4)).spr_u21A0__u222B_();
                  return;
               } else {
                  if (recoveredValue15 != 0) {
                     ((com.spire.presentation.packages.sprivia)(this)).spr_u201D_ = ((0 & 1) != 0);
                     int recoveredValue39 = ((com.spire.presentation.packages.sprfoia)(recoveredValue2)).spr_u2031_;
                     int recoveredValue40 = ((com.spire.presentation.packages.sprfoia)(recoveredValue2)).spr_u203C_;
                     int recoveredValue41 = (recoveredValue39 - recoveredValue40);
                     ((com.spire.presentation.packages.sprowia)(recoveredValue4)).spr_u00B6_ = recoveredValue41;
                     ((com.spire.presentation.packages.sprowia)(recoveredValue4)).spr_u21A0__u222B_();
                     return;
                  } else {
                     ((com.spire.presentation.packages.sprivia)(this)).spr_u201D_ = ((1 & 1) != 0);
                     int recoveredValue42 = ((com.spire.presentation.packages.sprfoia)(recoveredValue2)).spr_u2031_;
                     int recoveredValue43 = ((com.spire.presentation.packages.sprfoia)(recoveredValue2)).spr_u203C_;
                     int recoveredValue44 = (recoveredValue42 - recoveredValue43);
                     ((com.spire.presentation.packages.sprowia)(recoveredValue4)).spr_u00B6_ = recoveredValue44;
                     ((com.spire.presentation.packages.sprowia)(recoveredValue4)).spr_u21A0__u222B_();
                     return;
                  }
               }
            } else {
               if (!(recoveredValue15 != 0)) {
                  com.spire.presentation.packages.sprkqia recoveredValue45 = ((com.spire.presentation.packages.sprivia)(this)).spr_u2026_;
                  boolean recoveredValue46 = ((com.spire.presentation.packages.sprkqia)(recoveredValue45)).spr_u233A__u2326__uFEFF__u2014_();
                  if ((recoveredValue46 ? 1 : 0) != 0) {
                     ((com.spire.presentation.packages.sprivia)(this)).spr_u201D_ = ((0 & 1) != 0);
                     int recoveredValue47 = ((com.spire.presentation.packages.sprfoia)(recoveredValue2)).spr_u2031_;
                     int recoveredValue48 = ((com.spire.presentation.packages.sprfoia)(recoveredValue2)).spr_u203C_;
                     int recoveredValue49 = (recoveredValue47 - recoveredValue48);
                     ((com.spire.presentation.packages.sprowia)(recoveredValue4)).spr_u00B6_ = recoveredValue49;
                     ((com.spire.presentation.packages.sprowia)(recoveredValue4)).spr_u21A0__u222B_();
                     return;
                  } else {
                     if (recoveredValue15 != 0) {
                        ((com.spire.presentation.packages.sprivia)(this)).spr_u201D_ = ((0 & 1) != 0);
                        int recoveredValue50 = ((com.spire.presentation.packages.sprfoia)(recoveredValue2)).spr_u2031_;
                        int recoveredValue51 = ((com.spire.presentation.packages.sprfoia)(recoveredValue2)).spr_u203C_;
                        int recoveredValue52 = (recoveredValue50 - recoveredValue51);
                        ((com.spire.presentation.packages.sprowia)(recoveredValue4)).spr_u00B6_ = recoveredValue52;
                        ((com.spire.presentation.packages.sprowia)(recoveredValue4)).spr_u21A0__u222B_();
                        return;
                     } else {
                        ((com.spire.presentation.packages.sprivia)(this)).spr_u201D_ = ((1 & 1) != 0);
                        int recoveredValue53 = ((com.spire.presentation.packages.sprfoia)(recoveredValue2)).spr_u2031_;
                        int recoveredValue54 = ((com.spire.presentation.packages.sprfoia)(recoveredValue2)).spr_u203C_;
                        int recoveredValue55 = (recoveredValue53 - recoveredValue54);
                        ((com.spire.presentation.packages.sprowia)(recoveredValue4)).spr_u00B6_ = recoveredValue55;
                        ((com.spire.presentation.packages.sprowia)(recoveredValue4)).spr_u21A0__u222B_();
                        return;
                     }
                  }
               }
               ((com.spire.presentation.packages.sprowia)(recoveredValue4)).spr_u201D_ = 0;
               com.spire.presentation.packages.sprkqia recoveredValue56 = ((com.spire.presentation.packages.sprivia)(this)).spr_u2026_;
               int recoveredValue57 = ((com.spire.presentation.packages.sprkqia)(recoveredValue56)).spr_u2339__u2326__uFEFF__u2014_();
               int recoveredValue58 = (recoveredValue57 + 6);
               int recoveredValue59 = com.spire.presentation.packages.sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(8192), (int)(recoveredValue58));
               ((com.spire.presentation.packages.sprowia)(recoveredValue4)).spr_u00B6_ = recoveredValue59;
               byte[] recoveredValue60 = ((com.spire.presentation.packages.sprowia)(recoveredValue4)).spr_u2019_;
               int recoveredValue61 = ((com.spire.presentation.packages.sprowia)(recoveredValue4)).spr_u201D_;
               int recoveredValue62 = ((com.spire.presentation.packages.sprowia)(recoveredValue4)).spr_u00B6_;
               com.spire.presentation.packages.sprpoia recoveredValue64 = new com.spire.presentation.packages.sprpoia((com.spire.presentation.packages.sprivia)(this));
               com.spire.presentation.packages.sprmja recoveredValue65 = super.spr_u2582__u2502_((byte[])(recoveredValue60), (int)(recoveredValue61), (int)(recoveredValue62), (com.spire.presentation.packages.sprljda)(recoveredValue64), (java.lang.Object)(recoveredValue2));
               return;
            }
         }
      } catch (com.spire.presentation.packages.sprcqq recoveredValue66) {
         com.spire.presentation.packages.sprpria recoveredValue67 = ((com.spire.presentation.packages.sprivia)(this)).spr_u2031_;
         com.spire.presentation.packages.sprrnia recoveredValue68 = ((com.spire.presentation.packages.sprpria)(recoveredValue67)).spr_u2159__u2536_();
         java.lang.String recoveredValue69 = ((com.spire.presentation.packages.sprcqq)(recoveredValue66)).getMessage();
         ((com.spire.presentation.packages.sprrnia)(recoveredValue68)).spr_u215A__u2327__uFEFF__u2014_((java.lang.String)(recoveredValue69), (int)(400));
         ((com.spire.presentation.packages.sprowia)(recoveredValue4)).spr_u2509__u2328__uFEFF__u2014_((com.spire.presentation.packages.sprcqq)(recoveredValue66));
         return;
      }
   }
}
