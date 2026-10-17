package com.spire.presentation.packages;

import java.util.Enumeration;

public class sprlle extends sprkra {
   private sprere spr_u2019_;
   private sprije spr_u00B6_;
   private sprrve spr_u201C_;
   private sprere spr_u2018_;
   private sprere spr_u2020_;
   private sprooe spr_u2026_;
   private sprxue spr_u203C_;
   private sprnte spr_u201D_;
   private sprije spr_u2031_;

   public static int spr_u3027__u21C6_/* $VF was: spr〧⇆ */(sprrve sprrve) {
      if (sprrve == null) {
         return 0;
      }

      byte b0 = 0;
      Enumeration enumeration = sprrve.spr_u233B__u2021_/* $VF was: spr⌻‡ */().spr_u2532__u222B_/* $VF was: spr┲∫ */();

      sprrve sprrvex;
      while (true) {
         if (enumeration.hasMoreElements()) {
            Object object;
            if (!((object = enumeration.nextElement()) instanceof spryte)) {
               continue;
            }

            spryte sprytex;
            if ((sprytex = (spryte)object).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 2) {
               b0 = 1;
               continue;
            }

            if (sprytex.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() != 3) {
               continue;
            }

            b0 = 3;
            sprrvex = sprrve;
            break;
         }

         sprrvex = sprrve;
         break;
      }

      if (sprrvex.spr_u2121__u201D_/* $VF was: spr℡” */() != null) {
         enumeration = sprrve.spr_u2121__u201D_/* $VF was: spr℡” */().spr_u2532__u222B_/* $VF was: spr┲∫ */();

         while (enumeration.hasMoreElements()) {
            Object object1;
            spryte spryte;
            if ((object1 = enumeration.nextElement()) instanceof spryte && (spryte = (spryte)object1).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 1) {
               b0 = 3;
               return 3;
            }
         }
      }

      return b0;
   }

   public sprrve spr_u2595__u21A0_/* $VF was: spr▕↠ */() {
      return this.spr_u201C_;
   }

