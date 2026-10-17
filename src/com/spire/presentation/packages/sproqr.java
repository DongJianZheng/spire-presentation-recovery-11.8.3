package com.spire.presentation.packages;

import com.spire.presentation.ShapeStyleEx;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.GroupShape;
import com.spire.presentation.ShapeCollection;
import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.FillFormatType;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sproqr {
   private sprzlr spr_u201C_;
   private sprwvn spr_u2018_;
   private sprwgr spr_u2020_;
   private sprmlr spr_u2026_;
   private sprtgr spr_u203C_;
   private GroupShape spr_u201D_;
   private sprhor spr_u2031_;

   public sprzlr spr_u2584__u253C_/* $VF was: spr▄┼ */() {
      return this.spr_u201C_;
   }

   public sprmlr spr_u2501__u253D_/* $VF was: spr━┽ */() {
      return this.spr_u2026_;
   }

   public void spr_u00A7__u253D_/* $VF was: spr§┽ */() throws Exception {
      this.spr_u201C_ = new sprzlr(this.spr_u2504__u21C7_/* $VF was: spr┄⇇ */().getWidth(), this.spr_u2504__u21C7_/* $VF was: spr┄⇇ */().getHeight());
      this.spr_u2031_.spr_u201D__u253D_/* $VF was: spr”┽ */();
      this.spr_u2031_.spr_u2522__u253E_/* $VF was: spr┢┾ */(sprrjr.spr_u2031_, this.spr_u2584__u253C_/* $VF was: spr▄┼ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */());
      this.spr_u2031_.spr_u2522__u253E_/* $VF was: spr┢┾ */(sprrjr.spr_u222F_, this.spr_u2584__u253C_/* $VF was: spr▄┼ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      this.spr_u2501__u253D_/* $VF was: spr━┽ */().spr_u201D__u253D_/* $VF was: spr”┽ */();
      this.spr_u2501__u253D_/* $VF was: spr━┽ */().spr_u258F__u2122_/* $VF was: spr▏™ */();
      if (this.spr_u2031_.spr_u250F_/* $VF was: spr┏ */().spr_u25A1__u253C_/* $VF was: spr□┼ */(this.spr_u2031_, this.spr_u2584__u253C_/* $VF was: spr▄┼ */())) {
         this.spr_u2031_.spr_u2524__u253E_/* $VF was: spr┤┾ */();
         this.spr_u2031_.spr_u253A__u253D_/* $VF was: spr┺┽ */();
         this.spr_u2501__u253D_/* $VF was: spr━┽ */().spr_u258F__u2122_/* $VF was: spr▏™ */();
      }

      this.spr_u2031_.spr_u2585__u253D_/* $VF was: spr▅┽ */();
      this.spr_u2031_.spr_u2505__u253E_/* $VF was: spr┅┾ */();
   }

   public sprtgr spr_u2545__u253C_/* $VF was: spr╅┼ */() {
      if (this.spr_u203C_ == null) {
         sprtgr sprtgr = (sprtgr)this.spr_u2020_.spr_u2022__u2540_/* $VF was: spr•╀ */().spr_u2026_.spr_u201D_.spr_u203C_.spr_u215C__u253E_/* $VF was: spr⅜┾ */(sprtgr.class, null);
         this.spr_u203C_ = new sprtgr();
         Iterator iterator = sprtgr.iterator();

         while (iterator.hasNext()) {
            sprair a;
            if ((a = (sprair)iterator.next()).spr_u00A9_ == sprclr.spr_u203C_ || a.spr_u00A9_ == sprclr.spr_u201C_) {
               this.spr_u203C_.spr_u2522__u253F_/* $VF was: spr┢┿ */(a);
            }
         }
      }

      return this.spr_u203C_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int k1 = (3 ^ 5) << 4 ^ 5;
      int l1 = (3 ^ 5) << 4 ^ 3 << 2 ^ 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   

   public void spr_u2587__u253C_/* $VF was: spr▇┼ */(sprtgr sprtgr) {
      this.spr_u2031_.spr_u215D__u253D_/* $VF was: spr⅝┽ */(sprtgr);
   }

   public sprhor spr_u257E__u253C_/* $VF was: spr╾┼ */(String s) {
      Iterator iterator = this.spr_u2018_.iterator();

      while (iterator.hasNext()) {
         sprhor a;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((a = (sprhor)iterator.next()).spr_u2557__u253D_/* $VF was: spr╗┽ */(), s)) {
            return a;
         }
      }

      return null;
   }

   public void spr_u254B__u253C_/* $VF was: spr╋┼ */(sprvor sprvor) {
      this.spr_u2031_.spr_u253F__u253E_/* $VF was: spr┿┾ */(sprvor);
   }

   public sprwgr spr_u2504__u21C7_/* $VF was: spr┄⇇ */() {
      return this.spr_u2020_;
   }

   public void spr_u2327__u253D_/* $VF was: spr⌧┽ */() {
      int i = 0;
      ShapeCollection a;
      Iterator iterator = (a = this.spr_u201D_.getShapes()).iterator();

      while (iterator.hasNext()) {
         sprhor ax;
         if ((ax = (sprhor)iterator.next()).spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2582__u2520_/* $VF was: spr▂┠ */() != null) {
            this.spr_uFE3C__u253C_/* $VF was: spr︼┼ */(ax.spr_u2593__u253E_/* $VF was: spr▓┾ */(), this.spr_u2504__u21C7_/* $VF was: spr┄⇇ */().spr_u2031_.spr_u203C_.spr_u201D_);
            this.spr_u2447__u253D_/* $VF was: spr⑇┽ */(ax.spr_u2593__u253E_/* $VF was: spr▓┾ */(), this.spr_u2504__u21C7_/* $VF was: spr┄⇇ */().spr_u232C_.spr_u203C_.spr_u2031_, i++, a.getCount());
         }
      }
   }

   public GroupShape spr_u251A__u253C_/* $VF was: spr┚┼ */() {
      return this.spr_u201D_;
   }

   private void spr_uFE3C__u253C_(com.spire.presentation.packages.sprglr arg0, com.spire.presentation.packages.sprsvq arg1) {
      com.spire.presentation.packages.sprhor recoveredValue0 = ((com.spire.presentation.packages.sprglr)(arg0)).spr_u2504__u21C7_();
      com.spire.presentation.packages.sproor recoveredValue1 = ((com.spire.presentation.packages.sprhor)(recoveredValue0)).spr_u2103__u253D_();
      int recoveredValue2 = ((com.spire.presentation.packages.sproor)(recoveredValue1)).size();
      if (recoveredValue2 <= 0) {
         com.spire.presentation.packages.sprhor recoveredValue3 = ((com.spire.presentation.packages.sprglr)(arg0)).spr_u2504__u21C7_();
         com.spire.presentation.packages.sprair recoveredValue4 = ((com.spire.presentation.packages.sprhor)(recoveredValue3)).spr_u25D0__u253C_();
         com.spire.presentation.packages.sprair recoveredValue5 = recoveredValue4;
         com.spire.presentation.packages.sprhor recoveredValue6 = ((com.spire.presentation.packages.sprglr)(arg0)).spr_u2504__u21C7_();
         com.spire.presentation.packages.sprair recoveredValue7 = ((com.spire.presentation.packages.sprhor)(recoveredValue6)).spr_u25D0__u253C_();
         com.spire.presentation.packages.sprzmr recoveredValue8 = ((com.spire.presentation.packages.sprair)(recoveredValue7)).spr_u201C__u2540_();
         java.lang.String recoveredValue9 = ((com.spire.presentation.packages.sprzmr)(recoveredValue8)).spr_u2154__u253E_();
         java.lang.String recoveredValue10 = recoveredValue9;
         tryExitrecoveredValue11: {
   try {
            com.spire.presentation.ShapeNode recoveredValue12 = ((com.spire.presentation.packages.sprglr)(arg0)).spr_u2582__u2520_();
            com.spire.presentation.ShapeStyleEx recoveredValue16 = new com.spire.presentation.ShapeStyleEx((com.spire.presentation.ISlideComponent)((((com.spire.presentation.ShapeNode)((((com.spire.presentation.packages.sprglr)(arg0)).spr_u2582__u2520_()))).getParent())));
            ((com.spire.presentation.ShapeNode)(recoveredValue12)).spr_u203C_ = recoveredValue16;
            
            break tryExitrecoveredValue11;
         } catch (java.lang.Exception recoveredValue18) {
            ((java.lang.Exception)(recoveredValue18)).printStackTrace();
            boolean recoveredValue19 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue10));
            if (!((recoveredValue19 ? 1 : 0) == 0)) {
               com.spire.presentation.ShapeNode recoveredValue20 = ((com.spire.presentation.packages.sprglr)(arg0)).spr_u2582__u2520_();
               com.spire.presentation.ShapeStyleEx recoveredValue21 = ((com.spire.presentation.ShapeNode)(recoveredValue20)).getShapeStyle();
               ((com.spire.presentation.packages.sprair)(recoveredValue5)).spr_u215E__u253F_((com.spire.presentation.ShapeStyleEx)(recoveredValue21));
               return;
            }
            com.spire.presentation.packages.sprpjr recoveredValue22 = ((com.spire.presentation.packages.sprbgr)(arg1)).spr_u203C_;
            java.util.Iterator recoveredValue23 = ((java.lang.Iterable)(recoveredValue22)).iterator();
            java.util.Iterator recoveredValue24 = recoveredValue23;
            looprecoveredValue25: while (true) {
               boolean recoveredValue26 = ((java.util.Iterator)(recoveredValue24)).hasNext();
               if ((recoveredValue26 ? 1 : 0) == 0) {
                  return;
               } else {
                  java.lang.Object recoveredValue27 = ((java.util.Iterator)(recoveredValue24)).next();
                  com.spire.presentation.packages.sprbgr recoveredValue28 = (com.spire.presentation.packages.sprbgr)((java.lang.Object)(recoveredValue27));
                  java.lang.Class recoveredValue29 = com.spire.presentation.packages.sprunr.class;
                  java.lang.Object recoveredValue30 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue28), (java.lang.Class)(recoveredValue29));
                  com.spire.presentation.packages.sprunr recoveredValue31 = (com.spire.presentation.packages.sprunr)((java.lang.Object)(recoveredValue30));
                  com.spire.presentation.packages.sprunr recoveredValue32 = recoveredValue31;
                  if (recoveredValue31 == null) {
                     continue looprecoveredValue25;
                  } else {
                     java.lang.String recoveredValue33 = ((com.spire.presentation.packages.sprunr)(recoveredValue32)).spr_u203C_;
                     boolean recoveredValue34 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue33), (java.lang.String)(recoveredValue10));
                     if ((recoveredValue34 ? 1 : 0) == 0) {
                        continue looprecoveredValue25;
                     } else {
                        com.spire.presentation.ShapeNode recoveredValue35 = ((com.spire.presentation.packages.sprglr)(arg0)).spr_u2582__u2520_();
                        com.spire.presentation.ShapeStyleEx recoveredValue36 = ((com.spire.presentation.ShapeNode)(recoveredValue35)).spr_u203C_;
                        ((com.spire.presentation.packages.sprunr)(recoveredValue32)).spr_u232C__u253F_((com.spire.presentation.ShapeStyleEx)(recoveredValue36));
                        continue looprecoveredValue25;
                     }
                  }
               }
            }
         }
         }
         boolean recoveredValue37 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue10));
         if (!((recoveredValue37 ? 1 : 0) == 0)) {
            com.spire.presentation.ShapeNode recoveredValue38 = ((com.spire.presentation.packages.sprglr)(arg0)).spr_u2582__u2520_();
            com.spire.presentation.ShapeStyleEx recoveredValue39 = ((com.spire.presentation.ShapeNode)(recoveredValue38)).getShapeStyle();
            ((com.spire.presentation.packages.sprair)(recoveredValue5)).spr_u215E__u253F_((com.spire.presentation.ShapeStyleEx)(recoveredValue39));
            return;
         }
         com.spire.presentation.packages.sprpjr recoveredValue40 = ((com.spire.presentation.packages.sprbgr)(arg1)).spr_u203C_;
         java.util.Iterator recoveredValue41 = ((java.lang.Iterable)(recoveredValue40)).iterator();
         java.util.Iterator recoveredValue42 = recoveredValue41;
         looprecoveredValue43: while (true) {
            boolean recoveredValue44 = ((java.util.Iterator)(recoveredValue42)).hasNext();
            if ((recoveredValue44 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue45 = ((java.util.Iterator)(recoveredValue42)).next();
               com.spire.presentation.packages.sprbgr recoveredValue46 = (com.spire.presentation.packages.sprbgr)((java.lang.Object)(recoveredValue45));
               java.lang.Class recoveredValue47 = com.spire.presentation.packages.sprunr.class;
               java.lang.Object recoveredValue48 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue46), (java.lang.Class)(recoveredValue47));
               com.spire.presentation.packages.sprunr recoveredValue49 = (com.spire.presentation.packages.sprunr)((java.lang.Object)(recoveredValue48));
               com.spire.presentation.packages.sprunr recoveredValue50 = recoveredValue49;
               if (recoveredValue49 == null) {
                  continue looprecoveredValue43;
               } else {
                  java.lang.String recoveredValue51 = ((com.spire.presentation.packages.sprunr)(recoveredValue50)).spr_u203C_;
                  boolean recoveredValue52 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue51), (java.lang.String)(recoveredValue10));
                  if ((recoveredValue52 ? 1 : 0) == 0) {
                     continue looprecoveredValue43;
                  } else {
                     com.spire.presentation.ShapeNode recoveredValue53 = ((com.spire.presentation.packages.sprglr)(arg0)).spr_u2582__u2520_();
                     com.spire.presentation.ShapeStyleEx recoveredValue54 = ((com.spire.presentation.ShapeNode)(recoveredValue53)).spr_u203C_;
                     ((com.spire.presentation.packages.sprunr)(recoveredValue50)).spr_u232C__u253F_((com.spire.presentation.ShapeStyleEx)(recoveredValue54));
                     continue looprecoveredValue43;
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprhor recoveredValue55 = ((com.spire.presentation.packages.sprglr)(arg0)).spr_u2504__u21C7_();
         com.spire.presentation.packages.sproor recoveredValue56 = ((com.spire.presentation.packages.sprhor)(recoveredValue55)).spr_u2103__u253D_();
         java.lang.Object recoveredValue57 = ((com.spire.presentation.packages.sproor)(recoveredValue56)).get((int)(0));
         com.spire.presentation.packages.sprmpr recoveredValue58 = (com.spire.presentation.packages.sprmpr)((java.lang.Object)(recoveredValue57));
         com.spire.presentation.packages.sprair recoveredValue59 = ((com.spire.presentation.packages.sprmpr)(recoveredValue58)).spr_u25D0__u253C_();
         com.spire.presentation.packages.sprair recoveredValue60 = recoveredValue59;
         com.spire.presentation.packages.sprhor recoveredValue61 = ((com.spire.presentation.packages.sprglr)(arg0)).spr_u2504__u21C7_();
         com.spire.presentation.packages.sprair recoveredValue62 = ((com.spire.presentation.packages.sprhor)(recoveredValue61)).spr_u25D0__u253C_();
         com.spire.presentation.packages.sprzmr recoveredValue63 = ((com.spire.presentation.packages.sprair)(recoveredValue62)).spr_u201C__u2540_();
         java.lang.String recoveredValue64 = ((com.spire.presentation.packages.sprzmr)(recoveredValue63)).spr_u2154__u253E_();
         java.lang.String recoveredValue65 = recoveredValue64;
         tryExitrecoveredValue66: {
   try {
            com.spire.presentation.ShapeNode recoveredValue67 = ((com.spire.presentation.packages.sprglr)(arg0)).spr_u2582__u2520_();
            com.spire.presentation.ShapeStyleEx recoveredValue71 = new com.spire.presentation.ShapeStyleEx((com.spire.presentation.ISlideComponent)((((com.spire.presentation.ShapeNode)((((com.spire.presentation.packages.sprglr)(arg0)).spr_u2582__u2520_()))).getParent())));
            ((com.spire.presentation.ShapeNode)(recoveredValue67)).spr_u203C_ = recoveredValue71;
            
            break tryExitrecoveredValue66;
         } catch (java.lang.Exception recoveredValue73) {
            ((java.lang.Exception)(recoveredValue73)).printStackTrace();
            boolean recoveredValue74 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue65));
            if (!((recoveredValue74 ? 1 : 0) == 0)) {
               com.spire.presentation.ShapeNode recoveredValue75 = ((com.spire.presentation.packages.sprglr)(arg0)).spr_u2582__u2520_();
               com.spire.presentation.ShapeStyleEx recoveredValue76 = ((com.spire.presentation.ShapeNode)(recoveredValue75)).getShapeStyle();
               ((com.spire.presentation.packages.sprair)(recoveredValue60)).spr_u215E__u253F_((com.spire.presentation.ShapeStyleEx)(recoveredValue76));
               return;
            }
            com.spire.presentation.packages.sprpjr recoveredValue77 = ((com.spire.presentation.packages.sprbgr)(arg1)).spr_u203C_;
            java.util.Iterator recoveredValue78 = ((java.lang.Iterable)(recoveredValue77)).iterator();
            java.util.Iterator recoveredValue79 = recoveredValue78;
            looprecoveredValue80: while (true) {
               boolean recoveredValue81 = ((java.util.Iterator)(recoveredValue79)).hasNext();
               if ((recoveredValue81 ? 1 : 0) == 0) {
                  return;
               } else {
                  java.lang.Object recoveredValue82 = ((java.util.Iterator)(recoveredValue79)).next();
                  com.spire.presentation.packages.sprbgr recoveredValue83 = (com.spire.presentation.packages.sprbgr)((java.lang.Object)(recoveredValue82));
                  java.lang.Class recoveredValue84 = com.spire.presentation.packages.sprunr.class;
                  java.lang.Object recoveredValue85 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue83), (java.lang.Class)(recoveredValue84));
                  com.spire.presentation.packages.sprunr recoveredValue86 = (com.spire.presentation.packages.sprunr)((java.lang.Object)(recoveredValue85));
                  com.spire.presentation.packages.sprunr recoveredValue87 = recoveredValue86;
                  if (recoveredValue86 == null) {
                     continue looprecoveredValue80;
                  } else {
                     java.lang.String recoveredValue88 = ((com.spire.presentation.packages.sprunr)(recoveredValue87)).spr_u203C_;
                     boolean recoveredValue89 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue88), (java.lang.String)(recoveredValue65));
                     if ((recoveredValue89 ? 1 : 0) == 0) {
                        continue looprecoveredValue80;
                     } else {
                        com.spire.presentation.ShapeNode recoveredValue90 = ((com.spire.presentation.packages.sprglr)(arg0)).spr_u2582__u2520_();
                        com.spire.presentation.ShapeStyleEx recoveredValue91 = ((com.spire.presentation.ShapeNode)(recoveredValue90)).spr_u203C_;
                        ((com.spire.presentation.packages.sprunr)(recoveredValue87)).spr_u232C__u253F_((com.spire.presentation.ShapeStyleEx)(recoveredValue91));
                        continue looprecoveredValue80;
                     }
                  }
               }
            }
         }
         }
         boolean recoveredValue92 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue65));
         if (!((recoveredValue92 ? 1 : 0) == 0)) {
            com.spire.presentation.ShapeNode recoveredValue93 = ((com.spire.presentation.packages.sprglr)(arg0)).spr_u2582__u2520_();
            com.spire.presentation.ShapeStyleEx recoveredValue94 = ((com.spire.presentation.ShapeNode)(recoveredValue93)).getShapeStyle();
            ((com.spire.presentation.packages.sprair)(recoveredValue60)).spr_u215E__u253F_((com.spire.presentation.ShapeStyleEx)(recoveredValue94));
            return;
         }
         com.spire.presentation.packages.sprpjr recoveredValue95 = ((com.spire.presentation.packages.sprbgr)(arg1)).spr_u203C_;
         java.util.Iterator recoveredValue96 = ((java.lang.Iterable)(recoveredValue95)).iterator();
         java.util.Iterator recoveredValue97 = recoveredValue96;
         looprecoveredValue98: while (true) {
            boolean recoveredValue99 = ((java.util.Iterator)(recoveredValue97)).hasNext();
            if ((recoveredValue99 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue100 = ((java.util.Iterator)(recoveredValue97)).next();
               com.spire.presentation.packages.sprbgr recoveredValue101 = (com.spire.presentation.packages.sprbgr)((java.lang.Object)(recoveredValue100));
               java.lang.Class recoveredValue102 = com.spire.presentation.packages.sprunr.class;
               java.lang.Object recoveredValue103 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue101), (java.lang.Class)(recoveredValue102));
               com.spire.presentation.packages.sprunr recoveredValue104 = (com.spire.presentation.packages.sprunr)((java.lang.Object)(recoveredValue103));
               com.spire.presentation.packages.sprunr recoveredValue105 = recoveredValue104;
               if (recoveredValue104 == null) {
                  continue looprecoveredValue98;
               } else {
                  java.lang.String recoveredValue106 = ((com.spire.presentation.packages.sprunr)(recoveredValue105)).spr_u203C_;
                  boolean recoveredValue107 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue106), (java.lang.String)(recoveredValue65));
                  if ((recoveredValue107 ? 1 : 0) == 0) {
                     continue looprecoveredValue98;
                  } else {
                     com.spire.presentation.ShapeNode recoveredValue108 = ((com.spire.presentation.packages.sprglr)(arg0)).spr_u2582__u2520_();
                     com.spire.presentation.ShapeStyleEx recoveredValue109 = ((com.spire.presentation.ShapeNode)(recoveredValue108)).spr_u203C_;
                     ((com.spire.presentation.packages.sprunr)(recoveredValue105)).spr_u232C__u253F_((com.spire.presentation.ShapeStyleEx)(recoveredValue109));
                     continue looprecoveredValue98;
                  }
               }
            }
         }
      }
   }

   private void spr_u2447__u253D_(com.spire.presentation.packages.sprglr arg0, com.spire.presentation.packages.sprlmr arg1, int arg2, int arg3) {
      this.spr_u251E__u253C_((com.spire.presentation.packages.sprair)(null), (com.spire.presentation.packages.sprglr)(arg0), (com.spire.presentation.packages.sprlmr)(arg1), (int)(arg2), (int)(arg3));
      return;
   }

   private com.spire.presentation.packages.sprwvn spr_u251F__u253C_() {
      com.spire.presentation.packages.sprwvn recoveredValue1 = new com.spire.presentation.packages.sprwvn();
      com.spire.presentation.packages.sprwvn recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprmlr recoveredValue3 = ((com.spire.presentation.packages.sproqr)(this)).spr_u2501__u253D_();
      com.spire.presentation.packages.sprqpr recoveredValue4 = ((com.spire.presentation.packages.sprmlr)(recoveredValue3)).spr_u2157__u253C_();
      com.spire.presentation.packages.sprqpr recoveredValue5 = com.spire.presentation.packages.sprqpr.spr_u201D_;
      if (((java.lang.Object)(recoveredValue4)) != ((java.lang.Object)(recoveredValue5))) {
         int recoveredValue6 = 0;
         com.spire.presentation.packages.sprwvn recoveredValue8 = new com.spire.presentation.packages.sprwvn();
         com.spire.presentation.packages.sprwvn recoveredValue9 = recoveredValue8;
         com.spire.presentation.packages.sprhor recoveredValue10 = ((com.spire.presentation.packages.sproqr)(this)).spr_u2031_;
         com.spire.presentation.packages.sproqr.spr_u2446__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue10), (com.spire.presentation.packages.sprwvn)(recoveredValue9), (boolean)(((1 & 1) != 0)));
         int recoveredValue11 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).size();
         int recoveredValue12 = recoveredValue11;
         int recoveredValue13 = 0;
         if (recoveredValue6 == 0) {
            int recoveredValue14 = 0;
            int recoveredValue15 = (int)(recoveredValue13);
            int recoveredValue16 = (int)(recoveredValue14);
            int recoveredValue17 = (int)(recoveredValue6);
            looprecoveredValue18: while (true) {
               if (recoveredValue17 == 0) {
                  if (recoveredValue16 >= recoveredValue12) {
                     com.spire.presentation.packages.sprykr recoveredValue20 = new com.spire.presentation.packages.sprykr();
                     ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).sort((java.util.Comparator)(recoveredValue20));
                     return (com.spire.presentation.packages.sprwvn)(recoveredValue2);
                  } else {
                     java.lang.Object recoveredValue21 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).get((int)(recoveredValue16));
                     com.spire.presentation.packages.sprhor recoveredValue22 = (com.spire.presentation.packages.sprhor)(recoveredValue21);
                     com.spire.presentation.packages.sprglr recoveredValue23 = ((com.spire.presentation.packages.sprhor)(recoveredValue22)).spr_u2593__u253E_();
                     com.spire.presentation.packages.sprglr recoveredValue24 = recoveredValue23;
                     com.spire.presentation.ShapeNode recoveredValue25 = ((com.spire.presentation.packages.sprglr)(recoveredValue23)).spr_u2582__u2520_();
                     if (recoveredValue25 == null) {
                        if (recoveredValue6 == 0) {
                           int recoveredValue26 = (recoveredValue16 + 1);
                           int recoveredValue27 = recoveredValue26;
                           int recoveredValue28 = (int)(recoveredValue15);
                           int recoveredValue29 = (int)(recoveredValue27);
                           int recoveredValue30 = (int)(recoveredValue6);
                           recoveredValue15 = recoveredValue28;
                           recoveredValue16 = recoveredValue29;
                           recoveredValue17 = recoveredValue30;
                           continue looprecoveredValue18;
                        } else {
                           int recoveredValue31 = (recoveredValue16 + -1);
                           int recoveredValue32 = recoveredValue31;
                           int recoveredValue33 = (int)(recoveredValue15);
                           int recoveredValue34 = (int)(recoveredValue32);
                           int recoveredValue35 = (int)(recoveredValue6);
                           recoveredValue15 = recoveredValue33;
                           recoveredValue16 = recoveredValue34;
                           recoveredValue17 = recoveredValue35;
                           continue looprecoveredValue18;
                        }
                     } else {
                        boolean recoveredValue36 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).add((java.lang.Object)(recoveredValue24));
                        int recoveredValue37 = recoveredValue15 + (1);
                        ((com.spire.presentation.packages.sprglr)(recoveredValue24)).spr_u25A9__u253E_((int)(recoveredValue15));
                        if (recoveredValue6 == 0) {
                           int recoveredValue38 = (recoveredValue16 + 1);
                           int recoveredValue39 = recoveredValue38;
                           int recoveredValue40 = (int)(recoveredValue37);
                           int recoveredValue41 = (int)(recoveredValue39);
                           int recoveredValue42 = (int)(recoveredValue6);
                           recoveredValue15 = recoveredValue40;
                           recoveredValue16 = recoveredValue41;
                           recoveredValue17 = recoveredValue42;
                           continue looprecoveredValue18;
                        } else {
                           int recoveredValue43 = (recoveredValue16 + -1);
                           int recoveredValue44 = recoveredValue43;
                           int recoveredValue45 = (int)(recoveredValue37);
                           int recoveredValue46 = (int)(recoveredValue44);
                           int recoveredValue47 = (int)(recoveredValue6);
                           recoveredValue15 = recoveredValue45;
                           recoveredValue16 = recoveredValue46;
                           recoveredValue17 = recoveredValue47;
                           continue looprecoveredValue18;
                        }
                     }
                  }
               } else {
                  if (recoveredValue16 < 0) {
                     com.spire.presentation.packages.sprykr recoveredValue49 = new com.spire.presentation.packages.sprykr();
                     ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).sort((java.util.Comparator)(recoveredValue49));
                     return (com.spire.presentation.packages.sprwvn)(recoveredValue2);
                  } else {
                     java.lang.Object recoveredValue50 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).get((int)(recoveredValue16));
                     com.spire.presentation.packages.sprhor recoveredValue51 = (com.spire.presentation.packages.sprhor)(recoveredValue50);
                     com.spire.presentation.packages.sprglr recoveredValue52 = ((com.spire.presentation.packages.sprhor)(recoveredValue51)).spr_u2593__u253E_();
                     com.spire.presentation.packages.sprglr recoveredValue53 = recoveredValue52;
                     com.spire.presentation.ShapeNode recoveredValue54 = ((com.spire.presentation.packages.sprglr)(recoveredValue52)).spr_u2582__u2520_();
                     if (recoveredValue54 == null) {
                        if (recoveredValue6 == 0) {
                           int recoveredValue55 = (recoveredValue16 + 1);
                           int recoveredValue56 = recoveredValue55;
                           int recoveredValue57 = (int)(recoveredValue15);
                           int recoveredValue58 = (int)(recoveredValue56);
                           int recoveredValue59 = (int)(recoveredValue6);
                           recoveredValue15 = recoveredValue57;
                           recoveredValue16 = recoveredValue58;
                           recoveredValue17 = recoveredValue59;
                           continue looprecoveredValue18;
                        } else {
                           int recoveredValue60 = (recoveredValue16 + -1);
                           int recoveredValue61 = recoveredValue60;
                           int recoveredValue62 = (int)(recoveredValue15);
                           int recoveredValue63 = (int)(recoveredValue61);
                           int recoveredValue64 = (int)(recoveredValue6);
                           recoveredValue15 = recoveredValue62;
                           recoveredValue16 = recoveredValue63;
                           recoveredValue17 = recoveredValue64;
                           continue looprecoveredValue18;
                        }
                     } else {
                        boolean recoveredValue65 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).add((java.lang.Object)(recoveredValue53));
                        int recoveredValue66 = recoveredValue15 + (1);
                        ((com.spire.presentation.packages.sprglr)(recoveredValue53)).spr_u25A9__u253E_((int)(recoveredValue15));
                        if (recoveredValue6 == 0) {
                           int recoveredValue67 = (recoveredValue16 + 1);
                           int recoveredValue68 = recoveredValue67;
                           int recoveredValue69 = (int)(recoveredValue66);
                           int recoveredValue70 = (int)(recoveredValue68);
                           int recoveredValue71 = (int)(recoveredValue6);
                           recoveredValue15 = recoveredValue69;
                           recoveredValue16 = recoveredValue70;
                           recoveredValue17 = recoveredValue71;
                           continue looprecoveredValue18;
                        } else {
                           int recoveredValue72 = (recoveredValue16 + -1);
                           int recoveredValue73 = recoveredValue72;
                           int recoveredValue74 = (int)(recoveredValue66);
                           int recoveredValue75 = (int)(recoveredValue73);
                           int recoveredValue76 = (int)(recoveredValue6);
                           recoveredValue15 = recoveredValue74;
                           recoveredValue16 = recoveredValue75;
                           recoveredValue17 = recoveredValue76;
                           continue looprecoveredValue18;
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue77 = (recoveredValue12 - 1);
            int recoveredValue78 = recoveredValue77;
            int recoveredValue79 = (int)(recoveredValue13);
            int recoveredValue80 = (int)(recoveredValue78);
            int recoveredValue81 = (int)(recoveredValue6);
            looprecoveredValue82: while (true) {
               if (recoveredValue81 == 0) {
                  if (recoveredValue80 >= recoveredValue12) {
                     com.spire.presentation.packages.sprykr recoveredValue84 = new com.spire.presentation.packages.sprykr();
                     ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).sort((java.util.Comparator)(recoveredValue84));
                     return (com.spire.presentation.packages.sprwvn)(recoveredValue2);
                  } else {
                     java.lang.Object recoveredValue85 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).get((int)(recoveredValue80));
                     com.spire.presentation.packages.sprhor recoveredValue86 = (com.spire.presentation.packages.sprhor)(recoveredValue85);
                     com.spire.presentation.packages.sprglr recoveredValue87 = ((com.spire.presentation.packages.sprhor)(recoveredValue86)).spr_u2593__u253E_();
                     com.spire.presentation.packages.sprglr recoveredValue88 = recoveredValue87;
                     com.spire.presentation.ShapeNode recoveredValue89 = ((com.spire.presentation.packages.sprglr)(recoveredValue87)).spr_u2582__u2520_();
                     if (recoveredValue89 == null) {
                        if (recoveredValue6 == 0) {
                           int recoveredValue90 = (recoveredValue80 + 1);
                           int recoveredValue91 = recoveredValue90;
                           int recoveredValue92 = (int)(recoveredValue79);
                           int recoveredValue93 = (int)(recoveredValue91);
                           int recoveredValue94 = (int)(recoveredValue6);
                           recoveredValue79 = recoveredValue92;
                           recoveredValue80 = recoveredValue93;
                           recoveredValue81 = recoveredValue94;
                           continue looprecoveredValue82;
                        } else {
                           int recoveredValue95 = (recoveredValue80 + -1);
                           int recoveredValue96 = recoveredValue95;
                           int recoveredValue97 = (int)(recoveredValue79);
                           int recoveredValue98 = (int)(recoveredValue96);
                           int recoveredValue99 = (int)(recoveredValue6);
                           recoveredValue79 = recoveredValue97;
                           recoveredValue80 = recoveredValue98;
                           recoveredValue81 = recoveredValue99;
                           continue looprecoveredValue82;
                        }
                     } else {
                        boolean recoveredValue100 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).add((java.lang.Object)(recoveredValue88));
                        int recoveredValue101 = recoveredValue79 + (1);
                        ((com.spire.presentation.packages.sprglr)(recoveredValue88)).spr_u25A9__u253E_((int)(recoveredValue79));
                        if (recoveredValue6 == 0) {
                           int recoveredValue102 = (recoveredValue80 + 1);
                           int recoveredValue103 = recoveredValue102;
                           int recoveredValue104 = (int)(recoveredValue101);
                           int recoveredValue105 = (int)(recoveredValue103);
                           int recoveredValue106 = (int)(recoveredValue6);
                           recoveredValue79 = recoveredValue104;
                           recoveredValue80 = recoveredValue105;
                           recoveredValue81 = recoveredValue106;
                           continue looprecoveredValue82;
                        } else {
                           int recoveredValue107 = (recoveredValue80 + -1);
                           int recoveredValue108 = recoveredValue107;
                           int recoveredValue109 = (int)(recoveredValue101);
                           int recoveredValue110 = (int)(recoveredValue108);
                           int recoveredValue111 = (int)(recoveredValue6);
                           recoveredValue79 = recoveredValue109;
                           recoveredValue80 = recoveredValue110;
                           recoveredValue81 = recoveredValue111;
                           continue looprecoveredValue82;
                        }
                     }
                  }
               } else {
                  if (recoveredValue80 < 0) {
                     com.spire.presentation.packages.sprykr recoveredValue113 = new com.spire.presentation.packages.sprykr();
                     ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).sort((java.util.Comparator)(recoveredValue113));
                     return (com.spire.presentation.packages.sprwvn)(recoveredValue2);
                  } else {
                     java.lang.Object recoveredValue114 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).get((int)(recoveredValue80));
                     com.spire.presentation.packages.sprhor recoveredValue115 = (com.spire.presentation.packages.sprhor)(recoveredValue114);
                     com.spire.presentation.packages.sprglr recoveredValue116 = ((com.spire.presentation.packages.sprhor)(recoveredValue115)).spr_u2593__u253E_();
                     com.spire.presentation.packages.sprglr recoveredValue117 = recoveredValue116;
                     com.spire.presentation.ShapeNode recoveredValue118 = ((com.spire.presentation.packages.sprglr)(recoveredValue116)).spr_u2582__u2520_();
                     if (recoveredValue118 == null) {
                        if (recoveredValue6 == 0) {
                           int recoveredValue119 = (recoveredValue80 + 1);
                           int recoveredValue120 = recoveredValue119;
                           int recoveredValue121 = (int)(recoveredValue79);
                           int recoveredValue122 = (int)(recoveredValue120);
                           int recoveredValue123 = (int)(recoveredValue6);
                           recoveredValue79 = recoveredValue121;
                           recoveredValue80 = recoveredValue122;
                           recoveredValue81 = recoveredValue123;
                           continue looprecoveredValue82;
                        } else {
                           int recoveredValue124 = (recoveredValue80 + -1);
                           int recoveredValue125 = recoveredValue124;
                           int recoveredValue126 = (int)(recoveredValue79);
                           int recoveredValue127 = (int)(recoveredValue125);
                           int recoveredValue128 = (int)(recoveredValue6);
                           recoveredValue79 = recoveredValue126;
                           recoveredValue80 = recoveredValue127;
                           recoveredValue81 = recoveredValue128;
                           continue looprecoveredValue82;
                        }
                     } else {
                        boolean recoveredValue129 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).add((java.lang.Object)(recoveredValue117));
                        int recoveredValue130 = recoveredValue79 + (1);
                        ((com.spire.presentation.packages.sprglr)(recoveredValue117)).spr_u25A9__u253E_((int)(recoveredValue79));
                        if (recoveredValue6 == 0) {
                           int recoveredValue131 = (recoveredValue80 + 1);
                           int recoveredValue132 = recoveredValue131;
                           int recoveredValue133 = (int)(recoveredValue130);
                           int recoveredValue134 = (int)(recoveredValue132);
                           int recoveredValue135 = (int)(recoveredValue6);
                           recoveredValue79 = recoveredValue133;
                           recoveredValue80 = recoveredValue134;
                           recoveredValue81 = recoveredValue135;
                           continue looprecoveredValue82;
                        } else {
                           int recoveredValue136 = (recoveredValue80 + -1);
                           int recoveredValue137 = recoveredValue136;
                           int recoveredValue138 = (int)(recoveredValue130);
                           int recoveredValue139 = (int)(recoveredValue137);
                           int recoveredValue140 = (int)(recoveredValue6);
                           recoveredValue79 = recoveredValue138;
                           recoveredValue80 = recoveredValue139;
                           recoveredValue81 = recoveredValue140;
                           continue looprecoveredValue82;
                        }
                     }
                  }
               }
            }
         }
      } else {
         int recoveredValue141 = 1;
         com.spire.presentation.packages.sprwvn recoveredValue143 = new com.spire.presentation.packages.sprwvn();
         com.spire.presentation.packages.sprwvn recoveredValue144 = recoveredValue143;
         com.spire.presentation.packages.sprhor recoveredValue145 = ((com.spire.presentation.packages.sproqr)(this)).spr_u2031_;
         com.spire.presentation.packages.sproqr.spr_u2446__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue145), (com.spire.presentation.packages.sprwvn)(recoveredValue144), (boolean)(((1 & 1) != 0)));
         int recoveredValue146 = ((com.spire.presentation.packages.sprwvn)(recoveredValue144)).size();
         int recoveredValue147 = recoveredValue146;
         int recoveredValue148 = 0;
         if (recoveredValue141 == 0) {
            int recoveredValue149 = 0;
            int recoveredValue150 = (int)(recoveredValue148);
            int recoveredValue151 = (int)(recoveredValue149);
            int recoveredValue152 = (int)(recoveredValue141);
            looprecoveredValue153: while (true) {
               if (recoveredValue152 == 0) {
                  if (recoveredValue151 >= recoveredValue147) {
                     com.spire.presentation.packages.sprykr recoveredValue155 = new com.spire.presentation.packages.sprykr();
                     ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).sort((java.util.Comparator)(recoveredValue155));
                     return (com.spire.presentation.packages.sprwvn)(recoveredValue2);
                  } else {
                     java.lang.Object recoveredValue156 = ((com.spire.presentation.packages.sprwvn)(recoveredValue144)).get((int)(recoveredValue151));
                     com.spire.presentation.packages.sprhor recoveredValue157 = (com.spire.presentation.packages.sprhor)(recoveredValue156);
                     com.spire.presentation.packages.sprglr recoveredValue158 = ((com.spire.presentation.packages.sprhor)(recoveredValue157)).spr_u2593__u253E_();
                     com.spire.presentation.packages.sprglr recoveredValue159 = recoveredValue158;
                     com.spire.presentation.ShapeNode recoveredValue160 = ((com.spire.presentation.packages.sprglr)(recoveredValue158)).spr_u2582__u2520_();
                     if (recoveredValue160 == null) {
                        if (recoveredValue141 == 0) {
                           int recoveredValue161 = (recoveredValue151 + 1);
                           int recoveredValue162 = recoveredValue161;
                           int recoveredValue163 = (int)(recoveredValue150);
                           int recoveredValue164 = (int)(recoveredValue162);
                           int recoveredValue165 = (int)(recoveredValue141);
                           recoveredValue150 = recoveredValue163;
                           recoveredValue151 = recoveredValue164;
                           recoveredValue152 = recoveredValue165;
                           continue looprecoveredValue153;
                        } else {
                           int recoveredValue166 = (recoveredValue151 + -1);
                           int recoveredValue167 = recoveredValue166;
                           int recoveredValue168 = (int)(recoveredValue150);
                           int recoveredValue169 = (int)(recoveredValue167);
                           int recoveredValue170 = (int)(recoveredValue141);
                           recoveredValue150 = recoveredValue168;
                           recoveredValue151 = recoveredValue169;
                           recoveredValue152 = recoveredValue170;
                           continue looprecoveredValue153;
                        }
                     } else {
                        boolean recoveredValue171 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).add((java.lang.Object)(recoveredValue159));
                        int recoveredValue172 = recoveredValue150 + (1);
                        ((com.spire.presentation.packages.sprglr)(recoveredValue159)).spr_u25A9__u253E_((int)(recoveredValue150));
                        if (recoveredValue141 == 0) {
                           int recoveredValue173 = (recoveredValue151 + 1);
                           int recoveredValue174 = recoveredValue173;
                           int recoveredValue175 = (int)(recoveredValue172);
                           int recoveredValue176 = (int)(recoveredValue174);
                           int recoveredValue177 = (int)(recoveredValue141);
                           recoveredValue150 = recoveredValue175;
                           recoveredValue151 = recoveredValue176;
                           recoveredValue152 = recoveredValue177;
                           continue looprecoveredValue153;
                        } else {
                           int recoveredValue178 = (recoveredValue151 + -1);
                           int recoveredValue179 = recoveredValue178;
                           int recoveredValue180 = (int)(recoveredValue172);
                           int recoveredValue181 = (int)(recoveredValue179);
                           int recoveredValue182 = (int)(recoveredValue141);
                           recoveredValue150 = recoveredValue180;
                           recoveredValue151 = recoveredValue181;
                           recoveredValue152 = recoveredValue182;
                           continue looprecoveredValue153;
                        }
                     }
                  }
               } else {
                  if (recoveredValue151 < 0) {
                     com.spire.presentation.packages.sprykr recoveredValue184 = new com.spire.presentation.packages.sprykr();
                     ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).sort((java.util.Comparator)(recoveredValue184));
                     return (com.spire.presentation.packages.sprwvn)(recoveredValue2);
                  } else {
                     java.lang.Object recoveredValue185 = ((com.spire.presentation.packages.sprwvn)(recoveredValue144)).get((int)(recoveredValue151));
                     com.spire.presentation.packages.sprhor recoveredValue186 = (com.spire.presentation.packages.sprhor)(recoveredValue185);
                     com.spire.presentation.packages.sprglr recoveredValue187 = ((com.spire.presentation.packages.sprhor)(recoveredValue186)).spr_u2593__u253E_();
                     com.spire.presentation.packages.sprglr recoveredValue188 = recoveredValue187;
                     com.spire.presentation.ShapeNode recoveredValue189 = ((com.spire.presentation.packages.sprglr)(recoveredValue187)).spr_u2582__u2520_();
                     if (recoveredValue189 == null) {
                        if (recoveredValue141 == 0) {
                           int recoveredValue190 = (recoveredValue151 + 1);
                           int recoveredValue191 = recoveredValue190;
                           int recoveredValue192 = (int)(recoveredValue150);
                           int recoveredValue193 = (int)(recoveredValue191);
                           int recoveredValue194 = (int)(recoveredValue141);
                           recoveredValue150 = recoveredValue192;
                           recoveredValue151 = recoveredValue193;
                           recoveredValue152 = recoveredValue194;
                           continue looprecoveredValue153;
                        } else {
                           int recoveredValue195 = (recoveredValue151 + -1);
                           int recoveredValue196 = recoveredValue195;
                           int recoveredValue197 = (int)(recoveredValue150);
                           int recoveredValue198 = (int)(recoveredValue196);
                           int recoveredValue199 = (int)(recoveredValue141);
                           recoveredValue150 = recoveredValue197;
                           recoveredValue151 = recoveredValue198;
                           recoveredValue152 = recoveredValue199;
                           continue looprecoveredValue153;
                        }
                     } else {
                        boolean recoveredValue200 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).add((java.lang.Object)(recoveredValue188));
                        int recoveredValue201 = recoveredValue150 + (1);
                        ((com.spire.presentation.packages.sprglr)(recoveredValue188)).spr_u25A9__u253E_((int)(recoveredValue150));
                        if (recoveredValue141 == 0) {
                           int recoveredValue202 = (recoveredValue151 + 1);
                           int recoveredValue203 = recoveredValue202;
                           int recoveredValue204 = (int)(recoveredValue201);
                           int recoveredValue205 = (int)(recoveredValue203);
                           int recoveredValue206 = (int)(recoveredValue141);
                           recoveredValue150 = recoveredValue204;
                           recoveredValue151 = recoveredValue205;
                           recoveredValue152 = recoveredValue206;
                           continue looprecoveredValue153;
                        } else {
                           int recoveredValue207 = (recoveredValue151 + -1);
                           int recoveredValue208 = recoveredValue207;
                           int recoveredValue209 = (int)(recoveredValue201);
                           int recoveredValue210 = (int)(recoveredValue208);
                           int recoveredValue211 = (int)(recoveredValue141);
                           recoveredValue150 = recoveredValue209;
                           recoveredValue151 = recoveredValue210;
                           recoveredValue152 = recoveredValue211;
                           continue looprecoveredValue153;
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue212 = (recoveredValue147 - 1);
            int recoveredValue213 = recoveredValue212;
            int recoveredValue214 = (int)(recoveredValue148);
            int recoveredValue215 = (int)(recoveredValue213);
            int recoveredValue216 = (int)(recoveredValue141);
            looprecoveredValue217: while (true) {
               if (recoveredValue216 == 0) {
                  if (recoveredValue215 >= recoveredValue147) {
                     com.spire.presentation.packages.sprykr recoveredValue219 = new com.spire.presentation.packages.sprykr();
                     ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).sort((java.util.Comparator)(recoveredValue219));
                     return (com.spire.presentation.packages.sprwvn)(recoveredValue2);
                  } else {
                     java.lang.Object recoveredValue220 = ((com.spire.presentation.packages.sprwvn)(recoveredValue144)).get((int)(recoveredValue215));
                     com.spire.presentation.packages.sprhor recoveredValue221 = (com.spire.presentation.packages.sprhor)(recoveredValue220);
                     com.spire.presentation.packages.sprglr recoveredValue222 = ((com.spire.presentation.packages.sprhor)(recoveredValue221)).spr_u2593__u253E_();
                     com.spire.presentation.packages.sprglr recoveredValue223 = recoveredValue222;
                     com.spire.presentation.ShapeNode recoveredValue224 = ((com.spire.presentation.packages.sprglr)(recoveredValue222)).spr_u2582__u2520_();
                     if (recoveredValue224 == null) {
                        if (recoveredValue141 == 0) {
                           int recoveredValue225 = (recoveredValue215 + 1);
                           int recoveredValue226 = recoveredValue225;
                           int recoveredValue227 = (int)(recoveredValue214);
                           int recoveredValue228 = (int)(recoveredValue226);
                           int recoveredValue229 = (int)(recoveredValue141);
                           recoveredValue214 = recoveredValue227;
                           recoveredValue215 = recoveredValue228;
                           recoveredValue216 = recoveredValue229;
                           continue looprecoveredValue217;
                        } else {
                           int recoveredValue230 = (recoveredValue215 + -1);
                           int recoveredValue231 = recoveredValue230;
                           int recoveredValue232 = (int)(recoveredValue214);
                           int recoveredValue233 = (int)(recoveredValue231);
                           int recoveredValue234 = (int)(recoveredValue141);
                           recoveredValue214 = recoveredValue232;
                           recoveredValue215 = recoveredValue233;
                           recoveredValue216 = recoveredValue234;
                           continue looprecoveredValue217;
                        }
                     } else {
                        boolean recoveredValue235 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).add((java.lang.Object)(recoveredValue223));
                        int recoveredValue236 = recoveredValue214 + (1);
                        ((com.spire.presentation.packages.sprglr)(recoveredValue223)).spr_u25A9__u253E_((int)(recoveredValue214));
                        if (recoveredValue141 == 0) {
                           int recoveredValue237 = (recoveredValue215 + 1);
                           int recoveredValue238 = recoveredValue237;
                           int recoveredValue239 = (int)(recoveredValue236);
                           int recoveredValue240 = (int)(recoveredValue238);
                           int recoveredValue241 = (int)(recoveredValue141);
                           recoveredValue214 = recoveredValue239;
                           recoveredValue215 = recoveredValue240;
                           recoveredValue216 = recoveredValue241;
                           continue looprecoveredValue217;
                        } else {
                           int recoveredValue242 = (recoveredValue215 + -1);
                           int recoveredValue243 = recoveredValue242;
                           int recoveredValue244 = (int)(recoveredValue236);
                           int recoveredValue245 = (int)(recoveredValue243);
                           int recoveredValue246 = (int)(recoveredValue141);
                           recoveredValue214 = recoveredValue244;
                           recoveredValue215 = recoveredValue245;
                           recoveredValue216 = recoveredValue246;
                           continue looprecoveredValue217;
                        }
                     }
                  }
               } else {
                  if (recoveredValue215 < 0) {
                     com.spire.presentation.packages.sprykr recoveredValue248 = new com.spire.presentation.packages.sprykr();
                     ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).sort((java.util.Comparator)(recoveredValue248));
                     return (com.spire.presentation.packages.sprwvn)(recoveredValue2);
                  } else {
                     java.lang.Object recoveredValue249 = ((com.spire.presentation.packages.sprwvn)(recoveredValue144)).get((int)(recoveredValue215));
                     com.spire.presentation.packages.sprhor recoveredValue250 = (com.spire.presentation.packages.sprhor)(recoveredValue249);
                     com.spire.presentation.packages.sprglr recoveredValue251 = ((com.spire.presentation.packages.sprhor)(recoveredValue250)).spr_u2593__u253E_();
                     com.spire.presentation.packages.sprglr recoveredValue252 = recoveredValue251;
                     com.spire.presentation.ShapeNode recoveredValue253 = ((com.spire.presentation.packages.sprglr)(recoveredValue251)).spr_u2582__u2520_();
                     if (recoveredValue253 == null) {
                        if (recoveredValue141 == 0) {
                           int recoveredValue254 = (recoveredValue215 + 1);
                           int recoveredValue255 = recoveredValue254;
                           int recoveredValue256 = (int)(recoveredValue214);
                           int recoveredValue257 = (int)(recoveredValue255);
                           int recoveredValue258 = (int)(recoveredValue141);
                           recoveredValue214 = recoveredValue256;
                           recoveredValue215 = recoveredValue257;
                           recoveredValue216 = recoveredValue258;
                           continue looprecoveredValue217;
                        } else {
                           int recoveredValue259 = (recoveredValue215 + -1);
                           int recoveredValue260 = recoveredValue259;
                           int recoveredValue261 = (int)(recoveredValue214);
                           int recoveredValue262 = (int)(recoveredValue260);
                           int recoveredValue263 = (int)(recoveredValue141);
                           recoveredValue214 = recoveredValue261;
                           recoveredValue215 = recoveredValue262;
                           recoveredValue216 = recoveredValue263;
                           continue looprecoveredValue217;
                        }
                     } else {
                        boolean recoveredValue264 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).add((java.lang.Object)(recoveredValue252));
                        int recoveredValue265 = recoveredValue214 + (1);
                        ((com.spire.presentation.packages.sprglr)(recoveredValue252)).spr_u25A9__u253E_((int)(recoveredValue214));
                        if (recoveredValue141 == 0) {
                           int recoveredValue266 = (recoveredValue215 + 1);
                           int recoveredValue267 = recoveredValue266;
                           int recoveredValue268 = (int)(recoveredValue265);
                           int recoveredValue269 = (int)(recoveredValue267);
                           int recoveredValue270 = (int)(recoveredValue141);
                           recoveredValue214 = recoveredValue268;
                           recoveredValue215 = recoveredValue269;
                           recoveredValue216 = recoveredValue270;
                           continue looprecoveredValue217;
                        } else {
                           int recoveredValue271 = (recoveredValue215 + -1);
                           int recoveredValue272 = recoveredValue271;
                           int recoveredValue273 = (int)(recoveredValue265);
                           int recoveredValue274 = (int)(recoveredValue272);
                           int recoveredValue275 = (int)(recoveredValue141);
                           recoveredValue214 = recoveredValue273;
                           recoveredValue215 = recoveredValue274;
                           recoveredValue216 = recoveredValue275;
                           continue looprecoveredValue217;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static void spr_u2446__u253C_(com.spire.presentation.packages.sprhor arg0, com.spire.presentation.packages.sprwvn arg1, boolean arg2) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprwvn)(arg1)).add((java.lang.Object)(arg0));
      if ((arg2 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sproor recoveredValue1 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
         java.util.Iterator recoveredValue2 = ((java.lang.Iterable)(recoveredValue1)).iterator();
         java.util.Iterator recoveredValue3 = recoveredValue2;
         java.util.Iterator recoveredValue4 = (java.util.Iterator)(recoveredValue2);
         looprecoveredValue5: while (true) {
            boolean recoveredValue6 = ((java.util.Iterator)(recoveredValue4)).hasNext();
            if ((recoveredValue6 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue7 = ((java.util.Iterator)(recoveredValue3)).next();
               com.spire.presentation.packages.sprhor recoveredValue8 = (com.spire.presentation.packages.sprhor)(recoveredValue7);
               com.spire.presentation.packages.sprhor recoveredValue9 = recoveredValue8;
               com.spire.presentation.packages.sproqr.spr_u2446__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue9), (com.spire.presentation.packages.sprwvn)(arg1), (boolean)(arg2));
               java.util.Iterator recoveredValue10 = (java.util.Iterator)(recoveredValue3);
               recoveredValue4 = recoveredValue10;
               continue looprecoveredValue5;
            }
         }
      } else {
         com.spire.presentation.packages.sproor recoveredValue11 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
         java.util.Iterator recoveredValue12 = ((java.lang.Iterable)(recoveredValue11)).iterator();
         java.util.Iterator recoveredValue13 = recoveredValue12;
         looprecoveredValue14: while (true) {
            boolean recoveredValue15 = ((java.util.Iterator)(recoveredValue13)).hasNext();
            if ((recoveredValue15 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sproor recoveredValue16 = ((com.spire.presentation.packages.sprhor)(arg0)).spr_u21C7__u2018_();
               java.util.Iterator recoveredValue17 = ((java.lang.Iterable)(recoveredValue16)).iterator();
               java.util.Iterator recoveredValue18 = recoveredValue17;
               looprecoveredValue19: while (true) {
                  boolean recoveredValue20 = ((java.util.Iterator)(recoveredValue18)).hasNext();
                  if ((recoveredValue20 ? 1 : 0) == 0) {
                     return;
                  } else {
                     java.lang.Object recoveredValue21 = ((java.util.Iterator)(recoveredValue18)).next();
                     com.spire.presentation.packages.sprhor recoveredValue22 = (com.spire.presentation.packages.sprhor)(recoveredValue21);
                     com.spire.presentation.packages.sprhor recoveredValue23 = recoveredValue22;
                     com.spire.presentation.packages.sprglr recoveredValue24 = ((com.spire.presentation.packages.sprhor)(recoveredValue22)).spr_u2593__u253E_();
                     boolean recoveredValue25 = ((com.spire.presentation.packages.sprglr)(recoveredValue24)).spr_u253F__u2516_();
                     if ((recoveredValue25 ? 1 : 0) == 0) {
                        continue looprecoveredValue19;
                     } else {
                        com.spire.presentation.packages.sprwnr recoveredValue26 = ((com.spire.presentation.packages.sprhor)(recoveredValue23)).spr_u250F_();
                        boolean recoveredValue27 = (recoveredValue26 instanceof com.spire.presentation.packages.sprrrr);
                        if ((recoveredValue27 ? 1 : 0) == 0) {
                           continue looprecoveredValue19;
                        } else {
                           com.spire.presentation.packages.sproqr.spr_u2446__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue23), (com.spire.presentation.packages.sprwvn)(arg1), (boolean)(arg2));
                           continue looprecoveredValue19;
                        }
                     }
                  }
               }
            } else {
               java.lang.Object recoveredValue28 = ((java.util.Iterator)(recoveredValue13)).next();
               com.spire.presentation.packages.sprhor recoveredValue29 = (com.spire.presentation.packages.sprhor)(recoveredValue28);
               com.spire.presentation.packages.sprhor recoveredValue30 = recoveredValue29;
               com.spire.presentation.packages.sprglr recoveredValue31 = ((com.spire.presentation.packages.sprhor)(recoveredValue29)).spr_u2593__u253E_();
               boolean recoveredValue32 = ((com.spire.presentation.packages.sprglr)(recoveredValue31)).spr_u253F__u2516_();
               if ((recoveredValue32 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sproqr.spr_u2446__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue30), (com.spire.presentation.packages.sprwvn)(arg1), (boolean)(arg2));
                  continue looprecoveredValue14;
               } else {
                  com.spire.presentation.packages.sprwnr recoveredValue33 = ((com.spire.presentation.packages.sprhor)(recoveredValue30)).spr_u250F_();
                  boolean recoveredValue34 = (recoveredValue33 instanceof com.spire.presentation.packages.sprrrr);
                  if ((recoveredValue34 ? 1 : 0) != 0) {
                     continue looprecoveredValue14;
                  } else {
                     com.spire.presentation.packages.sproqr.spr_u2446__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue30), (com.spire.presentation.packages.sprwvn)(arg1), (boolean)(arg2));
                     continue looprecoveredValue14;
                  }
               }
            }
         }
      }
   }

   private void spr_u251E__u253C_(com.spire.presentation.packages.sprair arg0, com.spire.presentation.packages.sprglr arg1, com.spire.presentation.packages.sprlmr arg2, int arg3, int arg4) {
      com.spire.presentation.packages.sprhor recoveredValue0 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_u2504__u21C7_();
      com.spire.presentation.packages.sprair recoveredValue1 = ((com.spire.presentation.packages.sprhor)(recoveredValue0)).spr_u25D0__u253C_();
      com.spire.presentation.packages.sprzmr recoveredValue2 = ((com.spire.presentation.packages.sprair)(recoveredValue1)).spr_u201C__u2540_();
      java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprzmr)(recoveredValue2)).spr_u2154__u253E_();
      java.lang.String recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.spremr recoveredValue5 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
      ((com.spire.presentation.packages.spremr)(recoveredValue5)).spr_u253F__u253F_();
      boolean recoveredValue6 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue4));
      if ((recoveredValue6 ? 1 : 0) != 0) {
         joinrecoveredValue7: {
   if (arg0 == null) {
            
            break joinrecoveredValue7;
         } else {
            com.spire.presentation.packages.spremr recoveredValue9 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
            com.spire.presentation.drawing.FillFormat recoveredValue10 = ((com.spire.presentation.packages.spremr)(recoveredValue9)).spr_u2533__u253F_();
            com.spire.presentation.drawing.ColorFormat recoveredValue11 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue10)).getSolidColor();
            com.spire.presentation.packages.sprmqja recoveredValue12 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue11)).spr_u2121__u2539_();
            com.spire.presentation.packages.sprmqja recoveredValue13 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(0), (int)(255), (int)(255), (int)(255));
            if (((java.lang.Object)(recoveredValue12)) != ((java.lang.Object)(recoveredValue13))) {
               
               break joinrecoveredValue7;
            } else {
               com.spire.presentation.packages.sprecz recoveredValue15 = ((com.spire.presentation.packages.sprair)(arg0)).spr_u203B_;
               com.spire.presentation.packages.sprecz recoveredValue16 = recoveredValue15;
               java.lang.String recoveredValue17 = "solidFill";
               java.lang.String recoveredValue18 = "http://schemas.openxmlformats.org/drawingml/2006/main";
               com.spire.presentation.packages.sprhfr recoveredValue19 = ((com.spire.presentation.packages.sprhfr)(recoveredValue15)).spr_u2120__u253A_((java.lang.String)(recoveredValue17), (java.lang.String)(recoveredValue18));
               com.spire.presentation.packages.sprhfr recoveredValue20 = recoveredValue19;
               if (recoveredValue19 == null) {
                  
                  break joinrecoveredValue7;
               } else {
                  java.lang.String recoveredValue22 = "schemeClr";
                  java.lang.String recoveredValue23 = "http://schemas.openxmlformats.org/drawingml/2006/main";
                  com.spire.presentation.packages.sprhfr recoveredValue24 = ((com.spire.presentation.packages.sprhfr)(recoveredValue20)).spr_u2120__u253A_((java.lang.String)(recoveredValue22), (java.lang.String)(recoveredValue23));
                  com.spire.presentation.packages.sprhfr recoveredValue25 = recoveredValue24;
                  if (recoveredValue24 == null) {
                     
                     break joinrecoveredValue7;
                  } else {
                     java.lang.String recoveredValue27 = "val";
                     java.lang.String recoveredValue28 = ((com.spire.presentation.packages.sprhfr)(recoveredValue25)).spr_u251B__u253B_((java.lang.String)(recoveredValue27));
                     java.lang.String recoveredValue29 = recoveredValue28;
                     com.spire.presentation.packages.sprwgr recoveredValue30 = ((com.spire.presentation.packages.sproqr)(this)).spr_u2504__u21C7_();
                     com.spire.presentation.ActiveSlide recoveredValue31 = ((com.spire.presentation.packages.sprwgr)(recoveredValue30)).getParent();
                     com.spire.presentation.Theme recoveredValue32 = ((com.spire.presentation.ActiveSlide)(recoveredValue31)).getTheme();
                     com.spire.presentation.Theme recoveredValue33 = recoveredValue32;
                     java.lang.String recoveredValue34 = "";
                     boolean recoveredValue35 = ((java.lang.String)(recoveredValue34)).equals((java.lang.Object)(recoveredValue29));
                     if ((recoveredValue35 ? 1 : 0) != 0) {
                        
                        break joinrecoveredValue7;
                     } else {
                        com.spire.presentation.packages.spremr recoveredValue37 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
                        com.spire.presentation.drawing.FillFormat recoveredValue38 = ((com.spire.presentation.packages.spremr)(recoveredValue37)).spr_u2533__u253F_();
                        com.spire.presentation.drawing.ColorFormat recoveredValue39 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue38)).getSolidColor();
                        com.spire.presentation.drawing.ColorScheme recoveredValue40 = ((com.spire.presentation.Theme)(recoveredValue33)).getColorScheme();
                        com.spire.presentation.drawing.ColorFormat recoveredValue41 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue40)).spr_u21C6__u253B_((java.lang.String)(recoveredValue29));
                        ((com.spire.presentation.drawing.ColorFormat)(recoveredValue39)).spr_u25A4__u2547_((com.spire.presentation.drawing.ColorFormat)(recoveredValue41));
                        
                        break joinrecoveredValue7;
                     }
                  }
               }
            }
         }
         }
         boolean recoveredValue43 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_u253F__u2516_();
         joinrecoveredValue44: {
   if ((recoveredValue43 ? 1 : 0) == 0) {
            
            break joinrecoveredValue44;
         } else {
            com.spire.presentation.packages.spremr recoveredValue46 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
            com.spire.presentation.drawing.FillFormat recoveredValue47 = ((com.spire.presentation.packages.spremr)(recoveredValue46)).spr_u2533__u253F_();
            com.spire.presentation.drawing.FillFormatType recoveredValue48 = com.spire.presentation.drawing.FillFormatType.NONE;
            ((com.spire.presentation.drawing.FillFormat)(recoveredValue47)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue48));
            com.spire.presentation.packages.spremr recoveredValue49 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
            com.spire.presentation.TextLineFormat recoveredValue50 = ((com.spire.presentation.packages.spremr)(recoveredValue49)).spr_u322C__u20DD__u253E_();
            com.spire.presentation.drawing.LineFillFormat recoveredValue51 = ((com.spire.presentation.TextLineFormat)(recoveredValue50)).getFillFormat();
            com.spire.presentation.drawing.FillFormatType recoveredValue52 = com.spire.presentation.drawing.FillFormatType.NONE;
            ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue51)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue52));
            
            break joinrecoveredValue44;
         }
         }
         boolean recoveredValue54 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_u2516__u253F_();
         joinrecoveredValue55: {
   if ((recoveredValue54 ? 1 : 0) == 0) {
            
            break joinrecoveredValue55;
         } else {
            com.spire.presentation.packages.spremr recoveredValue57 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
            com.spire.presentation.drawing.FillFormat recoveredValue58 = ((com.spire.presentation.packages.spremr)(recoveredValue57)).spr_u2533__u253F_();
            com.spire.presentation.drawing.FillFormatType recoveredValue59 = com.spire.presentation.drawing.FillFormatType.NONE;
            ((com.spire.presentation.drawing.FillFormat)(recoveredValue58)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue59));
            
            break joinrecoveredValue55;
         }
         }
         return;
      } else {
         com.spire.presentation.packages.sprpjr recoveredValue61 = ((com.spire.presentation.packages.sprbgr)(arg2)).spr_u203C_;
         java.util.Iterator recoveredValue62 = ((java.lang.Iterable)(recoveredValue61)).iterator();
         java.util.Iterator recoveredValue63 = recoveredValue62;
         looprecoveredValue64: while (true) {
            boolean recoveredValue65 = ((java.util.Iterator)(recoveredValue63)).hasNext();
            if ((recoveredValue65 ? 1 : 0) == 0) {
               joinrecoveredValue66: {
         if (arg0 == null) {
                  
                  break joinrecoveredValue66;
               } else {
                  com.spire.presentation.packages.spremr recoveredValue68 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
                  com.spire.presentation.drawing.FillFormat recoveredValue69 = ((com.spire.presentation.packages.spremr)(recoveredValue68)).spr_u2533__u253F_();
                  com.spire.presentation.drawing.ColorFormat recoveredValue70 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue69)).getSolidColor();
                  com.spire.presentation.packages.sprmqja recoveredValue71 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue70)).spr_u2121__u2539_();
                  com.spire.presentation.packages.sprmqja recoveredValue72 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(0), (int)(255), (int)(255), (int)(255));
                  if (((java.lang.Object)(recoveredValue71)) != ((java.lang.Object)(recoveredValue72))) {
                     
                     break joinrecoveredValue66;
                  } else {
                     com.spire.presentation.packages.sprecz recoveredValue74 = ((com.spire.presentation.packages.sprair)(arg0)).spr_u203B_;
                     com.spire.presentation.packages.sprecz recoveredValue75 = recoveredValue74;
                     java.lang.String recoveredValue76 = "solidFill";
                     java.lang.String recoveredValue77 = "http://schemas.openxmlformats.org/drawingml/2006/main";
                     com.spire.presentation.packages.sprhfr recoveredValue78 = ((com.spire.presentation.packages.sprhfr)(recoveredValue74)).spr_u2120__u253A_((java.lang.String)(recoveredValue76), (java.lang.String)(recoveredValue77));
                     com.spire.presentation.packages.sprhfr recoveredValue79 = recoveredValue78;
                     if (recoveredValue78 == null) {
                        
                        break joinrecoveredValue66;
                     } else {
                        java.lang.String recoveredValue81 = "schemeClr";
                        java.lang.String recoveredValue82 = "http://schemas.openxmlformats.org/drawingml/2006/main";
                        com.spire.presentation.packages.sprhfr recoveredValue83 = ((com.spire.presentation.packages.sprhfr)(recoveredValue79)).spr_u2120__u253A_((java.lang.String)(recoveredValue81), (java.lang.String)(recoveredValue82));
                        com.spire.presentation.packages.sprhfr recoveredValue84 = recoveredValue83;
                        if (recoveredValue83 == null) {
                           
                           break joinrecoveredValue66;
                        } else {
                           java.lang.String recoveredValue86 = "val";
                           java.lang.String recoveredValue87 = ((com.spire.presentation.packages.sprhfr)(recoveredValue84)).spr_u251B__u253B_((java.lang.String)(recoveredValue86));
                           java.lang.String recoveredValue88 = recoveredValue87;
                           com.spire.presentation.packages.sprwgr recoveredValue89 = ((com.spire.presentation.packages.sproqr)(this)).spr_u2504__u21C7_();
                           com.spire.presentation.ActiveSlide recoveredValue90 = ((com.spire.presentation.packages.sprwgr)(recoveredValue89)).getParent();
                           com.spire.presentation.Theme recoveredValue91 = ((com.spire.presentation.ActiveSlide)(recoveredValue90)).getTheme();
                           com.spire.presentation.Theme recoveredValue92 = recoveredValue91;
                           java.lang.String recoveredValue93 = "";
                           boolean recoveredValue94 = ((java.lang.String)(recoveredValue93)).equals((java.lang.Object)(recoveredValue88));
                           if ((recoveredValue94 ? 1 : 0) != 0) {
                              
                              break joinrecoveredValue66;
                           } else {
                              com.spire.presentation.packages.spremr recoveredValue96 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
                              com.spire.presentation.drawing.FillFormat recoveredValue97 = ((com.spire.presentation.packages.spremr)(recoveredValue96)).spr_u2533__u253F_();
                              com.spire.presentation.drawing.ColorFormat recoveredValue98 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue97)).getSolidColor();
                              com.spire.presentation.drawing.ColorScheme recoveredValue99 = ((com.spire.presentation.Theme)(recoveredValue92)).getColorScheme();
                              com.spire.presentation.drawing.ColorFormat recoveredValue100 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue99)).spr_u21C6__u253B_((java.lang.String)(recoveredValue88));
                              ((com.spire.presentation.drawing.ColorFormat)(recoveredValue98)).spr_u25A4__u2547_((com.spire.presentation.drawing.ColorFormat)(recoveredValue100));
                              
                              break joinrecoveredValue66;
                           }
                        }
                     }
                  }
               }
               }
               boolean recoveredValue102 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_u253F__u2516_();
               joinrecoveredValue103: {
         if ((recoveredValue102 ? 1 : 0) == 0) {
                  
                  break joinrecoveredValue103;
               } else {
                  com.spire.presentation.packages.spremr recoveredValue105 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
                  com.spire.presentation.drawing.FillFormat recoveredValue106 = ((com.spire.presentation.packages.spremr)(recoveredValue105)).spr_u2533__u253F_();
                  com.spire.presentation.drawing.FillFormatType recoveredValue107 = com.spire.presentation.drawing.FillFormatType.NONE;
                  ((com.spire.presentation.drawing.FillFormat)(recoveredValue106)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue107));
                  com.spire.presentation.packages.spremr recoveredValue108 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
                  com.spire.presentation.TextLineFormat recoveredValue109 = ((com.spire.presentation.packages.spremr)(recoveredValue108)).spr_u322C__u20DD__u253E_();
                  com.spire.presentation.drawing.LineFillFormat recoveredValue110 = ((com.spire.presentation.TextLineFormat)(recoveredValue109)).getFillFormat();
                  com.spire.presentation.drawing.FillFormatType recoveredValue111 = com.spire.presentation.drawing.FillFormatType.NONE;
                  ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue110)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue111));
                  
                  break joinrecoveredValue103;
               }
               }
               boolean recoveredValue113 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_u2516__u253F_();
               joinrecoveredValue114: {
         if ((recoveredValue113 ? 1 : 0) == 0) {
                  
                  break joinrecoveredValue114;
               } else {
                  com.spire.presentation.packages.spremr recoveredValue116 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
                  com.spire.presentation.drawing.FillFormat recoveredValue117 = ((com.spire.presentation.packages.spremr)(recoveredValue116)).spr_u2533__u253F_();
                  com.spire.presentation.drawing.FillFormatType recoveredValue118 = com.spire.presentation.drawing.FillFormatType.NONE;
                  ((com.spire.presentation.drawing.FillFormat)(recoveredValue117)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue118));
                  
                  break joinrecoveredValue114;
               }
               }
               return;
            } else {
               java.lang.Object recoveredValue120 = ((java.util.Iterator)(recoveredValue63)).next();
               com.spire.presentation.packages.sprbgr recoveredValue121 = (com.spire.presentation.packages.sprbgr)((java.lang.Object)(recoveredValue120));
               com.spire.presentation.packages.sprbgr recoveredValue122 = recoveredValue121;
               java.lang.Class recoveredValue123 = com.spire.presentation.packages.sprunr.class;
               java.lang.Object recoveredValue124 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue121), (java.lang.Class)(recoveredValue123));
               com.spire.presentation.packages.sprunr recoveredValue125 = (com.spire.presentation.packages.sprunr)((java.lang.Object)(recoveredValue124));
               com.spire.presentation.packages.sprunr recoveredValue126 = recoveredValue125;
               if (recoveredValue125 == null) {
                  continue looprecoveredValue64;
               } else {
                  java.lang.String recoveredValue127 = ((com.spire.presentation.packages.sprunr)(recoveredValue126)).spr_u203C_;
                  boolean recoveredValue128 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue127), (java.lang.String)(recoveredValue4));
                  if ((recoveredValue128 ? 1 : 0) == 0) {
                     continue looprecoveredValue64;
                  } else {
                     com.spire.presentation.packages.sprpjr recoveredValue129 = ((com.spire.presentation.packages.sprbgr)(recoveredValue126)).spr_u203C_;
                     java.util.Iterator recoveredValue130 = ((java.lang.Iterable)(recoveredValue129)).iterator();
                     java.util.Iterator recoveredValue131 = recoveredValue130;
                     looprecoveredValue132: while (true) {
                        boolean recoveredValue133 = ((java.util.Iterator)(recoveredValue131)).hasNext();
                        if ((recoveredValue133 ? 1 : 0) == 0) {
                           joinrecoveredValue134: {
                     if (arg0 == null) {
                              
                              break joinrecoveredValue134;
                           } else {
                              com.spire.presentation.packages.spremr recoveredValue136 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
                              com.spire.presentation.drawing.FillFormat recoveredValue137 = ((com.spire.presentation.packages.spremr)(recoveredValue136)).spr_u2533__u253F_();
                              com.spire.presentation.drawing.ColorFormat recoveredValue138 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue137)).getSolidColor();
                              com.spire.presentation.packages.sprmqja recoveredValue139 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue138)).spr_u2121__u2539_();
                              com.spire.presentation.packages.sprmqja recoveredValue140 = com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(0), (int)(255), (int)(255), (int)(255));
                              if (((java.lang.Object)(recoveredValue139)) != ((java.lang.Object)(recoveredValue140))) {
                                 
                                 break joinrecoveredValue134;
                              } else {
                                 com.spire.presentation.packages.sprecz recoveredValue142 = ((com.spire.presentation.packages.sprair)(arg0)).spr_u203B_;
                                 com.spire.presentation.packages.sprecz recoveredValue143 = recoveredValue142;
                                 java.lang.String recoveredValue144 = "solidFill";
                                 java.lang.String recoveredValue145 = "http://schemas.openxmlformats.org/drawingml/2006/main";
                                 com.spire.presentation.packages.sprhfr recoveredValue146 = ((com.spire.presentation.packages.sprhfr)(recoveredValue142)).spr_u2120__u253A_((java.lang.String)(recoveredValue144), (java.lang.String)(recoveredValue145));
                                 com.spire.presentation.packages.sprhfr recoveredValue147 = recoveredValue146;
                                 if (recoveredValue146 == null) {
                                    
                                    break joinrecoveredValue134;
                                 } else {
                                    java.lang.String recoveredValue149 = "schemeClr";
                                    java.lang.String recoveredValue150 = "http://schemas.openxmlformats.org/drawingml/2006/main";
                                    com.spire.presentation.packages.sprhfr recoveredValue151 = ((com.spire.presentation.packages.sprhfr)(recoveredValue147)).spr_u2120__u253A_((java.lang.String)(recoveredValue149), (java.lang.String)(recoveredValue150));
                                    com.spire.presentation.packages.sprhfr recoveredValue152 = recoveredValue151;
                                    if (recoveredValue151 == null) {
                                       
                                       break joinrecoveredValue134;
                                    } else {
                                       java.lang.String recoveredValue154 = "val";
                                       java.lang.String recoveredValue155 = ((com.spire.presentation.packages.sprhfr)(recoveredValue152)).spr_u251B__u253B_((java.lang.String)(recoveredValue154));
                                       java.lang.String recoveredValue156 = recoveredValue155;
                                       com.spire.presentation.packages.sprwgr recoveredValue157 = ((com.spire.presentation.packages.sproqr)(this)).spr_u2504__u21C7_();
                                       com.spire.presentation.ActiveSlide recoveredValue158 = ((com.spire.presentation.packages.sprwgr)(recoveredValue157)).getParent();
                                       com.spire.presentation.Theme recoveredValue159 = ((com.spire.presentation.ActiveSlide)(recoveredValue158)).getTheme();
                                       com.spire.presentation.Theme recoveredValue160 = recoveredValue159;
                                       java.lang.String recoveredValue161 = "";
                                       boolean recoveredValue162 = ((java.lang.String)(recoveredValue161)).equals((java.lang.Object)(recoveredValue156));
                                       if ((recoveredValue162 ? 1 : 0) != 0) {
                                          
                                          break joinrecoveredValue134;
                                       } else {
                                          com.spire.presentation.packages.spremr recoveredValue164 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
                                          com.spire.presentation.drawing.FillFormat recoveredValue165 = ((com.spire.presentation.packages.spremr)(recoveredValue164)).spr_u2533__u253F_();
                                          com.spire.presentation.drawing.ColorFormat recoveredValue166 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue165)).getSolidColor();
                                          com.spire.presentation.drawing.ColorScheme recoveredValue167 = ((com.spire.presentation.Theme)(recoveredValue160)).getColorScheme();
                                          com.spire.presentation.drawing.ColorFormat recoveredValue168 = ((com.spire.presentation.drawing.ColorScheme)(recoveredValue167)).spr_u21C6__u253B_((java.lang.String)(recoveredValue156));
                                          ((com.spire.presentation.drawing.ColorFormat)(recoveredValue166)).spr_u25A4__u2547_((com.spire.presentation.drawing.ColorFormat)(recoveredValue168));
                                          
                                          break joinrecoveredValue134;
                                       }
                                    }
                                 }
                              }
                           }
                           }
                           boolean recoveredValue170 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_u253F__u2516_();
                           joinrecoveredValue171: {
                     if ((recoveredValue170 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue171;
                           } else {
                              com.spire.presentation.packages.spremr recoveredValue173 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
                              com.spire.presentation.drawing.FillFormat recoveredValue174 = ((com.spire.presentation.packages.spremr)(recoveredValue173)).spr_u2533__u253F_();
                              com.spire.presentation.drawing.FillFormatType recoveredValue175 = com.spire.presentation.drawing.FillFormatType.NONE;
                              ((com.spire.presentation.drawing.FillFormat)(recoveredValue174)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue175));
                              com.spire.presentation.packages.spremr recoveredValue176 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
                              com.spire.presentation.TextLineFormat recoveredValue177 = ((com.spire.presentation.packages.spremr)(recoveredValue176)).spr_u322C__u20DD__u253E_();
                              com.spire.presentation.drawing.LineFillFormat recoveredValue178 = ((com.spire.presentation.TextLineFormat)(recoveredValue177)).getFillFormat();
                              com.spire.presentation.drawing.FillFormatType recoveredValue179 = com.spire.presentation.drawing.FillFormatType.NONE;
                              ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue178)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue179));
                              
                              break joinrecoveredValue171;
                           }
                           }
                           boolean recoveredValue181 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_u2516__u253F_();
                           joinrecoveredValue182: {
                     if ((recoveredValue181 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue182;
                           } else {
                              com.spire.presentation.packages.spremr recoveredValue184 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
                              com.spire.presentation.drawing.FillFormat recoveredValue185 = ((com.spire.presentation.packages.spremr)(recoveredValue184)).spr_u2533__u253F_();
                              com.spire.presentation.drawing.FillFormatType recoveredValue186 = com.spire.presentation.drawing.FillFormatType.NONE;
                              ((com.spire.presentation.drawing.FillFormat)(recoveredValue185)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue186));
                              
                              break joinrecoveredValue182;
                           }
                           }
                           return;
                        } else {
                           java.lang.Object recoveredValue188 = ((java.util.Iterator)(recoveredValue131)).next();
                           com.spire.presentation.packages.sprxor recoveredValue189 = (com.spire.presentation.packages.sprxor)((java.lang.Object)(recoveredValue188));
                           com.spire.presentation.packages.sprxor recoveredValue190 = recoveredValue189;
                           com.spire.presentation.packages.sprxrr recoveredValue191 = ((com.spire.presentation.packages.sprxor)(recoveredValue189)).spr_u2583_();
                           com.spire.presentation.packages.sprxrr recoveredValue192 = com.spire.presentation.packages.sprxrr.spr_u2018_;
                           if (((java.lang.Object)(recoveredValue191)) == ((java.lang.Object)(recoveredValue192))) {
                              com.spire.presentation.packages.spremr recoveredValue193 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
                              com.spire.presentation.ActiveSlide recoveredValue194 = ((com.spire.presentation.packages.spremr)(recoveredValue193)).getParent();
                              com.spire.presentation.packages.sprbrr recoveredValue195 = ((com.spire.presentation.packages.sprxor)(recoveredValue190)).spr_u2535__u253F_();
                              com.spire.presentation.drawing.ColorFormat recoveredValue196 = this.spr_u2547__u253C_((com.spire.presentation.ActiveSlide)(recoveredValue194), (com.spire.presentation.packages.sprxor)(recoveredValue190), (com.spire.presentation.packages.sprbrr)(recoveredValue195), (int)(arg3), (int)(arg4));
                              com.spire.presentation.drawing.ColorFormat recoveredValue197 = recoveredValue196;
                              if (recoveredValue196 == null) {
                                 continue looprecoveredValue132;
                              } else {
                                 int[] recoveredValue198 = com.spire.presentation.packages.sprcor.spr_u201D_;
                                 com.spire.presentation.packages.sprxrr recoveredValue199 = ((com.spire.presentation.packages.sprxor)(recoveredValue190)).spr_u2583_();
                                 int recoveredValue200 = ((com.spire.presentation.packages.sprxrr)(recoveredValue199)).ordinal();
                                 int recoveredValue201 = recoveredValue198[recoveredValue200];
                                 switch (recoveredValue201) {
                                    case 1: {
                                    com.spire.presentation.packages.sprglr recoveredValue202 = (com.spire.presentation.packages.sprglr)(arg1);
                                    looprecoveredValue203: while (true) {
                                       if (0 != 0) {
                                          com.spire.presentation.packages.sprglr recoveredValue204 = (com.spire.presentation.packages.sprglr)(recoveredValue202);
                                          recoveredValue202 = recoveredValue204;
                                          continue looprecoveredValue203;
                                       } else {
                                          com.spire.presentation.packages.spremr recoveredValue205 = ((com.spire.presentation.packages.sprglr)(recoveredValue202)).spr_uFE3C__u253F_();
                                          com.spire.presentation.drawing.FillFormat recoveredValue206 = ((com.spire.presentation.packages.spremr)(recoveredValue205)).spr_u2533__u253F_();
                                          com.spire.presentation.drawing.FillFormatType recoveredValue207 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                          ((com.spire.presentation.drawing.FillFormat)(recoveredValue206)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue207));
                                          com.spire.presentation.packages.spremr recoveredValue208 = ((com.spire.presentation.packages.sprglr)(recoveredValue202)).spr_uFE3C__u253F_();
                                          com.spire.presentation.drawing.FillFormat recoveredValue209 = ((com.spire.presentation.packages.spremr)(recoveredValue208)).spr_u2533__u253F_();
                                          com.spire.presentation.drawing.ColorFormat recoveredValue210 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue209)).getSolidColor();
                                          ((com.spire.presentation.drawing.ColorFormat)(recoveredValue210)).spr_u25A4__u2547_((com.spire.presentation.drawing.ColorFormat)(recoveredValue197));
                                          continue looprecoveredValue132;
                                       }
                                    }
                                    }
                                    case 2: {
                                    com.spire.presentation.packages.spremr recoveredValue211 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
                                    com.spire.presentation.TextLineFormat recoveredValue212 = ((com.spire.presentation.packages.spremr)(recoveredValue211)).spr_u322C__u20DD__u253E_();
                                    com.spire.presentation.TextLineStyle recoveredValue213 = com.spire.presentation.TextLineStyle.SINGLE;
                                    ((com.spire.presentation.TextLineFormat)(recoveredValue212)).setStyle((com.spire.presentation.TextLineStyle)(recoveredValue213));
                                    com.spire.presentation.packages.sprecz recoveredValue214 = ((com.spire.presentation.packages.sprair)(arg0)).spr_u203B_;
                                    com.spire.presentation.packages.sprnxga recoveredValue215 = ((com.spire.presentation.packages.sprecz)(recoveredValue214)).spr_u25CF__u253A_();
                                    int recoveredValue216 = ((com.spire.presentation.packages.sprnxga)(recoveredValue215)).spr_u2593__u00AC_();
                                    if (recoveredValue216 == 0) {
                                       com.spire.presentation.packages.spremr recoveredValue217 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
                                       com.spire.presentation.TextLineFormat recoveredValue218 = ((com.spire.presentation.packages.spremr)(recoveredValue217)).spr_u322C__u20DD__u253E_();
                                       com.spire.presentation.drawing.LineFillFormat recoveredValue219 = ((com.spire.presentation.TextLineFormat)(recoveredValue218)).getFillFormat();
                                       com.spire.presentation.drawing.ColorFormat recoveredValue220 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue219)).getSolidFillColor();
                                       ((com.spire.presentation.drawing.ColorFormat)(recoveredValue220)).spr_u25A4__u2547_((com.spire.presentation.drawing.ColorFormat)(recoveredValue197));
                                       continue looprecoveredValue132;
                                    } else {
                                       com.spire.presentation.packages.sprecz recoveredValue221 = ((com.spire.presentation.packages.sprair)(arg0)).spr_u203B_;
                                       com.spire.presentation.packages.sprnxga recoveredValue222 = ((com.spire.presentation.packages.sprecz)(recoveredValue221)).spr_u25CF__u253A_();
                                       java.util.Iterator recoveredValue223 = ((java.lang.Iterable)(recoveredValue222)).iterator();
                                       java.util.Iterator recoveredValue224 = recoveredValue223;
                                       looprecoveredValue225: while (true) {
                                          boolean recoveredValue226 = ((java.util.Iterator)(recoveredValue224)).hasNext();
                                          if ((recoveredValue226 ? 1 : 0) == 0) {
                                             com.spire.presentation.packages.spremr recoveredValue227 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
                                             com.spire.presentation.TextLineFormat recoveredValue228 = ((com.spire.presentation.packages.spremr)(recoveredValue227)).spr_u322C__u20DD__u253E_();
                                             com.spire.presentation.drawing.LineFillFormat recoveredValue229 = ((com.spire.presentation.TextLineFormat)(recoveredValue228)).getFillFormat();
                                             com.spire.presentation.drawing.ColorFormat recoveredValue230 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue229)).getSolidFillColor();
                                             ((com.spire.presentation.drawing.ColorFormat)(recoveredValue230)).spr_u25A4__u2547_((com.spire.presentation.drawing.ColorFormat)(recoveredValue197));
                                             continue looprecoveredValue132;
                                          } else {
                                             java.lang.Object recoveredValue231 = ((java.util.Iterator)(recoveredValue224)).next();
                                             com.spire.presentation.packages.sprkgr recoveredValue232 = (com.spire.presentation.packages.sprkgr)((java.lang.Object)(recoveredValue231));
                                             com.spire.presentation.packages.sprkgr recoveredValue233 = recoveredValue232;
                                             java.lang.String recoveredValue234 = "ve{1";
                                             java.lang.String recoveredValue235 = com.spire.presentation.packages.sprwcq.spr_u2156__u201C_((java.lang.String)(recoveredValue234));
                                             java.lang.String recoveredValue236 = ((com.spire.presentation.packages.sprkgr)(recoveredValue233)).spr_u232D__uFEFF__u2014_();
                                             boolean recoveredValue237 = ((java.lang.String)(recoveredValue235)).equals((java.lang.Object)(recoveredValue236));
                                             if ((recoveredValue237 ? 1 : 0) == 0) {
                                                continue looprecoveredValue225;
                                             } else {
                                                com.spire.presentation.packages.sprnxga recoveredValue238 = ((com.spire.presentation.packages.sprkgr)(recoveredValue233)).spr_u25CF__u253A_();
                                                if (recoveredValue238 == null) {
                                                   continue looprecoveredValue225;
                                                } else {
                                                   com.spire.presentation.packages.sprnxga recoveredValue239 = ((com.spire.presentation.packages.sprkgr)(recoveredValue233)).spr_u25CF__u253A_();
                                                   int recoveredValue240 = ((com.spire.presentation.packages.sprnxga)(recoveredValue239)).spr_u2593__u00AC_();
                                                   if (recoveredValue240 <= 0) {
                                                      continue looprecoveredValue225;
                                                   } else {
                                                      java.lang.String recoveredValue241 = "S9Al^jVE[o^";
                                                      java.lang.String recoveredValue242 = com.spire.presentation.packages.sprawha.spr_u2156__u201C_((java.lang.String)(recoveredValue241));
                                                      com.spire.presentation.packages.sprnxga recoveredValue243 = ((com.spire.presentation.packages.sprkgr)(recoveredValue233)).spr_u25CF__u253A_();
                                                      com.spire.presentation.packages.sprkgr recoveredValue244 = ((com.spire.presentation.packages.sprnxga)(recoveredValue243)).spr_uFE3B__uFE3C__uFEFF__u2014_((int)(0));
                                                      java.lang.String recoveredValue245 = ((com.spire.presentation.packages.sprkgr)(recoveredValue244)).spr_u232D__uFEFF__u2014_();
                                                      boolean recoveredValue246 = ((java.lang.String)(recoveredValue242)).equals((java.lang.Object)(recoveredValue245));
                                                      if ((recoveredValue246 ? 1 : 0) == 0) {
                                                         continue looprecoveredValue225;
                                                      } else {
                                                         com.spire.presentation.packages.spremr recoveredValue247 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
                                                         com.spire.presentation.TextLineFormat recoveredValue248 = ((com.spire.presentation.packages.spremr)(recoveredValue247)).spr_u322C__u20DD__u253E_();
                                                         com.spire.presentation.drawing.LineFillFormat recoveredValue249 = ((com.spire.presentation.TextLineFormat)(recoveredValue248)).getFillFormat();
                                                         com.spire.presentation.drawing.FillFormatType recoveredValue250 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                                         ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue249)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue250));
                                                         continue looprecoveredValue225;
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                    }
                                    case 3: {
                                    com.spire.presentation.ShapeNode recoveredValue251 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_u2582__u2520_();
                                    java.lang.Class recoveredValue252 = com.spire.presentation.packages.sprenr.class;
                                    java.lang.Object recoveredValue253 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue251), (java.lang.Class)(recoveredValue252));
                                    com.spire.presentation.packages.sprenr recoveredValue254 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue253));
                                    com.spire.presentation.packages.sprenr recoveredValue255 = recoveredValue254;
                                    if (recoveredValue254 == null) {
                                       continue looprecoveredValue132;
                                    } else {
                                       com.spire.presentation.ITextFrameProperties recoveredValue256 = ((com.spire.presentation.packages.sprenr)(recoveredValue255)).getTextFrame();
                                       com.spire.presentation.collections.ParagraphCollection recoveredValue257 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue256)).getParagraphs();
                                       java.util.Iterator recoveredValue258 = ((java.lang.Iterable)(recoveredValue257)).iterator();
                                       java.util.Iterator recoveredValue259 = recoveredValue258;
                                       looprecoveredValue260: while (true) {
                                          boolean recoveredValue261 = ((java.util.Iterator)(recoveredValue259)).hasNext();
                                          if ((recoveredValue261 ? 1 : 0) == 0) {
                                             continue looprecoveredValue132;
                                          } else {
                                             java.lang.Object recoveredValue262 = ((java.util.Iterator)(recoveredValue259)).next();
                                             com.spire.presentation.ParagraphEx recoveredValue263 = (com.spire.presentation.ParagraphEx)((java.lang.Object)(recoveredValue262));
                                             com.spire.presentation.collections.TextRangeCollection recoveredValue264 = ((com.spire.presentation.ParagraphEx)(recoveredValue263)).getTextRanges();
                                             java.util.Iterator recoveredValue265 = ((java.lang.Iterable)(recoveredValue264)).iterator();
                                             java.util.Iterator recoveredValue266 = recoveredValue265;
                                             java.util.Iterator recoveredValue267 = (java.util.Iterator)(recoveredValue265);
                                             looprecoveredValue268: while (true) {
                                                boolean recoveredValue269 = ((java.util.Iterator)(recoveredValue267)).hasNext();
                                                if ((recoveredValue269 ? 1 : 0) == 0) {
                                                   continue looprecoveredValue260;
                                                } else {
                                                   java.lang.Object recoveredValue270 = ((java.util.Iterator)(recoveredValue266)).next();
                                                   com.spire.presentation.PortionEx recoveredValue271 = (com.spire.presentation.PortionEx)((java.lang.Object)(recoveredValue270));
                                                   com.spire.presentation.PortionEx recoveredValue272 = recoveredValue271;
                                                   com.spire.presentation.packages.spremr recoveredValue273 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
                                                   com.spire.presentation.drawing.FillFormat recoveredValue274 = ((com.spire.presentation.packages.spremr)(recoveredValue273)).spr_u2533__u253F_();
                                                   com.spire.presentation.drawing.FillFormatType recoveredValue275 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                                   ((com.spire.presentation.drawing.FillFormat)(recoveredValue274)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue275));
                                                   com.spire.presentation.drawing.FillFormat recoveredValue276 = ((com.spire.presentation.PortionEx)(recoveredValue272)).getFill();
                                                   com.spire.presentation.drawing.ColorFormat recoveredValue277 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue276)).getSolidColor();
                                                   ((com.spire.presentation.drawing.ColorFormat)(recoveredValue277)).spr_u25A4__u2547_((com.spire.presentation.drawing.ColorFormat)(recoveredValue197));
                                                   java.util.Iterator recoveredValue278 = (java.util.Iterator)(recoveredValue266);
                                                   recoveredValue267 = recoveredValue278;
                                                   continue looprecoveredValue268;
                                                }
                                             }
                                          }
                                       }
                                    }
                                    }
                                    default: {
                                    continue looprecoveredValue132;
                                    }
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprxrr recoveredValue279 = ((com.spire.presentation.packages.sprxor)(recoveredValue190)).spr_u2583_();
                              com.spire.presentation.packages.sprxrr recoveredValue280 = com.spire.presentation.packages.sprxrr.spr_u201C_;
                              if (((java.lang.Object)(recoveredValue279)) != ((java.lang.Object)(recoveredValue280))) {
                                 continue looprecoveredValue132;
                              } else {
                                 com.spire.presentation.packages.spremr recoveredValue281 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
                                 com.spire.presentation.ActiveSlide recoveredValue282 = ((com.spire.presentation.packages.spremr)(recoveredValue281)).getParent();
                                 com.spire.presentation.packages.sprbrr recoveredValue283 = ((com.spire.presentation.packages.sprxor)(recoveredValue190)).spr_u2535__u253F_();
                                 com.spire.presentation.drawing.ColorFormat recoveredValue284 = this.spr_u2547__u253C_((com.spire.presentation.ActiveSlide)(recoveredValue282), (com.spire.presentation.packages.sprxor)(recoveredValue190), (com.spire.presentation.packages.sprbrr)(recoveredValue283), (int)(arg3), (int)(arg4));
                                 com.spire.presentation.drawing.ColorFormat recoveredValue285 = recoveredValue284;
                                 if (recoveredValue284 == null) {
                                    continue looprecoveredValue132;
                                 } else {
                                    int[] recoveredValue286 = com.spire.presentation.packages.sprcor.spr_u201D_;
                                    com.spire.presentation.packages.sprxrr recoveredValue287 = ((com.spire.presentation.packages.sprxor)(recoveredValue190)).spr_u2583_();
                                    int recoveredValue288 = ((com.spire.presentation.packages.sprxrr)(recoveredValue287)).ordinal();
                                    int recoveredValue289 = recoveredValue286[recoveredValue288];
                                    switch (recoveredValue289) {
                                       case 1: {
                                       com.spire.presentation.packages.sprglr recoveredValue290 = (com.spire.presentation.packages.sprglr)(arg1);
                                       looprecoveredValue291: while (true) {
                                          if (0 != 0) {
                                             com.spire.presentation.packages.sprglr recoveredValue292 = (com.spire.presentation.packages.sprglr)(recoveredValue290);
                                             recoveredValue290 = recoveredValue292;
                                             continue looprecoveredValue291;
                                          } else {
                                             com.spire.presentation.packages.spremr recoveredValue293 = ((com.spire.presentation.packages.sprglr)(recoveredValue290)).spr_uFE3C__u253F_();
                                             com.spire.presentation.drawing.FillFormat recoveredValue294 = ((com.spire.presentation.packages.spremr)(recoveredValue293)).spr_u2533__u253F_();
                                             com.spire.presentation.drawing.FillFormatType recoveredValue295 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                             ((com.spire.presentation.drawing.FillFormat)(recoveredValue294)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue295));
                                             com.spire.presentation.packages.spremr recoveredValue296 = ((com.spire.presentation.packages.sprglr)(recoveredValue290)).spr_uFE3C__u253F_();
                                             com.spire.presentation.drawing.FillFormat recoveredValue297 = ((com.spire.presentation.packages.spremr)(recoveredValue296)).spr_u2533__u253F_();
                                             com.spire.presentation.drawing.ColorFormat recoveredValue298 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue297)).getSolidColor();
                                             ((com.spire.presentation.drawing.ColorFormat)(recoveredValue298)).spr_u25A4__u2547_((com.spire.presentation.drawing.ColorFormat)(recoveredValue285));
                                             continue looprecoveredValue132;
                                          }
                                       }
                                       }
                                       case 2: {
                                       com.spire.presentation.packages.spremr recoveredValue299 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
                                       com.spire.presentation.TextLineFormat recoveredValue300 = ((com.spire.presentation.packages.spremr)(recoveredValue299)).spr_u322C__u20DD__u253E_();
                                       com.spire.presentation.TextLineStyle recoveredValue301 = com.spire.presentation.TextLineStyle.SINGLE;
                                       ((com.spire.presentation.TextLineFormat)(recoveredValue300)).setStyle((com.spire.presentation.TextLineStyle)(recoveredValue301));
                                       com.spire.presentation.packages.sprecz recoveredValue302 = ((com.spire.presentation.packages.sprair)(arg0)).spr_u203B_;
                                       com.spire.presentation.packages.sprnxga recoveredValue303 = ((com.spire.presentation.packages.sprecz)(recoveredValue302)).spr_u25CF__u253A_();
                                       int recoveredValue304 = ((com.spire.presentation.packages.sprnxga)(recoveredValue303)).spr_u2593__u00AC_();
                                       if (recoveredValue304 == 0) {
                                          com.spire.presentation.packages.spremr recoveredValue305 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
                                          com.spire.presentation.TextLineFormat recoveredValue306 = ((com.spire.presentation.packages.spremr)(recoveredValue305)).spr_u322C__u20DD__u253E_();
                                          com.spire.presentation.drawing.LineFillFormat recoveredValue307 = ((com.spire.presentation.TextLineFormat)(recoveredValue306)).getFillFormat();
                                          com.spire.presentation.drawing.ColorFormat recoveredValue308 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue307)).getSolidFillColor();
                                          ((com.spire.presentation.drawing.ColorFormat)(recoveredValue308)).spr_u25A4__u2547_((com.spire.presentation.drawing.ColorFormat)(recoveredValue285));
                                          continue looprecoveredValue132;
                                       } else {
                                          com.spire.presentation.packages.sprecz recoveredValue309 = ((com.spire.presentation.packages.sprair)(arg0)).spr_u203B_;
                                          com.spire.presentation.packages.sprnxga recoveredValue310 = ((com.spire.presentation.packages.sprecz)(recoveredValue309)).spr_u25CF__u253A_();
                                          java.util.Iterator recoveredValue311 = ((java.lang.Iterable)(recoveredValue310)).iterator();
                                          java.util.Iterator recoveredValue312 = recoveredValue311;
                                          looprecoveredValue313: while (true) {
                                             boolean recoveredValue314 = ((java.util.Iterator)(recoveredValue312)).hasNext();
                                             if ((recoveredValue314 ? 1 : 0) == 0) {
                                                com.spire.presentation.packages.spremr recoveredValue315 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
                                                com.spire.presentation.TextLineFormat recoveredValue316 = ((com.spire.presentation.packages.spremr)(recoveredValue315)).spr_u322C__u20DD__u253E_();
                                                com.spire.presentation.drawing.LineFillFormat recoveredValue317 = ((com.spire.presentation.TextLineFormat)(recoveredValue316)).getFillFormat();
                                                com.spire.presentation.drawing.ColorFormat recoveredValue318 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue317)).getSolidFillColor();
                                                ((com.spire.presentation.drawing.ColorFormat)(recoveredValue318)).spr_u25A4__u2547_((com.spire.presentation.drawing.ColorFormat)(recoveredValue285));
                                                continue looprecoveredValue132;
                                             } else {
                                                java.lang.Object recoveredValue319 = ((java.util.Iterator)(recoveredValue312)).next();
                                                com.spire.presentation.packages.sprkgr recoveredValue320 = (com.spire.presentation.packages.sprkgr)((java.lang.Object)(recoveredValue319));
                                                com.spire.presentation.packages.sprkgr recoveredValue321 = recoveredValue320;
                                                java.lang.String recoveredValue322 = "ve{1";
                                                java.lang.String recoveredValue323 = com.spire.presentation.packages.sprwcq.spr_u2156__u201C_((java.lang.String)(recoveredValue322));
                                                java.lang.String recoveredValue324 = ((com.spire.presentation.packages.sprkgr)(recoveredValue321)).spr_u232D__uFEFF__u2014_();
                                                boolean recoveredValue325 = ((java.lang.String)(recoveredValue323)).equals((java.lang.Object)(recoveredValue324));
                                                if ((recoveredValue325 ? 1 : 0) == 0) {
                                                   continue looprecoveredValue313;
                                                } else {
                                                   com.spire.presentation.packages.sprnxga recoveredValue326 = ((com.spire.presentation.packages.sprkgr)(recoveredValue321)).spr_u25CF__u253A_();
                                                   if (recoveredValue326 == null) {
                                                      continue looprecoveredValue313;
                                                   } else {
                                                      com.spire.presentation.packages.sprnxga recoveredValue327 = ((com.spire.presentation.packages.sprkgr)(recoveredValue321)).spr_u25CF__u253A_();
                                                      int recoveredValue328 = ((com.spire.presentation.packages.sprnxga)(recoveredValue327)).spr_u2593__u00AC_();
                                                      if (recoveredValue328 <= 0) {
                                                         continue looprecoveredValue313;
                                                      } else {
                                                         java.lang.String recoveredValue329 = "S9Al^jVE[o^";
                                                         java.lang.String recoveredValue330 = com.spire.presentation.packages.sprawha.spr_u2156__u201C_((java.lang.String)(recoveredValue329));
                                                         com.spire.presentation.packages.sprnxga recoveredValue331 = ((com.spire.presentation.packages.sprkgr)(recoveredValue321)).spr_u25CF__u253A_();
                                                         com.spire.presentation.packages.sprkgr recoveredValue332 = ((com.spire.presentation.packages.sprnxga)(recoveredValue331)).spr_uFE3B__uFE3C__uFEFF__u2014_((int)(0));
                                                         java.lang.String recoveredValue333 = ((com.spire.presentation.packages.sprkgr)(recoveredValue332)).spr_u232D__uFEFF__u2014_();
                                                         boolean recoveredValue334 = ((java.lang.String)(recoveredValue330)).equals((java.lang.Object)(recoveredValue333));
                                                         if ((recoveredValue334 ? 1 : 0) == 0) {
                                                            continue looprecoveredValue313;
                                                         } else {
                                                            com.spire.presentation.packages.spremr recoveredValue335 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
                                                            com.spire.presentation.TextLineFormat recoveredValue336 = ((com.spire.presentation.packages.spremr)(recoveredValue335)).spr_u322C__u20DD__u253E_();
                                                            com.spire.presentation.drawing.LineFillFormat recoveredValue337 = ((com.spire.presentation.TextLineFormat)(recoveredValue336)).getFillFormat();
                                                            com.spire.presentation.drawing.FillFormatType recoveredValue338 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                                            ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue337)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue338));
                                                            continue looprecoveredValue313;
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                       }
                                       case 3: {
                                       com.spire.presentation.ShapeNode recoveredValue339 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_u2582__u2520_();
                                       java.lang.Class recoveredValue340 = com.spire.presentation.packages.sprenr.class;
                                       java.lang.Object recoveredValue341 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue339), (java.lang.Class)(recoveredValue340));
                                       com.spire.presentation.packages.sprenr recoveredValue342 = (com.spire.presentation.packages.sprenr)((java.lang.Object)(recoveredValue341));
                                       com.spire.presentation.packages.sprenr recoveredValue343 = recoveredValue342;
                                       if (recoveredValue342 == null) {
                                          continue looprecoveredValue132;
                                       } else {
                                          com.spire.presentation.ITextFrameProperties recoveredValue344 = ((com.spire.presentation.packages.sprenr)(recoveredValue343)).getTextFrame();
                                          com.spire.presentation.collections.ParagraphCollection recoveredValue345 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue344)).getParagraphs();
                                          java.util.Iterator recoveredValue346 = ((java.lang.Iterable)(recoveredValue345)).iterator();
                                          java.util.Iterator recoveredValue347 = recoveredValue346;
                                          looprecoveredValue348: while (true) {
                                             boolean recoveredValue349 = ((java.util.Iterator)(recoveredValue347)).hasNext();
                                             if ((recoveredValue349 ? 1 : 0) == 0) {
                                                continue looprecoveredValue132;
                                             } else {
                                                java.lang.Object recoveredValue350 = ((java.util.Iterator)(recoveredValue347)).next();
                                                com.spire.presentation.ParagraphEx recoveredValue351 = (com.spire.presentation.ParagraphEx)((java.lang.Object)(recoveredValue350));
                                                com.spire.presentation.collections.TextRangeCollection recoveredValue352 = ((com.spire.presentation.ParagraphEx)(recoveredValue351)).getTextRanges();
                                                java.util.Iterator recoveredValue353 = ((java.lang.Iterable)(recoveredValue352)).iterator();
                                                java.util.Iterator recoveredValue354 = recoveredValue353;
                                                java.util.Iterator recoveredValue355 = (java.util.Iterator)(recoveredValue353);
                                                looprecoveredValue356: while (true) {
                                                   boolean recoveredValue357 = ((java.util.Iterator)(recoveredValue355)).hasNext();
                                                   if ((recoveredValue357 ? 1 : 0) == 0) {
                                                      continue looprecoveredValue348;
                                                   } else {
                                                      java.lang.Object recoveredValue358 = ((java.util.Iterator)(recoveredValue354)).next();
                                                      com.spire.presentation.PortionEx recoveredValue359 = (com.spire.presentation.PortionEx)((java.lang.Object)(recoveredValue358));
                                                      com.spire.presentation.PortionEx recoveredValue360 = recoveredValue359;
                                                      com.spire.presentation.packages.spremr recoveredValue361 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_uFE3C__u253F_();
                                                      com.spire.presentation.drawing.FillFormat recoveredValue362 = ((com.spire.presentation.packages.spremr)(recoveredValue361)).spr_u2533__u253F_();
                                                      com.spire.presentation.drawing.FillFormatType recoveredValue363 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                                      ((com.spire.presentation.drawing.FillFormat)(recoveredValue362)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue363));
                                                      com.spire.presentation.drawing.FillFormat recoveredValue364 = ((com.spire.presentation.PortionEx)(recoveredValue360)).getFill();
                                                      com.spire.presentation.drawing.ColorFormat recoveredValue365 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue364)).getSolidColor();
                                                      ((com.spire.presentation.drawing.ColorFormat)(recoveredValue365)).spr_u25A4__u2547_((com.spire.presentation.drawing.ColorFormat)(recoveredValue285));
                                                      java.util.Iterator recoveredValue366 = (java.util.Iterator)(recoveredValue354);
                                                      recoveredValue355 = recoveredValue366;
                                                      continue looprecoveredValue356;
                                                   }
                                                }
                                             }
                                          }
                                       }
                                       }
                                       default: {
                                       continue looprecoveredValue132;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private com.spire.presentation.drawing.ColorFormat spr_u2547__u253C_(com.spire.presentation.ActiveSlide arg0, com.spire.presentation.packages.sprxor arg1, com.spire.presentation.packages.sprbrr arg2, int arg3, int arg4) {
      java.lang.Object recoveredValue0 = null;
      int[] recoveredValue1 = com.spire.presentation.packages.sprcor.spr_u2031_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprbrr)(arg2)).ordinal();
      int recoveredValue3 = recoveredValue1[recoveredValue2];
      switch ((int)(recoveredValue3)) {
         case 1: {
         java.lang.Object recoveredValue4 = (java.lang.Object)((java.lang.Object)(recoveredValue0));
         com.spire.presentation.packages.sprxor recoveredValue5 = (com.spire.presentation.packages.sprxor)(arg1);
         looprecoveredValue6: while (true) {
            if (!(0 != 0)) {
               com.spire.presentation.packages.sprwvn recoveredValue7 = ((com.spire.presentation.packages.sprxor)(recoveredValue5)).spr_u2020__u250D_();
               int recoveredValue8 = ((com.spire.presentation.packages.sprwvn)(recoveredValue7)).size();
               if (!(recoveredValue8 <= 1)) {
                  com.spire.presentation.packages.sprwvn recoveredValue9 = ((com.spire.presentation.packages.sprxor)(arg1)).spr_u2020__u250D_();
                  java.lang.Object recoveredValue10 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).get((int)(0));
                  com.spire.presentation.drawing.ColorFormat recoveredValue11 = (com.spire.presentation.drawing.ColorFormat)((java.lang.Object)(recoveredValue10));
                  com.spire.presentation.packages.sprwvn recoveredValue12 = ((com.spire.presentation.packages.sprxor)(arg1)).spr_u2020__u250D_();
                  java.lang.Object recoveredValue13 = ((com.spire.presentation.packages.sprwvn)(recoveredValue12)).get((int)(1));
                  com.spire.presentation.drawing.ColorFormat recoveredValue14 = (com.spire.presentation.drawing.ColorFormat)((java.lang.Object)(recoveredValue13));
                  com.spire.presentation.drawing.ColorFormat recoveredValue15 = this.spr_u2593__u253C_((com.spire.presentation.ActiveSlide)(arg0), (com.spire.presentation.drawing.ColorFormat)(recoveredValue11), (com.spire.presentation.drawing.ColorFormat)(recoveredValue14), (int)(arg3), (int)(arg4));
                  com.spire.presentation.drawing.ColorFormat recoveredValue16 = recoveredValue15;
                  return (com.spire.presentation.drawing.ColorFormat)(recoveredValue15);
               }
               com.spire.presentation.packages.sprwvn recoveredValue17 = ((com.spire.presentation.packages.sprxor)(arg1)).spr_u2020__u250D_();
               com.spire.presentation.packages.sprwvn recoveredValue18 = ((com.spire.presentation.packages.sprxor)(arg1)).spr_u2020__u250D_();
               int recoveredValue19 = ((com.spire.presentation.packages.sprwvn)(recoveredValue18)).size();
               int recoveredValue20 = (arg3 % recoveredValue19);
               java.lang.Object recoveredValue21 = ((com.spire.presentation.packages.sprwvn)(recoveredValue17)).spr_u232C__u00A9_((int)(recoveredValue20));
               com.spire.presentation.drawing.ColorFormat recoveredValue22 = (com.spire.presentation.drawing.ColorFormat)((java.lang.Object)(recoveredValue21));
               com.spire.presentation.drawing.ColorFormat recoveredValue23 = recoveredValue22;
               return (com.spire.presentation.drawing.ColorFormat)(recoveredValue22);
            }
            java.lang.Object recoveredValue24 = (java.lang.Object)((java.lang.Object)(recoveredValue4));
            com.spire.presentation.packages.sprxor recoveredValue25 = (com.spire.presentation.packages.sprxor)(recoveredValue5);
            recoveredValue4 = recoveredValue24;
            recoveredValue5 = recoveredValue25;
            continue looprecoveredValue6;
         }
         }
         case 2: {
         com.spire.presentation.packages.sprwvn recoveredValue26 = ((com.spire.presentation.packages.sprxor)(arg1)).spr_u2020__u250D_();
         com.spire.presentation.packages.sprwvn recoveredValue27 = ((com.spire.presentation.packages.sprxor)(arg1)).spr_u2020__u250D_();
         int recoveredValue28 = ((com.spire.presentation.packages.sprwvn)(recoveredValue27)).size();
         int recoveredValue29 = (arg3 % recoveredValue28);
         java.lang.Object recoveredValue30 = ((com.spire.presentation.packages.sprwvn)(recoveredValue26)).get((int)(recoveredValue29));
         com.spire.presentation.drawing.ColorFormat recoveredValue31 = (com.spire.presentation.drawing.ColorFormat)((java.lang.Object)(recoveredValue30));
         com.spire.presentation.drawing.ColorFormat recoveredValue32 = recoveredValue31;
         return (com.spire.presentation.drawing.ColorFormat)(recoveredValue31);
         }
         case 3: {
         com.spire.presentation.packages.sprwvn recoveredValue33 = ((com.spire.presentation.packages.sprxor)(arg1)).spr_u2020__u250D_();
         int recoveredValue34 = ((com.spire.presentation.packages.sprwvn)(recoveredValue33)).size();
         if (!(recoveredValue34 <= 1)) {
            com.spire.presentation.packages.sprwvn recoveredValue35 = ((com.spire.presentation.packages.sprxor)(arg1)).spr_u2020__u250D_();
            java.lang.Object recoveredValue36 = ((com.spire.presentation.packages.sprwvn)(recoveredValue35)).get((int)(0));
            com.spire.presentation.drawing.ColorFormat recoveredValue37 = (com.spire.presentation.drawing.ColorFormat)((java.lang.Object)(recoveredValue36));
            com.spire.presentation.packages.sprwvn recoveredValue38 = ((com.spire.presentation.packages.sprxor)(arg1)).spr_u2020__u250D_();
            java.lang.Object recoveredValue39 = ((com.spire.presentation.packages.sprwvn)(recoveredValue38)).get((int)(1));
            com.spire.presentation.drawing.ColorFormat recoveredValue40 = (com.spire.presentation.drawing.ColorFormat)((java.lang.Object)(recoveredValue39));
            com.spire.presentation.drawing.ColorFormat recoveredValue41 = this.spr_u2513__u253D_((com.spire.presentation.ActiveSlide)(arg0), (com.spire.presentation.drawing.ColorFormat)(recoveredValue37), (com.spire.presentation.drawing.ColorFormat)(recoveredValue40), (int)(arg3), (int)(arg4));
            com.spire.presentation.drawing.ColorFormat recoveredValue42 = recoveredValue41;
            return (com.spire.presentation.drawing.ColorFormat)(recoveredValue41);
         }
         com.spire.presentation.packages.sprwvn recoveredValue43 = ((com.spire.presentation.packages.sprxor)(arg1)).spr_u2020__u250D_();
         int recoveredValue44 = ((com.spire.presentation.packages.sprwvn)(recoveredValue43)).size();
         com.spire.presentation.drawing.ColorFormat recoveredValue55;
         joinrecoveredValue45: {
   if (recoveredValue44 <= 0) {
            recoveredValue55 = (com.spire.presentation.drawing.ColorFormat)((com.spire.presentation.drawing.ColorFormat)(recoveredValue0));
            break joinrecoveredValue45;
         } else {
            com.spire.presentation.packages.sprwvn recoveredValue47 = ((com.spire.presentation.packages.sprxor)(arg1)).spr_u2020__u250D_();
            com.spire.presentation.packages.sprwvn recoveredValue48 = ((com.spire.presentation.packages.sprxor)(arg1)).spr_u2020__u250D_();
            int recoveredValue49 = ((com.spire.presentation.packages.sprwvn)(recoveredValue48)).size();
            int recoveredValue50 = (arg3 % recoveredValue49);
            java.lang.Object recoveredValue51 = ((com.spire.presentation.packages.sprwvn)(recoveredValue47)).spr_u232C__u00A9_((int)(recoveredValue50));
            com.spire.presentation.drawing.ColorFormat recoveredValue52 = (com.spire.presentation.drawing.ColorFormat)((java.lang.Object)(recoveredValue51));
            com.spire.presentation.drawing.ColorFormat recoveredValue53 = recoveredValue52;
            recoveredValue55 = (com.spire.presentation.drawing.ColorFormat)(recoveredValue53);
            break joinrecoveredValue45;
         }
         }
         return (com.spire.presentation.drawing.ColorFormat)(recoveredValue55);
         }
         default: {
         return (com.spire.presentation.drawing.ColorFormat)((com.spire.presentation.drawing.ColorFormat)(recoveredValue0));
         }
      }
   }

   private com.spire.presentation.drawing.ColorFormat spr_u2593__u253C_(com.spire.presentation.ActiveSlide arg0, com.spire.presentation.drawing.ColorFormat arg1, com.spire.presentation.drawing.ColorFormat arg2, int arg3, int arg4) {
      com.spire.presentation.packages.sprodr recoveredValue0 = ((com.spire.presentation.drawing.ColorFormat)(arg1)).spr_u2528__u2557_((com.spire.presentation.ActiveSlide)(arg0), (com.spire.presentation.packages.sprodr)(null));
      com.spire.presentation.packages.sprodr recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprodr recoveredValue2 = ((com.spire.presentation.drawing.ColorFormat)(arg2)).spr_u2528__u2557_((com.spire.presentation.ActiveSlide)(arg0), (com.spire.presentation.packages.sprodr)(null));
      com.spire.presentation.packages.sprodr recoveredValue3 = recoveredValue2;
      float recoveredValue4 = 0.0F;
      float recoveredValue5 = 0.0F;
      float recoveredValue6 = 0.0F;
      float recoveredValue7 = 0.0F;
      float recoveredValue8 = 0.0F;
      float recoveredValue9 = 0.0F;
      float[] recoveredValue10 = new float[1];
      recoveredValue10[0] = recoveredValue4;
      float[] recoveredValue11 = recoveredValue10;
      float[] recoveredValue12 = new float[1];
      recoveredValue12[0] = recoveredValue5;
      float[] recoveredValue13 = recoveredValue12;
      float[] recoveredValue14 = new float[1];
      recoveredValue14[0] = recoveredValue6;
      float[] recoveredValue15 = recoveredValue14;
      float recoveredValue16 = ((com.spire.presentation.packages.sprodr)(recoveredValue1)).spr_u203C_;
      float recoveredValue17 = ((com.spire.presentation.packages.sprodr)(recoveredValue1)).spr_u2026_;
      float recoveredValue18 = ((com.spire.presentation.packages.sprodr)(recoveredValue1)).spr_u2031_;
      com.spire.presentation.drawing.ColorFormat.spr_u252E__u2547_((float)(recoveredValue16), (float)(recoveredValue17), (float)(recoveredValue18), (float[])(recoveredValue11), (float[])(recoveredValue13), (float[])(recoveredValue15));
      float recoveredValue19 = recoveredValue11[0];
      float recoveredValue20 = recoveredValue19;
      float recoveredValue21 = recoveredValue13[0];
      float recoveredValue22 = recoveredValue21;
      float recoveredValue23 = recoveredValue14[0];
      float recoveredValue24 = recoveredValue23;
      float[] recoveredValue25 = new float[1];
      recoveredValue25[0] = recoveredValue7;
      float[] recoveredValue26 = recoveredValue25;
      float[] recoveredValue27 = new float[1];
      recoveredValue27[0] = recoveredValue8;
      float[] recoveredValue28 = recoveredValue27;
      float[] recoveredValue29 = new float[1];
      recoveredValue29[0] = recoveredValue9;
      float[] recoveredValue30 = recoveredValue29;
      float recoveredValue31 = ((com.spire.presentation.packages.sprodr)(recoveredValue3)).spr_u203C_;
      float recoveredValue32 = ((com.spire.presentation.packages.sprodr)(recoveredValue3)).spr_u2026_;
      float recoveredValue33 = ((com.spire.presentation.packages.sprodr)(recoveredValue3)).spr_u2031_;
      com.spire.presentation.drawing.ColorFormat.spr_u252E__u2547_((float)(recoveredValue31), (float)(recoveredValue32), (float)(recoveredValue33), (float[])(recoveredValue26), (float[])(recoveredValue28), (float[])(recoveredValue30));
      float recoveredValue34 = recoveredValue26[0];
      float recoveredValue35 = recoveredValue34;
      float recoveredValue36 = recoveredValue28[0];
      float recoveredValue37 = recoveredValue36;
      float recoveredValue38 = recoveredValue29[0];
      float recoveredValue39 = recoveredValue38;
      com.spire.presentation.packages.sprwvn recoveredValue41 = new com.spire.presentation.packages.sprwvn();
      com.spire.presentation.packages.sprwvn recoveredValue42 = recoveredValue41;
      int recoveredValue43 = (arg4 - 1);
      float recoveredValue44 = (float)(recoveredValue43);
      float recoveredValue45 = (recoveredValue44 / 2.0F);
      double recoveredValue46 = (double)(recoveredValue45);
      double recoveredValue47 = java.lang.Math.ceil((double)(recoveredValue46));
      int recoveredValue48 = (int)(recoveredValue47);
      int recoveredValue52;
      joinrecoveredValue49: {
if (arg3 < recoveredValue48) {
         recoveredValue52 = (int)(0);
         break joinrecoveredValue49;
      } else {
         recoveredValue52 = (int)(1);
         break joinrecoveredValue49;
      }
      }
      int recoveredValue53 = recoveredValue52;
      int recoveredValue54 = 0;
      int recoveredValue55 = (int)(recoveredValue54);
      int recoveredValue56 = (int)(0);
      looprecoveredValue57: while (true) {
         double recoveredValue58 = (double)(recoveredValue56);
         float recoveredValue59 = (float)(arg4);
         float recoveredValue60 = (recoveredValue59 / 2.0F);
         double recoveredValue61 = (double)(recoveredValue60);
         double recoveredValue62 = java.lang.Math.ceil((double)(recoveredValue61));
         int recoveredValue63 = (recoveredValue58 < recoveredValue62 ? -1 : recoveredValue58 == recoveredValue62 ? 0 : 1);
         if (recoveredValue63 >= 0) {
            java.lang.Object recoveredValue71;
            joinrecoveredValue64: {
      if (recoveredValue53 == 0) {
               java.lang.Object recoveredValue65 = ((com.spire.presentation.packages.sprwvn)(recoveredValue42)).get((int)(arg3));
               recoveredValue71 = (java.lang.Object)(recoveredValue65);
               break joinrecoveredValue64;
            } else {
               int recoveredValue67 = (arg3 + 1);
               int recoveredValue68 = (arg4 - recoveredValue67);
               java.lang.Object recoveredValue69 = ((com.spire.presentation.packages.sprwvn)(recoveredValue42)).get((int)(recoveredValue68));
               recoveredValue71 = (java.lang.Object)(recoveredValue69);
               break joinrecoveredValue64;
            }
            }
            com.spire.presentation.packages.sprodr recoveredValue72 = (com.spire.presentation.packages.sprodr)((java.lang.Object)(recoveredValue71));
            com.spire.presentation.packages.sprodr recoveredValue73 = (com.spire.presentation.packages.sprodr)((java.lang.Object)(recoveredValue72));
            com.spire.presentation.packages.sprodr recoveredValue74 = recoveredValue73;
            try {
               com.spire.presentation.drawing.ColorFormat recoveredValue89 = new com.spire.presentation.drawing.ColorFormat((com.spire.presentation.ISlideComponent)(null), (com.spire.presentation.packages.sprmqja)((com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(((int)((((((com.spire.presentation.packages.sprodr)(recoveredValue74)).spr_u203C_) * 255.0F))))), (int)(((int)((((((com.spire.presentation.packages.sprodr)(recoveredValue74)).spr_u2026_) * 255.0F))))), (int)(((int)((((((com.spire.presentation.packages.sprodr)(recoveredValue74)).spr_u2031_) * 255.0F))))), (int)(((int)((((((com.spire.presentation.packages.sprodr)(recoveredValue74)).spr_u2020_) * 255.0F)))))))));
               return (com.spire.presentation.drawing.ColorFormat)(recoveredValue89);
            } catch (java.lang.Exception recoveredValue90) {
               ((java.lang.Exception)(recoveredValue90)).printStackTrace();
               return (com.spire.presentation.drawing.ColorFormat)(null);
            }
         } else {
            float recoveredValue91 = 0.0F;
            float recoveredValue92 = (1.0F - recoveredValue91);
            float recoveredValue93 = recoveredValue92;
            float recoveredValue106;
            joinrecoveredValue94: {
      if (arg4 <= 2) {
               recoveredValue106 = (float)(recoveredValue91);
               break joinrecoveredValue94;
            } else {
               double recoveredValue96 = (double)(recoveredValue55);
               float recoveredValue97 = (float)(arg4);
               float recoveredValue98 = (recoveredValue97 / 2.0F);
               double recoveredValue99 = (double)(recoveredValue98);
               double recoveredValue100 = java.lang.Math.ceil((double)(recoveredValue99));
               double recoveredValue101 = (recoveredValue100 - 1.0D);
               double recoveredValue102 = (recoveredValue96 / recoveredValue101);
               float recoveredValue103 = (float)(recoveredValue102);
               float recoveredValue104 = recoveredValue103;
               recoveredValue106 = (float)(recoveredValue104);
               break joinrecoveredValue94;
            }
            }
            float recoveredValue107 = (recoveredValue93 * recoveredValue20);
            float recoveredValue108 = (recoveredValue106 * recoveredValue35);
            float recoveredValue109 = (recoveredValue107 + recoveredValue108);
            float recoveredValue110 = recoveredValue109;
            float recoveredValue111 = (recoveredValue93 * recoveredValue22);
            float recoveredValue112 = (recoveredValue106 * recoveredValue37);
            float recoveredValue113 = (recoveredValue111 + recoveredValue112);
            float recoveredValue114 = recoveredValue113;
            float recoveredValue115 = (recoveredValue93 * recoveredValue24);
            float recoveredValue116 = (recoveredValue106 * recoveredValue39);
            float recoveredValue117 = (recoveredValue115 + recoveredValue116);
            float recoveredValue118 = recoveredValue117;
            int recoveredValue119 = recoveredValue55 + (1);
            com.spire.presentation.packages.sprodr recoveredValue120 = com.spire.presentation.drawing.ColorFormat.spr_u258F__u2547_((float)(recoveredValue110), (float)(recoveredValue114), (float)(recoveredValue118));
            boolean recoveredValue121 = ((com.spire.presentation.packages.sprwvn)(recoveredValue42)).add((java.lang.Object)(recoveredValue120));
            int recoveredValue122 = (int)(recoveredValue119);
            int recoveredValue123 = (int)(recoveredValue119);
            recoveredValue55 = recoveredValue122;
            recoveredValue56 = recoveredValue123;
            continue looprecoveredValue57;
         }
      }
   }

   private com.spire.presentation.drawing.ColorFormat spr_u2513__u253D_(com.spire.presentation.ActiveSlide arg0, com.spire.presentation.drawing.ColorFormat arg1, com.spire.presentation.drawing.ColorFormat arg2, int arg3, int arg4) {
      if (!(arg4 != 0)) {
         return (com.spire.presentation.drawing.ColorFormat)(arg1);
      }
      com.spire.presentation.packages.sprodr recoveredValue0 = ((com.spire.presentation.drawing.ColorFormat)(arg1)).spr_u2528__u2557_((com.spire.presentation.ActiveSlide)(arg0), (com.spire.presentation.packages.sprodr)(null));
      com.spire.presentation.packages.sprodr recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprodr recoveredValue2 = ((com.spire.presentation.drawing.ColorFormat)(arg2)).spr_u2528__u2557_((com.spire.presentation.ActiveSlide)(arg0), (com.spire.presentation.packages.sprodr)(null));
      com.spire.presentation.packages.sprodr recoveredValue3 = recoveredValue2;
      float recoveredValue4 = 0.0F;
      float recoveredValue5 = 0.0F;
      float recoveredValue6 = 0.0F;
      float recoveredValue7 = 0.0F;
      float recoveredValue8 = 0.0F;
      float recoveredValue9 = 0.0F;
      float[] recoveredValue10 = new float[1];
      recoveredValue10[0] = recoveredValue4;
      float[] recoveredValue11 = recoveredValue10;
      float[] recoveredValue12 = new float[1];
      recoveredValue12[0] = recoveredValue5;
      float[] recoveredValue13 = recoveredValue12;
      float[] recoveredValue14 = new float[1];
      recoveredValue14[0] = recoveredValue6;
      float[] recoveredValue15 = recoveredValue14;
      float recoveredValue16 = ((com.spire.presentation.packages.sprodr)(recoveredValue1)).spr_u203C_;
      float recoveredValue17 = ((com.spire.presentation.packages.sprodr)(recoveredValue1)).spr_u2026_;
      float recoveredValue18 = ((com.spire.presentation.packages.sprodr)(recoveredValue1)).spr_u2031_;
      com.spire.presentation.drawing.ColorFormat.spr_u252E__u2547_((float)(recoveredValue16), (float)(recoveredValue17), (float)(recoveredValue18), (float[])(recoveredValue11), (float[])(recoveredValue13), (float[])(recoveredValue15));
      float recoveredValue19 = recoveredValue11[0];
      float recoveredValue20 = recoveredValue19;
      float recoveredValue21 = recoveredValue13[0];
      float recoveredValue22 = recoveredValue21;
      float recoveredValue23 = recoveredValue14[0];
      float recoveredValue24 = recoveredValue23;
      float[] recoveredValue25 = new float[1];
      recoveredValue25[0] = recoveredValue7;
      float[] recoveredValue26 = recoveredValue25;
      float[] recoveredValue27 = new float[1];
      recoveredValue27[0] = recoveredValue8;
      float[] recoveredValue28 = recoveredValue27;
      float[] recoveredValue29 = new float[1];
      recoveredValue29[0] = recoveredValue9;
      float[] recoveredValue30 = recoveredValue29;
      float recoveredValue31 = ((com.spire.presentation.packages.sprodr)(recoveredValue3)).spr_u203C_;
      float recoveredValue32 = ((com.spire.presentation.packages.sprodr)(recoveredValue3)).spr_u2026_;
      float recoveredValue33 = ((com.spire.presentation.packages.sprodr)(recoveredValue3)).spr_u2031_;
      com.spire.presentation.drawing.ColorFormat.spr_u252E__u2547_((float)(recoveredValue31), (float)(recoveredValue32), (float)(recoveredValue33), (float[])(recoveredValue26), (float[])(recoveredValue28), (float[])(recoveredValue30));
      float recoveredValue34 = recoveredValue26[0];
      float recoveredValue35 = recoveredValue34;
      float recoveredValue36 = recoveredValue28[0];
      float recoveredValue37 = recoveredValue36;
      float recoveredValue38 = recoveredValue29[0];
      float recoveredValue39 = recoveredValue38;
      int recoveredValue40 = (arg4 - 1);
      float recoveredValue48;
      joinrecoveredValue41: {
if (recoveredValue40 != 0) {
         float recoveredValue42 = (float)(arg3);
         int recoveredValue43 = (arg4 - 1);
         float recoveredValue44 = (float)(recoveredValue43);
         float recoveredValue45 = (recoveredValue42 / recoveredValue44);
         recoveredValue48 = (float)(recoveredValue45);
         break joinrecoveredValue41;
      } else {
         recoveredValue48 = (float)(0.0F);
         break joinrecoveredValue41;
      }
      }
      float recoveredValue49 = recoveredValue48;
      float recoveredValue50 = (1.0F - recoveredValue49);
      float recoveredValue51 = recoveredValue50;
      float recoveredValue52 = (recoveredValue50 * recoveredValue20);
      float recoveredValue53 = (recoveredValue49 * recoveredValue35);
      float recoveredValue54 = (recoveredValue52 + recoveredValue53);
      float recoveredValue55 = recoveredValue54;
      float recoveredValue56 = (recoveredValue51 * recoveredValue22);
      float recoveredValue57 = (recoveredValue49 * recoveredValue37);
      float recoveredValue58 = (recoveredValue56 + recoveredValue57);
      float recoveredValue59 = recoveredValue58;
      float recoveredValue60 = (recoveredValue51 * recoveredValue24);
      float recoveredValue61 = (recoveredValue49 * recoveredValue39);
      float recoveredValue62 = (recoveredValue60 + recoveredValue61);
      float recoveredValue63 = recoveredValue62;
      com.spire.presentation.packages.sprodr recoveredValue64 = com.spire.presentation.drawing.ColorFormat.spr_u258F__u2547_((float)(recoveredValue55), (float)(recoveredValue59), (float)(recoveredValue63));
      com.spire.presentation.packages.sprodr recoveredValue65 = recoveredValue64;
      float recoveredValue66 = ((com.spire.presentation.packages.sprodr)(recoveredValue1)).spr_u2020_;
      float recoveredValue67 = (recoveredValue51 * recoveredValue66);
      float recoveredValue68 = ((com.spire.presentation.packages.sprodr)(recoveredValue3)).spr_u2020_;
      float recoveredValue69 = (recoveredValue49 * recoveredValue68);
      float recoveredValue70 = (recoveredValue67 + recoveredValue69);
      ((com.spire.presentation.packages.sprodr)(recoveredValue64)).spr_u2020_ = recoveredValue70;
      try {
         com.spire.presentation.drawing.ColorFormat recoveredValue85 = new com.spire.presentation.drawing.ColorFormat((com.spire.presentation.ISlideComponent)(null), (com.spire.presentation.packages.sprmqja)((com.spire.presentation.packages.sprmqja.spr_u2579__u2527_((int)(((int)((((((com.spire.presentation.packages.sprodr)(recoveredValue65)).spr_u2020_) * 255.0F))))), (int)(((int)((((((com.spire.presentation.packages.sprodr)(recoveredValue65)).spr_u203C_) * 255.0F))))), (int)(((int)((((((com.spire.presentation.packages.sprodr)(recoveredValue65)).spr_u2026_) * 255.0F))))), (int)(((int)((((((com.spire.presentation.packages.sprodr)(recoveredValue65)).spr_u2031_) * 255.0F)))))))));
         return (com.spire.presentation.drawing.ColorFormat)(recoveredValue85);
      } catch (java.lang.Exception recoveredValue86) {
         ((java.lang.Exception)(recoveredValue86)).printStackTrace();
         return (com.spire.presentation.drawing.ColorFormat)(null);
      }
   }


   public sproqr(com.spire.presentation.packages.sprwgr arg0, com.spire.presentation.packages.sprcxq arg1, com.spire.presentation.packages.sprmpr arg2) throws com.spire.presentation.packages.sprpvaa, com.spire.presentation.DocumentEditException, java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException, com.spire.presentation.packages.sprecr {
      super();
      this.spr_u2020_ = arg0;
      com.spire.presentation.packages.spryqr recoveredValue0 = com.spire.presentation.packages.spryqr.spr_u2511__u253D_((com.spire.presentation.packages.sproqr)(this), (com.spire.presentation.packages.sprbgr)(arg1), (com.spire.presentation.packages.spryqr)(null));
      com.spire.presentation.packages.sprmlr recoveredValue1 = (com.spire.presentation.packages.sprmlr)((java.lang.Object)(recoveredValue0));
      this.spr_u2026_ = recoveredValue1;
      com.spire.presentation.packages.sprmlr recoveredValue2 = ((com.spire.presentation.packages.sproqr)(this)).spr_u2501__u253D_();
      ((com.spire.presentation.packages.sprmlr)(recoveredValue2)).spr_u2518__u253D_((com.spire.presentation.packages.sprhor)(null), (com.spire.presentation.packages.sprmpr)(arg2));
      com.spire.presentation.packages.sprmlr recoveredValue3 = ((com.spire.presentation.packages.sproqr)(this)).spr_u2026_;
      com.spire.presentation.packages.sprwvn recoveredValue4 = ((com.spire.presentation.packages.sprmlr)(recoveredValue3)).spr_u2593__u00A7_();
      java.lang.Object recoveredValue5 = ((com.spire.presentation.packages.sprwvn)(recoveredValue4)).get((int)(0));
      com.spire.presentation.packages.sprhor recoveredValue6 = (com.spire.presentation.packages.sprhor)((java.lang.Object)(recoveredValue5));
      this.spr_u2031_ = recoveredValue6;
      com.spire.presentation.packages.sprhor recoveredValue7 = ((com.spire.presentation.packages.sproqr)(this)).spr_u2031_;
      com.spire.presentation.packages.sproor recoveredValue8 = ((com.spire.presentation.packages.sprhor)(recoveredValue7)).spr_u2103__u253D_();
      boolean recoveredValue9 = ((com.spire.presentation.packages.sproor)(recoveredValue8)).add((java.lang.Object)(arg2));
      com.spire.presentation.packages.sprwvn recoveredValue11 = new com.spire.presentation.packages.sprwvn();
      this.spr_u2018_ = recoveredValue11;
      com.spire.presentation.packages.sprhor recoveredValue12 = ((com.spire.presentation.packages.sproqr)(this)).spr_u2031_;
      com.spire.presentation.packages.sprwvn recoveredValue13 = ((com.spire.presentation.packages.sproqr)(this)).spr_u2018_;
      com.spire.presentation.packages.sproqr.spr_u2446__u253C_((com.spire.presentation.packages.sprhor)(recoveredValue12), (com.spire.presentation.packages.sprwvn)(recoveredValue13), (boolean)(((0 & 1) != 0)));
      tryExitrecoveredValue14: {
try {
         com.spire.presentation.GroupShape recoveredValue19 = new com.spire.presentation.GroupShape((com.spire.presentation.ShapeCollection)((((com.spire.presentation.ActiveSlide)((((com.spire.presentation.packages.sprwgr)((((com.spire.presentation.packages.sproqr)(this)).spr_u2504__u21C7_()))).getSlide()))).getShapes())));
         this.spr_u201D_ = recoveredValue19;
         
         break tryExitrecoveredValue14;
      } catch (java.lang.Exception recoveredValue21) {
         ((java.lang.Exception)(recoveredValue21)).printStackTrace();
         com.spire.presentation.GroupShape recoveredValue22 = ((com.spire.presentation.packages.sproqr)(this)).spr_u201D_;
         com.spire.presentation.GroupShapeLocking recoveredValue23 = ((com.spire.presentation.GroupShape)(recoveredValue22)).getShapeLocking();
         com.spire.presentation.GroupShapeLocking recoveredValue24 = recoveredValue23;
         ((com.spire.presentation.GroupShapeLocking)(recoveredValue24)).setUngroupingProtection((boolean)(((1 & 1) != 0)));
         ((com.spire.presentation.GroupShapeLocking)(recoveredValue24)).setResizeProtection((boolean)(((1 & 1) != 0)));
         ((com.spire.presentation.GroupShapeLocking)(recoveredValue24)).setRotationProtection((boolean)(((1 & 1) != 0)));
         ((com.spire.presentation.GroupShapeLocking)(recoveredValue24)).setPositionProtection((boolean)(((1 & 1) != 0)));
         ((com.spire.presentation.GroupShapeLocking)(recoveredValue24)).setGroupingProtection((boolean)(((1 & 1) != 0)));
         com.spire.presentation.GroupShape recoveredValue25 = ((com.spire.presentation.packages.sproqr)(this)).spr_u201D_;
         com.spire.presentation.ShapeCollection recoveredValue26 = ((com.spire.presentation.GroupShape)(recoveredValue25)).getShapes();
         com.spire.presentation.ShapeCollection recoveredValue27 = recoveredValue26;
         com.spire.presentation.packages.sprwvn recoveredValue28 = this.spr_u251F__u253C_();
         com.spire.presentation.packages.sprwvn recoveredValue29 = recoveredValue28;
         int recoveredValue30 = 0;
         java.util.Iterator recoveredValue31 = ((java.lang.Iterable)(recoveredValue29)).iterator();
         java.util.Iterator recoveredValue32 = recoveredValue31;
         int recoveredValue33 = (int)(recoveredValue30);
         looprecoveredValue34: while (true) {
            boolean recoveredValue35 = ((java.util.Iterator)(recoveredValue32)).hasNext();
            if ((recoveredValue35 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue36 = ((java.util.Iterator)(recoveredValue32)).next();
               com.spire.presentation.packages.sprglr recoveredValue37 = (com.spire.presentation.packages.sprglr)((java.lang.Object)(recoveredValue36));
               com.spire.presentation.packages.sprglr recoveredValue38 = recoveredValue37;
               com.spire.presentation.ShapeNode recoveredValue39 = ((com.spire.presentation.packages.sprglr)(recoveredValue38)).spr_u2582__u2520_();
               ((com.spire.presentation.ShapeNode)(recoveredValue39)).spr_u222D__u2538_((java.lang.Object)(recoveredValue27));
               com.spire.presentation.ShapeNode recoveredValue40 = ((com.spire.presentation.packages.sprglr)(recoveredValue38)).spr_u2582__u2520_();
               int recoveredValue41 = ((com.spire.presentation.ShapeCollection)(recoveredValue27)).spr_u253E__u2153_((com.spire.presentation.Shape)(recoveredValue40));
               com.spire.presentation.packages.sprhor recoveredValue42 = ((com.spire.presentation.packages.sprglr)(recoveredValue38)).spr_u2504__u21C7_();
               com.spire.presentation.packages.sproor recoveredValue43 = ((com.spire.presentation.packages.sprhor)(recoveredValue42)).spr_u2103__u253D_();
               int recoveredValue44 = ((com.spire.presentation.packages.sproor)(recoveredValue43)).size();
               if (recoveredValue44 <= 0) {
                  com.spire.presentation.packages.sprhor recoveredValue45 = ((com.spire.presentation.packages.sprglr)(recoveredValue38)).spr_u2504__u21C7_();
                  com.spire.presentation.packages.sprair recoveredValue46 = ((com.spire.presentation.packages.sprhor)(recoveredValue45)).spr_u25D0__u253C_();
                  com.spire.presentation.packages.sprair recoveredValue47 = recoveredValue46;
                  com.spire.presentation.packages.sprwgr recoveredValue48 = ((com.spire.presentation.packages.sproqr)(this)).spr_u2020_;
                  com.spire.presentation.packages.sprrwq recoveredValue49 = ((com.spire.presentation.packages.sprwgr)(recoveredValue48)).spr_u2031_;
                  com.spire.presentation.packages.sprgyq recoveredValue50 = ((com.spire.presentation.packages.sprrwq)(recoveredValue49)).spr_u203C_;
                  com.spire.presentation.packages.sprsvq recoveredValue51 = ((com.spire.presentation.packages.sprgyq)(recoveredValue50)).spr_u201D_;
                  this.spr_uFE3C__u253C_((com.spire.presentation.packages.sprglr)(recoveredValue38), (com.spire.presentation.packages.sprsvq)(recoveredValue51));
                  com.spire.presentation.packages.sprwgr recoveredValue52 = ((com.spire.presentation.packages.sproqr)(this)).spr_u2504__u21C7_();
                  com.spire.presentation.packages.sprgvq recoveredValue53 = ((com.spire.presentation.packages.sprwgr)(recoveredValue52)).spr_u232C_;
                  com.spire.presentation.packages.sprqmr recoveredValue54 = ((com.spire.presentation.packages.sprgvq)(recoveredValue53)).spr_u203C_;
                  com.spire.presentation.packages.sprlmr recoveredValue55 = ((com.spire.presentation.packages.sprqmr)(recoveredValue54)).spr_u2031_;
                  int recoveredValue56 = recoveredValue33 + (1);
                  int recoveredValue57 = ((com.spire.presentation.ShapeCollection)(recoveredValue27)).getCount();
                  this.spr_u251E__u253C_((com.spire.presentation.packages.sprair)(recoveredValue47), (com.spire.presentation.packages.sprglr)(recoveredValue38), (com.spire.presentation.packages.sprlmr)(recoveredValue55), (int)(recoveredValue33), (int)(recoveredValue57));
                  com.spire.presentation.packages.sprecz recoveredValue58 = ((com.spire.presentation.packages.sprair)(recoveredValue47)).spr_u203B_;
                  if (recoveredValue58 == null) {
                     int recoveredValue59 = (int)(recoveredValue56);
                     recoveredValue33 = recoveredValue59;
                     continue looprecoveredValue34;
                  } else {
                     com.spire.presentation.packages.sprecz recoveredValue60 = ((com.spire.presentation.packages.sprair)(recoveredValue47)).spr_u203B_;
                     com.spire.presentation.packages.sprecz recoveredValue61 = recoveredValue60;
                     java.lang.String recoveredValue62 = "solidFill";
                     java.lang.String recoveredValue63 = "http://schemas.openxmlformats.org/drawingml/2006/main";
                     com.spire.presentation.packages.sprhfr recoveredValue64 = ((com.spire.presentation.packages.sprecz)(recoveredValue60)).spr_u2120__u253A_((java.lang.String)(recoveredValue62), (java.lang.String)(recoveredValue63));
                     com.spire.presentation.packages.sprhfr recoveredValue65 = recoveredValue64;
                     if (recoveredValue64 == null) {
                        java.lang.String recoveredValue66 = "blipFill";
                        java.lang.String recoveredValue67 = "http://schemas.openxmlformats.org/drawingml/2006/main";
                        com.spire.presentation.packages.sprhfr recoveredValue68 = ((com.spire.presentation.packages.sprecz)(recoveredValue61)).spr_u2120__u253A_((java.lang.String)(recoveredValue66), (java.lang.String)(recoveredValue67));
                        com.spire.presentation.packages.sprhfr recoveredValue69 = recoveredValue68;
                        if (recoveredValue68 == null) {
                           int recoveredValue70 = (int)(recoveredValue56);
                           recoveredValue33 = recoveredValue70;
                           continue looprecoveredValue34;
                        } else {
                           com.spire.presentation.packages.spremr recoveredValue71 = ((com.spire.presentation.packages.sprglr)(recoveredValue38)).spr_uFE3C__u253F_();
                           com.spire.presentation.drawing.FillFormat recoveredValue72 = ((com.spire.presentation.packages.spremr)(recoveredValue71)).spr_u2533__u253F_();
                           com.spire.presentation.drawing.FillFormatType recoveredValue73 = com.spire.presentation.drawing.FillFormatType.PICTURE;
                           ((com.spire.presentation.drawing.FillFormat)(recoveredValue72)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue73));
                           com.spire.presentation.packages.spremr recoveredValue74 = ((com.spire.presentation.packages.sprglr)(recoveredValue38)).spr_uFE3C__u253F_();
                           com.spire.presentation.drawing.FillFormat recoveredValue75 = ((com.spire.presentation.packages.spremr)(recoveredValue74)).spr_u2533__u253F_();
                           com.spire.presentation.drawing.PictureFillFormat recoveredValue76 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue75)).getPictureFill();
                           ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue76)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue69));
                           int recoveredValue77 = (int)(recoveredValue56);
                           recoveredValue33 = recoveredValue77;
                           continue looprecoveredValue34;
                        }
                     } else {
                        java.lang.Object recoveredValue78 = null;
                        java.lang.Object recoveredValue79 = (java.lang.Object)((java.lang.Object)(recoveredValue78));
                        com.spire.presentation.drawing.ColorFormat recoveredValue103;
                        tryExitrecoveredValue80: {
                  try {
                           com.spire.presentation.drawing.ColorFormat recoveredValue83 = new com.spire.presentation.drawing.ColorFormat((com.spire.presentation.ISlideComponent)((((com.spire.presentation.packages.sprwgr)(arg0)).getSlide())));
                           com.spire.presentation.drawing.ColorFormat recoveredValue84 = recoveredValue83;
                           recoveredValue79 = (java.lang.Object)(recoveredValue84);
                           recoveredValue103 = (com.spire.presentation.drawing.ColorFormat)(recoveredValue84);
                           break tryExitrecoveredValue80;
                        } catch (java.lang.Exception recoveredValue86) {
                           java.lang.Object recoveredValue87 = recoveredValue79;
                           ((java.lang.Exception)(recoveredValue86)).printStackTrace();
                           ((com.spire.presentation.drawing.ColorFormat)(recoveredValue87)).spr_u252A__u2547_((com.spire.presentation.packages.sprhfr)(recoveredValue65), (boolean)(((0 & 1) != 0)));
                           com.spire.presentation.packages.spremr recoveredValue88 = ((com.spire.presentation.packages.sprglr)(recoveredValue38)).spr_uFE3C__u253F_();
                           com.spire.presentation.drawing.FillFormat recoveredValue89 = ((com.spire.presentation.packages.spremr)(recoveredValue88)).spr_u2533__u253F_();
                           com.spire.presentation.drawing.ColorFormat recoveredValue90 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue89)).getSolidColor();
                           ((com.spire.presentation.drawing.ColorFormat)(recoveredValue90)).spr_u25A4__u2547_((com.spire.presentation.drawing.ColorFormat)((com.spire.presentation.drawing.ColorFormat)(recoveredValue87)));
                           java.lang.String recoveredValue91 = "blipFill";
                           java.lang.String recoveredValue92 = "http://schemas.openxmlformats.org/drawingml/2006/main";
                           com.spire.presentation.packages.sprhfr recoveredValue93 = ((com.spire.presentation.packages.sprecz)(recoveredValue61)).spr_u2120__u253A_((java.lang.String)(recoveredValue91), (java.lang.String)(recoveredValue92));
                           com.spire.presentation.packages.sprhfr recoveredValue94 = recoveredValue93;
                           if (recoveredValue93 == null) {
                              int recoveredValue95 = (int)(recoveredValue56);
                              recoveredValue33 = recoveredValue95;
                              continue looprecoveredValue34;
                           } else {
                              com.spire.presentation.packages.spremr recoveredValue96 = ((com.spire.presentation.packages.sprglr)(recoveredValue38)).spr_uFE3C__u253F_();
                              com.spire.presentation.drawing.FillFormat recoveredValue97 = ((com.spire.presentation.packages.spremr)(recoveredValue96)).spr_u2533__u253F_();
                              com.spire.presentation.drawing.FillFormatType recoveredValue98 = com.spire.presentation.drawing.FillFormatType.PICTURE;
                              ((com.spire.presentation.drawing.FillFormat)(recoveredValue97)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue98));
                              com.spire.presentation.packages.spremr recoveredValue99 = ((com.spire.presentation.packages.sprglr)(recoveredValue38)).spr_uFE3C__u253F_();
                              com.spire.presentation.drawing.FillFormat recoveredValue100 = ((com.spire.presentation.packages.spremr)(recoveredValue99)).spr_u2533__u253F_();
                              com.spire.presentation.drawing.PictureFillFormat recoveredValue101 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue100)).getPictureFill();
                              ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue101)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue94));
                              int recoveredValue102 = (int)(recoveredValue56);
                              recoveredValue33 = recoveredValue102;
                              continue looprecoveredValue34;
                           }
                        }
                        }
                        ((com.spire.presentation.drawing.ColorFormat)(recoveredValue103)).spr_u252A__u2547_((com.spire.presentation.packages.sprhfr)(recoveredValue65), (boolean)(((0 & 1) != 0)));
                        com.spire.presentation.packages.spremr recoveredValue104 = ((com.spire.presentation.packages.sprglr)(recoveredValue38)).spr_uFE3C__u253F_();
                        com.spire.presentation.drawing.FillFormat recoveredValue105 = ((com.spire.presentation.packages.spremr)(recoveredValue104)).spr_u2533__u253F_();
                        com.spire.presentation.drawing.ColorFormat recoveredValue106 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue105)).getSolidColor();
                        ((com.spire.presentation.drawing.ColorFormat)(recoveredValue106)).spr_u25A4__u2547_((com.spire.presentation.drawing.ColorFormat)(recoveredValue103));
                        java.lang.String recoveredValue107 = "blipFill";
                        java.lang.String recoveredValue108 = "http://schemas.openxmlformats.org/drawingml/2006/main";
                        com.spire.presentation.packages.sprhfr recoveredValue109 = ((com.spire.presentation.packages.sprecz)(recoveredValue61)).spr_u2120__u253A_((java.lang.String)(recoveredValue107), (java.lang.String)(recoveredValue108));
                        com.spire.presentation.packages.sprhfr recoveredValue110 = recoveredValue109;
                        if (recoveredValue109 == null) {
                           int recoveredValue111 = (int)(recoveredValue56);
                           recoveredValue33 = recoveredValue111;
                           continue looprecoveredValue34;
                        } else {
                           com.spire.presentation.packages.spremr recoveredValue112 = ((com.spire.presentation.packages.sprglr)(recoveredValue38)).spr_uFE3C__u253F_();
                           com.spire.presentation.drawing.FillFormat recoveredValue113 = ((com.spire.presentation.packages.spremr)(recoveredValue112)).spr_u2533__u253F_();
                           com.spire.presentation.drawing.FillFormatType recoveredValue114 = com.spire.presentation.drawing.FillFormatType.PICTURE;
                           ((com.spire.presentation.drawing.FillFormat)(recoveredValue113)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue114));
                           com.spire.presentation.packages.spremr recoveredValue115 = ((com.spire.presentation.packages.sprglr)(recoveredValue38)).spr_uFE3C__u253F_();
                           com.spire.presentation.drawing.FillFormat recoveredValue116 = ((com.spire.presentation.packages.spremr)(recoveredValue115)).spr_u2533__u253F_();
                           com.spire.presentation.drawing.PictureFillFormat recoveredValue117 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue116)).getPictureFill();
                           ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue117)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue110));
                           int recoveredValue118 = (int)(recoveredValue56);
                           recoveredValue33 = recoveredValue118;
                           continue looprecoveredValue34;
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprhor recoveredValue119 = ((com.spire.presentation.packages.sprglr)(recoveredValue38)).spr_u2504__u21C7_();
                  com.spire.presentation.packages.sproor recoveredValue120 = ((com.spire.presentation.packages.sprhor)(recoveredValue119)).spr_u2103__u253D_();
                  java.lang.Object recoveredValue121 = ((com.spire.presentation.packages.sproor)(recoveredValue120)).get((int)(0));
                  com.spire.presentation.packages.sprmpr recoveredValue122 = (com.spire.presentation.packages.sprmpr)((java.lang.Object)(recoveredValue121));
                  com.spire.presentation.packages.sprmpr recoveredValue123 = (com.spire.presentation.packages.sprmpr)((java.lang.Object)(recoveredValue122));
                  com.spire.presentation.packages.sprair recoveredValue124 = ((com.spire.presentation.packages.sprmpr)(recoveredValue123)).spr_u25D0__u253C_();
                  com.spire.presentation.packages.sprair recoveredValue125 = recoveredValue124;
                  com.spire.presentation.packages.sprwgr recoveredValue126 = ((com.spire.presentation.packages.sproqr)(this)).spr_u2020_;
                  com.spire.presentation.packages.sprrwq recoveredValue127 = ((com.spire.presentation.packages.sprwgr)(recoveredValue126)).spr_u2031_;
                  com.spire.presentation.packages.sprgyq recoveredValue128 = ((com.spire.presentation.packages.sprrwq)(recoveredValue127)).spr_u203C_;
                  com.spire.presentation.packages.sprsvq recoveredValue129 = ((com.spire.presentation.packages.sprgyq)(recoveredValue128)).spr_u201D_;
                  this.spr_uFE3C__u253C_((com.spire.presentation.packages.sprglr)(recoveredValue38), (com.spire.presentation.packages.sprsvq)(recoveredValue129));
                  com.spire.presentation.packages.sprwgr recoveredValue130 = ((com.spire.presentation.packages.sproqr)(this)).spr_u2504__u21C7_();
                  com.spire.presentation.packages.sprgvq recoveredValue131 = ((com.spire.presentation.packages.sprwgr)(recoveredValue130)).spr_u232C_;
                  com.spire.presentation.packages.sprqmr recoveredValue132 = ((com.spire.presentation.packages.sprgvq)(recoveredValue131)).spr_u203C_;
                  com.spire.presentation.packages.sprlmr recoveredValue133 = ((com.spire.presentation.packages.sprqmr)(recoveredValue132)).spr_u2031_;
                  int recoveredValue134 = recoveredValue33 + (1);
                  int recoveredValue135 = ((com.spire.presentation.ShapeCollection)(recoveredValue27)).getCount();
                  this.spr_u251E__u253C_((com.spire.presentation.packages.sprair)(recoveredValue125), (com.spire.presentation.packages.sprglr)(recoveredValue38), (com.spire.presentation.packages.sprlmr)(recoveredValue133), (int)(recoveredValue33), (int)(recoveredValue135));
                  com.spire.presentation.packages.sprecz recoveredValue136 = ((com.spire.presentation.packages.sprair)(recoveredValue125)).spr_u203B_;
                  if (recoveredValue136 == null) {
                     int recoveredValue137 = (int)(recoveredValue134);
                     recoveredValue33 = recoveredValue137;
                     continue looprecoveredValue34;
                  } else {
                     com.spire.presentation.packages.sprecz recoveredValue138 = ((com.spire.presentation.packages.sprair)(recoveredValue125)).spr_u203B_;
                     com.spire.presentation.packages.sprecz recoveredValue139 = recoveredValue138;
                     java.lang.String recoveredValue140 = "solidFill";
                     java.lang.String recoveredValue141 = "http://schemas.openxmlformats.org/drawingml/2006/main";
                     com.spire.presentation.packages.sprhfr recoveredValue142 = ((com.spire.presentation.packages.sprecz)(recoveredValue138)).spr_u2120__u253A_((java.lang.String)(recoveredValue140), (java.lang.String)(recoveredValue141));
                     com.spire.presentation.packages.sprhfr recoveredValue143 = recoveredValue142;
                     if (recoveredValue142 == null) {
                        java.lang.String recoveredValue144 = "blipFill";
                        java.lang.String recoveredValue145 = "http://schemas.openxmlformats.org/drawingml/2006/main";
                        com.spire.presentation.packages.sprhfr recoveredValue146 = ((com.spire.presentation.packages.sprecz)(recoveredValue139)).spr_u2120__u253A_((java.lang.String)(recoveredValue144), (java.lang.String)(recoveredValue145));
                        com.spire.presentation.packages.sprhfr recoveredValue147 = recoveredValue146;
                        if (recoveredValue146 == null) {
                           int recoveredValue148 = (int)(recoveredValue134);
                           recoveredValue33 = recoveredValue148;
                           continue looprecoveredValue34;
                        } else {
                           com.spire.presentation.packages.spremr recoveredValue149 = ((com.spire.presentation.packages.sprglr)(recoveredValue38)).spr_uFE3C__u253F_();
                           com.spire.presentation.drawing.FillFormat recoveredValue150 = ((com.spire.presentation.packages.spremr)(recoveredValue149)).spr_u2533__u253F_();
                           com.spire.presentation.drawing.FillFormatType recoveredValue151 = com.spire.presentation.drawing.FillFormatType.PICTURE;
                           ((com.spire.presentation.drawing.FillFormat)(recoveredValue150)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue151));
                           com.spire.presentation.packages.spremr recoveredValue152 = ((com.spire.presentation.packages.sprglr)(recoveredValue38)).spr_uFE3C__u253F_();
                           com.spire.presentation.drawing.FillFormat recoveredValue153 = ((com.spire.presentation.packages.spremr)(recoveredValue152)).spr_u2533__u253F_();
                           com.spire.presentation.drawing.PictureFillFormat recoveredValue154 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue153)).getPictureFill();
                           ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue154)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue147));
                           int recoveredValue155 = (int)(recoveredValue134);
                           recoveredValue33 = recoveredValue155;
                           continue looprecoveredValue34;
                        }
                     } else {
                        java.lang.Object recoveredValue156 = null;
                        java.lang.Object recoveredValue157 = (java.lang.Object)((java.lang.Object)(recoveredValue156));
                        com.spire.presentation.drawing.ColorFormat recoveredValue181;
                        tryExitrecoveredValue158: {
                  try {
                           com.spire.presentation.drawing.ColorFormat recoveredValue161 = new com.spire.presentation.drawing.ColorFormat((com.spire.presentation.ISlideComponent)((((com.spire.presentation.packages.sprwgr)(arg0)).getSlide())));
                           com.spire.presentation.drawing.ColorFormat recoveredValue162 = recoveredValue161;
                           recoveredValue157 = (java.lang.Object)(recoveredValue162);
                           recoveredValue181 = (com.spire.presentation.drawing.ColorFormat)(recoveredValue162);
                           break tryExitrecoveredValue158;
                        } catch (java.lang.Exception recoveredValue164) {
                           java.lang.Object recoveredValue165 = recoveredValue157;
                           ((java.lang.Exception)(recoveredValue164)).printStackTrace();
                           ((com.spire.presentation.drawing.ColorFormat)(recoveredValue165)).spr_u252A__u2547_((com.spire.presentation.packages.sprhfr)(recoveredValue143), (boolean)(((0 & 1) != 0)));
                           com.spire.presentation.packages.spremr recoveredValue166 = ((com.spire.presentation.packages.sprglr)(recoveredValue38)).spr_uFE3C__u253F_();
                           com.spire.presentation.drawing.FillFormat recoveredValue167 = ((com.spire.presentation.packages.spremr)(recoveredValue166)).spr_u2533__u253F_();
                           com.spire.presentation.drawing.ColorFormat recoveredValue168 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue167)).getSolidColor();
                           ((com.spire.presentation.drawing.ColorFormat)(recoveredValue168)).spr_u25A4__u2547_((com.spire.presentation.drawing.ColorFormat)((com.spire.presentation.drawing.ColorFormat)(recoveredValue165)));
                           java.lang.String recoveredValue169 = "blipFill";
                           java.lang.String recoveredValue170 = "http://schemas.openxmlformats.org/drawingml/2006/main";
                           com.spire.presentation.packages.sprhfr recoveredValue171 = ((com.spire.presentation.packages.sprecz)(recoveredValue139)).spr_u2120__u253A_((java.lang.String)(recoveredValue169), (java.lang.String)(recoveredValue170));
                           com.spire.presentation.packages.sprhfr recoveredValue172 = recoveredValue171;
                           if (recoveredValue171 == null) {
                              int recoveredValue173 = (int)(recoveredValue134);
                              recoveredValue33 = recoveredValue173;
                              continue looprecoveredValue34;
                           } else {
                              com.spire.presentation.packages.spremr recoveredValue174 = ((com.spire.presentation.packages.sprglr)(recoveredValue38)).spr_uFE3C__u253F_();
                              com.spire.presentation.drawing.FillFormat recoveredValue175 = ((com.spire.presentation.packages.spremr)(recoveredValue174)).spr_u2533__u253F_();
                              com.spire.presentation.drawing.FillFormatType recoveredValue176 = com.spire.presentation.drawing.FillFormatType.PICTURE;
                              ((com.spire.presentation.drawing.FillFormat)(recoveredValue175)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue176));
                              com.spire.presentation.packages.spremr recoveredValue177 = ((com.spire.presentation.packages.sprglr)(recoveredValue38)).spr_uFE3C__u253F_();
                              com.spire.presentation.drawing.FillFormat recoveredValue178 = ((com.spire.presentation.packages.spremr)(recoveredValue177)).spr_u2533__u253F_();
                              com.spire.presentation.drawing.PictureFillFormat recoveredValue179 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue178)).getPictureFill();
                              ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue179)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue172));
                              int recoveredValue180 = (int)(recoveredValue134);
                              recoveredValue33 = recoveredValue180;
                              continue looprecoveredValue34;
                           }
                        }
                        }
                        ((com.spire.presentation.drawing.ColorFormat)(recoveredValue181)).spr_u252A__u2547_((com.spire.presentation.packages.sprhfr)(recoveredValue143), (boolean)(((0 & 1) != 0)));
                        com.spire.presentation.packages.spremr recoveredValue182 = ((com.spire.presentation.packages.sprglr)(recoveredValue38)).spr_uFE3C__u253F_();
                        com.spire.presentation.drawing.FillFormat recoveredValue183 = ((com.spire.presentation.packages.spremr)(recoveredValue182)).spr_u2533__u253F_();
                        com.spire.presentation.drawing.ColorFormat recoveredValue184 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue183)).getSolidColor();
                        ((com.spire.presentation.drawing.ColorFormat)(recoveredValue184)).spr_u25A4__u2547_((com.spire.presentation.drawing.ColorFormat)(recoveredValue181));
                        java.lang.String recoveredValue185 = "blipFill";
                        java.lang.String recoveredValue186 = "http://schemas.openxmlformats.org/drawingml/2006/main";
                        com.spire.presentation.packages.sprhfr recoveredValue187 = ((com.spire.presentation.packages.sprecz)(recoveredValue139)).spr_u2120__u253A_((java.lang.String)(recoveredValue185), (java.lang.String)(recoveredValue186));
                        com.spire.presentation.packages.sprhfr recoveredValue188 = recoveredValue187;
                        if (recoveredValue187 == null) {
                           int recoveredValue189 = (int)(recoveredValue134);
                           recoveredValue33 = recoveredValue189;
                           continue looprecoveredValue34;
                        } else {
                           com.spire.presentation.packages.spremr recoveredValue190 = ((com.spire.presentation.packages.sprglr)(recoveredValue38)).spr_uFE3C__u253F_();
                           com.spire.presentation.drawing.FillFormat recoveredValue191 = ((com.spire.presentation.packages.spremr)(recoveredValue190)).spr_u2533__u253F_();
                           com.spire.presentation.drawing.FillFormatType recoveredValue192 = com.spire.presentation.drawing.FillFormatType.PICTURE;
                           ((com.spire.presentation.drawing.FillFormat)(recoveredValue191)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue192));
                           com.spire.presentation.packages.spremr recoveredValue193 = ((com.spire.presentation.packages.sprglr)(recoveredValue38)).spr_uFE3C__u253F_();
                           com.spire.presentation.drawing.FillFormat recoveredValue194 = ((com.spire.presentation.packages.spremr)(recoveredValue193)).spr_u2533__u253F_();
                           com.spire.presentation.drawing.PictureFillFormat recoveredValue195 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue194)).getPictureFill();
                           ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue195)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue188));
                           int recoveredValue196 = (int)(recoveredValue134);
                           recoveredValue33 = recoveredValue196;
                           continue looprecoveredValue34;
                        }
                     }
                  }
               }
            }
         }
      }
      }
      com.spire.presentation.GroupShape recoveredValue197 = ((com.spire.presentation.packages.sproqr)(this)).spr_u201D_;
      com.spire.presentation.GroupShapeLocking recoveredValue198 = ((com.spire.presentation.GroupShape)(recoveredValue197)).getShapeLocking();
      com.spire.presentation.GroupShapeLocking recoveredValue199 = recoveredValue198;
      ((com.spire.presentation.GroupShapeLocking)(recoveredValue199)).setUngroupingProtection((boolean)(((1 & 1) != 0)));
      ((com.spire.presentation.GroupShapeLocking)(recoveredValue199)).setResizeProtection((boolean)(((1 & 1) != 0)));
      ((com.spire.presentation.GroupShapeLocking)(recoveredValue199)).setRotationProtection((boolean)(((1 & 1) != 0)));
      ((com.spire.presentation.GroupShapeLocking)(recoveredValue199)).setPositionProtection((boolean)(((1 & 1) != 0)));
      ((com.spire.presentation.GroupShapeLocking)(recoveredValue199)).setGroupingProtection((boolean)(((1 & 1) != 0)));
      com.spire.presentation.GroupShape recoveredValue200 = ((com.spire.presentation.packages.sproqr)(this)).spr_u201D_;
      com.spire.presentation.ShapeCollection recoveredValue201 = ((com.spire.presentation.GroupShape)(recoveredValue200)).getShapes();
      com.spire.presentation.ShapeCollection recoveredValue202 = recoveredValue201;
      com.spire.presentation.packages.sprwvn recoveredValue203 = this.spr_u251F__u253C_();
      com.spire.presentation.packages.sprwvn recoveredValue204 = recoveredValue203;
      int recoveredValue205 = 0;
      java.util.Iterator recoveredValue206 = ((java.lang.Iterable)(recoveredValue204)).iterator();
      java.util.Iterator recoveredValue207 = recoveredValue206;
      int recoveredValue208 = (int)(recoveredValue205);
      looprecoveredValue209: while (true) {
         boolean recoveredValue210 = ((java.util.Iterator)(recoveredValue207)).hasNext();
         if ((recoveredValue210 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue211 = ((java.util.Iterator)(recoveredValue207)).next();
            com.spire.presentation.packages.sprglr recoveredValue212 = (com.spire.presentation.packages.sprglr)((java.lang.Object)(recoveredValue211));
            com.spire.presentation.packages.sprglr recoveredValue213 = recoveredValue212;
            com.spire.presentation.ShapeNode recoveredValue214 = ((com.spire.presentation.packages.sprglr)(recoveredValue213)).spr_u2582__u2520_();
            ((com.spire.presentation.ShapeNode)(recoveredValue214)).spr_u222D__u2538_((java.lang.Object)(recoveredValue202));
            com.spire.presentation.ShapeNode recoveredValue215 = ((com.spire.presentation.packages.sprglr)(recoveredValue213)).spr_u2582__u2520_();
            int recoveredValue216 = ((com.spire.presentation.ShapeCollection)(recoveredValue202)).spr_u253E__u2153_((com.spire.presentation.Shape)(recoveredValue215));
            com.spire.presentation.packages.sprhor recoveredValue217 = ((com.spire.presentation.packages.sprglr)(recoveredValue213)).spr_u2504__u21C7_();
            com.spire.presentation.packages.sproor recoveredValue218 = ((com.spire.presentation.packages.sprhor)(recoveredValue217)).spr_u2103__u253D_();
            int recoveredValue219 = ((com.spire.presentation.packages.sproor)(recoveredValue218)).size();
            com.spire.presentation.packages.sprair recoveredValue231;
            joinrecoveredValue220: {
      if (recoveredValue219 <= 0) {
               com.spire.presentation.packages.sprhor recoveredValue221 = ((com.spire.presentation.packages.sprglr)(recoveredValue213)).spr_u2504__u21C7_();
               com.spire.presentation.packages.sprair recoveredValue222 = ((com.spire.presentation.packages.sprhor)(recoveredValue221)).spr_u25D0__u253C_();
               recoveredValue231 = (com.spire.presentation.packages.sprair)(recoveredValue222);
               break joinrecoveredValue220;
            } else {
               com.spire.presentation.packages.sprhor recoveredValue224 = ((com.spire.presentation.packages.sprglr)(recoveredValue213)).spr_u2504__u21C7_();
               com.spire.presentation.packages.sproor recoveredValue225 = ((com.spire.presentation.packages.sprhor)(recoveredValue224)).spr_u2103__u253D_();
               java.lang.Object recoveredValue226 = ((com.spire.presentation.packages.sproor)(recoveredValue225)).get((int)(0));
               com.spire.presentation.packages.sprmpr recoveredValue227 = (com.spire.presentation.packages.sprmpr)((java.lang.Object)(recoveredValue226));
               com.spire.presentation.packages.sprmpr recoveredValue228 = (com.spire.presentation.packages.sprmpr)((java.lang.Object)(recoveredValue227));
               com.spire.presentation.packages.sprair recoveredValue229 = ((com.spire.presentation.packages.sprmpr)(recoveredValue228)).spr_u25D0__u253C_();
               recoveredValue231 = (com.spire.presentation.packages.sprair)(recoveredValue229);
               break joinrecoveredValue220;
            }
            }
            com.spire.presentation.packages.sprair recoveredValue232 = recoveredValue231;
            com.spire.presentation.packages.sprwgr recoveredValue233 = ((com.spire.presentation.packages.sproqr)(this)).spr_u2020_;
            com.spire.presentation.packages.sprrwq recoveredValue234 = ((com.spire.presentation.packages.sprwgr)(recoveredValue233)).spr_u2031_;
            com.spire.presentation.packages.sprgyq recoveredValue235 = ((com.spire.presentation.packages.sprrwq)(recoveredValue234)).spr_u203C_;
            com.spire.presentation.packages.sprsvq recoveredValue236 = ((com.spire.presentation.packages.sprgyq)(recoveredValue235)).spr_u201D_;
            this.spr_uFE3C__u253C_((com.spire.presentation.packages.sprglr)(recoveredValue213), (com.spire.presentation.packages.sprsvq)(recoveredValue236));
            com.spire.presentation.packages.sprwgr recoveredValue237 = ((com.spire.presentation.packages.sproqr)(this)).spr_u2504__u21C7_();
            com.spire.presentation.packages.sprgvq recoveredValue238 = ((com.spire.presentation.packages.sprwgr)(recoveredValue237)).spr_u232C_;
            com.spire.presentation.packages.sprqmr recoveredValue239 = ((com.spire.presentation.packages.sprgvq)(recoveredValue238)).spr_u203C_;
            com.spire.presentation.packages.sprlmr recoveredValue240 = ((com.spire.presentation.packages.sprqmr)(recoveredValue239)).spr_u2031_;
            int recoveredValue241 = recoveredValue208 + (1);
            int recoveredValue242 = ((com.spire.presentation.ShapeCollection)(recoveredValue202)).getCount();
            this.spr_u251E__u253C_((com.spire.presentation.packages.sprair)(recoveredValue232), (com.spire.presentation.packages.sprglr)(recoveredValue213), (com.spire.presentation.packages.sprlmr)(recoveredValue240), (int)(recoveredValue208), (int)(recoveredValue242));
            com.spire.presentation.packages.sprecz recoveredValue243 = ((com.spire.presentation.packages.sprair)(recoveredValue232)).spr_u203B_;
            if (recoveredValue243 == null) {
               int recoveredValue244 = (int)(recoveredValue241);
               recoveredValue208 = recoveredValue244;
               continue looprecoveredValue209;
            } else {
               com.spire.presentation.packages.sprecz recoveredValue245 = ((com.spire.presentation.packages.sprair)(recoveredValue232)).spr_u203B_;
               com.spire.presentation.packages.sprecz recoveredValue246 = recoveredValue245;
               java.lang.String recoveredValue247 = "solidFill";
               java.lang.String recoveredValue248 = "http://schemas.openxmlformats.org/drawingml/2006/main";
               com.spire.presentation.packages.sprhfr recoveredValue249 = ((com.spire.presentation.packages.sprecz)(recoveredValue245)).spr_u2120__u253A_((java.lang.String)(recoveredValue247), (java.lang.String)(recoveredValue248));
               com.spire.presentation.packages.sprhfr recoveredValue250 = recoveredValue249;
               joinrecoveredValue251: {
         if (recoveredValue249 == null) {
                  
                  break joinrecoveredValue251;
               } else {
                  java.lang.Object recoveredValue253 = null;
                  java.lang.Object recoveredValue254 = (java.lang.Object)((java.lang.Object)(recoveredValue253));
                  com.spire.presentation.drawing.ColorFormat recoveredValue267;
                  tryExitrecoveredValue255: {
            try {
                     com.spire.presentation.drawing.ColorFormat recoveredValue258 = new com.spire.presentation.drawing.ColorFormat((com.spire.presentation.ISlideComponent)((((com.spire.presentation.packages.sprwgr)(arg0)).getSlide())));
                     com.spire.presentation.drawing.ColorFormat recoveredValue259 = recoveredValue258;
                     recoveredValue254 = (java.lang.Object)(recoveredValue259);
                     recoveredValue267 = (com.spire.presentation.drawing.ColorFormat)(recoveredValue259);
                     break tryExitrecoveredValue255;
                  } catch (java.lang.Exception recoveredValue261) {
                     java.lang.Object recoveredValue262 = recoveredValue254;
                     ((java.lang.Exception)(recoveredValue261)).printStackTrace();
                     ((com.spire.presentation.drawing.ColorFormat)(recoveredValue262)).spr_u252A__u2547_((com.spire.presentation.packages.sprhfr)(recoveredValue250), (boolean)(((0 & 1) != 0)));
                     com.spire.presentation.packages.spremr recoveredValue263 = ((com.spire.presentation.packages.sprglr)(recoveredValue213)).spr_uFE3C__u253F_();
                     com.spire.presentation.drawing.FillFormat recoveredValue264 = ((com.spire.presentation.packages.spremr)(recoveredValue263)).spr_u2533__u253F_();
                     com.spire.presentation.drawing.ColorFormat recoveredValue265 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue264)).getSolidColor();
                     ((com.spire.presentation.drawing.ColorFormat)(recoveredValue265)).spr_u25A4__u2547_((com.spire.presentation.drawing.ColorFormat)((com.spire.presentation.drawing.ColorFormat)(recoveredValue262)));
                     
                     break joinrecoveredValue251;
                  }
                  }
                  ((com.spire.presentation.drawing.ColorFormat)(recoveredValue267)).spr_u252A__u2547_((com.spire.presentation.packages.sprhfr)(recoveredValue250), (boolean)(((0 & 1) != 0)));
                  com.spire.presentation.packages.spremr recoveredValue268 = ((com.spire.presentation.packages.sprglr)(recoveredValue213)).spr_uFE3C__u253F_();
                  com.spire.presentation.drawing.FillFormat recoveredValue269 = ((com.spire.presentation.packages.spremr)(recoveredValue268)).spr_u2533__u253F_();
                  com.spire.presentation.drawing.ColorFormat recoveredValue270 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue269)).getSolidColor();
                  ((com.spire.presentation.drawing.ColorFormat)(recoveredValue270)).spr_u25A4__u2547_((com.spire.presentation.drawing.ColorFormat)(recoveredValue267));
                  
                  break joinrecoveredValue251;
               }
               }
               java.lang.String recoveredValue272 = "blipFill";
               java.lang.String recoveredValue273 = "http://schemas.openxmlformats.org/drawingml/2006/main";
               com.spire.presentation.packages.sprhfr recoveredValue274 = ((com.spire.presentation.packages.sprecz)(recoveredValue246)).spr_u2120__u253A_((java.lang.String)(recoveredValue272), (java.lang.String)(recoveredValue273));
               com.spire.presentation.packages.sprhfr recoveredValue275 = recoveredValue274;
               if (recoveredValue274 == null) {
                  int recoveredValue276 = (int)(recoveredValue241);
                  recoveredValue208 = recoveredValue276;
                  continue looprecoveredValue209;
               } else {
                  com.spire.presentation.packages.spremr recoveredValue277 = ((com.spire.presentation.packages.sprglr)(recoveredValue213)).spr_uFE3C__u253F_();
                  com.spire.presentation.drawing.FillFormat recoveredValue278 = ((com.spire.presentation.packages.spremr)(recoveredValue277)).spr_u2533__u253F_();
                  com.spire.presentation.drawing.FillFormatType recoveredValue279 = com.spire.presentation.drawing.FillFormatType.PICTURE;
                  ((com.spire.presentation.drawing.FillFormat)(recoveredValue278)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue279));
                  com.spire.presentation.packages.spremr recoveredValue280 = ((com.spire.presentation.packages.sprglr)(recoveredValue213)).spr_uFE3C__u253F_();
                  com.spire.presentation.drawing.FillFormat recoveredValue281 = ((com.spire.presentation.packages.spremr)(recoveredValue280)).spr_u2533__u253F_();
                  com.spire.presentation.drawing.PictureFillFormat recoveredValue282 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue281)).getPictureFill();
                  ((com.spire.presentation.drawing.PictureFillFormat)(recoveredValue282)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue275));
                  int recoveredValue283 = (int)(recoveredValue241);
                  recoveredValue208 = recoveredValue283;
                  continue looprecoveredValue209;
               }
            }
         }
      }
   }
}
