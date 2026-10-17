package com.spire.presentation.packages;

import java.util.Iterator;

public abstract class sprkgr implements sprkq, sproq, sprjca {
   private sprgdha spr_u2020_;
   private sprkgr spr_u2026_;
   private static final sprusca spr_u203C_;
   private sprywq spr_u201D_;
   public static sprfaha spr_u2031_ = new sprfaha((spratga) null);

   private void spr_u258A__u253A_/* $VF was: spr▊┺ */(int start, int end, sprghha text) {
      int marker = -1;
      int index = start;
      while (index < end) {
         sprkgr child = this.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(index);
         if (child.spr_u2586__u2122_/* $VF was: spr▆™ */() == 3) {
            marker = index;
            break;
         }
         if (child.spr_u2586__u2122_/* $VF was: spr▆™ */() == 14) {
            marker = index;
         }
         index++;
      }
      if (marker >= 0) {
         index = start;
         while (index < marker) {
            this.spr_u2538__u253B_/* $VF was: spr┸┻ */(
               this.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(start));
            index++;
         }
         int count = end - marker - 1;
         index = 0;
         while (index < count) {
            this.spr_u2538__u253B_/* $VF was: spr┸┻ */(
               this.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(start + 1));
            index++;
         }
      }
      if (marker >= 0) {
         this.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(start).spr_u25CD__u2506_/* $VF was: spr◍┆ */(text.toString());
      }
      text.spr_u253F__u2523_/* $VF was: spr┿┣ */("0");
   }

   public sprkgr(sprywq sprywq) {
      this.spr_u201D_ = sprywq;
   }

   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      sprkgr sprkgrx = this;

      do {
         switch (sprkgrx.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
            case 2:

               sprkgrx = sprkgrx = ((sprsuga)sprkgrx).spr_u232D__u06E9__uFEFF__u2014_/* $VF was: spr⌭۩﻿— */();
               break;
            case 3:
            case 4:
            default:
               sprkgrx = sprkgrx = sprkgrx.spr_u00A9__u253B_/* $VF was: spr©┻ */();
               break;
            case 5:
            case 6:
               return true;
         }
      } while (sprkgrx != null);

