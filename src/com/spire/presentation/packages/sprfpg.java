package com.spire.presentation.packages;

public class sprfpg {
   private sprvpg spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   public sprcjg[] spr_u2031_;

   public sprcjg spr_u215A__u2247_/* $VF was: spr⅚≇ */(int i) {
      return this.spr_u2031_[i];
   }

   public boolean spr_u222C__u2328_/* $VF was: spr∬⌨ */(int i) {
      int j;
      for (int k = j = 0; k < this.spr_u2020_; k = ++j) {
         if (this.spr_u215A__u2247_/* $VF was: spr⅚≇ */(j).spr_u222C__u2328_/* $VF was: spr∬⌨ */(i)) {
            return true;
         }
      }

      return false;
   }

   public sprfpg() throws Exception {
      throw new Exception(sprqvk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013K0[(\\$]a~ \\ C$Z$\\"));
   }

   public void spr_u253C__u2328_/* $VF was: spr┼⌨ */() {
      int i;
      for (int j = i = 0; j < this.spr_u2020_; j = i) {
         this.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i++).spr_u253C__u2328_/* $VF was: spr┼⌨ */();
      }
   }

   public void spr_u258B__u2328_/* $VF was: spr▋⌨ */() {
      int i;
      for (int j = i = 0; j < this.spr_u2020_; j = i) {
         this.spr_u2031_[i++].spr_u253C__u2247_/* $VF was: spr┼≇ */();
      }
   }

   public void spr_u2580__u2328_/* $VF was: spr▀⌨ */(sprfpg sprfpg) {
      int i;
      for (int j = i = 0; j < this.spr_u2020_; j = i) {
         this.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i).spr_u2592__u2328_/* $VF was: spr▒⌨ */(sprfpg.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i++));
      }
   }

   public void spr_u2546__u2247_/* $VF was: spr╆≇ */(byte[] abyte, short i) {
      int j;
      for (int k = j = 0; k < this.spr_u2020_; k = j) {
         this.spr_u215A__u2247_/* $VF was: spr⅚≇ */(j).spr_u2546__u2247_/* $VF was: spr╆≇ */(abyte, (short)(this.spr_u2020_ * i + j++));
      }
   }

   public void spr_u253D__u2328_/* $VF was: spr┽⌨ */(sprcjg sprcjg, sprfpg sprfpg) {
      int i;
      for (int j = i = 0; j < this.spr_u2020_; j = i) {
         this.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i).spr_u2591__u2247_/* $VF was: spr░≇ */(sprcjg, sprfpg.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i++));
      }
   }

   public void spr_u2554__u2247_/* $VF was: spr╔≇ */(sprfpg sprfpg) {
      int i;
      int j;
      for (int l = i = 0; l < this.spr_u2020_; l = ++i) {
         for (int k = j = 0; k < 256; k = j) {
            sprcjg sprcjgx = sprfpg.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i);
            sprcjg sprcjgx__local71_20 = this.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i);
            int i1 = j++;
            sprcjgx__local71_20.spr_u2013__u2328_/* $VF was: spr–⌨ */(i1, sprcjgx__local71_20.spr_u2514__u2328_/* $VF was: spr└⌨ */(i1));
         }
      }
   }

   public String spr_u21C6__u2030_/* $VF was: spr⇆‰ */(String s) {
      return new StringBuilder().insert(0, s).append(": ").append(this.toString()).toString();
   }

   public sprfpg(sprvpg sprvpg) {
      this.spr_u2018_ = sprvpg;
      this.spr_u201D_ = sprvpg.spr_u203C__u2328_/* $VF was: spr‼⌨ */();
      this.spr_u2020_ = sprvpg.spr_u253A__u2247_/* $VF was: spr┺≇ */();
      this.spr_u2026_ = sprvpg.spr_u2593__u2247_/* $VF was: spr▓≇ */();
      sprcjg[] asprcjg1 = new sprcjg[this.spr_u2020_];
      boolean flag = true;
      this.spr_u2031_ = asprcjg1;

      int i;
      for (int k = i = 0; k < this.spr_u2020_; k = i) {
         sprcjg[] asprcjg = this.spr_u2031_;
         int j = i;
         sprcjg sprcjg = new sprcjg(sprvpg);
         i++;
         asprcjg[j] = sprcjg;
      }
   }

   public void spr_u257B__u2247_/* $VF was: spr╻≇ */(byte[] abyte, int i) {
      int j;
      for (int k = j = 0; k < this.spr_u2020_; k = j) {
         this.spr_u2031_[j].spr_u2521__u2328_/* $VF was: spr┡⌨ */(abyte, (short)((i << 8) + j++));
      }
   }

   public void spr_u203B__u2328_/* $VF was: spr※⌨ */() {
      int i;
      for (int j = i = 0; j < this.spr_u2020_; j = i) {
         this.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i++).spr_u203B__u2328_/* $VF was: spr※⌨ */();
      }
   }

   public void spr_u00AC__u2328_/* $VF was: spr¬⌨ */(byte[] abyte, short i) {
      short short1 = (short)i;

      int j;
      for (int k = j = 0; k < this.spr_u2020_; k = j) {
         sprcjg sprcjg = this.spr_u215A__u2247_/* $VF was: spr⅚≇ */(j);
         short short2 = short1;
         int l = short1 + 1;
         j++;
         short1 = (short)l;
         sprcjg.spr_u00AC__u2328_/* $VF was: spr¬⌨ */(abyte, short2);
      }
   }

   @Override
   public String toString() {
      String s = spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */(",]");

      int i;
      for (int j = i = 0; j < this.spr_u2020_; j = ++i) {
         s = new StringBuilder()
            .insert(0, s)
            .append(sprqvk.spr_u2156__u201C_/* $VF was: spr⅖“ */("g/@$\\ac Z3G9\u000e"))
            .append(i)
            .append(" ")
            .append(this.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i).toString())
            .toString();
         if (i != this.spr_u2020_ - 1) {
            s = new StringBuilder().insert(0, s).append(spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\f")).toString();
         }
      }

      return new StringBuilder().insert(0, s).append("]").toString();
   }
}
