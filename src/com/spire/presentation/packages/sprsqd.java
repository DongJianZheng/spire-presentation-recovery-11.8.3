package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprsqd {
   private spraue spr_u201D_;
   private sprnte spr_u2031_;

   public boolean spr_u257E__u21A0_/* $VF was: spr╾↠ */(spraa spraa) throws sprlqd {
      try {
         sprnte sprnte = this.spr_u201D_.spr_u2579__u21C6_/* $VF was: spr╹⇆ */();
         sprpa sprpa;
         (sprpa = spraa.spr_u2446_/* $VF was: spr⑆ */(this.spr_u201D_.spr_u2555__u2013_/* $VF was: spr╕– */()))
            .spr_u233C_/* $VF was: spr⌼ */()
            .write(((sprxue)sprnte.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
         return sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_.spr_u2525_/* $VF was: spr┥ */(), sprpa.spr_u2525_/* $VF was: spr┥ */());
      } catch (sprfya sprfya) {
         throw new sprlqd(
            new StringBuilder()
               .insert(
                  0,
                  sprrhq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     ":\t.\u0005#\u0002o\u0013 G,\u0015*\u0006;\u0002o\u0003&\u0000*\u0014;G,\u0006#\u0004:\u000b.\u0013 \u0015uG"
                  )
               )
               .append(sprfya.getMessage())
               .toString(),
            sprfya
         );
      } catch (IOException ioexception) {
         throw new sprlqd(
            new StringBuilder().insert(0, spreoq.spr_u2156__u201C_/* $VF was: spr⅖“ */("dupy}~1kctr~bh1x~ue~\u007fo+;")).append(ioexception.getMessage()).toString(),
            ioexception
         );
      }
   }

   public sprtzd spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return this.spr_u2031_.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */();
   }

   public sprnte spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u2031_;
   }

   public sprsqd(byte[] abyte) throws sprlqd {
      this(sprerd.spr_u2327__u21A0_/* $VF was: spr⌧↠ */(abyte));
   }

   public sprije spr_u2555__u2013_/* $VF was: spr╕– */() {
      return this.spr_u201D_.spr_u2555__u2013_/* $VF was: spr╕– */();
   }

   public sprrl spr_u00AC__u21A0_/* $VF was: spr¬↠ */() throws sprlqd {
      sprnte sprnte = this.spr_u201D_.spr_u2579__u21C6_/* $VF was: spr╹⇆ */();

      try {
         return new sprard(sprnte.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */(), ((sprxue)sprnte.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
      } catch (Exception exception) {
         throw new sprlqd(
            sprrhq.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\u001f,\u0002?\u0013&\b!G=\u0002.\u0003&\t(G+\u000e(\u0002<\u0013*\u0003o\u0014;\u0015*\u0006\"I"), exception
         );
      }
   }

   public sprsqd(sprnte sprnte) throws sprlqd {
      this.spr_u2031_ = sprnte;

      try {
         this.spr_u201D_ = spraue.spr_u2531__u201C_/* $VF was: spr┱“ */(sprnte.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */());
      } catch (ClassCastException classcastexception) {
         throw new sprlqd(spreoq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\z}}~i|~u;rt\u007fotue5"), classcastexception);
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new sprlqd(sprrhq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\u0006#\u0001 \u0015\"\u0002+G,\b!\u0013*\t;I"), illegalargumentexception);
      }
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */();
   }

   public sprsqd(InputStream inputstream) throws sprlqd {
      this(sprerd.spr_u2532__u21A0_/* $VF was: spr┲↠ */(inputstream));
   }
}
