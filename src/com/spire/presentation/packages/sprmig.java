package com.spire.presentation.packages;

import java.security.PublicKey;
import java.security.Signature;
import java.util.List;

public class sprmig implements sprhk {
   public final java.security.PublicKey spr_u201D_;
   public final sprhpg spr_u2031_;

   @Override
   public sprge spr_u2013__u00AC_/* $VF was: spr–¬ */(sprddm sprddm) throws sprhjg {
      if (sprddm.spr_u250F_/* $VF was: spr┏ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprow.spr_u2013_)) {
         return sprhpg.spr_u2534__u2327_/* $VF was: spr┴⌧ */(this.spr_u2031_, sprddm, this.spr_u201D_);
      }

      if (!(this.spr_u201D_ instanceof sprwbk)) {
         Signature signature2 = sprhpg.spr_u2578__u2327_/* $VF was: spr╸⌧ */(this.spr_u2031_, sprddm, this.spr_u201D_);
         Signature signature3;
         return (signature3 = sprhpg.spr_u2030__u2326_/* $VF was: spr‰⌦ */(this.spr_u2031_, sprddm, this.spr_u201D_)) != null
            ? new sprfig(sprddm, signature2, signature3)
            : new sprijg(sprddm, signature2);
      }

      List list = ((sprwbk)this.spr_u201D_).spr_u2339__u232B_/* $VF was: spr⌹⌫ */();

      int i;
      for (int j = i = 0; j != list.size(); j = ++i) {
         try {
            Signature signature = sprhpg.spr_u2578__u2327_/* $VF was: spr╸⌧ */(this.spr_u2031_, sprddm, (PublicKey)list.get(i));
            Signature signature1;
            if ((signature1 = sprhpg.spr_u2030__u2326_/* $VF was: spr‰⌦ */(this.spr_u2031_, sprddm, (PublicKey)list.get(i))) != null) {
               return new sprfig(sprddm, signature, signature1);
            }

            return new sprijg(sprddm, signature);
         } catch (sprhjg sprhjg) {
         }
      }

      throw new sprhjg(
         sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u001f{Qy\u0010`\u0012|\u0018z\u00164\u0010x\u0016{\u0003}\u0005|\u001c4\u0017{\u0004z\u00154\u0017{\u00034\u001aq\b"
         )
      );
   }

   public sprmig(sprhpg sprhpg, PublicKey publickey) {
      this.spr_u2031_ = sprhpg;
      this.spr_u201D_ = publickey;
   }

   @Override
   public sprtpl spr_u2514_/* $VF was: spr└ */() {
      return null;
   }

   @Override
   public boolean spr_u251E_/* $VF was: spr┞ */() {
      return false;
   }
}
