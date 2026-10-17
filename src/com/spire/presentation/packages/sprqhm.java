package com.spire.presentation.packages;

public class sprqhm extends sprqqe implements sprlm, sprml {
   private sprml spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return ((sprco)this.spr_u2031_).spr_u201C_/* $VF was: spr“ */();
   }

   public sprqhm(String s) {
      this.spr_u2031_ = new spraen(s);
   }

   @Override
   public String spr_u2327_/* $VF was: spr⌧ */() {
      return this.spr_u2031_.spr_u2327_/* $VF was: spr⌧ */();
   }

   public static sprqhm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      if (!i) {
         throw new IllegalArgumentException(
            sprhno.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0017-\u001b,\u0017 T,\u0000 \u0019e\u00190\u00071T'\u0011e\u0011=\u0004)\u001d&\u001d1\u0018<T1\u0015\"\u0013 \u0010"
            )
         );
      } else {
         return spr_u2531__u201C_/* $VF was: spr┱“ */(sprnvm.spr_u2525__u2502_/* $VF was: spr┥│ */());
      }
   }

   public static sprqhm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprqhm) {
         return (sprqhm)object;
      } else if (object instanceof sprwfn) {
         return new sprqhm((sprwfn)object);
      } else if (object instanceof sprpfn) {
         return new sprqhm((sprpfn)object);
      } else if (object instanceof sprian) {
         return new sprqhm((sprian)object);
      } else if (object instanceof sprkgn) {
         return new sprqhm((sprkgn)object);
      } else if (object instanceof sprfcn) {
         return new sprqhm((sprfcn)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\tx\u0000s\u0004xE{\u0007~\u0000w\u00114\fzEs\u0000`,z\u0016`\u0004z\u0006q_4"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public String toString() {
      return this.spr_u2031_.spr_u2327_/* $VF was: spr⌧ */();
   }

   private sprqhm(sprian value) { super(); this.spr_u2031_ = (sprml)value; }
   private sprqhm(sprwfn value) { super(); this.spr_u2031_ = (sprml)value; }
   private sprqhm(sprpfn value) { super(); this.spr_u2031_ = (sprml)value; }
   private sprqhm(sprkgn value) { super(); this.spr_u2031_ = (sprml)value; }
   private sprqhm(sprfcn value) { super(); this.spr_u2031_ = (sprml)value; }
}
