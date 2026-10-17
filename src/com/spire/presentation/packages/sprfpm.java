package com.spire.presentation.packages;

import java.util.Enumeration;

public class sprfpm extends sprqqe {
   private sprlvm spr_u2019_;
   private sprddm spr_u00B6_;
   private sprktm spr_u201C_;
   private sproug spr_u2018_;
   private sprddm spr_u2020_;
   private spridn spr_u2026_;
   private spridn spr_u203C_;
   private sprpnm spr_u201D_;
   private spridn spr_u2031_;

   

   public static sprfpm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprfpm) {
         return (sprfpm)object;
      } else {
         return object != null ? new sprfpm(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public spridn spr_u06E9__u21A0_/* $VF was: spr۩↠ */() {
      return this.spr_u203C_;
   }

   public spridn spr_u2023__u21A0_/* $VF was: spr‣↠ */() {
      return this.spr_u2031_;
   }

   public static int spr_u2328__u2501_/* $VF was: spr⌨━ */(sprpnm sprpnm) {
      if (sprpnm == null) {
         return 0;
      }

      byte b0 = 0;
      Enumeration enumeration = sprpnm.spr_u233B__u2021_/* $VF was: spr⌻‡ */().spr_u2532__u222B_/* $VF was: spr┲∫ */();

      sprpnm sprpnmx;
      while (true) {
         if (enumeration.hasMoreElements()) {
            Object object;
            if (!((object = enumeration.nextElement()) instanceof sprnvm)) {
               continue;
            }

            sprnvm sprnvmx;
            if ((sprnvmx = (sprnvm)object).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 2) {
               b0 = 1;
               continue;
            }

            if (sprnvmx.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() != 3) {
               continue;
            }

            b0 = 3;
            sprpnmx = sprpnm;
            break;
         }

         sprpnmx = sprpnm;
         break;
      }

      if (sprpnmx.spr_u2121__u201D_/* $VF was: spr℡” */() != null) {
         enumeration = sprpnm.spr_u2121__u201D_/* $VF was: spr℡” */().spr_u2532__u222B_/* $VF was: spr┲∫ */();

         while (enumeration.hasMoreElements()) {
            Object object1;
            sprnvm sprnvm;
            if ((object1 = enumeration.nextElement()) instanceof sprnvm && (sprnvm = (sprnvm)object1).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 1) {
               b0 = 3;
               return 3;
            }
         }
      }

      return b0;
   }

   public spridn spr_u253D__u21A0_/* $VF was: spr┽↠ */() {
      return this.spr_u2026_;
   }

   

   public sprlvm spr_u257E__u21C6_/* $VF was: spr╾⇆ */() {
      return this.spr_u2019_;
   }

   public sprddm spr_u2555__u2013_/* $VF was: spr╕– */() {
      return this.spr_u00B6_;
   }

   public sproug spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u2018_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(9)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201C_);
      if (this.spr_u201D_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 0, this.spr_u201D_));
      }

      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2020_);
      if (this.spr_u00B6_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 1, this.spr_u00B6_));
      }

      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2019_);
      if (this.spr_u2026_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 2, this.spr_u2026_));
      }

      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2018_);
      if (this.spr_u2031_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 3, this.spr_u2031_));
      }

      return new sprqcn(sprrvm);
   }

   public sprddm spr_u2500__u21A0_/* $VF was: spr─↠ */() {
      return this.spr_u2020_;
   }

   public sprpnm spr_u2595__u21A0_/* $VF was: spr▕↠ */() {
      return this.spr_u201D_;
   }

   public sprktm spr_u201D_/* $VF was: spr” */() {
      return this.spr_u201C_;
   }

   public static sprfpm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }


   private sprfpm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = 0;
      com.spire.presentation.packages.sprco recoveredValue1 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprktm recoveredValue2 = (com.spire.presentation.packages.sprktm)((java.lang.Object)(recoveredValue1));
      this.spr_u201C_ = recoveredValue2;
      int recoveredValue3 = recoveredValue0 + (1);
      com.spire.presentation.packages.sprco recoveredValue4 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue3));
      com.spire.presentation.packages.sprco recoveredValue5 = recoveredValue4;
      int recoveredValue6 = recoveredValue3 + (1);
      boolean recoveredValue7 = ((java.lang.Object)(recoveredValue4) instanceof com.spire.presentation.packages.sprnvm);
      if ((recoveredValue7 ? 1 : 0) == 0) {
         int recoveredValue8 = recoveredValue6 + (1);
         com.spire.presentation.packages.spridn recoveredValue9 = com.spire.presentation.packages.spridn.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         this.spr_u203C_ = recoveredValue9;
         com.spire.presentation.packages.sprco recoveredValue10 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue6));
         com.spire.presentation.packages.sprddm recoveredValue11 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue10));
         this.spr_u2020_ = recoveredValue11;
         com.spire.presentation.packages.sprco recoveredValue12 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue8));
         com.spire.presentation.packages.sprco recoveredValue13 = recoveredValue12;
         int recoveredValue14 = recoveredValue8 + (1);
         boolean recoveredValue15 = ((java.lang.Object)(recoveredValue12) instanceof com.spire.presentation.packages.sprnvm);
         if ((recoveredValue15 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprlvm recoveredValue16 = com.spire.presentation.packages.sprlvm.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
            this.spr_u2019_ = recoveredValue16;
            com.spire.presentation.packages.sprco recoveredValue17 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue14));
            com.spire.presentation.packages.sprco recoveredValue18 = recoveredValue17;
            int recoveredValue19 = recoveredValue14 + (1);
            boolean recoveredValue20 = ((java.lang.Object)(recoveredValue17) instanceof com.spire.presentation.packages.sprnvm);
            if ((recoveredValue20 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sproug recoveredValue21 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue18));
               this.spr_u2018_ = recoveredValue21;
               int recoveredValue22 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
               if (recoveredValue22 <= recoveredValue19) {
                  return;
               } else {
                  com.spire.presentation.packages.sprco recoveredValue23 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue19));
                  com.spire.presentation.packages.sprnvm recoveredValue24 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue23));
                  com.spire.presentation.packages.spridn recoveredValue25 = com.spire.presentation.packages.spridn.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue24), (boolean)(((0 & 1) != 0)));
                  this.spr_u2031_ = recoveredValue25;
                  return;
               }
            } else {
               com.spire.presentation.packages.sprnvm recoveredValue26 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue18));
               com.spire.presentation.packages.spridn recoveredValue27 = com.spire.presentation.packages.spridn.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue26), (boolean)(((0 & 1) != 0)));
               this.spr_u2026_ = recoveredValue27;
               com.spire.presentation.packages.sprco recoveredValue28 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue19));
               com.spire.presentation.packages.sprco recoveredValue29 = recoveredValue28;
               int recoveredValue30 = recoveredValue19 + (1);
               com.spire.presentation.packages.sproug recoveredValue31 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue29));
               this.spr_u2018_ = recoveredValue31;
               int recoveredValue32 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
               if (recoveredValue32 <= recoveredValue30) {
                  return;
               } else {
                  com.spire.presentation.packages.sprco recoveredValue33 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue30));
                  com.spire.presentation.packages.sprnvm recoveredValue34 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue33));
                  com.spire.presentation.packages.spridn recoveredValue35 = com.spire.presentation.packages.spridn.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue34), (boolean)(((0 & 1) != 0)));
                  this.spr_u2031_ = recoveredValue35;
                  return;
               }
            }
         } else {
            com.spire.presentation.packages.sprnvm recoveredValue36 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue13));
            com.spire.presentation.packages.sprddm recoveredValue37 = com.spire.presentation.packages.sprddm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue36), (boolean)(((0 & 1) != 0)));
            this.spr_u00B6_ = recoveredValue37;
            com.spire.presentation.packages.sprco recoveredValue38 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue14));
            com.spire.presentation.packages.sprco recoveredValue39 = recoveredValue38;
            int recoveredValue40 = recoveredValue14 + (1);
            com.spire.presentation.packages.sprlvm recoveredValue41 = com.spire.presentation.packages.sprlvm.spr_u2531__u201C_((java.lang.Object)(recoveredValue39));
            this.spr_u2019_ = recoveredValue41;
            com.spire.presentation.packages.sprco recoveredValue42 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue40));
            com.spire.presentation.packages.sprco recoveredValue43 = recoveredValue42;
            int recoveredValue44 = recoveredValue40 + (1);
            boolean recoveredValue45 = ((java.lang.Object)(recoveredValue42) instanceof com.spire.presentation.packages.sprnvm);
            if ((recoveredValue45 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sproug recoveredValue46 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue43));
               this.spr_u2018_ = recoveredValue46;
               int recoveredValue47 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
               if (recoveredValue47 <= recoveredValue44) {
                  return;
               } else {
                  com.spire.presentation.packages.sprco recoveredValue48 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue44));
                  com.spire.presentation.packages.sprnvm recoveredValue49 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue48));
                  com.spire.presentation.packages.spridn recoveredValue50 = com.spire.presentation.packages.spridn.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue49), (boolean)(((0 & 1) != 0)));
                  this.spr_u2031_ = recoveredValue50;
                  return;
               }
            } else {
               com.spire.presentation.packages.sprnvm recoveredValue51 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue43));
               com.spire.presentation.packages.spridn recoveredValue52 = com.spire.presentation.packages.spridn.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue51), (boolean)(((0 & 1) != 0)));
               this.spr_u2026_ = recoveredValue52;
               com.spire.presentation.packages.sprco recoveredValue53 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue44));
               com.spire.presentation.packages.sprco recoveredValue54 = recoveredValue53;
               int recoveredValue55 = recoveredValue44 + (1);
               com.spire.presentation.packages.sproug recoveredValue56 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue54));
               this.spr_u2018_ = recoveredValue56;
               int recoveredValue57 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
               if (recoveredValue57 <= recoveredValue55) {
                  return;
               } else {
                  com.spire.presentation.packages.sprco recoveredValue58 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue55));
                  com.spire.presentation.packages.sprnvm recoveredValue59 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue58));
                  com.spire.presentation.packages.spridn recoveredValue60 = com.spire.presentation.packages.spridn.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue59), (boolean)(((0 & 1) != 0)));
                  this.spr_u2031_ = recoveredValue60;
                  return;
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprnvm recoveredValue61 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue5));
         com.spire.presentation.packages.sprpnm recoveredValue62 = com.spire.presentation.packages.sprpnm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue61), (boolean)(((0 & 1) != 0)));
         this.spr_u201D_ = recoveredValue62;
         com.spire.presentation.packages.sprco recoveredValue63 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue6));
         com.spire.presentation.packages.sprco recoveredValue64 = recoveredValue63;
         int recoveredValue65 = recoveredValue6 + (1);
         int recoveredValue66 = recoveredValue65 + (1);
         com.spire.presentation.packages.spridn recoveredValue67 = com.spire.presentation.packages.spridn.spr_u2531__u201C_((java.lang.Object)(recoveredValue64));
         this.spr_u203C_ = recoveredValue67;
         com.spire.presentation.packages.sprco recoveredValue68 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue65));
         com.spire.presentation.packages.sprddm recoveredValue69 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue68));
         this.spr_u2020_ = recoveredValue69;
         com.spire.presentation.packages.sprco recoveredValue70 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue66));
         com.spire.presentation.packages.sprco recoveredValue71 = recoveredValue70;
         int recoveredValue72 = recoveredValue66 + (1);
         boolean recoveredValue73 = ((java.lang.Object)(recoveredValue70) instanceof com.spire.presentation.packages.sprnvm);
         if ((recoveredValue73 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprlvm recoveredValue74 = com.spire.presentation.packages.sprlvm.spr_u2531__u201C_((java.lang.Object)(recoveredValue71));
            this.spr_u2019_ = recoveredValue74;
            com.spire.presentation.packages.sprco recoveredValue75 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue72));
            com.spire.presentation.packages.sprco recoveredValue76 = recoveredValue75;
            int recoveredValue77 = recoveredValue72 + (1);
            boolean recoveredValue78 = ((java.lang.Object)(recoveredValue75) instanceof com.spire.presentation.packages.sprnvm);
            if ((recoveredValue78 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sproug recoveredValue79 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue76));
               this.spr_u2018_ = recoveredValue79;
               int recoveredValue80 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
               if (recoveredValue80 <= recoveredValue77) {
                  return;
               } else {
                  com.spire.presentation.packages.sprco recoveredValue81 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue77));
                  com.spire.presentation.packages.sprnvm recoveredValue82 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue81));
                  com.spire.presentation.packages.spridn recoveredValue83 = com.spire.presentation.packages.spridn.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue82), (boolean)(((0 & 1) != 0)));
                  this.spr_u2031_ = recoveredValue83;
                  return;
               }
            } else {
               com.spire.presentation.packages.sprnvm recoveredValue84 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue76));
               com.spire.presentation.packages.spridn recoveredValue85 = com.spire.presentation.packages.spridn.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue84), (boolean)(((0 & 1) != 0)));
               this.spr_u2026_ = recoveredValue85;
               com.spire.presentation.packages.sprco recoveredValue86 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue77));
               com.spire.presentation.packages.sprco recoveredValue87 = recoveredValue86;
               int recoveredValue88 = recoveredValue77 + (1);
               com.spire.presentation.packages.sproug recoveredValue89 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue87));
               this.spr_u2018_ = recoveredValue89;
               int recoveredValue90 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
               if (recoveredValue90 <= recoveredValue88) {
                  return;
               } else {
                  com.spire.presentation.packages.sprco recoveredValue91 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue88));
                  com.spire.presentation.packages.sprnvm recoveredValue92 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue91));
                  com.spire.presentation.packages.spridn recoveredValue93 = com.spire.presentation.packages.spridn.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue92), (boolean)(((0 & 1) != 0)));
                  this.spr_u2031_ = recoveredValue93;
                  return;
               }
            }
         } else {
            com.spire.presentation.packages.sprnvm recoveredValue94 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue71));
            com.spire.presentation.packages.sprddm recoveredValue95 = com.spire.presentation.packages.sprddm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue94), (boolean)(((0 & 1) != 0)));
            this.spr_u00B6_ = recoveredValue95;
            com.spire.presentation.packages.sprco recoveredValue96 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue72));
            com.spire.presentation.packages.sprco recoveredValue97 = recoveredValue96;
            int recoveredValue98 = recoveredValue72 + (1);
            com.spire.presentation.packages.sprlvm recoveredValue99 = com.spire.presentation.packages.sprlvm.spr_u2531__u201C_((java.lang.Object)(recoveredValue97));
            this.spr_u2019_ = recoveredValue99;
            com.spire.presentation.packages.sprco recoveredValue100 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue98));
            com.spire.presentation.packages.sprco recoveredValue101 = recoveredValue100;
            int recoveredValue102 = recoveredValue98 + (1);
            boolean recoveredValue103 = ((java.lang.Object)(recoveredValue100) instanceof com.spire.presentation.packages.sprnvm);
            if ((recoveredValue103 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sproug recoveredValue104 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue101));
               this.spr_u2018_ = recoveredValue104;
               int recoveredValue105 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
               if (recoveredValue105 <= recoveredValue102) {
                  return;
               } else {
                  com.spire.presentation.packages.sprco recoveredValue106 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue102));
                  com.spire.presentation.packages.sprnvm recoveredValue107 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue106));
                  com.spire.presentation.packages.spridn recoveredValue108 = com.spire.presentation.packages.spridn.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue107), (boolean)(((0 & 1) != 0)));
                  this.spr_u2031_ = recoveredValue108;
                  return;
               }
            } else {
               com.spire.presentation.packages.sprnvm recoveredValue109 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue101));
               com.spire.presentation.packages.spridn recoveredValue110 = com.spire.presentation.packages.spridn.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue109), (boolean)(((0 & 1) != 0)));
               this.spr_u2026_ = recoveredValue110;
               com.spire.presentation.packages.sprco recoveredValue111 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue102));
               com.spire.presentation.packages.sprco recoveredValue112 = recoveredValue111;
               int recoveredValue113 = recoveredValue102 + (1);
               com.spire.presentation.packages.sproug recoveredValue114 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue112));
               this.spr_u2018_ = recoveredValue114;
               int recoveredValue115 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
               if (recoveredValue115 <= recoveredValue113) {
                  return;
               } else {
                  com.spire.presentation.packages.sprco recoveredValue116 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue113));
                  com.spire.presentation.packages.sprnvm recoveredValue117 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue116));
                  com.spire.presentation.packages.spridn recoveredValue118 = com.spire.presentation.packages.spridn.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue117), (boolean)(((0 & 1) != 0)));
                  this.spr_u2031_ = recoveredValue118;
                  return;
               }
            }
         }
      }
   }

   public sprfpm(com.spire.presentation.packages.sprpnm arg0, com.spire.presentation.packages.spridn arg1, com.spire.presentation.packages.sprddm arg2, com.spire.presentation.packages.sprddm arg3, com.spire.presentation.packages.sprlvm arg4, com.spire.presentation.packages.spridn arg5, com.spire.presentation.packages.sproug arg6, com.spire.presentation.packages.spridn arg7) {
      super();
      if (arg3 != null) {
         if (arg3 == null) {
            java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxra.spr_u2156__u201C_((java.lang.String)(("f\u0011e\u001dq\fC\u0014e\u0017p\u0011v\u0010oXc\u0016fXc\rv\u0010C\fv\nqXo\rq\f\"\u001agXq\u001dvXv\u0017e\u001dv\u0010g\n"))))));
            throw recoveredValue3;
         } else {
            if (!(arg5 != null)) {
               java.lang.IllegalArgumentException recoveredValue7 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxra.spr_u2156__u201C_((java.lang.String)(("f\u0011e\u001dq\fC\u0014e\u0017p\u0011v\u0010oXc\u0016fXc\rv\u0010C\fv\nqXo\rq\f\"\u001agXq\u001dvXv\u0017e\u001dv\u0010g\n"))))));
               throw recoveredValue7;
            }
            com.spire.presentation.packages.sprktm recoveredValue11 = new com.spire.presentation.packages.sprktm((long)(((long)((com.spire.presentation.packages.sprfpm.spr_u2328__u2501_((com.spire.presentation.packages.sprpnm)(arg0)))))));
            this.spr_u201C_ = recoveredValue11;
            this.spr_u201D_ = arg0;
            this.spr_u2020_ = arg2;
            this.spr_u00B6_ = arg3;
            this.spr_u203C_ = arg1;
            this.spr_u2019_ = arg4;
            this.spr_u2026_ = arg5;
            this.spr_u2018_ = arg6;
            this.spr_u2031_ = arg7;
            return;
         }
      } else {
         if (arg5 == null) {
            com.spire.presentation.packages.sprktm recoveredValue15 = new com.spire.presentation.packages.sprktm((long)(((long)((com.spire.presentation.packages.sprfpm.spr_u2328__u2501_((com.spire.presentation.packages.sprpnm)(arg0)))))));
            this.spr_u201C_ = recoveredValue15;
            this.spr_u201D_ = arg0;
            this.spr_u2020_ = arg2;
            this.spr_u00B6_ = arg3;
            this.spr_u203C_ = arg1;
            this.spr_u2019_ = arg4;
            this.spr_u2026_ = arg5;
            this.spr_u2018_ = arg6;
            this.spr_u2031_ = arg7;
            return;
         } else {
            if (arg3 == null) {
               java.lang.IllegalArgumentException recoveredValue19 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxra.spr_u2156__u201C_((java.lang.String)(("f\u0011e\u001dq\fC\u0014e\u0017p\u0011v\u0010oXc\u0016fXc\rv\u0010C\fv\nqXo\rq\f\"\u001agXq\u001dvXv\u0017e\u001dv\u0010g\n"))))));
               throw recoveredValue19;
            } else {
               if (!(arg5 != null)) {
                  java.lang.IllegalArgumentException recoveredValue23 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxra.spr_u2156__u201C_((java.lang.String)(("f\u0011e\u001dq\fC\u0014e\u0017p\u0011v\u0010oXc\u0016fXc\rv\u0010C\fv\nqXo\rq\f\"\u001agXq\u001dvXv\u0017e\u001dv\u0010g\n"))))));
                  throw recoveredValue23;
               }
               com.spire.presentation.packages.sprktm recoveredValue27 = new com.spire.presentation.packages.sprktm((long)(((long)((com.spire.presentation.packages.sprfpm.spr_u2328__u2501_((com.spire.presentation.packages.sprpnm)(arg0)))))));
               this.spr_u201C_ = recoveredValue27;
               this.spr_u201D_ = arg0;
               this.spr_u2020_ = arg2;
               this.spr_u00B6_ = arg3;
               this.spr_u203C_ = arg1;
               this.spr_u2019_ = arg4;
               this.spr_u2026_ = arg5;
               this.spr_u2018_ = arg6;
               this.spr_u2031_ = arg7;
               return;
            }
         }
      }
   }
}
