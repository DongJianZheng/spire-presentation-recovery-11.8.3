package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprwxl implements sprjn {
   private sprimm spr_u201D_;
   private sprlvm spr_u2031_;

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */();
   }

   public sprlvm spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u2031_;
   }

   public boolean spr_u2556__u246B_/* $VF was: spr╖⑫ */(sprlj sprlj) throws sprlyl {
      try {
         sprlvm sprlvm = this.spr_u201D_.spr_u2579__u21C6_/* $VF was: spr╹⇆ */();
         sprjj sprjj;
         (sprjj = sprlj.spr_u2013__u00AC_/* $VF was: spr–¬ */(this.spr_u201D_.spr_u2555__u2013_/* $VF was: spr╕– */()))
            .spr_u233C_/* $VF was: spr⌼ */()
            .write(((sproug)sprlvm.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_.spr_u2525_/* $VF was: spr┥ */(), sprjj.spr_u2525_/* $VF was: spr┥ */());
      } catch (sprhjg sprhjg) {
         throw new sprlyl(
            new StringBuilder()
               .insert(0, sprqzz.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u00018\r5\ny\u001b6O:\u001d<\u000e-\ny\u000b0\b<\u001c-O:\u000e5\f,\u00038\u001b6\u001dcO"))
               .append(sprhjg.getMessage())
               .toString(),
            sprhjg
         );
      } catch (IOException ioexception) {
         throw new sprlyl(
            new StringBuilder()
               .insert(0, sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b/\u000f#\u0002$N1\u001c.\r$\u001d2N\"\u0001/\u001a$\u00005Ta"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   public sprwxl(sprlvm sprlvm) throws sprlyl {
      this.spr_u2031_ = sprlvm;

      try {
         this.spr_u201D_ = sprimm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprlvm.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */());
      } catch (ClassCastException classcastexception) {
         throw new sprlyl(sprqzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014\u000e5\t6\u001d4\n=O:\u00007\u001b<\u0001-A"), classcastexception);
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new sprlyl(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("# \u0002'\u00013\u0003$\na\r.\u00005\u000b/\u001ao"), illegalargumentexception);
      }
   }

   public sprpy spr_u00AC__u21A0_/* $VF was: spr¬↠ */() throws sprlyl {
      sprlvm sprlvm = this.spr_u201D_.spr_u2579__u21C6_/* $VF was: spr╹⇆ */();

      try {
         return new spraql(sprlvm.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */(), ((sproug)sprlvm.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
      } catch (Exception exception) {
         throw new sprlyl(
            sprqzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\u0017:\n)\u001b0\u00007O+\n8\u000b0\u0001>O=\u0006>\n*\u001b<\u000by\u001c-\u001d<\u000e4A"), exception
         );
      }
   }

   public sprwxl(InputStream inputstream) throws sprlyl {
      this(spreul.spr_u2532__u21A0_/* $VF was: spr┲↠ */(inputstream));
   }

   public sprwxl(byte[] abyte) throws sprlyl {
      this(spreul.spr_u2327__u21A0_/* $VF was: spr⌧↠ */(abyte));
   }

   public sprlem spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return this.spr_u2031_.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */();
   }

   public sprddm spr_u2555__u2013_/* $VF was: spr╕– */() {
      return this.spr_u201D_.spr_u2555__u2013_/* $VF was: spr╕– */();
   }
}