   public static sprlle spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public sprxue spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u203C_;
   }

   public static sprlle spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprlle) {
         return (sprlle)object;
      } else if (object instanceof sprbne) {
         return new sprlle((sprbne)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("42\u000b=\u00115\u0019|<)\t4\u00182\t5\u001e=\t9\u0019\u0018\u001c(\u001cf]"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public sprere spr_u2023__u21A0_/* $VF was: spr‣↠ */() {
      return this.spr_u2018_;
   }

   public sprere spr_u253D__u21A0_/* $VF was: spr┽↠ */() {
      return this.spr_u2020_;
   }

   public sprije spr_u2500__u21A0_/* $VF was: spr─↠ */() {
      return this.spr_u00B6_;
   }

   /** @deprecated */
      public sprlle(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = 0;
      com.spire.presentation.packages.spra recoveredValue1 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprooe recoveredValue2 = (com.spire.presentation.packages.sprooe)((java.lang.Object)(recoveredValue1));
      this.spr_u2026_ = recoveredValue2;
      int recoveredValue3 = recoveredValue0 + (1);
      com.spire.presentation.packages.spra recoveredValue4 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue3));
      com.spire.presentation.packages.spra recoveredValue5 = recoveredValue4;
      int recoveredValue6 = recoveredValue3 + (1);
      boolean recoveredValue7 = ((java.lang.Object)(recoveredValue4) instanceof com.spire.presentation.packages.spryte);
      if ((recoveredValue7 ? 1 : 0) == 0) {
         int recoveredValue8 = recoveredValue6 + (1);
         com.spire.presentation.packages.sprere recoveredValue9 = com.spire.presentation.packages.sprere.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         this.spr_u2019_ = recoveredValue9;
         com.spire.presentation.packages.spra recoveredValue10 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue6));
         com.spire.presentation.packages.sprije recoveredValue11 = com.spire.presentation.packages.sprije.spr_u2531__u201C_((java.lang.Object)(recoveredValue10));
         this.spr_u00B6_ = recoveredValue11;
         com.spire.presentation.packages.spra recoveredValue12 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue8));
         com.spire.presentation.packages.spra recoveredValue13 = recoveredValue12;
         int recoveredValue14 = recoveredValue8 + (1);
         boolean recoveredValue15 = ((java.lang.Object)(recoveredValue12) instanceof com.spire.presentation.packages.spryte);
         if ((recoveredValue15 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprnte recoveredValue16 = com.spire.presentation.packages.sprnte.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
            this.spr_u201D_ = recoveredValue16;
            com.spire.presentation.packages.spra recoveredValue17 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue14));
            com.spire.presentation.packages.spra recoveredValue18 = recoveredValue17;
            int recoveredValue19 = recoveredValue14 + (1);
            boolean recoveredValue20 = ((java.lang.Object)(recoveredValue17) instanceof com.spire.presentation.packages.spryte);
            if ((recoveredValue20 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprxue recoveredValue21 = com.spire.presentation.packages.sprxue.spr_u2531__u201C_((java.lang.Object)(recoveredValue18));
               this.spr_u203C_ = recoveredValue21;
               int recoveredValue22 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
               if (recoveredValue22 <= recoveredValue19) {
                  return;
               } else {
                  com.spire.presentation.packages.spra recoveredValue23 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue19));
                  com.spire.presentation.packages.spryte recoveredValue24 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue23));
                  com.spire.presentation.packages.sprere recoveredValue25 = com.spire.presentation.packages.sprere.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue24), (boolean)(((0 & 1) != 0)));
                  this.spr_u2018_ = recoveredValue25;
                  return;
               }
            } else {
               com.spire.presentation.packages.spryte recoveredValue26 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue18));
               com.spire.presentation.packages.sprere recoveredValue27 = com.spire.presentation.packages.sprere.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue26), (boolean)(((0 & 1) != 0)));
               this.spr_u2020_ = recoveredValue27;
               com.spire.presentation.packages.spra recoveredValue28 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue19));
               com.spire.presentation.packages.spra recoveredValue29 = recoveredValue28;
               int recoveredValue30 = recoveredValue19 + (1);
               com.spire.presentation.packages.sprxue recoveredValue31 = com.spire.presentation.packages.sprxue.spr_u2531__u201C_((java.lang.Object)(recoveredValue29));
               this.spr_u203C_ = recoveredValue31;
               int recoveredValue32 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
               if (recoveredValue32 <= recoveredValue30) {
                  return;
               } else {
                  com.spire.presentation.packages.spra recoveredValue33 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue30));
                  com.spire.presentation.packages.spryte recoveredValue34 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue33));
                  com.spire.presentation.packages.sprere recoveredValue35 = com.spire.presentation.packages.sprere.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue34), (boolean)(((0 & 1) != 0)));
                  this.spr_u2018_ = recoveredValue35;
                  return;
               }
            }
         } else {
            com.spire.presentation.packages.spryte recoveredValue36 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue13));
            com.spire.presentation.packages.sprije recoveredValue37 = com.spire.presentation.packages.sprije.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue36), (boolean)(((0 & 1) != 0)));
            this.spr_u2031_ = recoveredValue37;
            com.spire.presentation.packages.spra recoveredValue38 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue14));
            com.spire.presentation.packages.spra recoveredValue39 = recoveredValue38;
            int recoveredValue40 = recoveredValue14 + (1);
            com.spire.presentation.packages.sprnte recoveredValue41 = com.spire.presentation.packages.sprnte.spr_u2531__u201C_((java.lang.Object)(recoveredValue39));
            this.spr_u201D_ = recoveredValue41;
            com.spire.presentation.packages.spra recoveredValue42 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue40));
            com.spire.presentation.packages.spra recoveredValue43 = recoveredValue42;
            int recoveredValue44 = recoveredValue40 + (1);
            boolean recoveredValue45 = ((java.lang.Object)(recoveredValue42) instanceof com.spire.presentation.packages.spryte);
            if ((recoveredValue45 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprxue recoveredValue46 = com.spire.presentation.packages.sprxue.spr_u2531__u201C_((java.lang.Object)(recoveredValue43));
               this.spr_u203C_ = recoveredValue46;
               int recoveredValue47 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
               if (recoveredValue47 <= recoveredValue44) {
                  return;
               } else {
                  com.spire.presentation.packages.spra recoveredValue48 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue44));
                  com.spire.presentation.packages.spryte recoveredValue49 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue48));
                  com.spire.presentation.packages.sprere recoveredValue50 = com.spire.presentation.packages.sprere.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue49), (boolean)(((0 & 1) != 0)));
                  this.spr_u2018_ = recoveredValue50;
                  return;
               }
            } else {
               com.spire.presentation.packages.spryte recoveredValue51 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue43));
               com.spire.presentation.packages.sprere recoveredValue52 = com.spire.presentation.packages.sprere.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue51), (boolean)(((0 & 1) != 0)));
               this.spr_u2020_ = recoveredValue52;
               com.spire.presentation.packages.spra recoveredValue53 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue44));
               com.spire.presentation.packages.spra recoveredValue54 = recoveredValue53;
               int recoveredValue55 = recoveredValue44 + (1);
               com.spire.presentation.packages.sprxue recoveredValue56 = com.spire.presentation.packages.sprxue.spr_u2531__u201C_((java.lang.Object)(recoveredValue54));
               this.spr_u203C_ = recoveredValue56;
               int recoveredValue57 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
               if (recoveredValue57 <= recoveredValue55) {
                  return;
               } else {
                  com.spire.presentation.packages.spra recoveredValue58 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue55));
                  com.spire.presentation.packages.spryte recoveredValue59 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue58));
                  com.spire.presentation.packages.sprere recoveredValue60 = com.spire.presentation.packages.sprere.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue59), (boolean)(((0 & 1) != 0)));
                  this.spr_u2018_ = recoveredValue60;
                  return;
               }
            }
         }
      } else {
         com.spire.presentation.packages.spryte recoveredValue61 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue5));
         com.spire.presentation.packages.sprrve recoveredValue62 = com.spire.presentation.packages.sprrve.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue61), (boolean)(((0 & 1) != 0)));
         this.spr_u201C_ = recoveredValue62;
         com.spire.presentation.packages.spra recoveredValue63 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue6));
         com.spire.presentation.packages.spra recoveredValue64 = recoveredValue63;
         int recoveredValue65 = recoveredValue6 + (1);
         int recoveredValue66 = recoveredValue65 + (1);
         com.spire.presentation.packages.sprere recoveredValue67 = com.spire.presentation.packages.sprere.spr_u2531__u201C_((java.lang.Object)(recoveredValue64));
         this.spr_u2019_ = recoveredValue67;
         com.spire.presentation.packages.spra recoveredValue68 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue65));
         com.spire.presentation.packages.sprije recoveredValue69 = com.spire.presentation.packages.sprije.spr_u2531__u201C_((java.lang.Object)(recoveredValue68));
         this.spr_u00B6_ = recoveredValue69;
         com.spire.presentation.packages.spra recoveredValue70 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue66));
         com.spire.presentation.packages.spra recoveredValue71 = recoveredValue70;
         int recoveredValue72 = recoveredValue66 + (1);
         boolean recoveredValue73 = ((java.lang.Object)(recoveredValue70) instanceof com.spire.presentation.packages.spryte);
         if ((recoveredValue73 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprnte recoveredValue74 = com.spire.presentation.packages.sprnte.spr_u2531__u201C_((java.lang.Object)(recoveredValue71));
            this.spr_u201D_ = recoveredValue74;
            com.spire.presentation.packages.spra recoveredValue75 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue72));
            com.spire.presentation.packages.spra recoveredValue76 = recoveredValue75;
            int recoveredValue77 = recoveredValue72 + (1);
            boolean recoveredValue78 = ((java.lang.Object)(recoveredValue75) instanceof com.spire.presentation.packages.spryte);
            if ((recoveredValue78 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprxue recoveredValue79 = com.spire.presentation.packages.sprxue.spr_u2531__u201C_((java.lang.Object)(recoveredValue76));
               this.spr_u203C_ = recoveredValue79;
               int recoveredValue80 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
               if (recoveredValue80 <= recoveredValue77) {
                  return;
               } else {
                  com.spire.presentation.packages.spra recoveredValue81 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue77));
                  com.spire.presentation.packages.spryte recoveredValue82 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue81));
                  com.spire.presentation.packages.sprere recoveredValue83 = com.spire.presentation.packages.sprere.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue82), (boolean)(((0 & 1) != 0)));
                  this.spr_u2018_ = recoveredValue83;
                  return;
               }
            } else {
               com.spire.presentation.packages.spryte recoveredValue84 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue76));
               com.spire.presentation.packages.sprere recoveredValue85 = com.spire.presentation.packages.sprere.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue84), (boolean)(((0 & 1) != 0)));
               this.spr_u2020_ = recoveredValue85;
               com.spire.presentation.packages.spra recoveredValue86 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue77));
               com.spire.presentation.packages.spra recoveredValue87 = recoveredValue86;
               int recoveredValue88 = recoveredValue77 + (1);
               com.spire.presentation.packages.sprxue recoveredValue89 = com.spire.presentation.packages.sprxue.spr_u2531__u201C_((java.lang.Object)(recoveredValue87));
               this.spr_u203C_ = recoveredValue89;
               int recoveredValue90 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
               if (recoveredValue90 <= recoveredValue88) {
                  return;
               } else {
                  com.spire.presentation.packages.spra recoveredValue91 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue88));
                  com.spire.presentation.packages.spryte recoveredValue92 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue91));
                  com.spire.presentation.packages.sprere recoveredValue93 = com.spire.presentation.packages.sprere.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue92), (boolean)(((0 & 1) != 0)));
                  this.spr_u2018_ = recoveredValue93;
                  return;
               }
            }
         } else {
            com.spire.presentation.packages.spryte recoveredValue94 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue71));
            com.spire.presentation.packages.sprije recoveredValue95 = com.spire.presentation.packages.sprije.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue94), (boolean)(((0 & 1) != 0)));
            this.spr_u2031_ = recoveredValue95;
            com.spire.presentation.packages.spra recoveredValue96 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue72));
            com.spire.presentation.packages.spra recoveredValue97 = recoveredValue96;
            int recoveredValue98 = recoveredValue72 + (1);
            com.spire.presentation.packages.sprnte recoveredValue99 = com.spire.presentation.packages.sprnte.spr_u2531__u201C_((java.lang.Object)(recoveredValue97));
            this.spr_u201D_ = recoveredValue99;
            com.spire.presentation.packages.spra recoveredValue100 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue98));
            com.spire.presentation.packages.spra recoveredValue101 = recoveredValue100;
            int recoveredValue102 = recoveredValue98 + (1);
            boolean recoveredValue103 = ((java.lang.Object)(recoveredValue100) instanceof com.spire.presentation.packages.spryte);
            if ((recoveredValue103 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprxue recoveredValue104 = com.spire.presentation.packages.sprxue.spr_u2531__u201C_((java.lang.Object)(recoveredValue101));
               this.spr_u203C_ = recoveredValue104;
               int recoveredValue105 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
               if (recoveredValue105 <= recoveredValue102) {
                  return;
               } else {
                  com.spire.presentation.packages.spra recoveredValue106 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue102));
                  com.spire.presentation.packages.spryte recoveredValue107 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue106));
                  com.spire.presentation.packages.sprere recoveredValue108 = com.spire.presentation.packages.sprere.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue107), (boolean)(((0 & 1) != 0)));
                  this.spr_u2018_ = recoveredValue108;
                  return;
               }
            } else {
               com.spire.presentation.packages.spryte recoveredValue109 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue101));
               com.spire.presentation.packages.sprere recoveredValue110 = com.spire.presentation.packages.sprere.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue109), (boolean)(((0 & 1) != 0)));
               this.spr_u2020_ = recoveredValue110;
               com.spire.presentation.packages.spra recoveredValue111 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue102));
               com.spire.presentation.packages.spra recoveredValue112 = recoveredValue111;
               int recoveredValue113 = recoveredValue102 + (1);
               com.spire.presentation.packages.sprxue recoveredValue114 = com.spire.presentation.packages.sprxue.spr_u2531__u201C_((java.lang.Object)(recoveredValue112));
               this.spr_u203C_ = recoveredValue114;
               int recoveredValue115 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
               if (recoveredValue115 <= recoveredValue113) {
                  return;
               } else {
                  com.spire.presentation.packages.spra recoveredValue116 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue113));
                  com.spire.presentation.packages.spryte recoveredValue117 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue116));
                  com.spire.presentation.packages.sprere recoveredValue118 = com.spire.presentation.packages.sprere.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue117), (boolean)(((0 & 1) != 0)));
                  this.spr_u2018_ = recoveredValue118;
                  return;
               }
            }
         }
      }
   }


   public sprije spr_u2555__u2013_/* $VF was: spr╕– */() {
      return this.spr_u2031_;
   }

   public sprere spr_u06E9__u21A0_/* $VF was: spr۩↠ */() {
      return this.spr_u2019_;
   }

      public sprlle(com.spire.presentation.packages.sprrve arg0, com.spire.presentation.packages.sprere arg1, com.spire.presentation.packages.sprije arg2, com.spire.presentation.packages.sprije arg3, com.spire.presentation.packages.sprnte arg4, com.spire.presentation.packages.sprere arg5, com.spire.presentation.packages.sprxue arg6, com.spire.presentation.packages.sprere arg7) {
      super();
      if (arg3 != null) {
         if (arg3 == null) {
            java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprpnn.spr_u2156__u201C_((java.lang.String)(("a|bpvaDybzw|q}h5d{a5d`q}Daqgv5h`va%w`5vpq5qzbpq}`g"))))));
            throw recoveredValue3;
         } else {
            if (!(arg5 != null)) {
               java.lang.IllegalArgumentException recoveredValue7 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprpnn.spr_u2156__u201C_((java.lang.String)(("a|bpvaDybzw|q}h5d{a5d`q}Daqgv5h`va%w`5vpq5qzbpq}`g"))))));
               throw recoveredValue7;
            }
            com.spire.presentation.packages.sprooe recoveredValue11 = new com.spire.presentation.packages.sprooe((long)(((long)((com.spire.presentation.packages.sprlle.spr_u3027__u21C6_((com.spire.presentation.packages.sprrve)(arg0)))))));
            this.spr_u2026_ = recoveredValue11;
            this.spr_u201C_ = arg0;
            this.spr_u00B6_ = arg2;
            this.spr_u2031_ = arg3;
            this.spr_u2019_ = arg1;
            this.spr_u201D_ = arg4;
            this.spr_u2020_ = arg5;
            this.spr_u203C_ = arg6;
            this.spr_u2018_ = arg7;
            return;
         }
      } else {
         if (arg5 == null) {
            com.spire.presentation.packages.sprooe recoveredValue15 = new com.spire.presentation.packages.sprooe((long)(((long)((com.spire.presentation.packages.sprlle.spr_u3027__u21C6_((com.spire.presentation.packages.sprrve)(arg0)))))));
            this.spr_u2026_ = recoveredValue15;
            this.spr_u201C_ = arg0;
            this.spr_u00B6_ = arg2;
            this.spr_u2031_ = arg3;
            this.spr_u2019_ = arg1;
            this.spr_u201D_ = arg4;
            this.spr_u2020_ = arg5;
            this.spr_u203C_ = arg6;
            this.spr_u2018_ = arg7;
            return;
         } else {
            if (arg3 == null) {
               java.lang.IllegalArgumentException recoveredValue19 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprpnn.spr_u2156__u201C_((java.lang.String)(("a|bpvaDybzw|q}h5d{a5d`q}Daqgv5h`va%w`5vpq5qzbpq}`g"))))));
               throw recoveredValue19;
            } else {
               if (!(arg5 != null)) {
                  java.lang.IllegalArgumentException recoveredValue23 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprpnn.spr_u2156__u201C_((java.lang.String)(("a|bpvaDybzw|q}h5d{a5d`q}Daqgv5h`va%w`5vpq5qzbpq}`g"))))));
                  throw recoveredValue23;
               }
               com.spire.presentation.packages.sprooe recoveredValue27 = new com.spire.presentation.packages.sprooe((long)(((long)((com.spire.presentation.packages.sprlle.spr_u3027__u21C6_((com.spire.presentation.packages.sprrve)(arg0)))))));
               this.spr_u2026_ = recoveredValue27;
               this.spr_u201C_ = arg0;
               this.spr_u00B6_ = arg2;
               this.spr_u2031_ = arg3;
               this.spr_u2019_ = arg1;
               this.spr_u201D_ = arg4;
               this.spr_u2020_ = arg5;
               this.spr_u203C_ = arg6;
               this.spr_u2018_ = arg7;
               return;
            }
         }
      }
   }


   public sprooe spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2026_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre;
      (sprlre = new sprlre()).spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2026_);
      if (this.spr_u201C_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 0, this.spr_u201C_));
      }

      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2019_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u00B6_);
      if (this.spr_u2031_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 1, this.spr_u2031_));
      }

      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      if (this.spr_u2020_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 2, this.spr_u2020_));
      }

      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      if (this.spr_u2018_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 3, this.spr_u2018_));
      }

      return new sprjve(sprlre);
   }

   public sprnte spr_u257E__u21C6_/* $VF was: spr╾⇆ */() {
      return this.spr_u201D_;
   }
}