      return false;
   }

   public sprkgr spr_u2247__u253B_/* $VF was: spr≇┻ */(String s) {
      return this.spr_u2528__u253B_/* $VF was: spr┨┻ */(s, null);
   }

   public sprkgr spr_u2528__u253B_/* $VF was: spr┨┻ */(String s, sprpiga sprpiga) {
      sprzzga sprzzga;
      sprujha sprujha = (sprzzga = this.spr_u2557__u00AE_/* $VF was: spr╗® */()).spr_u252F__u203B__uFEFF__u2014_/* $VF was: spr┯※﻿— */(s);
      if (sprpiga != null) {
         sprujha.spr_u25D0__u21A0__uFEFF__u2014_/* $VF was: spr◐↠﻿— */(sprpiga);
      }

      sprxxga sprxxga;
      return !(sprxxga = sprzzga.spr_u2546__u203C__uFEFF__u2014_/* $VF was: spr╆‼﻿— */(sprujha)).spr_u258A__u00AC_/* $VF was: spr▊¬ */()
         ? null
         : ((sprfoa)sprxxga.spr_u2102__u2511_/* $VF was: sprℂ┑ */()).spr_u2535__u2018_/* $VF was: spr┵‘ */();
   }

   public boolean spr_u2581__u253B_/* $VF was: spr▁┻ */() {
      return this.spr_u215D__u253A_/* $VF was: spr⅝┺ */() != null;
   }

   public sprywq spr_u25D0__u253A_/* $VF was: spr◐┺ */() {
      return this.spr_u201D_;
   }

   public sprqwq spr_u3020__u253B_/* $VF was: spr〠┻ */(String s, String s1) {
      Iterator iterator = this.spr_u25CF__u253A_/* $VF was: spr●┺ */().iterator();

      while (iterator.hasNext()) {
         sprkgr sprkgr;
         if ((sprkgr = (sprkgr)iterator.next()).spr_u2586__u2122_/* $VF was: spr▆™ */() == 1
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprkgr.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s)
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprkgr.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s1)) {
            return (sprqwq)sprkgr;
         }
      }

      return null;
   }

   public abstract String spr_u25A7__u253B_/* $VF was: spr▧┻ */();

   public String spr_u2540_/* $VF was: spr╀ */() {
      return null;
   }

   public void spr_u2517__u253B_/* $VF was: spr┗┻ */(String s) {
      if (!(this instanceof sprgeha)) {
         throw new spreica(
            sprqnja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "'m\u001avSk\u001ca\u0016%\u001avSw\u0016d\u0017%\u001ck\u001f|]%0d\u001dk\u001cqSg\u0016%\u001ej\u0017l\u0015l\u0016a]"
            )
         );
      }

      this.spr_u25A9__u250E_/* $VF was: spr▩┎ */();
      this.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u25D0__u253A_/* $VF was: spr◐┺ */().spr_u251A__u253B_/* $VF was: spr┚┻ */(s));
   }

   public sprnxga spr_u25CF__u253A_/* $VF was: spr●┺ */() {
      if (!(this instanceof sprxba)) {
         return spr_u2031_;
      }

      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = new sprgdha((sprxba)this);
      }

      return this.spr_u2020_;
   }

   public sprkgr spr_u2122__u250A_/* $VF was: spr™┊ */() {
      return null;
   }

   public void spr_u252A__u253B_/* $VF was: spr┪┻ */(String s) {
      throw new spreica(sprftfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n`7{~f1l;(7{~z;i:g0d'(1z~l1m-fy|~`?~;(?f'(=`7d:z;fp"));
   }

   public String spr_u201D__u253B_/* $VF was: spr”┻ */() {
      switch (this.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
         case 3:
         case 4:
         case 13:
         case 14:

            return this.spr_u2540_/* $VF was: spr╀ */();
         default:
            if (this.spr_u2500__u253B_/* $VF was: spr─┻ */() == null) {
               return sprraia.spr_u201D_;
            } else if (this.spr_u2500__u253B_/* $VF was: spr─┻ */() != this.spr_u215D__u253A_/* $VF was: spr⅝┺ */()) {
               sprghha sprghha = null;
               sprghha[] asprghha1 = new sprghha[1];
               boolean flag = true;
               asprghha1[0] = sprghha;
               sprghha[] asprghha = asprghha1;
               this.spr_u215F__u253B_/* $VF was: spr⅟┻ */(asprghha);
               return (sprghha = asprghha[0]) == null ? sprraia.spr_u201D_ : sprghha.toString();
            } else {
               return this.spr_u2500__u253B_/* $VF was: spr─┻ */().spr_u2586__u2122_/* $VF was: spr▆™ */() != 8
                  ? this.spr_u2500__u253B_/* $VF was: spr─┻ */().spr_u201D__u253B_/* $VF was: spr”┻ */()
                  : sprraia.spr_u201D_;
            }
      }
   }

   public int spr_u25A8__u253B_/* $VF was: spr▨┻ */() {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = sprqnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("0d\u001d%\u001dj\u0007%\u0014`\u0007%+U\u0012q\u001b%\u001dj\u0017`Sq\nu\u0016%\u0015w\u001chS");
      astring[1] = sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(this).toString();
      throw new spreica(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
   }

   public String spr_u2525__u253B_/* $VF was: spr┥┻ */() {
      int i;
      if (this.spr_u2042_/* $VF was: spr⁂ */() != null) {
         for (int j = i = 0; j < this.spr_u2042_/* $VF was: spr⁂ */().size(); j = ++i) {
            sprsuga sprsuga = this.spr_u2042_/* $VF was: spr⁂ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(i);
            if (sprftfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("p3ddd?f9").equals(sprsuga.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
               return sprsuga.spr_u2540_/* $VF was: spr╀ */();
            }
         }
      }

      return this.spr_u00A9__u253B_/* $VF was: spr©┻ */() != null
         ? this.spr_u00A9__u253B_/* $VF was: spr©┻ */().spr_u2525__u253B_/* $VF was: spr┥┻ */()
         : this.spr_u25D0__u253A_/* $VF was: spr◐┺ */().spr_u2525__u253B_/* $VF was: spr┥┻ */();
   }

   public sprntga spr_u2042_/* $VF was: spr⁂ */() {
      return null;
   }

   public sprkgr spr_u2500__u253B_/* $VF was: spr─┻ */() {
      sprlvq sprlvq = this instanceof sprxba ? ((sprxba)this).spr_u2550__u00AE_/* $VF was: spr═® */() : null;
      return sprlvq != null ? sprlvq.spr_u224C__u253B_/* $VF was: spr≌┻ */() : null;
   }

   public String spr_u2109__u253A_/* $VF was: spr℉┺ */() {
      return this.spr_u222E__u253B_/* $VF was: spr∮┻ */();
   }

   public boolean spr_u232C__u253B_/* $VF was: spr⌬┻ */(String s, String s1) {
      return sprraia.spr_u322D__u20DF__u21C6__uFEFF__u2014_/* $VF was: spr㈭⃟⇆﻿— */(s, "xml", true, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()) == 0
         && (
            sprraia.spr_u322D__u20DF__u21C6__uFEFF__u2014_/* $VF was: spr㈭⃟⇆﻿— */(s1, "1.0", true, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()) == 0
               || sprraia.spr_u322D__u20DF__u21C6__uFEFF__u2014_/* $VF was: spr㈭⃟⇆﻿— */(s1, sprqnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("A+C"), true, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()) == 0
         );
   }

   public sprkgr spr_u00B6__u253B_/* $VF was: spr¶┻ */(sprkgr sprkgr, boolean i) {
      return this.spr_u253D__u253B_/* $VF was: spr┽┻ */(sprkgr, null, (boolean)i, true);
   }

      public com.spire.presentation.packages.sprkgr spr_u257E__u253B_(com.spire.presentation.packages.sprkgr arg0, boolean arg1) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprdmia recoveredValue1 = new com.spire.presentation.packages.sprdmia();
         throw recoveredValue1;
      }
      int recoveredValue2 = ((com.spire.presentation.packages.sprkgr)(this)).spr_u2586__u2122_();
      com.spire.presentation.packages.sprywq recoveredValue8;
      joinrecoveredValue3: {
if (recoveredValue2 != 9) {
         com.spire.presentation.packages.sprywq recoveredValue4 = ((com.spire.presentation.packages.sprkgr)(this)).spr_u25D0__u253A_();
         recoveredValue8 = (com.spire.presentation.packages.sprywq)(recoveredValue4);
         break joinrecoveredValue3;
      } else {
         com.spire.presentation.packages.sprywq recoveredValue6 = (com.spire.presentation.packages.sprywq)((java.lang.Object)(this));
         recoveredValue8 = (com.spire.presentation.packages.sprywq)(recoveredValue6);
         break joinrecoveredValue3;
      }
      }
      com.spire.presentation.packages.sprywq recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprkgr recoveredValue10 = ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u00A9__u253B_();
      if (!(((java.lang.Object)(recoveredValue10)) == ((java.lang.Object)(this)))) {
         com.spire.presentation.packages.sprquha recoveredValue14 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprftfa.spr_u2156__u201C_((java.lang.String)(("\n`;(0g:m~|1(<m~z;e1~;l~a-(0g*(?(=`7d:(1n~|6a-(0g:mp"))))));
         throw recoveredValue14;
      }
      joinrecoveredValue15: {
if ((arg1 ? 1 : 0) == 0) {
         
         break joinrecoveredValue15;
      } else {
         com.spire.presentation.packages.sprkgr recoveredValue17 = ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u00A9__u253B_();
         ((com.spire.presentation.packages.sprywq)(recoveredValue9)).spr_u2582__u253B_((com.spire.presentation.packages.sprkgr)(arg0), (com.spire.presentation.packages.sprkgr)(recoveredValue17));
         
         break joinrecoveredValue15;
      }
      }
      joinrecoveredValue19: {
if ((arg1 ? 1 : 0) == 0) {
         
         break joinrecoveredValue19;
      } else {
         this.spr_u215C__u253A_();
         
         break joinrecoveredValue19;
      }
      }
      com.spire.presentation.packages.sprxba recoveredValue22 = (com.spire.presentation.packages.sprxba)((java.lang.Object)(this));
      com.spire.presentation.packages.sprxba recoveredValue23 = recoveredValue22;
      com.spire.presentation.packages.sprlvq recoveredValue24 = ((com.spire.presentation.packages.sprxba)(recoveredValue22)).spr_u2550__u00AE_();
      com.spire.presentation.packages.sprlvq recoveredValue25 = ((com.spire.presentation.packages.sprxba)(recoveredValue23)).spr_u2550__u00AE_();
      com.spire.presentation.packages.sprlvq recoveredValue26 = ((com.spire.presentation.packages.sprlvq)(recoveredValue25)).spr_u224C__u253B_();
      boolean recoveredValue27 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(recoveredValue24), (java.lang.Object)(recoveredValue26));
      if ((recoveredValue27 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprlvq recoveredValue28 = (com.spire.presentation.packages.sprlvq)((java.lang.Object)(arg0));
         com.spire.presentation.packages.sprlvq recoveredValue29 = recoveredValue28;
         com.spire.presentation.packages.sprlvq recoveredValue30 = ((com.spire.presentation.packages.sprxba)(recoveredValue23)).spr_u2550__u00AE_();
         com.spire.presentation.packages.sprlvq recoveredValue31 = recoveredValue30;
         com.spire.presentation.packages.sprkgr recoveredValue32 = ((com.spire.presentation.packages.sprkgr)(this)).spr_u2500__u253B_();
         com.spire.presentation.packages.sprlvq recoveredValue33 = (com.spire.presentation.packages.sprlvq)((java.lang.Object)(recoveredValue32));
         com.spire.presentation.packages.sprlvq recoveredValue34 = recoveredValue33;
         com.spire.presentation.packages.sprlvq recoveredValue35 = (com.spire.presentation.packages.sprlvq)(recoveredValue31);
         com.spire.presentation.packages.sprlvq recoveredValue36 = (com.spire.presentation.packages.sprlvq)(recoveredValue31);
         looprecoveredValue37: while (true) {
            com.spire.presentation.packages.sprlvq recoveredValue38 = ((com.spire.presentation.packages.sprlvq)(recoveredValue36)).spr_u224C__u253B_();
            com.spire.presentation.packages.sprlvq recoveredValue39 = ((com.spire.presentation.packages.sprxba)(recoveredValue23)).spr_u2550__u00AE_();
            boolean recoveredValue40 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(recoveredValue38), (java.lang.Object)(recoveredValue39));
            if ((recoveredValue40 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprlvq recoveredValue41 = ((com.spire.presentation.packages.sprlvq)(recoveredValue35)).spr_u224C__u253B_();
               boolean recoveredValue42 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(recoveredValue41), (java.lang.Object)(recoveredValue29));
               if (!((recoveredValue42 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.sprquha recoveredValue44 = new com.spire.presentation.packages.sprquha();
                  throw recoveredValue44;
               }
               com.spire.presentation.packages.sprlvq recoveredValue45 = ((com.spire.presentation.packages.sprlvq)(recoveredValue29)).spr_u224C__u253B_();
               ((com.spire.presentation.packages.sprlvq)(recoveredValue35)).spr_u2109__u253B_((com.spire.presentation.packages.sprlvq)(recoveredValue45));
               com.spire.presentation.packages.sprlvq recoveredValue46 = ((com.spire.presentation.packages.sprlvq)(recoveredValue29)).spr_u224C__u253B_();
               joinrecoveredValue47: {
         if (((java.lang.Object)(recoveredValue46)) != ((java.lang.Object)(recoveredValue34))) {
                  
                  break joinrecoveredValue47;
               } else {
                  ((com.spire.presentation.packages.sprxba)(recoveredValue23)).spr_u2545__u00AE_((com.spire.presentation.packages.sprlvq)(recoveredValue35));
                  
                  break joinrecoveredValue47;
               }
               }
               ((com.spire.presentation.packages.sprlvq)(recoveredValue29)).spr_u2109__u253B_((com.spire.presentation.packages.sprlvq)(null));
               joinrecoveredValue50: {
         if ((arg1 ? 1 : 0) == 0) {
                  
                  break joinrecoveredValue50;
               } else {
                  com.spire.presentation.packages.sprkgr recoveredValue52 = ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u00A9__u253B_();
                  ((com.spire.presentation.packages.sprywq)(recoveredValue9)).spr_u252B__u253B_((com.spire.presentation.packages.sprkgr)(arg0), (com.spire.presentation.packages.sprkgr)(recoveredValue52));
                  
                  break joinrecoveredValue50;
               }
               }
               ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u2026_ = null;
               return (com.spire.presentation.packages.sprkgr)(arg0);
            } else {
               com.spire.presentation.packages.sprlvq recoveredValue54 = ((com.spire.presentation.packages.sprlvq)(recoveredValue35)).spr_u224C__u253B_();
               boolean recoveredValue55 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(recoveredValue54), (java.lang.Object)(recoveredValue29));
               if ((recoveredValue55 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprlvq recoveredValue56 = ((com.spire.presentation.packages.sprlvq)(recoveredValue35)).spr_u224C__u253B_();
                  boolean recoveredValue57 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(recoveredValue56), (java.lang.Object)(recoveredValue29));
                  if (!((recoveredValue57 ? 1 : 0) != 0)) {
                     com.spire.presentation.packages.sprquha recoveredValue59 = new com.spire.presentation.packages.sprquha();
                     throw recoveredValue59;
                  }
                  com.spire.presentation.packages.sprlvq recoveredValue60 = ((com.spire.presentation.packages.sprlvq)(recoveredValue29)).spr_u224C__u253B_();
                  ((com.spire.presentation.packages.sprlvq)(recoveredValue35)).spr_u2109__u253B_((com.spire.presentation.packages.sprlvq)(recoveredValue60));
                  com.spire.presentation.packages.sprlvq recoveredValue61 = ((com.spire.presentation.packages.sprlvq)(recoveredValue29)).spr_u224C__u253B_();
                  joinrecoveredValue62: {
            if (((java.lang.Object)(recoveredValue61)) != ((java.lang.Object)(recoveredValue34))) {
                     
                     break joinrecoveredValue62;
                  } else {
                     ((com.spire.presentation.packages.sprxba)(recoveredValue23)).spr_u2545__u00AE_((com.spire.presentation.packages.sprlvq)(recoveredValue35));
                     
                     break joinrecoveredValue62;
                  }
                  }
                  ((com.spire.presentation.packages.sprlvq)(recoveredValue29)).spr_u2109__u253B_((com.spire.presentation.packages.sprlvq)(null));
                  joinrecoveredValue65: {
            if ((arg1 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue65;
                  } else {
                     com.spire.presentation.packages.sprkgr recoveredValue67 = ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u00A9__u253B_();
                     ((com.spire.presentation.packages.sprywq)(recoveredValue9)).spr_u252B__u253B_((com.spire.presentation.packages.sprkgr)(arg0), (com.spire.presentation.packages.sprkgr)(recoveredValue67));
                     
                     break joinrecoveredValue65;
                  }
                  }
                  ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u2026_ = null;
                  return (com.spire.presentation.packages.sprkgr)(arg0);
               } else {
                  com.spire.presentation.packages.sprlvq recoveredValue69 = ((com.spire.presentation.packages.sprlvq)(recoveredValue35)).spr_u224C__u253B_();
                  com.spire.presentation.packages.sprlvq recoveredValue70 = recoveredValue69;
                  com.spire.presentation.packages.sprlvq recoveredValue71 = (com.spire.presentation.packages.sprlvq)(recoveredValue70);
                  com.spire.presentation.packages.sprlvq recoveredValue72 = (com.spire.presentation.packages.sprlvq)(recoveredValue69);
                  recoveredValue35 = recoveredValue71;
                  recoveredValue36 = recoveredValue72;
                  continue looprecoveredValue37;
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprlvq recoveredValue73 = ((com.spire.presentation.packages.sprxba)(recoveredValue23)).spr_u2550__u00AE_();
         boolean recoveredValue74 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(recoveredValue73), (java.lang.Object)(arg0));
         if ((recoveredValue74 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprlvq recoveredValue75 = (com.spire.presentation.packages.sprlvq)((java.lang.Object)(arg0));
            com.spire.presentation.packages.sprlvq recoveredValue76 = recoveredValue75;
            com.spire.presentation.packages.sprlvq recoveredValue77 = ((com.spire.presentation.packages.sprxba)(recoveredValue23)).spr_u2550__u00AE_();
            com.spire.presentation.packages.sprlvq recoveredValue78 = recoveredValue77;
            com.spire.presentation.packages.sprkgr recoveredValue79 = ((com.spire.presentation.packages.sprkgr)(this)).spr_u2500__u253B_();
            com.spire.presentation.packages.sprlvq recoveredValue80 = (com.spire.presentation.packages.sprlvq)((java.lang.Object)(recoveredValue79));
            com.spire.presentation.packages.sprlvq recoveredValue81 = recoveredValue80;
            com.spire.presentation.packages.sprlvq recoveredValue82 = (com.spire.presentation.packages.sprlvq)(recoveredValue78);
            com.spire.presentation.packages.sprlvq recoveredValue83 = (com.spire.presentation.packages.sprlvq)(recoveredValue78);
            looprecoveredValue84: while (true) {
               com.spire.presentation.packages.sprlvq recoveredValue85 = ((com.spire.presentation.packages.sprlvq)(recoveredValue83)).spr_u224C__u253B_();
               com.spire.presentation.packages.sprlvq recoveredValue86 = ((com.spire.presentation.packages.sprxba)(recoveredValue23)).spr_u2550__u00AE_();
               boolean recoveredValue87 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(recoveredValue85), (java.lang.Object)(recoveredValue86));
               if ((recoveredValue87 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprlvq recoveredValue88 = ((com.spire.presentation.packages.sprlvq)(recoveredValue82)).spr_u224C__u253B_();
                  boolean recoveredValue89 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(recoveredValue88), (java.lang.Object)(recoveredValue76));
                  if (!((recoveredValue89 ? 1 : 0) != 0)) {
                     com.spire.presentation.packages.sprquha recoveredValue91 = new com.spire.presentation.packages.sprquha();
                     throw recoveredValue91;
                  }
                  com.spire.presentation.packages.sprlvq recoveredValue92 = ((com.spire.presentation.packages.sprlvq)(recoveredValue76)).spr_u224C__u253B_();
                  ((com.spire.presentation.packages.sprlvq)(recoveredValue82)).spr_u2109__u253B_((com.spire.presentation.packages.sprlvq)(recoveredValue92));
                  com.spire.presentation.packages.sprlvq recoveredValue93 = ((com.spire.presentation.packages.sprlvq)(recoveredValue76)).spr_u224C__u253B_();
                  joinrecoveredValue94: {
            if (((java.lang.Object)(recoveredValue93)) != ((java.lang.Object)(recoveredValue81))) {
                     
                     break joinrecoveredValue94;
                  } else {
                     ((com.spire.presentation.packages.sprxba)(recoveredValue23)).spr_u2545__u00AE_((com.spire.presentation.packages.sprlvq)(recoveredValue82));
                     
                     break joinrecoveredValue94;
                  }
                  }
                  ((com.spire.presentation.packages.sprlvq)(recoveredValue76)).spr_u2109__u253B_((com.spire.presentation.packages.sprlvq)(null));
                  joinrecoveredValue97: {
            if ((arg1 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue97;
                  } else {
                     com.spire.presentation.packages.sprkgr recoveredValue99 = ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u00A9__u253B_();
                     ((com.spire.presentation.packages.sprywq)(recoveredValue9)).spr_u252B__u253B_((com.spire.presentation.packages.sprkgr)(arg0), (com.spire.presentation.packages.sprkgr)(recoveredValue99));
                     
                     break joinrecoveredValue97;
                  }
                  }
                  ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u2026_ = null;
                  return (com.spire.presentation.packages.sprkgr)(arg0);
               } else {
                  com.spire.presentation.packages.sprlvq recoveredValue101 = ((com.spire.presentation.packages.sprlvq)(recoveredValue82)).spr_u224C__u253B_();
                  boolean recoveredValue102 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(recoveredValue101), (java.lang.Object)(recoveredValue76));
                  if ((recoveredValue102 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprlvq recoveredValue103 = ((com.spire.presentation.packages.sprlvq)(recoveredValue82)).spr_u224C__u253B_();
                     boolean recoveredValue104 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(recoveredValue103), (java.lang.Object)(recoveredValue76));
                     if (!((recoveredValue104 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprquha recoveredValue106 = new com.spire.presentation.packages.sprquha();
                        throw recoveredValue106;
                     }
                     com.spire.presentation.packages.sprlvq recoveredValue107 = ((com.spire.presentation.packages.sprlvq)(recoveredValue76)).spr_u224C__u253B_();
                     ((com.spire.presentation.packages.sprlvq)(recoveredValue82)).spr_u2109__u253B_((com.spire.presentation.packages.sprlvq)(recoveredValue107));
                     com.spire.presentation.packages.sprlvq recoveredValue108 = ((com.spire.presentation.packages.sprlvq)(recoveredValue76)).spr_u224C__u253B_();
                     joinrecoveredValue109: {
               if (((java.lang.Object)(recoveredValue108)) != ((java.lang.Object)(recoveredValue81))) {
                        
                        break joinrecoveredValue109;
                     } else {
                        ((com.spire.presentation.packages.sprxba)(recoveredValue23)).spr_u2545__u00AE_((com.spire.presentation.packages.sprlvq)(recoveredValue82));
                        
                        break joinrecoveredValue109;
                     }
                     }
                     ((com.spire.presentation.packages.sprlvq)(recoveredValue76)).spr_u2109__u253B_((com.spire.presentation.packages.sprlvq)(null));
                     joinrecoveredValue112: {
               if ((arg1 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue112;
                     } else {
                        com.spire.presentation.packages.sprkgr recoveredValue114 = ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u00A9__u253B_();
                        ((com.spire.presentation.packages.sprywq)(recoveredValue9)).spr_u252B__u253B_((com.spire.presentation.packages.sprkgr)(arg0), (com.spire.presentation.packages.sprkgr)(recoveredValue114));
                        
                        break joinrecoveredValue112;
                     }
                     }
                     ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u2026_ = null;
                     return (com.spire.presentation.packages.sprkgr)(arg0);
                  } else {
                     com.spire.presentation.packages.sprlvq recoveredValue116 = ((com.spire.presentation.packages.sprlvq)(recoveredValue82)).spr_u224C__u253B_();
                     com.spire.presentation.packages.sprlvq recoveredValue117 = recoveredValue116;
                     com.spire.presentation.packages.sprlvq recoveredValue118 = (com.spire.presentation.packages.sprlvq)(recoveredValue117);
                     com.spire.presentation.packages.sprlvq recoveredValue119 = (com.spire.presentation.packages.sprlvq)(recoveredValue116);
                     recoveredValue82 = recoveredValue118;
                     recoveredValue83 = recoveredValue119;
                     continue looprecoveredValue84;
                  }
               }
            }
         } else {
            ((com.spire.presentation.packages.sprxba)(recoveredValue23)).spr_u2545__u00AE_((com.spire.presentation.packages.sprlvq)(null));
            joinrecoveredValue120: {
      if ((arg1 ? 1 : 0) == 0) {
               
               break joinrecoveredValue120;
            } else {
               com.spire.presentation.packages.sprkgr recoveredValue122 = ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u00A9__u253B_();
               ((com.spire.presentation.packages.sprywq)(recoveredValue9)).spr_u252B__u253B_((com.spire.presentation.packages.sprkgr)(arg0), (com.spire.presentation.packages.sprkgr)(recoveredValue122));
               
               break joinrecoveredValue120;
            }
            }
            ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u2026_ = null;
            return (com.spire.presentation.packages.sprkgr)(arg0);
         }
      }
   }


   private void spr_u2155__u253B_/* $VF was: spr⅕┻ */(sprkgr child, sprkgr previous) {
      sprywq owner = this.spr_u2586__u2122_/* $VF was: spr▆™ */() == 9
         ? (sprywq)this : this.spr_u25D0__u253A_/* $VF was: spr◐┺ */();
      int kind = this.spr_u2586__u2122_/* $VF was: spr▆™ */();
      if (kind != 1 && kind != 2 && kind != 9 && kind != 11) {
         throw new spreica(sprraia.spr_u215C__u2031__uFEFF__u2014_(sprqnja.spr_u2156__u201C_("K\u001ca\u0016%\u0010d\u001dk\u001cqSg\u0016%\u0012u\u0003`\u001da\u0016aSq\u001c%\u0010p\u0001w\u0016k\u0007%\u001dj\u0017`S~Cx]"), new Object[]{kind}));
      }
      if (kind == 2 && child.spr_u2586__u2122_/* $VF was: spr▆™ */() != 3 && child.spr_u2586__u2122_/* $VF was: spr▆™ */() != 5) {
         throw new spreica(sprraia.spr_u215C__u2031__uFEFF__u2014_(sprftfa.spr_u2156__u201C_("\u001di0f1|~a0{;z*(-x;k7n7m:(*q.m~g8(0g:m~snu~i-(?(=`7d:(1n~|6a-(0g:m~soup"), new Object[]{child.spr_u2586__u2122_(), kind}));
      }
      if (kind == 1 && (child.spr_u2586__u2122_() == 2 || child.spr_u2586__u2122_() == 6 || child.spr_u2586__u2122_() == 9 || child.spr_u2586__u2122_() == 10 || child.spr_u2586__u2122_() == 12 || child.spr_u2586__u2122_() == 17)) {
         throw new spreica(sprqnja.spr_u2156__u201C_("0d\u001dk\u001cqSl\u001dv\u0016w\u0007%\u0000u\u0016f\u001ac\u001a`\u0017%\u0007|\u0003`Sj\u0015%\u001dj\u0017`Sd\u0000%\u0012%\u0010m\u001ai\u0017%\u001ccSq\u001bl\u0000%\u001dj\u0017`"));
      }
      if (this.spr_u232B__u00A9_()) {
         throw new spreica(sprftfa.spr_u2156__u201C_("\n`;(0g:m~a-(,m?l1f2qp"));
      }
      if (child.spr_u25D0__u253A_() != owner) {
         throw new sprquha(sprqnja.spr_u2156__u201C_("F\u0012kTqSd\u0003u\u0016k\u0017%\u0012%\u001dj\u0017`Sf\u0001`\u0012q\u0016aSg\n%\u0012k\u001cq\u001b`\u0001%\u0017j\u0010p\u001e`\u001dq]"));
      }
      if (previous != null && previous.spr_u00A9__u253B_() != this) {
         throw new sprquha(sprftfa.spr_u2156__u201C_("\n`;(,m8m,m0k;(0g:m~a-(0g*(?(=`7d:(1n~|6a-(0g:mp"));
      }
      if (this == owner && owner.spr_u2595__u253B_() != null && child instanceof sprqwq && child != owner.spr_u2595__u253B_()) {
         throw new spryyga(sprqnja.spr_u2156__u201C_("h\u0006i\u0007l\u0003i\u0016%\u0017j\u0010p\u001e`\u001dqS`\u001f`\u001e`\u001dqSk\u001cqSd\u001fi\u001cr\u0016a]"));
      }
      if (child != this && !this.spr_u2553__u253B_(child)) {
         return;
      }
      throw new sprquha(sprftfa.spr_u2156__u201C_("\u001di0f1|~a0{;z*(?(0g:m~g,(?f'(?f=m-|1z~g8(*`?|~f1l;(?{~i~k6a2l~g8(7|-m2np"));
   }

   private void spr_u215C__u253A_/* $VF was: spr⅜┺ */() {
      int kind = this.spr_u2586__u2122_();
      if (kind != 2 && kind != 1 && kind != 9 && kind != 11) {
         throw new sprquha(sprraia.spr_u215C__u2031__uFEFF__u2014_(sprftfa.spr_u2156__u201C_("\\6a-(%8#(0g:m~k?f0g*(,m3g(m~a*{~k6a2lp"), new Object[]{kind}));
      }
      if (this.spr_u232B__u00A9_()) {
         throw new sprquha(sprraia.spr_u215C__u2031__uFEFF__u2014_(sprqnja.spr_u2156__u201C_("'m\u001avS~CxSk\u001ca\u0016%\u001avSw\u0016d\u0017%\u001ck\u001f|]"), new Object[]{kind}));
      }
   }

   @Override
   public sprtca iterator() {
      return this.spr_u25CF__u253A_/* $VF was: spr●┺ */().iterator();
   }

   public abstract void spr_u2556__u253B_/* $VF was: spr╖┻ */(sprnmga sprnmga);

   public sprkgr spr_u2538__u253B_/* $VF was: spr┸┻ */(sprkgr sprkgr) {
      return this.spr_u257E__u253B_/* $VF was: spr╾┻ */(sprkgr, true);
   }

   public sprnxga spr_u2543__u253B_/* $VF was: spr╃┻ */(String s, sprpiga sprpiga) {
      sprzzga sprzzga;
      sprujha sprujha = (sprzzga = this.spr_u2557__u00AE_/* $VF was: spr╗® */()).spr_u252F__u203B__uFEFF__u2014_/* $VF was: spr┯※﻿— */(s);
      if (sprpiga != null) {
         sprujha.spr_u25D0__u21A0__uFEFF__u2014_/* $VF was: spr◐↠﻿— */(sprpiga);
      }

      sprxxga sprxxgax = sprzzga.spr_u2546__u203C__uFEFF__u2014_/* $VF was: spr╆‼﻿— */(sprujha);
      sprywq sprywq;
      if (this instanceof sprywq) {
         sprywq = (sprywq)this;
      } else {
         sprywq = this.spr_u201D_;
      }

      return new sprmaha(sprywq, sprxxgax);
   }

   public abstract int spr_u2586__u2122_/* $VF was: spr▆™ */();

   public void spr_u25CD__u2506_/* $VF was: spr◍┆ */(String s) {
      throw new spreica(sprqnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("'m\u001avSk\u001ca\u0016%\u0017j\u0016vSk\u001cqSm\u0012s\u0016%\u0012%\u0005d\u001fp\u0016"));
   }

   public sprpiga spr_u2520__u253B_/* $VF was: spr┠┻ */() {
      sprywq sprywq = this instanceof sprywq ? (sprywq)this : this.spr_u25D0__u253A_/* $VF was: spr◐┺ */();
      sprpiga sprpiga = new sprpiga(sprywq.spr_u3027__u252E_/* $VF was: spr〧┮ */());
      sprqwq sprqwqx = null;
      switch (this.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
         case 1:

            sprqwqx = this instanceof sprqwq ? (sprqwq)this : null;
            sprqwqx = sprqwqx;
            break;
         case 2:
            sprqwqx = ((sprsuga)this).spr_u232D__u06E9__uFEFF__u2014_/* $VF was: spr⌭۩﻿— */();
            break;
         default:
            sprkgr sprkgrx;
            sprqwqx = (sprkgrx = this.spr_u00A9__u253B_/* $VF was: spr©┻ */()) instanceof sprqwq ? (sprqwq)sprkgrx : null;
      }

      while (sprqwqx != null) {
         int i;
         for (int j = i = 0; j < sprqwqx.spr_u2042_/* $VF was: spr⁂ */().size(); j = ++i) {
            sprsuga sprsuga = sprqwqx.spr_u2042_/* $VF was: spr⁂ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(i);
            if ("xmlns".equals(sprsuga.spr_u258D__u250F_/* $VF was: spr▍┏ */())) {
               if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(
                  sprpiga.spr_u2525__u2018_/* $VF was: spr┥‘ */(sprsuga.spr_u25A7__u253B_/* $VF was: spr▧┻ */()), sprsuga.spr_u2540_/* $VF was: spr╀ */()
               )) {
                  sprpiga.spr_u2122__u2591_/* $VF was: spr™░ */(sprsuga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), sprsuga.spr_u2540_/* $VF was: spr╀ */());
               }
            } else if ("xmlns".equals(sprsuga.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())
               && !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprpiga.spr_u2525__u2018_/* $VF was: spr┥‘ */(sprraia.spr_u201D_), sprsuga.spr_u2540_/* $VF was: spr╀ */())) {
               sprpiga.spr_u2122__u2591_/* $VF was: spr™░ */(sprraia.spr_u201D_, sprsuga.spr_u2540_/* $VF was: spr╀ */());
            }
         }

         sprkgr sprkgr;
         sprqwqx = (sprkgr = sprqwqx.spr_u00A9__u253B_/* $VF was: spr©┻ */()) instanceof sprqwq ? (sprqwq)sprkgr : null;
      }

      return sprpiga;
   }

   public String spr_u233E__u253B_/* $VF was: spr⌾┻ */(String s) {
      switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 4:

            return "xml";
         case 5:
            return "xmlns";
         default:
            sprkgr sprkgrx;
            sprkgr sprkgr;
            switch (this.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
               case 1:
                  sprkgr = this;


                  sprkgrx = this;
                  break;
               case 2:
                  sprkgr = sprkgrx = ((sprsuga)this).spr_u232D__u06E9__uFEFF__u2014_/* $VF was: spr⌭۩﻿— */();
                  break;
               default:
                  sprkgr = sprkgrx = this.spr_u00A9__u253B_/* $VF was: spr©┻ */();
            }

            for (; sprkgr != null; sprkgr = sprkgrx = sprkgrx.spr_u00A9__u253B_/* $VF was: spr©┻ */()) {
               int i;
               if (sprkgrx.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1 && ((sprqwq)sprkgrx).spr_u25A2__u253B_/* $VF was: spr▢┻ */()) {
                  for (int j = i = 0; j < sprkgrx.spr_u2042_/* $VF was: spr⁂ */().size(); j = ++i) {
                     sprsuga sprsuga = sprkgrx.spr_u2042_/* $VF was: spr⁂ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(i);
                     if ("xmlns".equals(sprsuga.spr_u258D__u250F_/* $VF was: spr▍┏ */()) && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprsuga.spr_u2540_/* $VF was: spr╀ */(), s)) {
                        return sprsuga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
                     }

                     if ("xmlns".equals(sprsuga.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()) && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprsuga.spr_u2540_/* $VF was: spr╀ */(), s)) {
                        return sprraia.spr_u201D_;
                     }
                  }
               }
            }

            return sprraia.spr_u201D_;
      }
   }

      public com.spire.presentation.packages.sprkgr spr_u2580__u253B_(com.spire.presentation.packages.sprkgr arg0, com.spire.presentation.packages.sprkgr arg1) {
      com.spire.presentation.packages.sprkgr recoveredValue0 = ((com.spire.presentation.packages.sprkgr)(this)).spr_u253D__u253B_((com.spire.presentation.packages.sprkgr)(arg0), (com.spire.presentation.packages.sprkgr)(arg1), (boolean)(((1 & 1) != 0)), (boolean)(((1 & 1) != 0)));
      return (com.spire.presentation.packages.sprkgr)(recoveredValue0);
   }


   public String spr_u222E__u253B_/* $VF was: spr∮┻ */() {
      return this.spr_u00A9__u253B_/* $VF was: spr©┻ */() != null ? this.spr_u00A9__u253B_/* $VF was: spr©┻ */().spr_u2109__u253A_/* $VF was: spr℉┺ */() : sprraia.spr_u201D_;
   }

   public String spr_u2157__u253A_/* $VF was: spr⅗┺ */() {
      sprvgja sprvgja = new sprvgja();
      sprgmga sprgmga = new sprgmga(sprvgja);
      this.spr_u2589__u253A_/* $VF was: spr▉┺ */(sprgmga);
      return sprvgja.toString();
   }

   public sprkgr spr_u215D__u253A_/* $VF was: spr⅝┺ */() {
      sprxba sprxba = this instanceof sprxba ? (sprxba)this : null;
      return sprxba == null ? null : sprxba.spr_u2550__u00AE_/* $VF was: spr═® */();
   }

   private void spr_u215F__u253B_/* $VF was: spr⅟┻ */(sprghha[] text) {
      sprkgr child = this.spr_u2500__u253B_/* $VF was: spr─┻ */();
      while (child != null) {
         switch (child.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
            case 3:
            case 4:
            case 13:
            case 14:
               if (text[0] == null) {
                  text[0] = new sprghha();
               }
               text[0].spr_u253F__u2523_/* $VF was: spr┿┣ */(child.spr_u2540_/* $VF was: spr╀ */());
               break;
            default:
               break;
         }
         child.spr_u215F__u253B_/* $VF was: spr⅟┻ */(text);
         child = child.spr_u2122__u250A_/* $VF was: spr™┊ */();
      }
   }

   public boolean spr_u2553__u253B_/* $VF was: spr╓┻ */(sprkgr sprkgr) {
      sprkgr sprkgrx;
      for (sprkgr sprkgrxx = sprkgrx = this.spr_u00A9__u253B_/* $VF was: spr©┻ */(); sprkgrxx != null; sprkgrxx = sprkgrx = sprkgrx.spr_u00A9__u253B_/* $VF was: spr©┻ */()) {
         if (sprkgrx == sprkgr) {
            return true;
         }
      }

      return false;
   }

   public abstract sprkgr spr_u2242__u253B_/* $VF was: spr≂┻ */(boolean flag);

   public String spr_u232E__u253B_/* $VF was: spr⌮┻ */(String s) {
      if (s == null) {
         throw new sprkyja(sprftfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("x,m8a&"));
      }

      switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 2:

            return "http://www.w3.org/XML/1998/namespace";
         case 3:
            return "http://www.w3.org/2000/xmlns/";
         default: {
            sprkgr sprkgrx;
            sprkgr sprkgr;
            label75: {
               switch (this.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
                  case 1:
                     sprkgr = this;


                     sprkgrx = this;
                     break label75;
                  case 2:
                     if ((sprkgrx = ((sprsuga)this).spr_u232D__u06E9__uFEFF__u2014_/* $VF was: spr⌭۩﻿— */()) == null) {
                        return sprraia.spr_u201D_;
                     }
                     break;
                  default:
                     sprkgrx = this.spr_u00A9__u253B_/* $VF was: spr©┻ */();
               }

               sprkgr = sprkgrx;
            }

            for (; sprkgr != null; sprkgr = sprkgrx = sprkgrx.spr_u00A9__u253B_/* $VF was: spr©┻ */()) {
               if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprkgrx.spr_u258D__u250F_/* $VF was: spr▍┏ */(), s)) {
                  return sprkgrx.spr_u25A0__u250E_/* $VF was: spr■┎ */();
               }

               if (sprkgrx.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1 && ((sprqwq)sprkgrx).spr_u25A2__u253B_/* $VF was: spr▢┻ */()) {
                  int i = sprkgrx.spr_u2042_/* $VF was: spr⁂ */().size();

                  int j;
                  for (int k = j = 0; k < i; k = ++j) {
                     sprsuga sprsuga = sprkgrx.spr_u2042_/* $VF was: spr⁂ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(j);
                     if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, sprsuga.spr_u25A7__u253B_/* $VF was: spr▧┻ */()) && "xmlns".equals(sprsuga.spr_u258D__u250F_/* $VF was: spr▍┏ */())
                        || "xmlns".equals(sprsuga.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()) && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, sprraia.spr_u201D_)) {
                        return sprsuga.spr_u2540_/* $VF was: spr╀ */();
                     }
                  }
               }
            }

            return sprraia.spr_u201D_;
         }
      }
   }

      public com.spire.presentation.packages.sprkgr spr_u253D__u253B_(com.spire.presentation.packages.sprkgr arg0, com.spire.presentation.packages.sprkgr arg1, boolean arg2, boolean arg3) {
      joinrecoveredValue0: {
if ((arg2 ? 1 : 0) == 0) {
         
         break joinrecoveredValue0;
      } else {
         this.spr_u2155__u253B_((com.spire.presentation.packages.sprkgr)(arg0), (com.spire.presentation.packages.sprkgr)(arg1));
         
         break joinrecoveredValue0;
      }
      }
      if (!(((java.lang.Object)(arg0)) != ((java.lang.Object)(arg1)))) {
         return (com.spire.presentation.packages.sprkgr)(arg0);
      }
      com.spire.presentation.packages.sprxba recoveredValue3 = (com.spire.presentation.packages.sprxba)((java.lang.Object)(this));
      com.spire.presentation.packages.sprxba recoveredValue4 = recoveredValue3;
      int recoveredValue5 = ((com.spire.presentation.packages.sprkgr)(this)).spr_u2586__u2122_();
      com.spire.presentation.packages.sprywq recoveredValue11;
      joinrecoveredValue6: {
if (recoveredValue5 != 9) {
         com.spire.presentation.packages.sprywq recoveredValue7 = ((com.spire.presentation.packages.sprkgr)(this)).spr_u25D0__u253A_();
         recoveredValue11 = (com.spire.presentation.packages.sprywq)(recoveredValue7);
         break joinrecoveredValue6;
      } else {
         com.spire.presentation.packages.sprywq recoveredValue9 = (com.spire.presentation.packages.sprywq)((java.lang.Object)(this));
         recoveredValue11 = (com.spire.presentation.packages.sprywq)(recoveredValue9);
         break joinrecoveredValue6;
      }
      }
      com.spire.presentation.packages.sprywq recoveredValue12 = recoveredValue11;
      joinrecoveredValue13: {
if ((arg3 ? 1 : 0) == 0) {
         
         break joinrecoveredValue13;
      } else {
         ((com.spire.presentation.packages.sprywq)(recoveredValue12)).spr_u258E__u253B_((com.spire.presentation.packages.sprkgr)(arg0), (com.spire.presentation.packages.sprkgr)(this));
         
         break joinrecoveredValue13;
      }
      }
      com.spire.presentation.packages.sprkgr recoveredValue16 = ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u00A9__u253B_();
      joinrecoveredValue17: {
if (recoveredValue16 == null) {
         
         break joinrecoveredValue17;
      } else {
         com.spire.presentation.packages.sprkgr recoveredValue19 = ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u00A9__u253B_();
         com.spire.presentation.packages.sprkgr recoveredValue20 = ((com.spire.presentation.packages.sprkgr)(recoveredValue19)).spr_u257E__u253B_((com.spire.presentation.packages.sprkgr)(arg0), (boolean)(arg2));
         
         break joinrecoveredValue17;
      }
      }
      int recoveredValue22 = ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u2586__u2122_();
      if (recoveredValue22 != 11) {
         com.spire.presentation.packages.sprlvq recoveredValue23 = (com.spire.presentation.packages.sprlvq)((java.lang.Object)(arg0));
         com.spire.presentation.packages.sprlvq recoveredValue24 = recoveredValue23;
         ((com.spire.presentation.packages.sprkgr)(recoveredValue24)).spr_u2026_ = this;
         joinrecoveredValue25: {
   if (arg1 != null) {
            com.spire.presentation.packages.sprkgr recoveredValue26 = ((com.spire.presentation.packages.sprkgr)(arg1)).spr_u2446__u2509_();
            com.spire.presentation.packages.sprkgr recoveredValue27 = recoveredValue26;
            boolean recoveredValue28 = ((java.lang.Object)(recoveredValue26) instanceof com.spire.presentation.packages.sprlvq);
            com.spire.presentation.packages.sprlvq recoveredValue33;
            joinrecoveredValue29: {
      if ((recoveredValue28 ? 1 : 0) == 0) {
               recoveredValue33 = (com.spire.presentation.packages.sprlvq)(null);
               break joinrecoveredValue29;
            } else {
               com.spire.presentation.packages.sprlvq recoveredValue31 = (com.spire.presentation.packages.sprlvq)((java.lang.Object)(recoveredValue27));
               recoveredValue33 = (com.spire.presentation.packages.sprlvq)(recoveredValue31);
               break joinrecoveredValue29;
            }
            }
            com.spire.presentation.packages.sprlvq recoveredValue34 = recoveredValue33;
            joinrecoveredValue35: {
      if (recoveredValue34 != null) {
               ((com.spire.presentation.packages.sprlvq)(recoveredValue34)).spr_u2109__u253B_((com.spire.presentation.packages.sprlvq)(recoveredValue24));
               
               break joinrecoveredValue35;
            } else {
               com.spire.presentation.packages.sprlvq recoveredValue37 = ((com.spire.presentation.packages.sprxba)(recoveredValue4)).spr_u2550__u00AE_();
               ((com.spire.presentation.packages.sprlvq)(recoveredValue37)).spr_u2109__u253B_((com.spire.presentation.packages.sprlvq)(recoveredValue24));
               
               break joinrecoveredValue35;
            }
            }
            boolean recoveredValue39 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprlvq);
            com.spire.presentation.packages.sprlvq recoveredValue44;
            joinrecoveredValue40: {
      if ((recoveredValue39 ? 1 : 0) == 0) {
               recoveredValue44 = (com.spire.presentation.packages.sprlvq)(null);
               break joinrecoveredValue40;
            } else {
               com.spire.presentation.packages.sprlvq recoveredValue42 = (com.spire.presentation.packages.sprlvq)((java.lang.Object)(arg1));
               recoveredValue44 = (com.spire.presentation.packages.sprlvq)(recoveredValue42);
               break joinrecoveredValue40;
            }
            }
            ((com.spire.presentation.packages.sprlvq)(recoveredValue24)).spr_u2109__u253B_((com.spire.presentation.packages.sprlvq)(recoveredValue44));
            
            break joinrecoveredValue25;
         } else {
            com.spire.presentation.packages.sprlvq recoveredValue46 = ((com.spire.presentation.packages.sprxba)(recoveredValue4)).spr_u2550__u00AE_();
            if (recoveredValue46 == null) {
               ((com.spire.presentation.packages.sprxba)(recoveredValue4)).spr_u2545__u00AE_((com.spire.presentation.packages.sprlvq)(recoveredValue24));
               com.spire.presentation.packages.sprlvq recoveredValue47 = ((com.spire.presentation.packages.sprxba)(recoveredValue4)).spr_u2550__u00AE_();
               ((com.spire.presentation.packages.sprlvq)(recoveredValue47)).spr_u2109__u253B_((com.spire.presentation.packages.sprlvq)(recoveredValue24));
               
               break joinrecoveredValue25;
            } else {
               com.spire.presentation.packages.sprkgr recoveredValue49 = ((com.spire.presentation.packages.sprkgr)(this)).spr_u2500__u253B_();
               com.spire.presentation.packages.sprlvq recoveredValue50 = (com.spire.presentation.packages.sprlvq)((java.lang.Object)(recoveredValue49));
               com.spire.presentation.packages.sprlvq recoveredValue51 = recoveredValue50;
               com.spire.presentation.packages.sprlvq recoveredValue52 = ((com.spire.presentation.packages.sprxba)(recoveredValue4)).spr_u2550__u00AE_();
               ((com.spire.presentation.packages.sprlvq)(recoveredValue52)).spr_u2109__u253B_((com.spire.presentation.packages.sprlvq)(recoveredValue24));
               ((com.spire.presentation.packages.sprxba)(recoveredValue4)).spr_u2545__u00AE_((com.spire.presentation.packages.sprlvq)(recoveredValue24));
               ((com.spire.presentation.packages.sprlvq)(recoveredValue24)).spr_u2109__u253B_((com.spire.presentation.packages.sprlvq)(recoveredValue51));
               
               break joinrecoveredValue25;
            }
         }
         }
         int recoveredValue54 = ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u2586__u2122_();
         switch ((int)(recoveredValue54)) {
            case 5: {
            com.spire.presentation.packages.sprkgr recoveredValue55 = (com.spire.presentation.packages.sprkgr)(arg0);
            looprecoveredValue56: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprkgr recoveredValue57 = (com.spire.presentation.packages.sprkgr)(recoveredValue55);
                  recoveredValue55 = recoveredValue57;
                  continue looprecoveredValue56;
               } else {
                  com.spire.presentation.packages.sprnzga recoveredValue58 = (com.spire.presentation.packages.sprnzga)((java.lang.Object)(recoveredValue55));
                  ((com.spire.presentation.packages.sprnzga)(recoveredValue58)).spr_u2019__uFE3C__uFEFF__u2014_();
                  joinrecoveredValue59: {
            if ((arg3 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue59;
                  } else {
                     com.spire.presentation.packages.sprkgr recoveredValue61 = ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u00A9__u253B_();
                     ((com.spire.presentation.packages.sprywq)(recoveredValue12)).spr_u25A1__u253A_((com.spire.presentation.packages.sprkgr)(arg0), (com.spire.presentation.packages.sprkgr)(recoveredValue61));
                     
                     break joinrecoveredValue59;
                  }
                  }
                  return (com.spire.presentation.packages.sprkgr)(arg0);
               }
            }
            }
            case 6: {
            joinrecoveredValue63: {
      if ((arg3 ? 1 : 0) == 0) {
               
               break joinrecoveredValue63;
            } else {
               com.spire.presentation.packages.sprkgr recoveredValue65 = ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u00A9__u253B_();
               ((com.spire.presentation.packages.sprywq)(recoveredValue12)).spr_u25A1__u253A_((com.spire.presentation.packages.sprkgr)(arg0), (com.spire.presentation.packages.sprkgr)(recoveredValue65));
               
               break joinrecoveredValue63;
            }
            }
            return (com.spire.presentation.packages.sprkgr)(arg0);
            }
            case 10: default: {
            joinrecoveredValue67: {
      if ((arg3 ? 1 : 0) == 0) {
               
               break joinrecoveredValue67;
            } else {
               com.spire.presentation.packages.sprkgr recoveredValue69 = ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u00A9__u253B_();
               ((com.spire.presentation.packages.sprywq)(recoveredValue12)).spr_u25A1__u253A_((com.spire.presentation.packages.sprkgr)(arg0), (com.spire.presentation.packages.sprkgr)(recoveredValue69));
               
               break joinrecoveredValue67;
            }
            }
            return (com.spire.presentation.packages.sprkgr)(arg0);
            }
         }
      } else {
         java.lang.Object recoveredValue71 = null;
         com.spire.presentation.packages.sprkgr recoveredValue72 = (com.spire.presentation.packages.sprkgr)((com.spire.presentation.packages.sprkgr)(recoveredValue71));
         com.spire.presentation.packages.sprkgr recoveredValue73 = (com.spire.presentation.packages.sprkgr)(arg0);
         looprecoveredValue74: while (true) {
            com.spire.presentation.packages.sprkgr recoveredValue75 = ((com.spire.presentation.packages.sprkgr)(recoveredValue73)).spr_u2500__u253B_();
            if (recoveredValue75 == null) {
               return (com.spire.presentation.packages.sprkgr)(recoveredValue72);
            } else {
               com.spire.presentation.packages.sprkgr recoveredValue76 = ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u2500__u253B_();
               com.spire.presentation.packages.sprkgr recoveredValue77 = ((com.spire.presentation.packages.sprkgr)(this)).spr_u2580__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue76), (com.spire.presentation.packages.sprkgr)(arg1));
               com.spire.presentation.packages.sprkgr recoveredValue78 = recoveredValue77;
               com.spire.presentation.packages.sprkgr recoveredValue82;
               joinrecoveredValue79: {
         if (recoveredValue72 == null) {
                  recoveredValue82 = (com.spire.presentation.packages.sprkgr)(recoveredValue78);
                  break joinrecoveredValue79;
               } else {
                  recoveredValue82 = (com.spire.presentation.packages.sprkgr)(recoveredValue72);
                  break joinrecoveredValue79;
               }
               }
               com.spire.presentation.packages.sprkgr recoveredValue83 = recoveredValue82;
               com.spire.presentation.packages.sprkgr recoveredValue84 = (com.spire.presentation.packages.sprkgr)(recoveredValue83);
               com.spire.presentation.packages.sprkgr recoveredValue85 = (com.spire.presentation.packages.sprkgr)(arg0);
               recoveredValue72 = recoveredValue84;
               recoveredValue73 = recoveredValue85;
               continue looprecoveredValue74;
            }
         }
      }
   }


   public sprkgr spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u2242__u253B_/* $VF was: spr≂┻ */(true);
   }

   public int spr_u2516__u253B_/* $VF was: spr┖┻ */() {
      int i;
      if (this.spr_u2042_/* $VF was: spr⁂ */() != null) {
         for (int j = i = 0; j < this.spr_u2042_/* $VF was: spr⁂ */().size(); j = ++i) {
            sprsuga sprsuga = this.spr_u2042_/* $VF was: spr⁂ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(i);
            if (sprqnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bh\u001f?\u0000u\u0012f\u0016").equals(sprsuga.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
               switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprsuga.spr_u2540_/* $VF was: spr╀ */())) {
                  case 0:

                     return 2;
                  case 1:
                     return 1;
                  default:
                     return this.spr_u00A9__u253B_/* $VF was: spr©┻ */() != null
                        ? this.spr_u00A9__u253B_/* $VF was: spr©┻ */().spr_u2516__u253B_/* $VF was: spr┖┻ */()
                        : this.spr_u25D0__u253A_/* $VF was: spr◐┺ */().spr_u2516__u253B_/* $VF was: spr┖┻ */();
               }
            }
         }
      }

      return this.spr_u00A9__u253B_/* $VF was: spr©┻ */() != null
         ? this.spr_u00A9__u253B_/* $VF was: spr©┻ */().spr_u2516__u253B_/* $VF was: spr┖┻ */()
         : this.spr_u25D0__u253A_/* $VF was: spr◐┺ */().spr_u2516__u253B_/* $VF was: spr┖┻ */();
   }

   public sprfva spr_u2020__u253B_/* $VF was: spr†┻ */() {
      return null;
   }

   public abstract String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();

   public void spr_u253D__u203C_/* $VF was: spr┽‼ */() {
      sprghha sprghha = new sprghha();
      int i = this.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */();
      int j = 0;

      int k;
      for (int l = k = 0; l < i; l = ++k) {
         sprkgr sprkgr;
         switch ((sprkgr = this.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(k)).spr_u2586__u2122_/* $VF was: spr▆™ */()) {
            case 3:
            case 13:
            case 14:

               sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprkgr.spr_u2540_/* $VF was: spr╀ */());
               break;
            default:
               sprkgr.spr_u253D__u203C_/* $VF was: spr┽‼ */();
               this.spr_u258A__u253A_/* $VF was: spr▊┺ */(j, k, sprghha);
               j = k + 1;
         }
      }

      if (j < i) {
         this.spr_u258A__u253A_/* $VF was: spr▊┺ */(j, i, sprghha);
      }
   }

   public void spr_u2518__u253B_/* $VF was: spr┘┻ */(String s, boolean i, sprwvn sprwvn) {
      sprkgr sprkgrx = this.spr_u2500__u253B_/* $VF was: spr─┻ */();

      while (sprkgrx != null) {
         if (sprkgrx.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
            sprkgrx = sprkgrx;
         } else {
            if (i || sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprkgrx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), s)) {
               sprwvn.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprkgrx);
            }

            sprkgrx = sprkgrx;
            sprkgrx.spr_u2518__u253B_/* $VF was: spr┘┻ */(s, (boolean)i, sprwvn);
         }

         sprkgrx = sprkgrx = sprkgrx.spr_u2122__u250A_/* $VF was: spr™┊ */();
      }
   }

   public void spr_u2502__u253B_/* $VF was: spr│┻ */(sprfva sprfva) {
   }

   public void spr_u2013__u253B_/* $VF was: spr–┻ */(String s, boolean i, String s1, boolean j, sprwvn sprwvn) {
      sprkgr sprkgrx = this.spr_u2500__u253B_/* $VF was: spr─┻ */();

      while (sprkgrx != null) {
         if (sprkgrx.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
            sprkgrx = sprkgrx;
         } else {
            if ((i || sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprkgrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
               && (j || sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprkgrx.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s1))) {
               sprwvn.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprkgrx);
            }

            sprkgrx = sprkgrx;
            sprkgrx.spr_u2013__u253B_/* $VF was: spr–┻ */(s, (boolean)i, s1, (boolean)j, sprwvn);
         }

         sprkgrx = sprkgrx = sprkgrx.spr_u2122__u250A_/* $VF was: spr™┊ */();
      }
   }

   static {
      String[] astring = new String[6];
      boolean flag = true;
      astring[0] = "preserve";
      astring[1] = "default";
      astring[2] = "xml";
      astring[3] = "xmlns";
      astring[4] = "http://www.w3.org/XML/1998/namespace";
      astring[5] = "http://www.w3.org/2000/xmlns/";
      spr_u203C_ = new sprusca(astring);
   }

   public sprqwq spr_u2595__u253B_/* $VF was: spr▕┻ */() {
      return (sprqwq)this.spr_u2026_;
   }

   public String spr_u25A0__u250E_/* $VF was: spr■┎ */() {
      return sprraia.spr_u201D_;
   }

   public sprkgr spr_u2554__u253B_/* $VF was: spr╔┻ */(sprkgr sprkgr) {
      return this.spr_u2580__u253B_/* $VF was: spr▀┻ */(sprkgr, null);
   }

   public sprqwq spr_u2243__u253B_/* $VF was: spr≃┻ */(String s) {
      Iterator iterator = this.spr_u25CF__u253A_/* $VF was: spr●┺ */().iterator();

      while (iterator.hasNext()) {
         sprkgr sprkgr;
         if ((sprkgr = (sprkgr)iterator.next()).spr_u2586__u2122_/* $VF was: spr▆™ */() == 1
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprkgr.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), s)) {
            return (sprqwq)sprkgr;
         }
      }

      return null;
   }

      public com.spire.presentation.packages.sprkgr spr_u2522__u253B_(com.spire.presentation.packages.sprkgr arg0, com.spire.presentation.packages.sprkgr arg1) {
      java.lang.Object recoveredValue0 = null;
      if (arg1 == null) {
         com.spire.presentation.packages.sprkgr recoveredValue1 = ((com.spire.presentation.packages.sprkgr)(this)).spr_u2500__u253B_();
         if (recoveredValue1 == null) {
            com.spire.presentation.packages.sprkgr recoveredValue2 = ((com.spire.presentation.packages.sprkgr)(this)).spr_u2580__u253B_((com.spire.presentation.packages.sprkgr)(arg0), (com.spire.presentation.packages.sprkgr)((com.spire.presentation.packages.sprkgr)(recoveredValue0)));
            return (com.spire.presentation.packages.sprkgr)(recoveredValue2);
         } else {
            com.spire.presentation.packages.sprkgr recoveredValue3 = ((com.spire.presentation.packages.sprkgr)(this)).spr_u2500__u253B_();
            com.spire.presentation.packages.sprkgr recoveredValue4 = recoveredValue3;
            com.spire.presentation.packages.sprkgr recoveredValue5 = ((com.spire.presentation.packages.sprkgr)(this)).spr_u2580__u253B_((com.spire.presentation.packages.sprkgr)(arg0), (com.spire.presentation.packages.sprkgr)(recoveredValue4));
            return (com.spire.presentation.packages.sprkgr)(recoveredValue5);
         }
      } else {
         com.spire.presentation.packages.sprkgr recoveredValue6 = ((com.spire.presentation.packages.sprkgr)(arg1)).spr_u2122__u250A_();
         com.spire.presentation.packages.sprkgr recoveredValue7 = recoveredValue6;
         com.spire.presentation.packages.sprkgr recoveredValue8 = ((com.spire.presentation.packages.sprkgr)(this)).spr_u2580__u253B_((com.spire.presentation.packages.sprkgr)(arg0), (com.spire.presentation.packages.sprkgr)(recoveredValue7));
         return (com.spire.presentation.packages.sprkgr)(recoveredValue8);
      }
   }


   public void spr_u25A7__u253A_/* $VF was: spr▧┺ */(String s) {
   }

   public String spr_u2449__u253B_/* $VF was: spr⑉┻ */() {
      sprvgja sprvgja = new sprvgja();
      sprgmga sprgmga = new sprgmga(sprvgja);
      this.spr_u2556__u253B_/* $VF was: spr╖┻ */(sprgmga);
      return sprvgja.spr_u215B__u2326__uFEFF__u2014_/* $VF was: spr⅛⌦﻿— */().toString();
   }

   public sprkgr spr_u2551__u253A_/* $VF was: spr║┺ */(sprkgr sprkgr) {
      return this.spr_u2522__u253B_/* $VF was: spr┢┻ */(sprkgr, null);
   }

   public sprkgr spr_u2446__u2509_/* $VF was: spr⑆┉ */() {
      return null;
   }

   public abstract void spr_u2589__u253A_/* $VF was: spr▉┺ */(sprnmga sprnmga);

   public void spr_u25A9__u250E_/* $VF was: spr▩┎ */() {
      if (this.spr_u2042_/* $VF was: spr⁂ */() != null) {
         this.spr_u2042_/* $VF was: spr⁂ */().spr_u25A9__u250E_/* $VF was: spr▩┎ */();
      }

      Object object = null;

      for (sprkgr sprkgrx = this.spr_u2500__u253B_/* $VF was: spr─┻ */(); sprkgrx != null; sprkgrx = (sprkgr)object) {
         object = sprkgrx.spr_u2122__u250A_/* $VF was: spr™┊ */();
         this.spr_u2538__u253B_/* $VF was: spr┸┻ */(sprkgrx);
         sprkgrx = (sprkgr)object;
      }
   }

   public sprnxga spr_u2122__u253B_/* $VF was: spr™┻ */(String s) {
      return this.spr_u2543__u253B_/* $VF was: spr╃┻ */(s, null);
   }

   public sprkgr spr_u00A9__u253B_/* $VF was: spr©┻ */() {
      return this.spr_u2026_;
   }

      public com.spire.presentation.packages.sprkgr spr_u2542__u253B_(com.spire.presentation.packages.sprkgr arg0, com.spire.presentation.packages.sprkgr arg1) {
      com.spire.presentation.packages.sprkgr recoveredValue0 = ((com.spire.presentation.packages.sprkgr)(arg1)).spr_u00A9__u253B_();
      if (!(((java.lang.Object)(recoveredValue0)) == ((java.lang.Object)(this)))) {
         com.spire.presentation.packages.sprquha recoveredValue4 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprftfa.spr_u2156__u201C_((java.lang.String)(("\n`;(0g:m~|1(<m~z;e1~;l~a-(0g*(?(=`7d:(1n~|6a-(0g:mp"))))));
         throw recoveredValue4;
      }
      if (((java.lang.Object)(arg0)) == ((java.lang.Object)(this))) {
         com.spire.presentation.packages.spreica recoveredValue8 = new com.spire.presentation.packages.spreica((java.lang.String)((com.spire.presentation.packages.sprqnja.spr_u2156__u201C_((java.lang.String)(("0d\u001dk\u001cqSl\u001dv\u0016w\u0007%\u0012%\u001dj\u0017`Sj\u0001%\u0012k\n%\u0012k\u0010`\u0000q\u001cwSj\u0015%\u0007m\u0012qSk\u001ca\u0016%\u0012vSdSf\u001bl\u001faSj\u0015%\u001aq\u0000`\u001fc]"))))));
         throw recoveredValue8;
      } else {
         boolean recoveredValue9 = ((com.spire.presentation.packages.sprkgr)(this)).spr_u2553__u253B_((com.spire.presentation.packages.sprkgr)(arg0));
         if (!((recoveredValue9 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.spreica recoveredValue13 = new com.spire.presentation.packages.spreica((java.lang.String)((com.spire.presentation.packages.sprqnja.spr_u2156__u201C_((java.lang.String)(("0d\u001dk\u001cqSl\u001dv\u0016w\u0007%\u0012%\u001dj\u0017`Sj\u0001%\u0012k\n%\u0012k\u0010`\u0000q\u001cwSj\u0015%\u0007m\u0012qSk\u001ca\u0016%\u0012vSdSf\u001bl\u001faSj\u0015%\u001aq\u0000`\u001fc]"))))));
            throw recoveredValue13;
         }
         com.spire.presentation.packages.sprkgr recoveredValue14 = ((com.spire.presentation.packages.sprkgr)(arg1)).spr_u2122__u250A_();
         com.spire.presentation.packages.sprkgr recoveredValue15 = recoveredValue14;
         com.spire.presentation.packages.sprkgr recoveredValue16 = ((com.spire.presentation.packages.sprkgr)(this)).spr_u2538__u253B_((com.spire.presentation.packages.sprkgr)(arg1));
         com.spire.presentation.packages.sprkgr recoveredValue17 = ((com.spire.presentation.packages.sprkgr)(this)).spr_u2580__u253B_((com.spire.presentation.packages.sprkgr)(arg0), (com.spire.presentation.packages.sprkgr)(recoveredValue15));
         return (com.spire.presentation.packages.sprkgr)(arg1);
      }
   }


   public void spr_u233B__u253B_/* $VF was: spr⌻┻ */(sprqwq sprqwq) {
      this.spr_u2026_ = sprqwq;
   }

   public String spr_u258D__u250F_/* $VF was: spr▍┏ */() {
      return sprraia.spr_u201D_;
   }

   @Override
   public sprzzga spr_u2557__u00AE_/* $VF was: spr╗® */() {
      return this.spr_u25D0__u253A_/* $VF was: spr◐┺ */().spr_u2154__u253B_/* $VF was: spr⅔┻ */(this);
   }
}
