package com.spire.presentation.packages;

@sprtea
public class sprijp {
   private int spr_u203C_;
   private int spr_u201D_;
   private sprybp spr_u2031_;

   public Object spr_u2327__u2521_/* $VF was: spr⌧┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprybp.spr_u224C__u2529_/* $VF was: spr≌┩ */(this.spr_u2031_)[this.spr_u201D_];
   }

   public boolean spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();

      while (++this.spr_u201D_ < sprybp.spr_u257D__u2521_/* $VF was: spr╽┡ */(this.spr_u2031_)) {
         if (sprybp.spr_u2516__u2529_/* $VF was: spr┖┩ */(this.spr_u2031_)[this.spr_u201D_] >= 0) {
            return true;
         }
      }

      this.spr_u201D_ = -1;
      return false;
   }

   public Object spr_u2594__u2521_/* $VF was: spr▔┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprybp.spr_u2500__u2529_/* $VF was: spr─┩ */(this.spr_u2031_)[this.spr_u201D_];
   }

   @sprtea
   public sprijp(sprybp sprybp) {
      this.spr_u2031_ = sprybp;
      this.spr_u203C_ = sprybp.spr_u2503__u2529_/* $VF was: spr┃┩ */(sprybp);
      this.spr_u201D_ = -1;
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();
      this.spr_u201D_ = -1;
   }


   private /* synthetic */ void spr_u253B__u2521_() {
           sprijp sprijp2 = this;
           if (sprijp2.spr_u203C_ != sprybp.spr_u2503__u2529_((sprybp)sprijp2.spr_u2031_)) {
               throw new IllegalStateException(sprern.spr_u2156__u201C_((String)"0H\u0001\u0000\u0000I\u0007T\rO\nA\u0016YDH\u0005SDB\u0001E\n\u0000\u0007H\u0005N\u0003E\u0000\fDT\fEDE\nU\tE\u0016A\u0010I\u000bNDC\u0005NDN\u000bTDP\u0016O\u0007E\u0001DJ"));
           }
       }


   private /* synthetic */ void spr_u2539__u2521_() {
           if (this.spr_u201D_ == -1) {
               throw new IllegalStateException(spraxo.spr_u2156__u201C_((String)"\u0014quz;j8z'~!v:qul=p s1?7zul!~'k0{u}0y:m0?4|6z&l<q2?6j'm0q!?>z,?:mui4s z{"));
           }
       }
}
