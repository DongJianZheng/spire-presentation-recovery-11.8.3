package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;

public class spryfk implements sprjn {
   private final sprltm spr_u201D_;
   private final HashMap<sprlem, sprrqm> spr_u2031_;

   public spryfk(sprltm sprltm) throws sprkfk {
      this.spr_u201D_ = sprltm;
      this.spr_u2031_ = new HashMap<>(sprltm.spr_u2339_/* $VF was: spr⌹ */());
      sprrqm[] asprrqm = sprltm.spr_u00AE__u2501_/* $VF was: spr®━ */();

      int i;
      for (int j = i = 0; j != asprrqm.length; j = ++i) {
         sprrqm sprrqm;
         if ((sprrqm = asprrqm[i]).spr_u2504__u2501_/* $VF was: spr┄━ */()) {
            this.spr_u2031_.put(sprrqm.spr_u232B__u2013_/* $VF was: spr⌫– */(), sprrqm);
         } else {
            this.spr_u2031_.put(sprrqm.spr_u2555__u2501_/* $VF was: spr╕━ */().spr_u2509__u21C6_/* $VF was: spr┉⇆ */(), sprrqm);
         }
      }
   }

   public Collection<sprlem> spr_u254B__u2444_/* $VF was: spr╋⑄ */() {
      return this.spr_u2031_.keySet();
   }

   public boolean spr_u2529__u2446_/* $VF was: spr┩⑆ */(sprlem sprlem) {
      return this.spr_u2031_.containsKey(sprlem) ? !this.spr_u2031_.get(sprlem).spr_u2504__u2501_/* $VF was: spr┄━ */() : false;
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */();
   }

   public spryfk(byte[] abyte) throws sprkfk {
      this(spr_u233E__u203B_/* $VF was: spr⌾※ */(abyte));
   }

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */() == 0;
   }

   public boolean spr_u2579__u2444_/* $VF was: spr╹⑄ */(sprlem sprlem) {
      return this.spr_u2031_.containsKey(sprlem);
   }

   private static sprltm spr_u233E__u203B_(byte[] arg0) throws sprkfk {
      try {
         return sprltm.spr_u2531__u201C_(sprxgf.spr_u25D1__u2019_(arg0));
      } catch (Exception var2) {
         throw new sprkfk((new StringBuilder()).insert(0, sprhry.spr_u2156__u201C_("@[A\\BH@_I\u001aI[Y[\u0017\u001a")).append(var2.getMessage()).toString(), var2);
      }
   }
}
