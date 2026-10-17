package com.spire.presentation.packages;

@sprrsa
public class sprkfka implements spryra, sprtca {
   public static final int spr_u00A9_ = 3;
   private int spr_u2019_;
   private int spr_u00B6_;
   public static final int spr_u201C_ = 1;
   private boolean spr_u2018_;
   private spralq spr_u2020_;
   private Object spr_u2026_;
   private Object spr_u203C_;
   private int spr_u201D_;
   public static final int spr_u2031_ = 2;

   @Override
   public void remove() {
      throw new sprmmia();
   }

   public sprkfka(spralq spralq, int i) {
      this.spr_u2020_ = spralq;
      this.spr_u2019_ = spralq.spr_u2523__u252F_/* $VF was: spr┣┯ */(spralq).length;
      this.spr_u201D_ = spralq.spr_u252F__u252F_/* $VF was: spr┯┯ */(spralq);
      this.spr_u2018_ = false;
      this.spr_u00B6_ = i;
   }

   @Override
   public boolean hasNext() {
      if (this.spr_u201D_ != spralq.spr_u252F__u252F_/* $VF was: spr┯┯ */(this.spr_u2020_)) {
         throw new spreica(
            sprwtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("{0T3]<L6W1\u0018(Y,\u00182W;Q9Q:\\d\u0018:V*U:J>L6W1\u00180H:J>L6W1\u00182Y&\u00181W+\u0018:@:[*L:")
         );
      }

      while (this.spr_u2019_ > 0) {
         this.spr_u2019_--;
         Object object;
         if ((object = spralq.spr_u2523__u252F_/* $VF was: spr┣┯ */(this.spr_u2020_)[this.spr_u2019_].spr_u2026_) != null && object != spralq.spr_u2523__u252F_/* $VF was: spr┣┯ */(this.spr_u2020_)) {
            this.spr_u203C_ = object;
            this.spr_u2026_ = spralq.spr_u2523__u252F_/* $VF was: spr┣┯ */(this.spr_u2020_)[this.spr_u2019_].spr_u201D_;
            this.spr_u2018_ = true;
            return true;
         }
      }

      this.spr_u2018_ = false;
      return false;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      if (this.spr_u201D_ != spralq.spr_u252F__u252F_/* $VF was: spr┯┯ */(this.spr_u2020_)) {
         throw new spreica(
            sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "x\tW\n^\u0005O\u000fT\b\u001b\u0011Z\u0015\u001b\u000bT\u0002R\u0000R\u0003_]\u001b\u0003U\u0013V\u0003I\u0007O\u000fT\b\u001b\tK\u0003I\u0007O\u000fT\b\u001b\u000bZ\u001f\u001b\bT\u0012\u001b\u0003C\u0003X\u0013O\u0003"
            )
         );
      }

      this.spr_u2018_ = false;
      this.spr_u2019_ = spralq.spr_u2523__u252F_/* $VF was: spr┣┯ */(this.spr_u2020_).length;
      this.spr_u203C_ = null;
      this.spr_u2026_ = null;
   }

   @Override
   public Object spr_u2447_/* $VF was: spr⑇ */() {
      if (!this.spr_u2018_) {
         throw new spreica(sprwtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aV*U:J>L6W1\u00187Y,\u00181W+\u0018,L>J+];\u0016\u007f{>T3\u0018\u0017Y,v:@+"));
      } else {
         return this.spr_u203C_;
      }
   }

   @Override
   public Object next() {
      if (!this.spr_u2018_) {
         throw new spreica(
            sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "~\bN\u000b^\u0014Z\u0012R\tUFS\u0007HF^\u000fO\u000e^\u0014\u001b\bT\u0012\u001b\u0015O\u0007I\u0012^\u0002\u001b\tIFS\u0007HFZ\nI\u0003Z\u0002BF]\u000fU\u000fH\u000e^\u0002"
            )
         );
      } else if (this.spr_u00B6_ == 1) {
         return this.spr_u203C_;
      } else {
         return this.spr_u00B6_ == 2 ? this.spr_u2026_ : new sprnyja(this.spr_u203C_, this.spr_u2026_);
      }
   }

   @Override
   public sprnyja spr_u2476__u2019_/* $VF was: spr⑶’ */() {
      if (!this.spr_u2018_) {
         throw new spreica(
            sprwtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("}1M2]-Y+Q0V\u007fP>K\u007f]6L7]-\u00181W+\u0018,L>J+];\u00180J\u007fP>K\u007fY3J:Y;A\u007f^6V6K7];")
         );
      } else {
         return new sprnyja(this.spr_u203C_, this.spr_u2026_);
      }
   }

   @Override
   public Object spr_u2540_/* $VF was: spr╀ */() {
      if (!this.spr_u2018_) {
         throw new spreica(
            sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "~\bN\u000b^\u0014Z\u0012R\tUFS\u0007HF^\u000fO\u000e^\u0014\u001b\bT\u0012\u001b\u0015O\u0007I\u0012^\u0002\u001b\tIFS\u0007HFZ\nI\u0003Z\u0002BF]\u000fU\u000fH\u000e^\u0002"
            )
         );
      } else {
         return this.spr_u2026_;
      }
   }
}
