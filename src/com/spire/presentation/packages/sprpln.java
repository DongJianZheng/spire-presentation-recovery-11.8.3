package com.spire.presentation.packages;

@sprtea
public abstract class sprpln implements Cloneable {
   private int spr_u2031_;

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return false;
   }

   public sprpln spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return (sprpln)this.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }

   public spricja spr_u246B__u250A_/* $VF was: spr⑫┊ */() {
      return spriap.spr_u257D__u251A_/* $VF was: spr╽┚ */(this);
   }

   public int spr_u2449__u250A_/* $VF was: spr⑉┊ */() {
      return this.spr_u2031_;
   }

   public static sprpln spr_u2476__u250B_/* $VF was: spr⑶┋ */(spricja spricja) {
      if (spricja instanceof sprpgja) {
         return new sprghp(sprwbp.spr_u25D0__u2520_/* $VF was: spr◐┠ */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spricja, sprpgja.class).spr_u224C__u00B6_/* $VF was: spr≌¶ */()));
      }

      if (spricja instanceof sprvdja) {
         sprvdja sprvdja = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spricja, sprvdja.class);
         sprpdja sprpdja = new sprpdja();

         try {
            sprvdja.spr_u2523__u00A7_/* $VF was: spr┣§ */().spr_u2154__u233A__uFEFF__u2014_/* $VF was: spr⅔⌺﻿— */(sprpdja, sprvdja.spr_u2523__u00A7_/* $VF was: spr┣§ */().spr_u2518__u2517_/* $VF was: spr┘┗ */());
            sprpdja.spr_u222D__u00AE_/* $VF was: spr∭® */();
            sprpip sprpip = new sprpip(sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */());
            sprpip.spr_u252A__u250A_/* $VF was: spr┪┊ */(sprvdja.spr_u2013__u250B_/* $VF was: spr–┋ */());
            sprpip.spr_u2523__u250B_/* $VF was: spr┣┋ */(sprqgp.spr_u322E__u20DE__u2517_/* $VF was: spr㈮⃞┗ */(sprvdja.spr_u203B__u2122_/* $VF was: spr※™ */()));
            return sprpip;
         } finally {
            if (sprpdja != null) {
               sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }
         }
      } else {
         return null;
      }
   }

   public sprpln(int i) {
      this.spr_u2031_ = i;
   }

   public abstract void spr_u2328__u250A_/* $VF was: spr⌨┊ */(sprtt sprtt);

   public static sprpln spr_u250F__u250B_/* $VF was: spr┏┋ */() {
      return new sprghp(sprwbp.spr_u2508_);
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }
}
